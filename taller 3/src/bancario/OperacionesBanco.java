package bancario;

import bancario.banco.Banco;
import java.util.Scanner;

public class OperacionesBanco {
    private Banco banco;

    public OperacionesBanco() {
        banco = new Banco();
    }

    public void menuOpciones() {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n=== MENÚ BANCO ===");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Consultar total del banco");
            System.out.println("3. Consultar cliente con mayor saldo");
            System.out.println("4. Salir");
            System.out.print("Ingrese una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    crearCuenta(sc);
                    break;
                case 2:
                    consultarTotal();
                    break;
                case 3:
                    System.out.println(banco.consultarClienteMayorSaldo());
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
        sc.close();
    }

    public void crearCuenta(Scanner sc) {
        System.out.print("Número de cuenta: ");
        String num = sc.next();
        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();
        System.out.print("Tipo de cuenta: ");
        String tipo = sc.next();
        System.out.print("Cédula del titular: ");
        String cedula = sc.next();
        System.out.print("Nombre del titular: ");
        String nombre = sc.next();

        banco.adicionarCuenta(num, saldo, tipo, cedula, nombre);
        System.out.println("Cuenta creada correctamente.");
    }

    public void consultarTotal() {
        System.out.println("Total dinero en el banco: " + banco.consultarTotal());
    }
}
