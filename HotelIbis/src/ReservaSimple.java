public class ReservaSimple extends Reserva{

    public ReservaSimple(String codigo, String huesped, int noches){
        super(codigo, huesped, noches);
    }

    //sobreescribir el metodo abstracto de reserva

    @Override
    public String getTipo() {
        return "Reserva Simple";
    }

    //implementamos el metodo de caluclar total -> Padre Reserva

    @Override

    public int calcularTotal(){
        return 45000 * getNoches();
    }
}
