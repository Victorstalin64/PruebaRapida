import java.util.Scanner;

void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Ingrese el nombre del empleado: ");
    String nombre = sc.nextLine();

    System.out.print("Ingrese las horas tabajadas: ");
    int horas = sc.nextInt();

    System.out.print("Ingrese el pago por hora: ");
    double pago = sc.nextDouble();

    Empleado e1 = new EmpleadoPorHoras(nombre, horas, pago);
    e1.mostrarDatos();
}
