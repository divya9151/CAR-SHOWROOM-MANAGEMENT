import java.util.ArrayList;

public class Showroom {
    private String showroomName;
    private String state;
    private String city;
    private ArrayList<Employee> employees;//arraylist dynamic list jo kbhi bhi change ki ja sakti hai
    private ArrayList<Car> cars;

    // Updated constructor
    public Showroom(String showroomName, String state, String city) {
        this.showroomName = showroomName;
        this.state = state;
        this.city = city;
        this.employees = new ArrayList<>();
        this.cars = new ArrayList<>();
    }

    public void addEmployee(Employee e) {
        employees.add(e);//method for adding employees
    }

    public void addCar(Car c) {
        cars.add(c);//method for adding cars
    }

    public String getShowroomName() {//yha private methode h isliye humne get ka use kiya hai jisse main.java ka code showroom.java ki showroom details ko read kar sake
        return showroomName;
    }

    public String getState() {
        return state;
    }

    public String getCity() {
        return city;
    }

    public void displayShowroomDetails() {//methode hai jo showroom ki details ko print kar rha hai
        System.out.println(" Showroom: " + showroomName + "");
        System.out.println("Location: " + city + ", " + state);

        System.out.println("Employees:");
        for (Employee e : employees) {
            e.displayEmployeeInfo();
        }

        System.out.println("Cars:");
        for (Car c : cars) {
            c.displayCarInfo();
        }
        System.out.println("------------------------------------");
    }
}