package car.example.constructor.injection;

public class Specifications {
    public String make;
    public String model;
    

    public void setModel(String model) {
        this.model = model;
    }

    public void setMake(String make) {
        this.make = make;
    }

    @Override
    public String toString() {
        return "Specifications{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
