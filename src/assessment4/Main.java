package assessment4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println(" Hospital Patient Management ");
        System.out.println("==================================");
        System.out.println("1. Launch GUI");
        System.out.println("2. Launch CLI");
        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        // =========================
        // GUI OPTION
        // =========================

        if (choice == 1) {

            javax.swing.SwingUtilities.invokeLater(() -> {

                HospitalGUI gui = new HospitalGUI();

                gui.setVisible(true);
            });
        }

        // =========================
        // CLI OPTION
        // =========================

        else if (choice == 2) {

            launchCLI();
        }

        else {

            System.out.println("Invalid Choice");
        }
    }

    // =========================
    // CLI SYSTEM
    // =========================

    public static void launchCLI() {

        Scanner sc = new Scanner(System.in);

        Management management = new Management();

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println(" Hospital CLI Menu ");
            System.out.println("==================================");

            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Sort Patients");
            System.out.println("6. Save Data");
            System.out.println("7. Load Data");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                // =========================
                // ADD PATIENT
                // =========================

                case 1:

                    try {

                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        if (management.searchPatient(id) != null) {

                            System.out.println(
                                    "ID Already Exists"
                            );

                            break;
                        }

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter Health Score: ");
                        int score = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Doctor: ");
                        String doctor = sc.nextLine();

                        Patient p = new Patient(
                                id,
                                name,
                                age,
                                disease,
                                score,
                                doctor
                        );

                        management.addPatient(p);

                        System.out.println(
                                "Patient Added Successfully"
                        );

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid Input"
                        );

                        sc.nextLine();
                    }

                    break;

                // =========================
                // VIEW PATIENTS
                // =========================

                case 2:

                    if (management.getPatients().isEmpty()) {

                        System.out.println(
                                "No Patients Found"
                        );

                    } else {

                        for (Patient p :
                                management.getPatients()) {

                            System.out.println(p);
                        }
                    }

                    break;

                // =========================
                // SEARCH PATIENT
                // =========================

                case 3:

                    System.out.print(
                            "Enter Search Keyword: "
                    );

                    String keyword = sc.nextLine();

                    boolean found = false;

                    for (Patient p :
                            Algorithms.linearSearch(
                                    management.getPatients(),
                                    keyword
                            )) {

                        System.out.println(p);

                        found = true;
                    }

                    if (!found) {

                        System.out.println(
                                "No Matching Record Found"
                        );
                    }

                    break;

                // =========================
                // DELETE PATIENT
                // =========================

                case 4:

                    System.out.print(
                            "Enter Patient ID: "
                    );

                    int deleteId = sc.nextInt();

                    management.deletePatient(deleteId);

                    System.out.println(
                            "Patient Deleted"
                    );

                    break;

                // =========================
                // SORT PATIENTS
                // =========================

                case 5:

                    Algorithms.bubbleSort(
                            management.getPatients()
                    );

                    System.out.println(
                            "Patients Sorted by Name"
                    );

                    break;

                // =========================
                // SAVE DATA
                // =========================

                case 6:

                    FileHandler.savePatients(
                            management.getPatients()
                    );

                    System.out.println(
                            "Data Saved Successfully"
                    );

                    break;

                // =========================
                // LOAD DATA
                // =========================

                case 7:

                    management.getPatients().clear();

                    management.getPatients().addAll(
                            FileHandler.loadPatients()
                    );

                    System.out.println(
                            "Data Loaded Successfully"
                    );

                    break;

                // =========================
                // EXIT
                // =========================

                case 8:

                    System.out.println(
                            "Exiting System..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }

        } while (choice != 8);
    }
}