import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    //static para que sea global
    static Scanner entrada = new Scanner(System.in);
    static ArrayList<Reserva> reservas = new ArrayList<>();

    public static void main(String[] args) {

        //variable para almacenar la oción del menú
        int opcion = 0;

        //Menú = se repita debe estar dentro de un while

        while (opcion != 3){
            System.out.println("\n BIENVENIDO AL HOTEL IBIS DE PUERTO MONTT");
            System.out.println("1. Registrar reserva");
            System.out.println("2. Listar reservas");
            System.out.println("3. Salir");

            try{
                opcion = leerEntero("Selecciona una opción: ");

                switch (opcion){
                    case 1:
                        registrarReserva();
                        break;

                    case 2:
                        listarReservas();
                        break;

                    case 3:
                        System.out.println("Programa finalizado");
                        break;

                    default:
                        System.out.println("Opción no válida");

                }
            }catch (Exception error){
                System.out.println("Error: " + error.getMessage());
            }
        }
        //cerramos Scanner cuando termmine el programa
        entrada.close();
    }

    static void registrarReserva(){

        //solicitar datos y capturarlos en una variable
        System.out.println("Ingresa el codigo del reserva: ");
        String codigo = entrada.nextLine().trim();

        System.out.println("Ingresa el nombre del Huésped: ");
        String huesped = entrada.nextLine().trim();


        int noches = leerEntero("ingresa la cantidad de noches");

        System.out.println("1. Habitación simple");
        System.out.println("2. Habitación familiar");

        int tipo = leerEntero("Selecciona el tipo de habitación");

        //Declarar la reserva y dejarla en una variable. para utilizara acá
        Reserva reserva;

        if (tipo == 1){
            reserva = new ReservaSimple(codigo, huesped, noches);
        } else if (tipo==2) {
            reserva = new ReservaFamiliar(codigo, huesped, noches);
        }else {
            throw new IllegalArgumentException("El tipo de reserva debe ser 1 o 2.");
        }
        reservas.add(reserva);
        System.out.println("Reserva registrada exitosamente");
    }

    static void listarReservas(){
        //verificamos que la lista no esté vacía
        if(reservas.isEmpty()){
            System.out.println("No existen reservas registradas");
            return;
        }

        //recorremos la lista de Reservas
        for (Reserva reserva : reservas){
            System.out.println(reserva.mostrarDetalles());
            System.out.println("---------------------------");
        }
    }
    static int leerEntero(String mensaje){
        System.out.println(mensaje);
        return Integer.parseInt(entrada.nextLine());
    }

}
