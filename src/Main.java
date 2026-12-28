import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1= new Patient("Alibek Nur", 25, "Flu", 5000.0);
        Patient p2= new Patient("Amina Serik", 30, "Sprained ankle", 2000.0);
        Patient p3= new Patient();
        Patient[] patients = {p1, p2, p3};

        Doctor d1= new Doctor("Dr. Karimov", 45, "Cardiology", 450000.0);
        Doctor d2= new Doctor("Dr. Omarova", 38, "Surgery", 520000.0);
        Doctor d3= new Doctor();
        Doctor[] doctors = {d1, d2, d3};

        Person[] allPeople = {p1, p2, p3, d1, d2, d3};

        Department dep1= new Department("Cardiology Department", new Doctor[]{d1});
        Department dep2= new Department("General & Surgery", new Doctor[]{d2, d3});
        Department[] departments = {dep1, dep2};

        Appointment a1= new Appointment(p1, d1, "2026-12-29", "10:00", "Room 101");
        Appointment a2= new Appointment(p2, d2, "2026-12-29", "11:30", "Room 204");
        Appointment a3= new Appointment(p3, d3, "2026-12-30", "14:00", "Room 305");
        Appointment[] appointments = {a1, a2, a3};

        System.out.println("--- Polymorphism Demo (Person[] displayInfo) ---");
        for (Person person : allPeople) {
            person.displayInfo();
        }

        Scanner scanner= new Scanner(System.in);
        boolean running= true;

        while (running) {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1 - Display all patients");
            System.out.println("2 - Display all doctors");
            System.out.println("3 - Display departments and their doctors");
            System.out.println("4 - Display appointments and their details");
            System.out.println("5 - Find a person by ID");
            System.out.println("6 - Add a patient charge");
            System.out.println("7 - Pay a patient bill");
            System.out.println("8 - Update a doctor's specialization");
            System.out.println("0 - Exit");
            System.out.print("Choose an option: ");

            int choice= readInt(scanner);

            switch (choice) {
                case 1 -> {
                    for (Patient p : patients) p.displayInfo();
                }
                case 2 -> {
                    for (Doctor d : doctors) d.displayInfo();
                }
                case 3 -> {
                    for (Department dep : departments) dep.displayInfo();
                }
                case 4 -> {
                    for (Appointment app : appointments) app.displayInfo();
                }
                case 5 -> {
                    System.out.print("Enter person ID: ");
                    int id= readInt(scanner);
                    Person found = findPersonById(allPeople, id);
                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Error: Person with ID " + id + " not found.");
                    }
                }
                case 6 -> {
                    System.out.print("Enter patient ID: ");
                    int id= readInt(scanner);
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                    } else {
                        System.out.print("Enter charge amount: ");
                        double amount = readDouble(scanner);
                        if (patient.addCharge(amount)) {
                            System.out.println("Success! New balance: " + patient.getOutstandingBalance());
                        } else {
                            System.out.println("Error: Invalid charge amount. Balance unchanged.");
                        }
                    }
                }
                case 7 -> {
                    System.out.print("Enter patient ID: ");
                    int id = readInt(scanner);
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                    } else {
                        System.out.print("Enter payment amount: ");
                        double amount = readDouble(scanner);
                        if (patient.payBill(amount)) {
                            System.out.println("Success! New balance: " + patient.getOutstandingBalance());
                        } else {
                            System.out.println("Error: Invalid payment or exceeds balance. Balance unchanged.");
                        }
                    }
                }
                case 8 -> {
                    System.out.print("Enter doctor ID: ");
                    int id = readInt(scanner);
                    Doctor doctor = findDoctorById(doctors, id);
                    if (doctor == null) {
                        System.out.println("Error: Doctor with ID " + id + " not found.");
                    } else {
                        System.out.print("Enter new specialization: ");
                        String spec = scanner.nextLine();
                        String prev = doctor.getSpecialization();
                        doctor.setSpecialization(spec);
                        if (!doctor.getSpecialization().equals(prev) || spec.trim().equals(prev)) {
                            System.out.println("Success! Specialization: " + doctor.getSpecialization());
                        } else {
                            System.out.println("Error: Specialization cannot be blank. Unchanged.");
                        }
                    }
                }
                case 0 -> {
                    System.out.println("Exiting...");
                    running = false;
                }
                default -> System.out.println("Error: Invalid menu option.");
            }
        }
        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a whole number: ");
            scanner.nextLine();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.nextLine();
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return d;
        }
        return null;
    }
}