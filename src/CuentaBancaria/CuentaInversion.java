package CuentaBancaria;

public class CuentaInversion extends CuentaBancaria {

    private double tasaAnual;
    private int plazoMeses;
    private double penalizacionRetiroAnticipado;

    public CuentaInversion(String numeroCuenta, String titular, double saldo, double tasaAnual, int plazoMeses, double penalizacionRetiroAnticipado) {
        super(numeroCuenta, titular, saldo);
        this.tasaAnual = tasaAnual;
        this.plazoMeses = plazoMeses;
        this.penalizacionRetiroAnticipado = penalizacionRetiroAnticipado;
    }

    @Override
    public String describir() {
        return super.describir() + " | Plazo: " + plazoMeses + " meses · Tasa anual: " + tasaAnual + "%";
    }

    @Override
    public double calcularComision() {
        return penalizacionRetiroAnticipado;
    }

    public double calcularComision(int mesesTranscurridos) {
        if (mesesTranscurridos >= plazoMeses) {
            return 0.0; // Plazo cumplido, sin penalización
        } else {
            return penalizacionRetiroAnticipado; // Aún en plazo, se cobra
        }
    }

    @Override
    public void realizarRetiro(double monto) {
        double totalADescontar = monto + penalizacionRetiroAnticipado;
        setSaldo(getSaldo() - totalADescontar);
    }

    public double getTasaAnual() { return tasaAnual; }
    public void setTasaAnual(double tasaAnual) { this.tasaAnual = tasaAnual; }

    public int getPlazoMeses() { return plazoMeses; }
    public void setPlazoMeses(int plazoMeses) { this.plazoMeses = plazoMeses; }

    public double getPenalizacionRetiroAnticipado() { return penalizacionRetiroAnticipado; }
    public void setPenalizacionRetiroAnticipado(double penalizacion) { this.penalizacionRetiroAnticipado = penalizacion; }
}