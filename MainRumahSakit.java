package BuPashaTugas;

class HospitalMember {
    String name;
    int age;
    char gender;

    public HospitalMember(String name, int age, char gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public void print() {
        System.out.println("Nama: " + name);
        System.out.println("Usia: " + age);
        System.out.println("Jenis Kelamin: " + gender);
    }
}

// Subclass 1
class Doctor extends HospitalMember {
    String specialization;
    double salary;

    public Doctor(String name, int age, char gender, String specialization, double salary) {
        super(name, age, gender);
        this.specialization = specialization;
        this.salary = salary;
    }

    public void print() {
        super.print();
        System.out.println("Spesialisasi: " + specialization);
        System.out.println("Gaji: Rp" + salary);
    }
}

// Subclass 2
class Patient extends HospitalMember {
    int patientID;
    String disease;

    public Patient(String name, int age, char gender, int patientID, String disease) {
        super(name, age, gender);
        this.patientID = patientID;
        this.disease = disease;
    }

    public void display() {
        super.print();
        System.out.println("ID Pasien: " + patientID);
        System.out.println("Penyakit: " + disease);
    }
}

// Subclass turunan dari Doctor
class Surgeon extends Doctor {
    String surgeryType;
    int numOfSurgeries;

    public Surgeon(String name, int age, char gender, String specialization, double salary,
                   String surgeryType, int numOfSurgeries) {
        super(name, age, gender, specialization, salary);
        this.surgeryType = surgeryType;
        this.numOfSurgeries = numOfSurgeries;
    }

    public void print() {
        super.print();
        System.out.println("Jenis Operasi: " + surgeryType);
        System.out.println("Jumlah Operasi: " + numOfSurgeries);
    }
}

// Main Program
public class MainRumahSakit {
    public static void main(String[] args) {
        Doctor d = new Doctor("Dr. Andi", 40, 'L', "Penyakit Dalam", 120000);
        Patient p = new Patient("Siti", 25, 'P', 101, "Demam Berdarah");
        Surgeon s = new Surgeon("Dr. Budi", 45, 'L', "Bedah Umum", 180000, "Operasi Jantung", 150);

        System.out.println("=== Data Dokter ===");
        d.print();
        System.out.println("\n=== Data Pasien ===");
        p.display();
        System.out.println("\n=== Data Dokter Bedah ===");
        s.print();
    }
}
    

