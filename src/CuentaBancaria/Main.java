package CuentaBancaria;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Contenedor de cuentas con tipado abstracto (Polimorfismo)
        List<CuentaBancaria> misCuentas = new ArrayList<>();

        // Inicialización de diversas modalidades de cuenta
        misCuentas.add(new CuentaAhorros("AH-101", "Mario Buendia", 1000000.0, 1.5, 200000.0));
        misCuentas.add(new CuentaCorriente("CC-202", "Mario Buendia", 1000000.0, 5000.0, 300000.0));
        misCuentas.add(new CuentaInversion("CI-303", "Mario Buendia", 1000000.0, 10.0, 12, 50000.0));

        System.out.println("=== EJECUCIÓN DE PROCESOS BANCARIOS ===");

        for (CuentaBancaria cuenta : misCuentas) {
            // 1. Demostración de descripción dinámica
            System.out.println("\nIDENTIFICACIÓN: " + cuenta.describir());

            // 2. Cálculo de comisión según el comportamiento de la subclase
            System.out.printf("COMISIÓN ACTUAL: $%.2f%n", cuenta.calcularComision());

            // 3. Ejecución de retiro de 500.000
            double monto = 500000.0;
            System.out.println("Solicitando retiro de: $" + monto);
            cuenta.realizarRetiro(monto);

            // 4. Resultado final tras la lógica interna de cada cuenta
            System.out.printf("SALDO RESULTANTE: $%.2f%n", cuenta.getSaldo());
            System.out.println("---------------------------------------");
        }

        /* * ANÁLISIS DEL EJERCICIO:
         * * - Usar 'CuentaBancaria' como tipo de variable permite tratar objetos
         * específicos de forma genérica, facilitando la escalabilidad del sistema.
         * * - Ventaja: Si se añade un nuevo tipo de cuenta, el código de este Main
         * no necesita ser modificado para procesarla, siempre que herede de la base.
         */
    }
}