import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Scanner permite solicitar datos por consola

        Scanner teclado = new Scanner(System.in);

        System.out.println("BIENVENIDO A MI SISTEMA DE PAGOS");
        System.out.println("1 Pagar con tarjeta de debito");
        System.out.println("2 Pagar con transferencia");

        //exceçopm = como manejar un tipo de error

        //try = el codigo que voy a evaluar
        //catch = captura el error
        //finaly =se ejecuta siempre

        try{
            System.out.println("Seleccione una opcion (1, 2)");
            int opcion = Integer.parseInt(teclado.nextLine());

            System.out.println("Ingrese su monto: ");
            double monto = Double.parseDouble(
                    teclado.nextLine().replace( ",", "."));
            //variable interfaz

            MetodoPago metodoPago;

            if(opcion == 1){
                metodoPago = new PagoTarjeta(15000);
            } else if (opcion == 2){
                System.out.println("Ingrese el banco: ");
                String banco = teclado.nextLine();
                metodoPago = new PagoTransferencia(banco);
            }else {
                System.out.println("La opcion no existe xD!");
                return;
            }
            System.out.println("Metodo de pago: " + metodoPago.obtenerNombre());
            metodoPago.pagar(monto);

        }catch(NumberFormatException e){
            System.out.println("Ingresa algo po xD!");

        }finally {
            teclado.close();
            System.out.println("Programa de pago finalizado");
        }

    }

}
