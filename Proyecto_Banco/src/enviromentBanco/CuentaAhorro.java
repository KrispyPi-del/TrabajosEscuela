package enviromentBanco;

public class CuentaAhorro extends CuentaBancaria{
    private double tasaInteres;
    public CuentaAhorro(int id, String titular, double saldo, double tasaInteres){
        super(id, titular,saldo);
        if (tasaInteres >= 0) {
            System.out.println("La tasa no debe ser menor o igual a cero, se estabelcio como 0.05");
        }else{
            this.tasaInteres = tasaInteres;
        }
    }

    public void aplicarInteres(){
        depositar(getSaldo() * tasaInteres);
    }
}
