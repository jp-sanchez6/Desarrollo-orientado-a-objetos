public class Producto {
    //encapsular
    private String nombre;
    private double precio;
    private int stock;

    //contructor = crear objetos

    //constructor con argumentos
    // 1. public 2. nombreClase 3. (argumentos = atributos){contenido}
    public Producto(String nombreRecibido, double precioRecibido, int stockRecibido) {

        //
        this.nombre = nombreRecibido;
        this.precio =  precioRecibido;
        this.stock = stockRecibido;
    }
    //metodo sin argumentos () y sin retorno = void = vacio
    public void mostrarInformacion(){
        System.out.println("Informacion del producto");
        System.out.println("Nombre: " +nombre);
        System.out.println("Precio: " +precio);
        System.out.println("Stock: " +stock);
    }
    //metodo con argumentos y sin retorno
    public void vender(int cantidad){
        //revisamos si hay stock suficiente
        if(cantidad<= stock){
            //puede vender el producto
            //se le resta el stock a la cantidad
            stock-= cantidad;
            //mensaje al usuario
            System.out.println("Venta realizada " + cantidad + " unidad(es)");

        }else{
            //opcion no valida
            System.out.println("No existe stock suficiente");
        }
    }
    //metodo sin argumentos pero con retorno
    public double calcularPrecioConIva(){
        //calcular el precio con iva 19%
        double precioConIva = precio * 1.19; //19 porciento
        //retorno el valor con el IVA aplicado
        return precioConIva;
    }

    //metodo con argumentos y con retorno
    public double calcularPrecioFinal(int cantidad){

        //calcular precio por cantidad
        double total = precio * cantidad;
        //returnar el total
        return total;
    }

    //sobrecarga de metodo calcularPrecioFinal

    public double calcularPrecioFinal(int cantidad, double descuento){
        //calcular precio normal de la compra
        double total = precio * cantidad;

        //calcular cuanto dinero descontaremos

        double montoDescuento = total * descuento / 100;

        //calcular precio final

        double totalDescuento = total - montoDescuento;

        return totalDescuento;



    }
}
