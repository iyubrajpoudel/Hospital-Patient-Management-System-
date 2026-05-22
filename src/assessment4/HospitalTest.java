package assessment4;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Test;

public class HospitalTest {

    // =========================
    // TEST ADD PATIENT
    // =========================

    @Test
    public void testAddPatient() {

        Management management =
                new Management();

        Patient p = new Patient(
                1,
                "John",
                25,
                "Fever",
                80,
                "Dr Smith"
        );

        management.addPatient(p);

        assertEquals(
                1,
                management.getPatients().size()
        );
    }

    // =========================
    // TEST DELETE PATIENT
    // =========================

    @Test
    public void testDeletePatient() {

        Management management =
                new Management();

        Patient p = new Patient(
                1,
                "John",
                25,
                "Fever",
                80,
                "Dr Smith"
        );

        management.addPatient(p);

        management.deletePatient(1);

        assertEquals(
                0,
                management.getPatients().size()
        );
    }

    // =========================
    // TEST LINEAR SEARCH
    // =========================

    @Test
    public void testLinearSearch() {

        ArrayList<Patient> list =
                new ArrayList<>();

        Patient p1 = new Patient(
                1,
                "John",
                25,
                "Fever",
                80,
                "Dr Smith"
        );

        Patient p2 = new Patient(
                2,
                "Ram",
                30,
                "Cancer",
                50,
                "Dr Brown"
        );

        list.add(p1);
        list.add(p2);

        ArrayList<Patient> results =
                Algorithms.linearSearch(
                        list,
                        "John"
                );

        assertEquals(
                1,
                results.size()
        );
    }
}