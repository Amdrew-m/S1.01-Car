
public class Main {
    public static void main(String[] args) {


        Car firstCar = new Car("118i", 136.170);
        System.out.println("\nVehiculo uno es un: " + firstCar.getBrand());
        System.out.println("Modelo: " + firstCar.getModel());
        System.out.println("Potencia de: " + firstCar.getPower());
        firstCar.accelerate();
        Car.brake();

        System.out.println("================\n");

        Car secondCar = new Car("320d", 190.258);
        System.out.println("Vehículo dos es un: " + secondCar.getBrand());
        System.out.println("Modelo: " + secondCar.getModel());
        System.out.println("Potencia de: " + secondCar.getPower());
        secondCar.accelerate();
        Car.brake();

        System.out.println("\n================\n");
        System.out.println("Primer vehículo " + firstCar.getModel());
        System.out.println("Potencia " + firstCar.getPower());
        System.out.println("Segundo vehículo  "+ secondCar.getModel());
        System.out.println("Potencia "+ secondCar.getPower());


    }
}