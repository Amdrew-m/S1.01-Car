//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//llamando al metodo static desde la clase
        Car.brake();

//creando una instancia
        Car vehiculo1 = new Car("118i", 136.170);
        vehiculo1.accelerate();

        System.out.println("Vehiculo uno es un: " + vehiculo1.getBrand());
        System.out.println("Modelo: " + vehiculo1.getModel());
        System.out.println("Potencia de: " + vehiculo1.getPower());


        Car vehiculo2 = new Car("320d", 190.258);
        System.out.println("\n================\n");
        System.out.println("Vehiculo dos es un: " + vehiculo2.getBrand());
        System.out.println("Modelo: " + vehiculo2.getModel());
        System.out.println("Potencia de: " + vehiculo2.getPower());

    }
}