public class Cardiologist extends HealthProfessional {
    private String specialty;
    private int yearsExperience;
    private boolean performsSurgeries;

    public Cardiologist() {
        super();
        this.specialty = "Cardiology";
        this.yearsExperience = 0;
        this.performsSurgeries = false;
    }

    public Cardiologist(int id, String name, String qualification,
                        String specialty, int yearsExperience, boolean performsSurgeries) {
        super(id, name, qualification);
        this.specialty = specialty;
        this.yearsExperience = yearsExperience;
        this.performsSurgeries = performsSurgeries;
    }

    @Override
    public void printDetails() {
        System.out.println("=== CARDIOLOGIST ===");
        super.printDetails();
        System.out.println("Specialty: " + specialty);
        System.out.println("Years Experience: " + yearsExperience);
        System.out.println("Performs Surgeries: " + (performsSurgeries ? "Yes" : "No"));
        System.out.println();
    }

    @Override
    public String getProfessionalType() {
        return "Cardiologist";
    }

    public String getSpecialty() { return specialty; }
    public int getYearsExperience() { return yearsExperience; }
    public boolean performsSurgeries() { return performsSurgeries; }
}