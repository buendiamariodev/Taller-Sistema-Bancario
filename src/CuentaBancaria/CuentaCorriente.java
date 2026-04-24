package CuentaBancaria;

public class CuentaCorriente extends CuentaBancaria {

    private double comisionPorTransaccion;
    private double limiteSobreGiro;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double comisionPorTransaccion, double limiteSobreGiro) {
        super(numeroCuenta, titular, saldo);
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSobreGiro = limiteSobreGiro;
    }

    @Override
    public String describir() {
        return super.describir() + " | Comisión por transacción: $" + comisionPorTransaccion;
    }

    @Override
    public double calcularComision() {
        return comisionPorTransaccion;
    }

    @Override
    public void realizarRetiro(double monto) {
        double totalADescontar = monto + comisionPorTransaccion;
        double saldoResultante = getSaldo() - totalADescontar;

        if (saldoResultante < -limiteSobreGiro) {
            System.out.println("El retiro no es posible: Supera el límite de sobregiro permitido.");
        } else {
            setSaldo(saldoResultante);
        }
    }

    public double getComisionPorTransaccion() {
        return comisionPorTransaccion;
    }

    public void setComisionPorTransaccion(double comisionPorTransaccion) {
        this.comisionPorTransaccion = comisionPorTransaccion;
    }

    public double getLimiteSobreGiro() {
        return limiteSobreGiro;
    }

    public void setLimiteSobreGiro(double limiteSobreGiro) {
        this.limiteSobreGiro = limiteSobreGiro;
    }
}