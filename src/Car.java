public class Car {


    private static final String brand = "BMW";
    private static String model;
    private final double power;

    public static void brake() {
        System.out.println("\nEl vehículo esta frenando");
    }

    public void accelerate() {
        System.out.println("El vehículo esta acelerando\n");
    }

    public Car(String model, double power) {
        Car.model = model;
        this.power = power;

    }

    //Metodos de consultas para atributos private
    public String getModel() {
        return model;
    }

    public String getBrand() {
        return brand;
    }

    public double getPower() {
        return power;
    }

}


