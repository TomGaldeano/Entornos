package tddmicroexercises.telemetrysystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.MockedConstruction;
import static org.mockito.Mockito.*;

public class TelemetryDiagnosticControlsTest
{
    private MockedConstruction<TelemetryClient> mockedClient;

    @AfterEach
    public void tearDown() {
        if (mockedClient != null) {
            mockedClient.close();
        }
    }
    private MockedConstruction<TelemetryDiagnosticControls> mockedControls;

	@Test
    public void CheckTransmission_should_send_a_diagnostic_message_and_receive_a_status_message_response()
    {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(true);
        try{
            diagnosticControls.checkTransmission();
        }catch (Exception ignored){}
        InOrder inOrder = inOrder(telemetryClient);
        inOrder.verify(telemetryClient).send(TelemetryClient.DIAGNOSTIC_MESSAGE);
        inOrder.verify(telemetryClient).receive();
    }


    @Test
    public void CheckTransmission_when_called_disconnects_TelemetryClient() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        try {
            diagnosticControls.checkTransmission();
        }catch (Exception ignored){}
        InOrder inOrder = inOrder(telemetryClient);
        inOrder.verify(telemetryClient).disconnect();
        inOrder.verify(telemetryClient).connect("*111#");
    }

    @Test
    public void CheckTransmission_when_AttemptingConnection_connectsUsingDiagnosticChannelConnectionString() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(false, true);
        try{
            diagnosticControls.checkTransmission();
        }catch  (Exception ignored){}
        verify(telemetryClient).connect("*111#");
    }

    @Test
    public void CheckTransmission_whenConnectionFailsInitially_retriesConnectionUpToThreeTimes() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(false, false, false, true);
        try {
            diagnosticControls.checkTransmission();
        } catch (Exception ignored) {}
            verify(telemetryClient, times(3)).connect("*111#");

    }

    @Test
    public void CheckTransmission_whenConnectionSucceedsOnFirstAttempt_doesNotRetry() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(false, true);
        try {
            diagnosticControls.checkTransmission();
        } catch (Exception ignored) {}
        verify(telemetryClient,times(1)).connect("*111#");
    }

    @Test
    public void CheckTransmission_whenConnectionFailsAfterThreeAttempts_throwsException() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(false);
        Exception e = Assertions.assertThrows(Exception.class,()->diagnosticControls.checkTransmission());
        Assertions.assertEquals("Unable to connect.",e.getMessage());
    }

    @Test
    public void CheckTransmission_whenConnectionFails_doesNotSendDiagnosticMessage() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(false);
        Exception e = Assertions.assertThrows(Exception.class,()->diagnosticControls.checkTransmission());
        verify(telemetryClient,never()).send(TelemetryClient.DIAGNOSTIC_MESSAGE);
    }

    @Test
    public void CheckTransmission_whenConnectionFails_doesNotReceiveDiagnosticInfo() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(false);
        Exception e = Assertions.assertThrows(Exception.class,()->diagnosticControls.checkTransmission());
        verify(telemetryClient,never()).receive();
    }

    @Test
    public void CheckTransmission_whenConnectionSucceeds_sendsDiagnosticMessage() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(false, true);
        try {
            diagnosticControls.checkTransmission();
        }catch (Exception  ignored){}
        verify(telemetryClient).send(TelemetryClient.DIAGNOSTIC_MESSAGE);
    }

    @Test
    public void CheckTransmission_whenConnectionSucceeds_receivesAndStoresDiagnosticInfo() {
        mockedClient = mockConstruction(TelemetryClient.class);
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        TelemetryClient telemetryClient = mockedClient.constructed().get(0);
        when(telemetryClient.getOnlineStatus()).thenReturn(false, true);
        when(telemetryClient.receive()).thenReturn("DIAGNOSTIC_DATA_SAMPLE");
        try{
            diagnosticControls.checkTransmission();
        }catch (Exception ignored){}
        // Assert
        Assertions.assertEquals(diagnosticControls.getDiagnosticInfo(),"DIAGNOSTIC_DATA_SAMPLE");
    }

    @Test
    public void setDiagnosticInfo_whenCustomValueAssigned_getDiagnosticInfoReturnsUpdatedValue() {
        TelemetryDiagnosticControls diagnosticControls = new TelemetryDiagnosticControls();
        diagnosticControls.setDiagnosticInfo("DIAGNOSTIC_DATA_SAMPLE");
        Assertions.assertEquals("DIAGNOSTIC_DATA_SAMPLE", diagnosticControls.getDiagnosticInfo());
    }
}