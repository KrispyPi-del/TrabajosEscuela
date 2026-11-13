package enviromentBanco;

public class CuentaBancaria {
    private int  id;
    protected double saldo;
    private String titular;
    public CuentaBancaria(int id, String titular, double saldo) {
        this.id = id;
        this.titular = titular;
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
            System.out.println("Saldo inicial inválido. Se inicia en 0.0");
        }
    }
    public CuentaBancaria(int id, String titular){
        this.id = id;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public void verDatos(){
        System.out.println("El titular tiene la id: " + id + "\nCon el nombre de:  " + titular);
    }
    public void verSaldo(){
        if (saldo == 0){
            System.out.println("El titular no tiene saldo");
        } else {
            System.out.println("El saldo total de: " + titular + " es de " + saldo);
        }
    }
    public void depositar(double deposito){
        if (deposito <= 0)
        {
            System.out.println("No puedes depositar cantidades negativas ni iguales a cero");
        }else {
            this.saldo += deposito;
            System.out.println("Deposito exitoso, saldo nuevo: " + saldo);
        }
    }
    public void depositar(double deposito, String concepto) {
        if (deposito > 0) {
            this.depositar(deposito);
            System.out.println("Concepto registrado: " + concepto);
        } else {
            System.out.println("No puedes depositar cantidades negativas ni iguales a cero");
        }
    }
    public double getSaldo(){
        return  this.saldo;
    }
    public void retirar(double monto){
        if (monto > this.saldo){
            System.out.println("El monto a retirar es mayor al saldo disponible \n\tSaldo disponible: " + getSaldo());
        }else if (monto <= 0) {
            System.out.println("No puedes retirar cantidades negativas o iguales a cero");
        }else {
            this.saldo -= monto;
            System.out.println("Retiro completado, el nuevo saldo es de: " + getSaldo());
        }
    }
}
