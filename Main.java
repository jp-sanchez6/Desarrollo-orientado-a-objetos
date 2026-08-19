public class Main {
    //metodo principal para ejecutar java
    public static void main(String[] args) {

        System.out.println("Tipos de datos");

        int edad = 26;
        double estatura = 1.80;
        char inicial = 'J';
        boolean estudiante = true;
        String nombre = "Juan";

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("estatura: " + estatura);
        System.out.println("inicial: " + inicial);
        System.out.println("¿Es estudiante?: " + estudiante);

        System.out.println("=========Operador Aritmetico===========");

        int numero1= 20;
        int numero2= 15;

        System.out.println("Suma: " + (numero1 + numero2 ));
        System.out.println("Resta: " + (numero1 - numero2 ));
        System.out.println("Multiplicacion: " + (numero1 * numero2 ));
        System.out.println("Division: " + (numero1 / numero2 ));
        System.out.println("Modulo: " + (numero1 % numero2 ));

        System.out.println("=========Operador Comparacion===========");

        int edadPersona = 15;

        System.out.println("Es mayor: " + (edadPersona > 18)); // true
        System.out.println("Es menor: " + (edadPersona < 18));
        System.out.println("Es mayor o igual: " + (edadPersona >= 18));
        System.out.println("Es menor o igual: " + (edadPersona <= 18));
        System.out.println("Es distinto: " + (edadPersona != 18));
        System.out.println("Es igual: " + (edadPersona == 18));

        System.out.println("=========Operador logicos===========");

        boolean tieneDinero = false;
        boolean productoDisponible = true;

        boolean puedeComprar = tieneDinero && productoDisponible;

        System.out.println("Se puede comprar: " + puedeComprar);

        System.out.println("=========Operador logicos===========");

        int resultado1 = 10 + 2 * 2;
        int resultado2 = (10+5) * 2;

        System.out.println("Resultado1: " + resultado1);
        System.out.println("Resultado: " + resultado2);

        System.out.println("=========Asignacion===========");

        //variable = caja

        int saldo = 10000;

        //saldo = saldo + 20000; (lo mismo que abajito xD como en python)

        saldo += 20000;

        System.out.println("=========Incremento o Decremento===========");

        int vidas = 3;

        vidas++; //vidas + 1 (el ++ es como sumar solo 1)
        vidas--; //vidas - 1 (solo resta 1)

        System.out.println("Vidas DK: " + vidas);

    }
}
