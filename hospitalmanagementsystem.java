import java.util.ArrayList;
import java.util.Scanner;

class Patient {
    int id;
    String name;
    int age;
    String gender;
    String disease;

    Patient(int id, String name, int age,
            String gender, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
    }

    void display() {
        System.out.println("\nPatient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Disease: " + disease);
        System.out.println("---------------------------");
    }
}

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    void display() {
        System.out.println("\nDoctor ID: " + id);
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("---------------------------");
    }
}

class Appointment {
    int patientId;
    int doctorId;
    String date;

    Appointment(int patientId, int doctorId, String date) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }
}

public class hospitalmanagementsystem {

    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static Patient findPatient(int id) {
        for (Patient p : patients) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }

    static Doctor findDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.id == id) {
                return d;
            }
        }
        return null;
    }

    // Add Patient
    static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findPatient(id) != null) {
            System.out.println("Patient ID already exists!");
            return;
        }

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        patients.add(new Patient(id, name, age, gender, disease));

        System.out.println("Patient added successfully!");
    }

    // View Patients
    static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        for (Patient p : patients) {
            p.display();
        }
    }

    // Search Patient
    static void searchPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        Patient p = findPatient(id);

        if (p != null) {
            p.display();
        } else {
            System.out.println("Patient not found!");
        }
    }

    // Add Doctor
    static void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findDoctor(id) != null) {
            System.out.println("Doctor ID already exists!");
            return;
        }

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        doctors.add(new Doctor(id, name, specialization));

        System.out.println("Doctor added successfully!");
    }

    // View Doctors
    static void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctor records found.");
            return;
        }

        for (Doctor d : doctors) {
            d.display();
        }
    }

    // Book Appointment
    static void bookAppointment() {
        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();
        sc.nextLine();

        Patient p = findPatient(pid);
        Doctor d = findDoctor(did);

        if (p == null) {
            System.out.println("Patient not found!");
            return;
        }

        if (d == null) {
            System.out.println("Doctor not found!");
            return;
        }

        System.out.print("Enter Appointment Date (DD-MM-YYYY): ");
        String date = sc.nextLine();

        appointments.add(new Appointment(pid, did, date));

        System.out.println("Appointment booked successfully!");
    }

    // View Appointments
    static void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        for (Appointment a : appointments) {
            Patient p = findPatient(a.patientId);
            Doctor d = findDoctor(a.doctorId);

            System.out.println("\nPatient Name: " + p.name);
            System.out.println("Doctor Name: " + d.name);
            System.out.println("Appointment Date: " + a.date);
            System.out.println("---------------------------");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Book Appointment");
            System.out.println("7. View Appointments");
            System.out.println("8. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> viewPatients();
                case 3 -> searchPatient();
                case 4 -> addDoctor();
                case 5 -> viewDoctors();
                case 6 -> bookAppointment();
                case 7 -> viewAppointments();
                case 8 -> System.out.println("Thank you for using Hospital Management System!");
                default -> System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
