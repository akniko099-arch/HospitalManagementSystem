public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient= patient;
        this.doctor= doctor;
        this.details= new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        String pInfo= (patient!= null) ? patient.getName() + " (" + patient.getIdTag() + ")" : "Unknown";
        String dInfo= (doctor!= null)
                ? doctor.getName() + " [" + doctor.getSpecialization() + "]"
                : "Unknown";
        return "Appointment | Patient: " + pInfo + " | Doctor: " + dInfo + " | " + details.toString();
    }
}
