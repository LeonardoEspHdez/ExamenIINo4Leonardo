package exameniino4leonardo;

import java.util.Scanner;

/**
 * @author Leonardo Esparza Hernández v1.0 Fecha: 31/10/2025 Aplicación de Java
 * que determina si alguno de los clientes de una tienda departamental ha
 * excedido el límite de crédito de su cuenta.
 */
public class ExamenIINo4Leonardo {

    /**
     * @param args the command line arguments Implementación del main que usa la
     * clase Scanner para capturar los datos, crea una instancia de mi clase
     * ControlCredito y permite al usuario decidir si continuar o no.
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion = 1;

        System.out.println("###### CALCULADORA DE LIMITE DE CREDITO ######");
        do {
            System.out.print("\nNo. de cuenta: ");
            int numeroCuenta = entrada.nextInt();

            System.out.print("Saldo inicial: ");
            double saldoInicial = entrada.nextDouble();

            System.out.print("Cargos del mes: ");
            double cargos = entrada.nextDouble();

            System.out.print("Credito del mes: ");
            double credito = entrada.nextDouble();

            System.out.print("Limite de Credito: ");
            double limiteCredito = entrada.nextDouble();

            ControlCredito cliente = new ControlCredito(numeroCuenta, saldoInicial, cargos, credito, limiteCredito);

            System.out.println("\n" + cliente.evaluarCredito());

            System.out.print("\n(1) para continuar, (2) para salir: ");
            opcion = entrada.nextInt();

        } while (opcion == 1);
        System.out.println("\nFIN DEL PROGRAMA");
        System.exit(0);
    }
}
