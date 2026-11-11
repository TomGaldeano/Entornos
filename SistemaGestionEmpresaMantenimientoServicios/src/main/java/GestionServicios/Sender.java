package GestionServicios;

public interface Sender {
    void send(String message, String direction);
    void notify(String message, String direction);

}