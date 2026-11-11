package GestionServicios;

import java.util.ArrayList;

public class Messager {
    private Sender sender;
    public Messager(Sender sender) {
        this.sender = sender;
    }
    public void enviar(String first_name,String email,String contract_ref, String due_date) {
        sender.send("Asunto: Aviso de mantenimiento programado - Ref: "+contract_ref+" ¡Hola," +
                first_name+"! Te recordamos que el servicio correspondiente a tu contrato " +
                contract_ref +" tiene fijada su revisión para el día " +
                due_date+". Ponte en contacto con nosotros para confirmar la cita.",email);
    }
    public void loadData(Loader loader) {
        ArrayList<String[]> data = loader.getData();
        for(int i = 0; i < data.size(); i++) {
            String[] row = data.get(i);
            this.enviar(row[2],row[5],row[4],row[3]);
        }
    }
    public void notificar(String message, String email,String technician, String name, String surname, String ref) {
        sender.notify( "Asunto: Resumen diario de revisiones pendientes Hola, "+technician+". Hoy debes realizar la revisión del cliente " +
                name +" "+ surname + "(Contrato: "+ref+"). ¡No olvides confirmar la hora con el cliente!",email);
    }


}
