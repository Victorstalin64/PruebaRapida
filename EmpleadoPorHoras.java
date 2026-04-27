public class EmpleadoPorHoras extends Empleado{
    private double pagoHora;

    public EmpleadoPorHoras(String nombre, int horasTrabajadas, double pagoHora) {
        super(nombre, horasTrabajadas);
        this.pagoHora = pagoHora;
    }

    @Override
    public double calcularSalario() {
        return pagoHora*getHorasTrabajadas();
    }
}
