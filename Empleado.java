public abstract class Empleado {
    private String nombre;
    private int horasTrabajadas;

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        if (horasTrabajadas > 0){
        this.horasTrabajadas = horasTrabajadas;
    }else{
            System.out.println("Error: las horas trabajadas debe ser mayor a 0");
        }
    }

    public abstract double calcularSalario();

    public Empleado(String nombre, int horasTrabajadas) {
        this.nombre = nombre;
        this.horasTrabajadas = horasTrabajadas;
    }

    public void mostrarDatos(){
        System.out.println("=== DATOS DEL EMPLEADO ===");
        System.out.println("Nombre: "+nombre);
        System.out.println("Horas Trabajadas: "+horasTrabajadas);
        System.out.println("Salario: "+calcularSalario());
    }

}
