public class ReservaFamiliar extends Reserva{

    public ReservaFamiliar(String codigo, String huesped, int noches){
        super(codigo, huesped, noches);
    }

    //sobreescribir el metodo abstracto de reserva

    @Override
    public String getTipo() {
        return "Reserva Familiar";
    }

    //implementamos el metodo de caluclar total -> Padre Reserva

    @Override

    public int calcularTotal(){
        return 80000 * getNoches();
    }
}
