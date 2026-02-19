package ui;

import java.util.Scanner;
import service.PatientService;
import service.AppointmentService;

public class MainMenu {

    private static PatientService patientService = new PatientService();
    private static AppointmentService appointmentService = new AppointmentService();

    public static void display() {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Healthcare Patient Portal =====");
            System.out.println("1. Register Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Appointments");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();

                    patientService.registerPatient(id, name, age, gender);
                    System.out.println("✅ Patient Registered Successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Patient List ---");
                    patientService.getAllPatients()
                                  .forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter Appointment ID: ");
                    int appId = sc.nextInt();

                    System.out.print("Enter Patient ID: ");
                    int patId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Appointment Date: ");
                    String date = sc.nextLine();

                    appointmentService.bookAppointment(appId, patId, date);
                    System.out.println("✅ Appointment Booked Successfully!");
                    break;

                case 4:
                    System.out.println("\n--- Appointment List ---");
                    appointmentService.getAllAppointments()
                                      .forEach(System.out::println);
                    break;

                case 0:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("❌ Invalid Choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
