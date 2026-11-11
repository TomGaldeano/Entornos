package GestionServicios;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CsvLoaderValidationTest {

    @Test
    void addsValidatedAndTrimmedRows(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("valid.csv");
        Files.writeString(csv,
                "102, Ann, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        + " 203 , Smith , John , 2026/12/15 , SRV-98765 , john.smith@example.com \n");

        csvLoader loader = new csvLoader();
        loader.Load(csv.toString());

        assertEquals(2, loader.getData().size());
        assertArrayEquals(
                new String[]{"102", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary.ann@foobar.com"},
                loader.getData().get(0));
        assertArrayEquals(
                new String[]{"203", "Smith", "John", "2026/12/15", "SRV-98765", "john.smith@example.com"},
                loader.getData().get(1));
    }

    @Test
    void skipsInvalidRowsAndKeepsValidRows(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("invalid.csv");
        Files.writeString(csv,
                "102, Ann, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        + "bad, Bob, Alex, 2026/11/02, SRV-44211, bob@example.com\n"
                        + "103, Bob2, Alex, 2026/11/02, SRV-44211, bob@example.com\n"
                        + "103, Bob, Alex2, 2026/11/02, SRV-44211, bob@example.com\n"
                        + "103, Bob, Alex, 2026/02/30, SRV-44211, bob@example.com\n"
                        + "103, Bob, Alex, 2026/11/02, invalid-ref, bob@example.com\n"
                        + "103, Bob, Alex, 2026/11/02, SRV-44211, invalid-email\n");

        csvLoader loader = new csvLoader();
        assertDoesNotThrow(() -> loader.Load(csv.toString()));

        assertEquals(1, loader.getData().size());
        assertEquals("Ann", loader.getData().get(0)[1]);
    }

    @Test
    void skipsRowsWithWeirdCharactersAndInjectionPayloads(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("weird_chars.csv");
        Files.writeString(csv,
                // Valid record 1
                "102, Ann, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        // Weird symbols in client id
                        + "10#2, Ann, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        + "-102, Ann, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        // XSS and SQL injection payloads
                        + "103, Ann<script>, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        + "104, Ann, Mary; DROP TABLE users; --, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        + "105, Admin'--, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        // Special symbols in names
                        + "106, Ann$, M@ry, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        + "107, Ann!, Mary?, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        // Weird chars in date
                        + "108, Ann, Mary, 2026/11/02!, SRV-44210, mary.ann@foobar.com\n"
                        + "109, Ann, Mary, 2026-11-02, SRV-44210, mary.ann@foobar.com\n"
                        + "110, Ann, Mary, 2026/13/45, SRV-44210, mary.ann@foobar.com\n"
                        // Weird chars in contract reference
                        + "111, Ann, Mary, 2026/11/02, SRV-44#10, mary.ann@foobar.com\n"
                        + "112, Ann, Mary, 2026/11/02, srv-44210, mary.ann@foobar.com\n"
                        + "113, Ann, Mary, 2026/11/02, SRV-4421, mary.ann@foobar.com\n"
                        + "114, Ann, Mary, 2026/11/02, SRV-442100, mary.ann@foobar.com\n"
                        // Weird chars in email
                        + "115, Ann, Mary, 2026/11/02, SRV-44210, mary<script>@foobar.com\n"
                        + "116, Ann, Mary, 2026/11/02, SRV-44210, mary;drop@foobar.com\n"
                        + "117, Ann, Mary, 2026/11/02, SRV-44210, mary ann@foobar.com\n"
                        // Valid record 2
                        + "203, Smith, John, 2026/12/15, SRV-98765, john.smith@example.com\n");

        csvLoader loader = new csvLoader();
        assertDoesNotThrow(() -> loader.Load(csv.toString()));

        assertEquals(2, loader.getData().size());
        assertArrayEquals(
                new String[]{"102", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary.ann@foobar.com"},
                loader.getData().get(0));
        assertArrayEquals(
                new String[]{"203", "Smith", "John", "2026/12/15", "SRV-98765", "john.smith@example.com"},
                loader.getData().get(1));
    }

    @Test
    void skipsMalformedRowStructuresAndEmptyFields(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("malformed.csv");
        Files.writeString(csv,
                // Valid record
                "102, Ann, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        // Too few columns
                        + "103, Bob, Alex\n"
                        + "104\n"
                        // Too many columns
                        + "105, Bob, Alex, 2026/11/02, SRV-44211, bob@example.com, extra_field\n"
                        // Missing/empty fields
                        + ", Bob, Alex, 2026/11/02, SRV-44211, bob@example.com\n"
                        + "106, , Alex, 2026/11/02, SRV-44211, bob@example.com\n"
                        + "107, Bob, , 2026/11/02, SRV-44211, bob@example.com\n"
                        + "108, Bob, Alex, , SRV-44211, bob@example.com\n"
                        + "109, Bob, Alex, 2026/11/02, , bob@example.com\n"
                        + "110, Bob, Alex, 2026/11/02, SRV-44211, \n"
                        // Only commas and whitespace
                        + ",,,,,\n"
                        + "   \n"
                        + "\n");

        csvLoader loader = new csvLoader();
        assertDoesNotThrow(() -> loader.Load(csv.toString()));

        assertEquals(1, loader.getData().size());
        assertEquals("102", loader.getData().get(0)[0]);
    }

    @Test
    void returnsEmptyDataWhenFileHasOnlyInvalidRows(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("all_invalid.csv");
        Files.writeString(csv,
                "bad_id, Ann!, Mary<>, 2026-11-02, invalid_ref, not_an_email\n"
                        + "103, Bob#, Alex$, 2026/02/30, SRV-1, bob@foobar\n"
                        + ",,,,,\n");

        csvLoader loader = new csvLoader();
        loader.Load(csv.toString());

        assertTrue(loader.getData().isEmpty());
    }
}
