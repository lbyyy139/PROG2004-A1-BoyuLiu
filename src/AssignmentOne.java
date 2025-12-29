import java.util.ArrayList;

public class AssignmentOne {
    private static ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("// Part 3 – Using classes and objects");

        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Smith", "MD", true, "Family");
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Lee", "MBBS", false, "General");
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Patel", "MD", true, "Paediatric");

        Cardiologist cardio1 = new Cardiologist(201, "Dr. Wong", "PhD", "Interventional", 15, true);
        Cardiologist cardio2 = new Cardiologist(202, "Dr. Green", "MD", "Electrophysiology", 8, false);

        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        cardio1.printDetails();
        cardio2.printDetails();

        System.out.println("---");

        System.out.println("// Part 5 – Collection of appointments");

        createAppointment("Alice", "0412345678", "09:00", gp1);
        createAppointment("Bob", "0498765432", "10:30", gp2);
        createAppointment("Charlie", "0411222333", "14:00", cardio1);
        createAppointment("Diana", "0433344455", "15:30", cardio2);

        printExistingAppointments();

        cancelBooking("0411222333");

        printExistingAppointments();

        System.out.println("---");
    }

    public static void createAppointment(String patientName, String mobile, String time, HealthProfessional doctor) {
        if (patientName.isEmpty() || mobile.isEmpty() || time.isEmpty() || doctor == null) {
            System.out.println("Cannot create appointment: Missing information");
            return;
        }
        Appointment apt = new Appointment(patientName, mobile, time, doctor);
        appointments.add(apt);
        System.out.println("Appointment created for " + patientName);
    }

    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        System.out.println("Current Appointments:");
        for (Appointment apt : appointments) {
            apt.printAppointment();
        }
    }

    public static void cancelBooking(String mobile) {
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getMobilePhone().equals(mobile)) {
                appointments.remove(i);
                System.out.println("Appointment cancelled for mobile: " + mobile);
                return;
            }
        }
        System.out.println("No appointment found with mobile: " + mobile);
    }
}