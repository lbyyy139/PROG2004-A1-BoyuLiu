public class GeneralPractitioner extends HealthProfessional {
    private boolean bulkBilling;

    public GeneralPractitioner() {
        super();
        this.bulkBilling = false;
    }

    public GeneralPractitioner(int id, String name, String qualification,
                               boolean bulkBilling, String practiceArea) {
        super(id, name, qualification);
        this.bulkBilling = bulkBilling;
    }

    public GeneralPractitioner(int id, String name, String qualification, boolean bulkBilling) {
        this(id, name, qualification, bulkBilling, "General Practice");
    }

    @Override
    public void printDetails() {
        System.out.println("=== GENERAL PRACTITIONER ===");
        super.printDetails();
        System.out.println("Bulk Billing: " + (bulkBilling ? "Yes" : "No"));
        System.out.println();
    }

    @Override
    public String getProfessionalType() {
        return "General Practitioner";
    }

    public boolean isBulkBilling() { return bulkBilling; }
    public void setBulkBilling(boolean bulkBilling) { this.bulkBilling = bulkBilling; }
}