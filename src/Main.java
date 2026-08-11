import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Universe universe = new Universe();

        boolean running = true;

        while (running) {

            System.out.println("\n===== ESA Satellite Control =====");
            System.out.println("1. List Satellites");
            System.out.println("2. Advance One Tick");
            System.out.println("3. Ping Satellite");
            System.out.println("0. Quit");

            String choice = input.nextLine();

            switch (choice) {

                case "0":
                    universe.hashCode()

                case "1":
                    universe.listSatellites();
                    break;

                case "2":
                    universe.tick();
                    break;

                case "3":
                    System.out.print("Satellite number: ");
                    int index = Integer.parseInt(input.nextLine());
                    universe.pingSatellite(index - 1);
                    break;

                case "0":
                    running = false;
                    System.out.println("System Closed.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        input.close();
    }
}