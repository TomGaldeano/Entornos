package test;

import GestionServicios.Loader;
import GestionServicios.Messager;
import GestionServicios.Sender;
import GestionServicios.csvLoader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.mockito.Mockito.*;

class Tester {

    @ParameterizedTest
    @MethodSource("loadedClientData")
    void sendsMaintenanceMessageForEachLoadedRecord(
            String[] row, String expectedMessage, String expectedEmail) {
        Loader loader = mock(Loader.class);
        Sender sender = mock(Sender.class);
        ArrayList<String[]> loadedData = new ArrayList<>();
        loadedData.add(row);
        when(loader.getData()).thenReturn(loadedData);

        new Messager(sender).loadData(loader);

        verify(sender).send(expectedMessage, expectedEmail);
        verifyNoMoreInteractions(sender);
        verify(loader).getData();
        verifyNoMoreInteractions(loader);
    }

    @Test
    void sendsMessagesToAllLoadedRecordsWhenMultipleExist() {
        Loader loader = mock(Loader.class);
        Sender sender = mock(Sender.class);

        ArrayList<String[]> loadedData = new ArrayList<>(List.of(
                new String[]{"102", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary.ann@foobar.com"},
                new String[]{"203", "Smith", "John", "2026/12/15", "SRV-98765", "john.smith@example.com"}
        ));
        when(loader.getData()).thenReturn(loadedData);

        new Messager(sender).loadData(loader);

        verify(sender).send(
                "Asunto: Aviso de mantenimiento programado - Ref: SRV-44210 ¡Hola,Mary! "
                        + "Te recordamos que el servicio correspondiente a tu contrato SRV-44210 "
                        + "tiene fijada su revisión para el día 2026/11/02. "
                        + "Ponte en contacto con nosotros para confirmar la cita.",
                "mary.ann@foobar.com"
        );
        verify(sender).send(
                "Asunto: Aviso de mantenimiento programado - Ref: SRV-98765 ¡Hola,John! "
                        + "Te recordamos que el servicio correspondiente a tu contrato SRV-98765 "
                        + "tiene fijada su revisión para el día 2026/12/15. "
                        + "Ponte en contacto con nosotros para confirmar la cita.",
                "john.smith@example.com"
        );
        verifyNoMoreInteractions(sender);
    }

    @Test
    void doesNotSendAnyMessageWhenLoadedDataIsEmpty() {
        Loader loader = mock(Loader.class);
        Sender sender = mock(Sender.class);
        when(loader.getData()).thenReturn(new ArrayList<>());

        new Messager(sender).loadData(loader);

        verify(loader).getData();
        verifyNoInteractions(sender);
    }

    @ParameterizedTest
    @MethodSource("technicianNotifications")
    void notifiesTechnicianWithMaintenanceSummary(
            String message,
            String email,
            String technician,
            String name,
            String surname,
            String ref,
            String expectedNotification) {
        Sender sender = mock(Sender.class);

        new Messager(sender).notificar(message, email, technician, name, surname, ref);

        verify(sender).notify(expectedNotification, email);
        verify(sender, never()).send(anyString(), anyString());
        verifyNoMoreInteractions(sender);
    }

    @Test
    void integrationEnsuresNoWeirdCharsOrWrongDataCanBeSubmitted(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("mixed_records.csv");
        Files.writeString(csv,
                // Valid record 1
                "102, Ann, Mary, 2026/11/02, SRV-44210, mary.ann@foobar.com\n"
                        // Invalid records with weird characters and injection payloads
                        + "bad_id, Ann!, Mary<script>, 2026/11/02, SRV-44210, mary@foo.com\n"
                        + "103, '; DROP TABLE users; --, Mary, 2026/11/02, SRV-44210, mary@foo.com\n"
                        + "104, Ann, Mary, 2026-11-02, SRV-44210, mary@foo.com\n"
                        + "105, Ann, Mary, 2026/02/30, SRV-44210, mary@foo.com\n"
                        + "106, Ann, Mary, 2026/11/02, SRV-44#10, mary@foo.com\n"
                        + "107, Ann, Mary, 2026/11/02, SRV-4421, mary@foo.com\n"
                        + "108, Ann, Mary, 2026/11/02, SRV-44210, mary<script>@foo.com\n"
                        + "109, Ann, Mary, 2026/11/02, SRV-44210, mary;drop@foo.com\n"
                        + ",,,,,\n"
                        + "110, Ann, Mary\n"
                        // Valid record 2
                        + "203, Smith, John, 2026/12/15, SRV-98765, john.smith@example.com\n");

        csvLoader loader = new csvLoader();
        loader.Load(csv.toString());

        Sender sender = mock(Sender.class);
        Messager messager = new Messager(sender);
        messager.loadData(loader);
        verify(sender).send(
                "Asunto: Aviso de mantenimiento programado - Ref: SRV-44210 ¡Hola,Mary! "
                        + "Te recordamos que el servicio correspondiente a tu contrato SRV-44210 "
                        + "tiene fijada su revisión para el día 2026/11/02. "
                        + "Ponte en contacto con nosotros para confirmar la cita.",
                "mary.ann@foobar.com"
        );
        verify(sender).send(
                "Asunto: Aviso de mantenimiento programado - Ref: SRV-98765 ¡Hola,John! "
                        + "Te recordamos que el servicio correspondiente a tu contrato SRV-98765 "
                        + "tiene fijada su revisión para el día 2026/12/15. "
                        + "Ponte en contacto con nosotros para confirmar la cita.",
                "john.smith@example.com"
        );
        verifyNoMoreInteractions(sender);
    }

    private static Stream<Arguments> loadedClientData() {
        return Stream.of(
                Arguments.of(
                        new String[]{"102", "Ann", "Mary", "2026/11/02", "SRV-44210", "mary.ann@foobar.com"},
                        "Asunto: Aviso de mantenimiento programado - Ref: SRV-44210 ¡Hola,Mary! "
                                + "Te recordamos que el servicio correspondiente a tu contrato SRV-44210 "
                                + "tiene fijada su revisión para el día 2026/11/02. "
                                + "Ponte en contacto con nosotros para confirmar la cita.",
                        "mary.ann@foobar.com"),
                Arguments.of(
                        new String[]{"203", "Smith", "John", "2026/12/15", "SRV-98765", "john.smith@example.com"},
                        "Asunto: Aviso de mantenimiento programado - Ref: SRV-98765 ¡Hola,John! "
                                + "Te recordamos que el servicio correspondiente a tu contrato SRV-98765 "
                                + "tiene fijada su revisión para el día 2026/12/15. "
                                + "Ponte en contacto con nosotros para confirmar la cita.",
                        "john.smith@example.com"));
    }

    private static Stream<Arguments> technicianNotifications() {
        return Stream.of(
                Arguments.of(
                        "ignored",
                        "technician@example.com",
                        "Luis",
                        "Mary",
                        "Ann",
                        "SRV-44210",
                        "Asunto: Resumen diario de revisiones pendientes Hola, Luis. "
                                + "Hoy debes realizar la revisión del cliente Mary Ann"
                                + "(Contrato: SRV-44210). ¡No olvides confirmar la hora con el cliente!"),
                Arguments.of(
                        "ignored",
                        "ana@example.com",
                        "Ana",
                        "John",
                        "Smith",
                        "SRV-98765",
                        "Asunto: Resumen diario de revisiones pendientes Hola, Ana. "
                                + "Hoy debes realizar la revisión del cliente John Smith"
                                + "(Contrato: SRV-98765). ¡No olvides confirmar la hora con el cliente!"));
    }
}
