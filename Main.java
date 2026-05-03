import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Member> staffList = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== MEDIA MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Photographer");
            System.out.println("2. Add Content Creator");
            System.out.println("3. Add Graphic Designer");
            System.out.println("4. Display All Staff");
            System.out.println("5. Perform All Tasks");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    staffList.add(new Photographer(
                            "Alex", 101, "Media", 3,
                            new String[]{"Photography", "Lighting"},
                            "Portrait", "Outdoor"
                    ));
                    break;

                case 2:
                    staffList.add(new ContentCreator(
                            "Sam", 102, "Media", 4,
                            new String[]{"Content", "Editing"},
                            "Video", "YouTube"
                    ));
                    break;

                case 3:
                    staffList.add(new GraphicDesigner(
                            "Emma", 103, "Design", 5,
                            new String[]{"Design", "Creativity"},
                            "Visual Content", "Instagram",
                            "Photoshop", "Branding"
                    ));
                    break;

                case 4:
                    for (Member m : staffList) {
                        m.displayInfo();

                    }
                    break;

                case 5:
                    for (Member m : staffList) {
                        m.performTask();
                    }
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }
}