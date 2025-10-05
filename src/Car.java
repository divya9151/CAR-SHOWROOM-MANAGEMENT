public class Car {
    private String model;//private accessmodifier , 3variable h sirf car class ke ander hi access honge (encapsulation)
    private String brand;
    private double price;

    public Car(String model, String brand, double price) {//constructor me values de rhe hai
        this.model = model;//this current object refer karta hai
        this.brand = brand;
        this.price = price;
    }

    public void displayCarInfo() {
        System.out.println("Car Model: " + model + ", Brand: " + brand + ", Price: " + price);
    }
}