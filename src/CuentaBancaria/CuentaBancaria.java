package CuentaBancaria;

public class CuentaBancaria {

    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getNumeroCuenta() { return numeroCuenta; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }

    public void setNumeroCuenta(String numeroCuenta) { this.numeroCuenta = numeroCuenta; }
    public void setTitular(String titular) { this.titular = titular; }

    // Setter protegido para que las hijas puedan modificar el saldo
    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String describir() {
        return "Cuenta " + numeroCuenta + " · Titular: " + titular + " · Saldo: $" + saldo;
    }

    public double calcularComision() {
        return 0.0;
    }

    public void realizarRetiro(double monto) {
        setSaldo(getSaldo() - monto);
    }
}