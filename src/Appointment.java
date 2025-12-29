public class Appointment {
    private String patientName;
    private String mobilePhone;
    private String timeSlot;
    private HealthProfessional doctor;

    public Appointment() {
        this.patientName = "Unknown";
        this.mobilePhone = "0000000000";
        this.timeSlot = "09:00";
        this.doctor = null;
    }

    public Appointment(String appointmentId, String patientName, String mobilePhone,
                       String timeSlot, HealthProfessional doctor) {
        this.patientName = patientName;
        this.mobilePhone = mobilePhone;
        this.timeSlot = timeSlot;
        this.doctor = doctor;
    }

    public Appointment(String patientName, String mobilePhone, String timeSlot, HealthProfessional doctor) {
        this("", patientName, mobilePhone, timeSlot, doctor);
    }

    public void printAppointment() {
        System.out.println("Patient: " + patientName);
        System.out.println("Mobile: " + mobilePhone);
        System.out.println("Time: " + timeSlot);
        System.out.println("Doctor: " + (doctor != null ? doctor.getName() : "Not assigned"));
        System.out.println("---");
    }

    public String getPatientName() { return patientName; }
    public String getMobilePhone() { return mobilePhone; }
    public String getTimeSlot() { return timeSlot; }
    public HealthProfessional getDoctor() { return doctor; }

    public void setPatientName(String name) { this.patientName = name; }
    public void setMobilePhone(String mobile) { this.mobilePhone = mobile; }
    public void setTimeSlot(String time) { this.timeSlot = time; }
    public void setDoctor(HealthProfessional doctor) { this.doctor = doctor; }
}