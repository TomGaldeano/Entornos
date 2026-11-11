package GestionServicios;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class LoaderValidationTest {
    private final Loader loader = new Loader();

    @Test
    void acceptsTheCommentedExampleValues() {
        assertTrue(loader.checkClientId("102"));
        assertTrue(loader.checkString("Ann"));
        assertTrue(loader.checkString("Mary"));
        assertTrue(loader.checkDate("2026/11/02"));
        assertTrue(loader.checkREF("SRV-44210"));
        assertTrue(loader.checkEmail("mary.ann@foobar.com"));

        assertNotNull(loader.validateRow(new String[]{
                "102", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary.ann@foobar.com"
        }));
    }

    @Test
    void acceptsValidVariations() {
        assertTrue(loader.checkClientId("1"));
        assertTrue(loader.checkClientId("99999"));
        assertTrue(loader.checkString("Jean-Luc"));
        assertTrue(loader.checkString("Mary Ann"));
        assertTrue(loader.checkString("O'Connor"));
        assertTrue(loader.checkString("D’Angelo"));
        assertTrue(loader.checkString("José"));
        assertTrue(loader.checkString("Müller"));
        assertTrue(loader.checkDate("2024/02/29")); // leap year
        assertTrue(loader.checkDate("2030/12/31"));
        assertTrue(loader.checkREF("SRV-00001"));
        assertTrue(loader.checkREF("SRV-99999"));
        assertTrue(loader.checkEmail("john.doe@example.org"));
        assertTrue(loader.checkEmail("user+filter@sub.domain.co"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", "   ", "Mary2", "123", "M4ry",
            "Mary!", "Mary@", "Mary#", "Mary$", "Mary%", "Mary^", "Mary&", "Mary*",
            "Mary(", "Mary)", "Mary=", "Mary+", "Mary[", "Mary]", "Mary{", "Mary}",
            "Mary|", "Mary\\", "Mary/", "Mary:", "Mary;", "Mary\"", "Mary<", "Mary>",
            "Mary?", "Mary~", "Mary_",
            "<script>alert('xss')</script>", "Mary; DROP TABLE users; --", "Admin'--",
            "Mary\nAnn", "Mary\tAnn", "Mary\r\nAnn",
            "Mary--Ann", "-Mary", "Mary-", "Mary  Ann", "'Mary", "Mary'"
    })
    void rejectsWeirdCharsAndInvalidNames(String invalidName) {
        assertFalse(loader.checkString(invalidName));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", "   ", "-102", "-1", "abc", "102a", "a102",
            "10@2", "10#2", "10$2", "10!2", "10*2", "10.2", "10,2",
            "10 20", "<script>", "10;DROP"
    })
    void rejectsWeirdCharsAndInvalidClientIds(String invalidClientId) {
        assertFalse(loader.checkClientId(invalidClientId));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", "   ",
            "2026-11-02", "2026.11.02", "2026 11 02", "02/11/2026", "11/02/2026", "2026/1/2",
            "2026/02/29", // 2026 is not a leap year
            "2026/02/30", "2026/04/31", "2026/06/31", "2026/09/31", "2026/11/31",
            "2026/00/01", "2026/13/01", "2026/11/00", "2026/11/32",
            "2026/11/02!", "2026/11/02<script>", "2026/11/02;DROP", "abcd/ef/gh", "not-a-date"
    })
    void rejectsWeirdCharsAndInvalidDates(String invalidDate) {
        assertFalse(loader.checkDate(invalidDate));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", "   ",
            "SRV-4421", "SRV-442100", "SRV-", "SRV-0",
            "REF-44210", "ABC-44210", "srv-44210", "SRV_44210", "SRV 44210",
            "44210", "SRV44210",
            "SRV-4421A", "SRV-ABCDE", "SRV-44#10", "SRV-44@10", "SRV-44!10", "SRV-44$10",
            "<script>", "SRV-44210;DROP"
    })
    void rejectsWeirdCharsAndInvalidRefs(String invalidRef) {
        assertFalse(loader.checkREF(invalidRef));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", "   ",
            "mary.ann@foobar", "@foobar.com", "mary@", "mary",
            "mary ann@foobar.com", "mary@foo bar.com",
            "mary@@foobar.com", "mary@foobar.c",
            "mary<script>@foobar.com", "mary;drop@foobar.com",
            "mary!@foobar.com", "mary#@foobar.com", "mary$@foobar.com", "mary*@foobar.com",
            "mary(a)@foobar.com", "mary[a]@foobar.com", "mary:a@foobar.com",
            "mary?a@foobar.com", "mary/a@foobar.com", "mary\\a@foobar.com"
    })
    void rejectsWeirdCharsAndInvalidEmails(String invalidEmail) {
        assertFalse(loader.checkEmail(invalidEmail));
    }

    @Test
    void rejectsNullValues() {
        assertFalse(loader.checkClientId(null));
        assertFalse(loader.checkString(null));
        assertFalse(loader.checkDate(null));
        assertFalse(loader.checkREF(null));
        assertFalse(loader.checkEmail(null));
    }

    @Test
    void validateRowRejectsNullOrWrongLengthArray() {
        assertNull(loader.validateRow(null));
        assertNull(loader.validateRow(new String[0]));
        assertNull(loader.validateRow(new String[]{"102", "Ann", "Mary", "2026/11/02", "SRV-44210"})); // 5 items
        assertNull(loader.validateRow(new String[]{
                "102", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary@foo.com", "extra"
        })); // 7 items
    }

    @Test
    void validateRowRejectsNullOrEmptyFields() {
        assertNull(loader.validateRow(new String[]{null, "Ann", "Mary", "2026/11/02", "SRV-44210", "mary@foo.com"}));
        assertNull(loader.validateRow(new String[]{"102", null, "Mary", "2026/11/02", "SRV-44210", "mary@foo.com"}));
        assertNull(loader.validateRow(new String[]{"102", "Ann", null, "2026/11/02", "SRV-44210", "mary@foo.com"}));
        assertNull(loader.validateRow(new String[]{"102", "Ann", "Mary", null, "SRV-44210", "mary@foo.com"}));
        assertNull(loader.validateRow(new String[]{"102", "Ann", "Mary", "2026/11/02", null, "mary@foo.com"}));
        assertNull(loader.validateRow(new String[]{"102", "Ann", "Mary", "2026/11/02", "SRV-44210", null}));

        assertNull(loader.validateRow(new String[]{"", "", "", "", "", ""}));
        assertNull(loader.validateRow(new String[]{"   ", "   ", "   ", "   ", "   ", "   "}));
    }

    @Test
    void validateRowRejectsWeirdCharsInAnyField() {
        // Weird char in client ID
        assertNull(loader.validateRow(new String[]{
                "10#2", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary@foo.com"
        }));
        // Weird char in last name
        assertNull(loader.validateRow(new String[]{
                "102", "Ann<script>", "Mary", "2026/11/02", "SRV-44210", "mary@foo.com"
        }));
        // Weird char in first name
        assertNull(loader.validateRow(new String[]{
                "102", "Ann", "Mary; DROP", "2026/11/02", "SRV-44210", "mary@foo.com"
        }));
        // Weird char in date
        assertNull(loader.validateRow(new String[]{
                "102", "Ann", "Mary", "2026-11-02", "SRV-44210", "mary@foo.com"
        }));
        // Weird char in ref
        assertNull(loader.validateRow(new String[]{
                "102", "Ann", "Mary", "2026/11/02", "SRV-44!10", "mary@foo.com"
        }));
        // Weird char in email
        assertNull(loader.validateRow(new String[]{
                "102", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary<script>@foo.com"
        }));
    }

    @Test
    void validateRowTrimsWhitespaceFromValidRow() {
        String[] row = loader.validateRow(new String[]{
                "  102  ", "  Ann  ", "  Mary  ", "  2026/11/02  ", "  SRV-44210  ", "  mary.ann@foobar.com  "
        });
        assertNotNull(row);
        assertArrayEquals(
                new String[]{"102", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary.ann@foobar.com"},
                row
        );
    }
}
