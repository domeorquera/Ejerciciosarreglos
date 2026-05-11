package Ejercicio1.interfaz;

import Ejercicio1.negocio.Usuario;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class PruebaUsuario {
    public static void main(String[] args) {
        String nombreUsuario, correo, contrasena;
        int opc;
        final int MAX = 3;
        Usuario[] usuarios = new Usuario[MAX];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < usuarios.length; i++) {
            System.out.print("Ingrese el nombre de usuario: ");
            nombreUsuario = sc.nextLine();
            System.out.print("Ingrese el correo: ");
            correo = sc.nextLine();

            System.out.print("Ingrese la contrasena: ");
            contrasena = sc.nextLine();
            while (contrasena.length() < 8) {
                System.out.println("Advertencia: la contrasena debe tener al menos 8 caracteres.");
                System.out.print("Ingrese la contrasena nuevamente: ");
                contrasena = sc.nextLine();
            }

            usuarios[i] = new Usuario();
            usuarios[i].setNombreUsuario(nombreUsuario);
            usuarios[i].setCorreo(correo);
            usuarios[i].setContrasena(contrasena);
        } for (int i = 0; i < usuarios.length; i++) {
            usuarios[i].mostrarDatos();
        }

        int indice = 0;

        if (indice < MAX) {
            System.out.print("Ingrese el nombre de usuario: ");
            nombreUsuario = sc.nextLine();
            System.out.print("Ingrese el correo: ");
            correo = sc.nextLine();

            System.out.print("Ingrese la contrasena: ");
            contrasena = sc.nextLine();
            while (contrasena.length() < 8) {
                System.out.println("Advertencia: la contrasena debe tener al menos 8 caracteres.");
                System.out.print("Ingrese la contrasena nuevamente: ");
                contrasena = sc.nextLine();
            }

            usuarios[indice] = new Usuario();
            usuarios[indice].setNombreUsuario(nombreUsuario);
            usuarios[indice].setCorreo(correo);
            usuarios[indice].setContrasena(contrasena);
            indice++;
        } else
            System.out.println("No hay mas memoria");

        int indice1 = 0;
        int cantidad;
        System.out.print("Cuantos usuarios desea ingresar: ");
        cantidad = Integer.parseInt(sc.nextLine());

        if ((indice1 + cantidad) <= MAX) {
            int contador = 0;
            while (contador < cantidad) {
                System.out.print("Ingrese el nombre de usuario: ");
                nombreUsuario = sc.nextLine();
                System.out.print("Ingrese el correo: ");
                correo = sc.nextLine();

                System.out.print("Ingrese la contrasena: ");
                contrasena = sc.nextLine();
                while (contrasena.length() < 8) {
                    System.out.println("Advertencia: la contrasena debe tener al menos 8 caracteres.");
                    System.out.print("Ingrese la contrasena nuevamente: ");
                    contrasena = sc.nextLine();
                }

                usuarios[indice] = new Usuario();
                usuarios[indice].setNombreUsuario(nombreUsuario);
                usuarios[indice].setCorreo(correo);
                usuarios[indice].setContrasena(contrasena);
                indice++;
                contador++;
            }
        } else
            System.out.println("No hay espacio");

        System.out.print("\nIngrese el indice del usuario a cambiar contrasena: ");
        int indiceOp = Integer.parseInt(sc.nextLine());

        if (indiceOp >= 0 && indiceOp < MAX && usuarios[indiceOp] != null) {

            System.out.print("Ingrese la nueva contrasena: ");
            contrasena = sc.nextLine();
            while (contrasena.length() < 8) {
                System.out.println("Advertencia: la contrasena debe tener al menos 8 caracteres.");
                System.out.print("Ingrese la contrasena nuevamente: ");
                contrasena = sc.nextLine();
            }
            usuarios[indiceOp].setContrasena(contrasena);
            usuarios[indiceOp].mostrarDatos();
        } else
            System.out.println("Indice no valido");
    }
}
