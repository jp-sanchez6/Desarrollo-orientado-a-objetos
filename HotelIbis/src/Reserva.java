public abstract class Reserva implements Calculable {

    private String codigo;
    private String huesped;
    private int noches;

    public Reserva(String codigo, String huesped, int noches) {

        //validador si el usuario no ingreso nada o algo invalido

        if(codigo.isBlank() ||huesped.isBlank() || noches <=0){
            throw new IllegalArgumentException("Datos de la reserva no validos");
        }

        //creamos la reserva
        this.codigo = codigo;
        this.huesped = huesped;
        this.noches = noches;
    }

    //obtener la cantidad de noches con un getter xD!!!!

    public int getNoches() {
        return noches;
    }

    //METODO ABSTRACTO PARA SABER EL TIPO DE RESERVA
    //CADA CLSE HIJA INDICARE A QUE TIPO PERTENECE

    public abstract String getTipo();

    public String mostrarDetalles(){
        return codigo
                + " | " + huesped
                + " | " + getTipo()
                + " | " + noches + "noches"
                + " | Total: $ " + calcularTotal();
    }
}
