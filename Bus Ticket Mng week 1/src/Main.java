import model.Bus;
import model.User;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Bus bus1 = new Bus("B101", "Hanif Enterprise", "Dhaka to Chattogram", "08:00 AM", 650);
        Bus bus2 = new Bus("B102", "Ena Transport", "Dhaka to Sylhet", "09:30 AM", 700);
        Bus bus3 = new Bus("B103", "Green Line", "Dhaka to Cox's Bazar", "10:00 PM", 1200);

        System.out.println("====================================");
        System.out.println("    Fuad Bus Ticket Management System   ");
        System.out.println("====================================");

        System.out.print("Enter passenger name: ");
        String name = input.nextLine();

        System.out.print("Enter phone number: ");
        String phone = input.nextLine();

        User user = new User(name, phone);

        System.out.println();
        System.out.println("Available Bus List:");
        System.out.println("------------------------------------");
        bus1.displayBusInfo();
        bus2.displayBusInfo();
        bus3.displayBusInfo();

        System.out.println("------------------------------------");
        System.out.print("Enter bus id for booking: ");
        String selectedId = input.nextLine();

        Bus selectedBus = null;

        if (selectedId.equalsIgnoreCase(bus1.getBusId())) {
            selectedBus = bus1;
        } else if (selectedId.equalsIgnoreCase(bus2.getBusId())) {
            selectedBus = bus2;
        } else if (selectedId.equalsIgnoreCase(bus3.getBusId())) {
            selectedBus = bus3;
        }

        System.out.println();

        if (selectedBus == null) {
            System.out.println("Sorry, bus id not found.");
        } else {
            System.out.println("Ticket Booking Information");
            System.out.println("------------------------------------");
            System.out.println("Passenger Name : " + user.getName());
            System.out.println("Phone Number   : " + user.getPhone());
            System.out.println("Bus Name       : " + selectedBus.getBusName());
            System.out.println("Route          : " + selectedBus.getRoute());
            System.out.println("Time           : " + selectedBus.getTime());
            System.out.println("Fare           : " + selectedBus.getFare() + " Tk");
            System.out.println("------------------------------------");
            System.out.println("Booking completed successfully.");
        }

        input.close();
    }
}
