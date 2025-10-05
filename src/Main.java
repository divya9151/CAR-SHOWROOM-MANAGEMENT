import java.util.Scanner;
import java.util.ArrayList;//showroom ko list me store kr rhe hai aur data add ya remove kar sakte hai
public class Main {
    public static void main(String[] args) {
        ArrayList<Showroom> showroomList = new ArrayList<>();//list hai jisme multiple showroom add krenge

        Showroom s1 = new Showroom("Sumitra Motors", "Uttar Pradesh", "Shahjahanpur");
        s1.addEmployee(new Employee("Rahul", "Manager"));// object bnaya hai is liye constructor call ho rha hai
        s1.addEmployee(new Employee("Rohan", "Sales Executive"));
        s1.addEmployee(new Employee("Ritika", "Fianance Executive"));
        s1.addCar(new Car("i20", "Hyundai", 1100000));
        s1.addCar(new Car("Creta", "Hyundai", 1200000));
        s1.addCar(new Car("Venue", "Hyundai", 1200000));

        Showroom s2 = new Showroom("Tata Motors","Bareilly" , "Uttar Pradesh");
        s2.addEmployee(new Employee("Amit", "Manager"));
        s2.addEmployee(new Employee("Mohit", "Sales Executive"));
        s2.addEmployee(new Employee("Vipin", "Fianance Executive"));
        s2.addCar(new Car("Baleno", "Maruti Suzuki", 800000));
        s2.addCar(new Car("Ertiga", "Maruti Suzuki", 1000000));
        s2.addCar(new Car("Dzire", "Maruti Suzuki",1000000));

        Showroom s3 = new Showroom("Mahindra Car Showroom","Karnatka" , "Bangalore");
        s3.addEmployee(new Employee("Ankit", "Manager"));
        s3.addEmployee(new Employee("Anuj", "Sales Executive"));
        s3.addEmployee(new Employee("Shubham", "Fianance Executive"));
        s3.addCar(new Car("Fortuner", "Maruti", 5500000));
        s3.addCar(new Car("Kwid", "Renaut", 700000));
        s3.addCar(new Car("Thar", "Mahindra", 1800000));

        showroomList.add(s1);//sare showroom object ko showroom list me add kiya hai
        showroomList.add(s2);
        showroomList.add(s3);

        Scanner sc = new Scanner(System.in);// user se input lene ke liye objrct create kiya hai
        while (true) { //infinite loop hai jisme sbhi showrooom ko list me dikhaya user ko option diya 0 put krne ka code exit ke liye
            System.out.println("Available Showrooms:");
            for (int i = 0; i < showroomList.size(); i++) {
                System.out.println((i + 1) + ". " + showroomList.get(i).getShowroomName());
            }
            System.out.println("0. Exit");

            System.out.print("Enter showroom number to view details: ");//user showroom ka number put krega
            int choice = sc.nextInt();

            if (choice == 0) break;//if choice is zero code will be exit

            if (choice > 0 && choice <= showroomList.size()) {//agr diye hue number put krenge to detail show hogi
                showroomList.get(choice - 1).displayShowroomDetails();
            } else {//agr koi aur number put honge to invalid choice
                System.out.println("Invalid choice.");
            }
        }

        sc.close();//for clossing scanner class
    }
}