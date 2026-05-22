package assessment4;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public static void savePatients(ArrayList<Patient> patients) {

        try {

            PrintWriter writer = new PrintWriter("patients.csv");

            for (Patient p : patients) {

                writer.println(p.toString());
            }

            writer.close();

        } catch (Exception e) {

            System.out.println("Error saving file");
        }
    }

    public static ArrayList<Patient> loadPatients() {

        ArrayList<Patient> patients = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(new FileReader("patients.csv"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Patient p = new Patient(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        data[3],
                        Integer.parseInt(data[4]),
                        data[5]
                );

                patients.add(p);
            }

            br.close();

        } catch (Exception e) {

            System.out.println("File not found");
        }

        return patients;
    }
}