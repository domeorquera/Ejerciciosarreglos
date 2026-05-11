package Ejercicio2.interfaz;

import Ejercicio2.negocio.RegistroIP;

import java.util.Scanner;

public class PruebaRegistroIP {
    public static void main(String[] args) {
        String  direccionIP, horaAcceso;
        boolean permitida;
        int opc;
        final int MAX = 3;
        RegistroIP[] registros = new RegistroIP[MAX];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < registros.length; i++) {
            System.out.print("Ingrese la direccion IP: ");
            direccionIP = sc.nextLine();
            System.out.print("Ingrese la hora de acceso: ");
            horaAcceso = sc.nextLine();
            System.out.print("Esta permitida (true/false): ");
            permitida = Boolean.parseBoolean(sc.nextLine());
            registros[i] = new RegistroIP(direccionIP, horaAcceso, permitida);
        }

        for (int i = 0; i < registros.length; i++) {
            registros[i].mostrarEstado();
        }

        int indice = 0;

        if (indice < MAX) {
            System.out.print("Ingrese la direccion IP: ");
            direccionIP = sc.nextLine();
            System.out.print("Ingrese la hora de acceso: ");
            horaAcceso = sc.nextLine();
            System.out.print("Esta permitida? (si/no): ");
            permitida = Boolean.parseBoolean(sc.nextLine());
            registros[indice++] = new RegistroIP(direccionIP, horaAcceso, permitida);
        } else
            System.out.println("No hay mas memoria");

        int indice1 = 0;
        int cantidad;
        System.out.print("Cuantos registros desea ingresar: ");
        cantidad = Integer.parseInt(sc.nextLine());

        if ((indice1 + cantidad) <= MAX) {
            int contador = 0;
            while (contador < cantidad) {
                System.out.print("Ingrese la direccion IP: ");
                direccionIP = sc.nextLine();
                System.out.print("Ingrese la hora de acceso: ");
                horaAcceso = sc.nextLine();
                System.out.print("Esta permitida? (si/no): ");
                permitida = Boolean.parseBoolean(sc.nextLine());
                registros[indice++] = new RegistroIP(direccionIP, horaAcceso, permitida);
                contador++;
            }
        } else
            System.out.println("No hay espacio");

        System.out.println("\n=== Estado final de todos los registros ===");
        for (int i = 0; i < registros.length; i++) {
            if (registros[i] != null) {
                registros[i].mostrarEstado();
            }
        }

        System.out.print("Ingrese el indice a verificar: ");
        int indiceOp = Integer.parseInt(sc.nextLine());
        if (indiceOp >= 0 && indiceOp < MAX
                && registros[indiceOp] != null) {
            System.out.println("\n=== Verificacion de acceso ===");
            registros[indiceOp].mostrarEstado();
        } else
            System.out.println("Indice no valido");
    }
}