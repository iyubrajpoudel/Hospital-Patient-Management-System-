package assessment4;

import java.util.ArrayList;

public class Management {

    private ArrayList<Patient> patients;

    // =========================
    // CONSTRUCTOR
    // =========================

    public Management() {

        patients = new ArrayList<>();
    }

    // =========================
    // GET PATIENT LIST
    // =========================

    public ArrayList<Patient> getPatients() {

        return patients;
    }

    // =========================
    // ADD PATIENT
    // =========================

    public void addPatient(Patient p) {

        patients.add(p);
    }

    // =========================
    // SEARCH PATIENT
    // =========================

    public Patient searchPatient(int id) {

        for (Patient p : patients) {

            if (p.getId() == id) {

                return p;
            }
        }

        return null;
    }

    // =========================
    // DELETE PATIENT
    // =========================

    public void deletePatient(int id) {

        Patient p = searchPatient(id);

        if (p != null) {

            patients.remove(p);
        }
    }

    // =========================
    // UPDATE PATIENT
    // =========================

    public void updatePatient(int id,
                              String name,
                              int age,
                              String disease,
                              int score,
                              String doctor) {

        Patient existingPatient = searchPatient(id);

        if (existingPatient != null) {

            patients.remove(existingPatient);

            Patient updatedPatient = new Patient(
                    id,
                    name,
                    age,
                    disease,
                    score,
                    doctor
            );

            patients.add(updatedPatient);
        }
    }
}