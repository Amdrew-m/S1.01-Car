public class Car {


    private static final String BRAND = "BMW";
    private static String model;
    private final double power;

    public static void brake() {
        System.out.println("El vehículo esta frenando");
    }

    public void accelerate() {
        System.out.println("El vehículo esta acelerando");
    }

    public Car(String model, double power) {
        Car.model = model;
        this.power = power;

    }


    public String getModel() {
        return Car.model;
    }

    public String getBrand() {
        return BRAND;
    }

    public double getPower() {
        return power;
    }

}


