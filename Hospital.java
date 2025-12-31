import java.time.LocalDateTime;

class Hospital {
    // Instance variables
    private String hospitalName;
    private Patient[] patients;
    private Doctor[] doctors;
    private Appointment[] appointments;
    private int patientCount;
    private int doctorCount;
    private int appointmentCount;
    private HospitalEnum hospital;


    // Constants
    private static final int MAX_PATIENTS = 10;
    private static final int MAX_DOCTORS = 3;
    private static final int MAX_APPOINTMENTS = 10;


    // Enum
    enum HospitalStatus {
        OPEN,
        CLOSED
    }

    private HospitalStatus status;


    // No-argument Constructor
    public Hospital() {
        this.hospitalName = "UNASSIGNED";
        this.patients = new Patient[MAX_PATIENTS];
        this.doctors = new Doctor[MAX_DOCTORS];
        this.appointments = Appointment[MAX_APPOINTMENTS];
        this.patientCount = 0;
        this.doctorCount = 0;
        this.appointmentCount = 0;
        this.status = AppointmentStatus.OPEN;
    }

    // Overloaded Constructor
    public Hospital(String hospitalName) {
        this();
        this.hospitalName = hospitalName;
    }


    // Behaviour methods
    public boolean addPatient(Patient p) {
        if (p == null || p.getPatientId() == null || p.getPatientId().isEmpty()) {
            throw new IllegalArgumentException("Patient cannot be null or empty!");
        }

        if (patientCount >= patients.length) {
            return false;
        }

        for (int i = 0; i < patientCount; i++) {
            if (patient[i].getPatientId().equals(p.getPatientId())) {
                return false;
            }
        }
        
        patient[patientCount] = p;
        patientCount++;
        return true;
    }


    public boolean addDoctor(Doctor d) {
        if (d == null || d.getDoctorId() == null || d.getDoctorId().isEmpty()) {
            throw new IllegalArgumentException('Doctor cannot be null or empty!');
        } 

        if (doctorCount >= doctors.length) {
            return false;
        }

        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i].getDoctorId().equals(d.getDoctorId())) {
                return false;
            }
        }

        doctors[doctorCount] = d;
        doctorCount++;
        return true;
    }


    public boolean scheduleAppointment(String patientId, String doctorId, LocalDateTime dateTime) {
        if (patientId == null || doctorId == null || dateTime == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }

        if (appointmentCount >= appointments.length) {
            return false;
        }

        String newAppointmentId = "A" + (appointmentCount + 1);
        appointments[appointmentCount] = new Appointment(newAppointmentId, patientId, doctorId, dateTime);
        appointmentCount++;

        return true;

    }


    public boolean completeAppointment(String appointmentId) {
        if (appointmentId == null || appointmentId.isEmpty()) {
            throw new IllegalArgumentException("Appointment ID cannot be null or empty!");
        }


        for(int i = 0; i < appointmentCount; i++) {
            if (appointments[i].getAppointmentId().equals(appointmentId)) {

                for (int j = i; j < appointmentCount - 1; j++) {
                    appointments[j] = appointments[j + 1];
                }

                appointments[appointmentCount - 1] = null;
                appointmentCount--;
                return true;
            }
        }

        return false;
    }

    // Find Helpers
    public String FindPatientById(String patientId) {
        for (int i = 0; i < patients.length; i++) {
            if (patients[i].getPatientById().equals(patientId)) {
                return patients[i];
            }
        }

        return null;
    }

    public String findDoctorById(String doctorId) {
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i].getDoctorById().equals(doctorId)) {
                return doctors[i];
            }
        }

        return null;
    }
}