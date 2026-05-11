package Ejercicio2.negocio;

public class RegistroIP {

    // Atributos
    private String  direccionIP;
    private String  horaAcceso;
    private boolean permitida;

    // Constructor
    public RegistroIP(String direccionIP, String horaAcceso, boolean permitida) {
        this.direccionIP = direccionIP;
        this.horaAcceso  = horaAcceso;
        this.permitida   = permitida;
    }

    // Getters
    public String getDireccionIP() {
        return direccionIP;
    }
    public String getHoraAcceso() {
        return horaAcceso;
    }
    public boolean isPermitida() {
        return permitida;
    }

    // ── Setters
    public void setDireccionIP(String direccionIP) {
        this.direccionIP = direccionIP;
    }
    public void setHoraAcceso(String horaAcceso) {
        this.horaAcceso = horaAcceso;
    }
    public void setPermitida(boolean permitida) {
        this.permitida = permitida;
    }


    public void mostrarEstado() {
        System.out.println("IP: " + direccionIP);
        System.out.println("Hora: " + horaAcceso);
        if (permitida) {
            System.out.println("Acceso: PERMITIDO");
        }
        else {
            System.out.println("Acceso: DENEGADO");
        }
    }
}

