package CuentaBancaria;

public class CuentaAhorros extends CuentaBancaria {

    // Campos propios
    private double tasaInteresMensual;
    private double saldoMinimo;

    // Constructor con super()
    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteresMensual, double saldoMinimo) {
        super(numeroCuenta, titular, saldo);
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }

    // Sobrescritura de describir()
    @Override
    public String describir() {
        return super.describir() + " | Tasa mensual: " + tasaInteresMensual + "%";
    }

    // Sobrescritura de calcularComision()
    @Override
    public double calcularComision() {
        if (getSaldo() >= saldoMinimo) {
            return 0.0;
        } else {
            return 12000.0;
        }
    }

    // Sobrecarga de realizarRetiro()
    public void realizarRetiro(double monto, boolean esUrgente) {
        double saldoRestante = getSaldo() - monto;

        // Lógica de urgencia y saldo mínimo
        if (esUrgente && saldoRestante < saldoMinimo) {
            double comision = calcularComision();
            setSaldo(saldoRestante - comision);
        } else {
            setSaldo(saldoRestante);
        }
    }

    public double calcularInteresDelMes() {
        return getSaldo() * tasaInteresMensual / 100;
    }

    // Getters y Setters de los campos propios
    public double getTasaInteresMensual() { return tasaInteresMensual; }
    public void setTasaInteresMensual(double tasa) { this.tasaInteresMensual = tasa; }
    public double getSaldoMinimo() { return saldoMinimo; }
    public void setSaldoMinimo(double minimo) { this.saldoMinimo = minimo; }
}