public class Main {
    public static void main(String[] args) {

        System.out.println("BIENVENIDO A TECHSTORE");

        //CREAR OBJETOS DE PRODUCTO
        //1-nombreClase, 2- nombreObjeto, 3 = new nombreClase, 4- (datos = atributos)
        Producto notebook = new Producto("Asus Tuf Gaming", 800000.0, 6);
        Producto smartphone = new Producto("Iphone 16 normal", 920000.0, 15);

        //llamamos al método
        notebook.mostrarInformacion();
        smartphone.mostrarInformacion();

        //ventas
        System.out.println("Ventas");
        notebook.vender( 2);
        smartphone.vender( 2);

        notebook.mostrarInformacion();
        smartphone.mostrarInformacion();

        //iva

        System.out.println("IVA");
        double precioConIva = notebook.calcularPrecioConIva();
        System.out.println("Precio con IVA del notebook: " + precioConIva);

        //compra normal
        System.out.println("Compra normal");
        int cantidad = 3;

        double totalCompra = smartphone.calcularPrecioFinal(cantidad);

        System.out.println("Cantidad: " +cantidad);

        //total calculado

        System.out.println("Total:" +totalCompra);

        //descuento

        System.out.println("Descuento");

        double totalDescuento = smartphone.calcularPrecioFinal(3, 20);
        System.out.println("Total con un 20% de descuento: " +totalDescuento);
        System.out.println("Fin de TechSTORE");
    }}