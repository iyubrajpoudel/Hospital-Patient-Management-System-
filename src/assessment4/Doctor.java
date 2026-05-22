package assessment4;

public class Doctor extends Person {

    private String specialization;

    public Doctor(int id, String name, int age, String specialization) {

        super(id, name, age);

        this.specialization = specialization;
    }

    @Override
    public void evaluateStatus() {

        System.out.println("Doctor available");
    }

    public String getSpecialization() {
        return specialization;
    }
}