package assessment4;

import java.util.ArrayList;

public class Algorithms {

    // =========================
    // BUBBLE SORT BY NAME
    // =========================

    public static void bubbleSort(ArrayList<Patient> list) {

        for (int i = 0; i < list.size() - 1; i++) {

            for (int j = 0; j < list.size() - i - 1; j++) {

                if (list.get(j).getName()
                        .compareToIgnoreCase(
                                list.get(j + 1).getName()
                        ) > 0) {

                    Patient temp = list.get(j);

                    list.set(j, list.get(j + 1));

                    list.set(j + 1, temp);
                }
            }
        }
    }

    // =========================
    // LINEAR SEARCH
    // =========================

    public static ArrayList<Patient> linearSearch(
            ArrayList<Patient> list,
            String keyword
    ) {

        ArrayList<Patient> results =
                new ArrayList<>();

        keyword = keyword.toLowerCase();

        for (Patient p : list) {

            String allData =
                    p.getId() + " " +
                    p.getName() + " " +
                    p.getAge() + " " +
                    p.getDisease() + " " +
                    p.getHealthScore() + " " +
                    p.getDoctor() + " " +
                    p.getStatus();

            if (allData.toLowerCase()
                    .contains(keyword)) {

                results.add(p);
            }
        }

        return results;
    }
}