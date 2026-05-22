package assessment4;

public class Patient extends Person {

    private String disease;
    private int healthScore;
    private String status;
    private String doctor;

    public Patient(int id, String name, int age,
                   String disease, int healthScore, String doctor) {

        super(id, name, age);

        this.disease = disease;
        this.healthScore = healthScore;
        this.doctor = doctor;

        evaluateStatus();
    }

    @Override
    public void evaluateStatus() {

        if (healthScore >= 80) {
            status = "Stable";
        }
        else if (healthScore >= 50) {
            status = "Observation";
        }
        else {
            status = "Critical";
        }
    }

    public String getDisease() {
        return disease;
    }

    public int getHealthScore() {
        return healthScore;
    }

    public String getStatus() {
        return status;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setHealthScore(int healthScore) {
        this.healthScore = healthScore;
        evaluateStatus();
    }

    @Override
    public String toString() {
        return id + "," + name + "," + age + "," +
                disease + "," + healthScore + "," +
                doctor + "," + status;
    }
}