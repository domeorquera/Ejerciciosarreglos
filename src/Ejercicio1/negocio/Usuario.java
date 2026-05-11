package Ejercicio1.negocio;

public class Usuario {
    private String nombreUsuario;
    private String correo;
    private String contrasena;

    // Getters
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    public String getCorreo() {
        return correo;
    }
    public String getContrasena() {
        return contrasena;
    }

    // Setters
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setContrasena(String contrasena) {
        if (contrasena.length() >= 8) {
            this.contrasena = contrasena;
        } else {
            System.out.println("Advertencia: la contraseña debe tener " + "al menos 8 caracteres. No se guardo.");
        }
    }

    public void mostrarDatos() {
        System.out.println("Usuario : " + nombreUsuario);
        System.out.println("Correo  : " + correo);
    }
}

