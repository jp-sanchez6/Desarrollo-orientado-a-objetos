//implementar una interface = implement
public class PagoTarjeta implements MetodoPago {

    private double saldo;

    public PagoTarjeta(double saldo) {
        this.saldo = saldo;
    }

    //implementamos el metodo definido en la interfaz

    @Override
    public void pagar(double monto){

        if(monto <= 0){
            System.out.println("El monto debe ser mayor a 0 XD");
            return;
        }

        if(monto > saldo){
            System.out.println("Saldo insuficiente");
            return;
        }

        //se genera la venta en caso de quetodo este bien y se hace el descuento correspondiente

        saldo -= monto;

        System.out.println("Pago con tarjeta realizado");
        System.out.println("Su saldo restante es: " + saldo);
    }

    //2da parte contrado

    @Override
    public String obtenerNombre(){
        return "Pago con Tarjeta";
    }

}
