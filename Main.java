import java.util.*;

public class Main {
    // Passenger Class
    static class Passenger {
        String name;
        int age;
        String berthPreference;

        Passenger(String name, int age, String berthPreference) {
            this.name = name;
            this.age = age;
            this.berthPreference = berthPreference;
        }
    }
    // Ticket Class
    static class Ticket {
        int pnr;
        Passenger passenger;
        String status;

        Ticket(int pnr, Passenger passenger, String status) {
            this.pnr = pnr;
            this.passenger = passenger;
            this.status = status;
        }

        void display() {
            System.out.println("----------------------------");
            System.out.println("PNR      : " + pnr);
            System.out.println("Name     : " + passenger.name);
            System.out.println("Age      : " + passenger.age);
            System.out.println("Preference : " + passenger.berthPreference);
            System.out.println("Status   : " + status);
        }
    }

    static int availableTickets = 2;
    static int racTickets = 1;
    static int waitingTickets = 1;
    static int pnrCounter = 1001;

    static HashMap<Integer, Ticket> bookedTickets = new HashMap<>();
    static Queue<Passenger> racQueue = new LinkedList<>();
    static Queue<Passenger> waitingQueue = new LinkedList<>();

    public static void bookTicket(Passenger p) {

        if (availableTickets > 0) {
            Ticket t = new Ticket(pnrCounter++, p, "Confirmed");
            bookedTickets.put(t.pnr, t);
            availableTickets--;

            System.out.println("Ticket Booked Successfully");
            System.out.println("PNR Number : " + t.pnr);
        }

        else if (racTickets > 0) {
            racQueue.offer(p);
            racTickets--;
            System.out.println("Added to RAC");
        }

        else if (waitingTickets > 0) {
            waitingQueue.offer(p);
            waitingTickets--;
            System.out.println("Added to Waiting List");
        }

        else {
            System.out.println("No Tickets Available");
        }
    }

    public static void cancelTicket(int pnr) {

        if (!bookedTickets.containsKey(pnr)) {
            System.out.println("Invalid PNR");
            return;
        }

        bookedTickets.remove(pnr);
        availableTickets++;

        System.out.println("Ticket Cancelled Successfully");

        if (!racQueue.isEmpty()) {

            Passenger p = racQueue.poll();
            racTickets++;

            Ticket t = new Ticket(pnrCounter++, p, "Confirmed");
            bookedTickets.put(t.pnr, t);
            availableTickets--;

            System.out.println("RAC Passenger Confirmed");
            System.out.println("New PNR : " + t.pnr);

            if (!waitingQueue.isEmpty()) {
                Passenger wp = waitingQueue.poll();
                waitingQueue.remove(wp);
                racQueue.offer(wp);
                waitingTickets++;
                racTickets--;
            }
        }
    }

    public static void viewTickets() {

        if (bookedTickets.isEmpty()) {
            System.out.println("No Booked Tickets");
            return;
        }

        for (Ticket t : bookedTickets.values()) {
            t.display();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. View Booked Tickets");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Berth Preference (L/M/U): ");
                    String berth = sc.next();

                    Passenger p = new Passenger(name, age, berth);

                    bookTicket(p);

                    break;

                case 2:

                    System.out.print("Enter PNR Number: ");
                    int pnr = sc.nextInt();

                    cancelTicket(pnr);

                    break;

                case 3:

                    viewTickets();

                    break;

                case 4:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}