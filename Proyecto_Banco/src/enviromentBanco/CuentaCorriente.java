package enviromentBanco;

public class CuentaCorriente extends CuentaBancaria{
    private double sobregiroPermitido;
    public CuentaCorriente(int id, String titular, double saldo, double sobregiroPermitido) {
        super(id, titular, saldo);
        this.sobregiroPermitido = sobregiroPermitido;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("No puedes retirar cantidades negativas o iguales a cero");
        } else if (monto <= (this.saldo + sobregiroPermitido)) {
            this.saldo -= monto;
            System.out.println("Retiro completado. Nuevo saldo: " + getSaldo());
        } else {
            System.out.println("Fondos insuficientes (excede el límite de sobregiro).");
        }
    }
}
