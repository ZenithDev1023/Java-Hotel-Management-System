class Doctor {
    // Instance variables
    private String doctorId;
    private String name;
    private String specialty;
    private int patientsAssigned;

    private static final int MAX_PATIENTS = 10;
    private Patient[] patients;

    // No-argument Constructor
    public Doctor() {
        this.doctorId = "UNASSIGNED";
        this.name = "UNKNOWN";
        this.specialty = "UNASSIGNED";
        this.patientsAssigned = 0;
        this.patients = new Patient[MAX_PATIENTS];
    } 

    // Overloaded Constructor
    public Doctor(String doctorId, String name, String specialty) {
        this();
        this.doctorId = doctorId;
        this.name = name;
        this.specialty = specialty;
    }


    // Behaviour methods
    public boolean assignPatient(Patient p) {
        if (p == null) {
            throw new IllegalArgumentException("Name cannot be null!");
        }

        if (patientsAssigned >= patients.length) {
            System.out.println("Doctor is at full capacity");
            return false;
        }

        for (int i = 0; i < patientsAssigned; i++) {
            if (patients[i].getPatientId().equals(p.getPatientId())) {
                System.out.println("Patient already assigned to this doctor");
                return false;
            }
        }

        patients[patientsAssigned] = p;
        patientsAssigned++;
        return true;
    }


    public boolean completeTreatment(String appointmentId) {
        if (appointmentId == null) {
            throw new IllegalArgumentException("Appointment ID cannot be null!");
        }

        if (!appointment.getDoctorId().equals(doctorId)) {
            System.out.println("THis appointment does not belong to this doctor!");
            return false;
        }
        
        return appointment.markCompleted();
    }


    // Getters
    public String getDoctorId() {
        return doctorId;
    }

    public String getSpecialty() {
        return specialty;
    }

    public int getPatientsAssigned() {
        return patientsAssigned;
    }
}