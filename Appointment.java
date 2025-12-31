class Appointment {
    // Instance variables
    private String appointmentId;
    private String patientId;
    private String doctorId;
    private LocalDateTime appointmentDateTime;
    private AppointmentStatus status;

    // Enum
    enum AppointmentStatus {
        SCHEDULED,
        COMPLETED,
        CANCELLED
    }

    // No-argument Constructor
    public Appointment() {
        this.appointmentId = "UNASSIGNED";
        this.patientId = "UNASSIGNED";
        this.doctorId = "UNASSIGNED";
        this.appointmentDateTime = LocalDateTime.now();
        this.status = AppointmentStatus.SCHEDULED;
    }

    // Overloaded Constructor
    public Appointment(String appointmentId, String patientId, String doctorId, LocalDateTime dateTime) {
        if (appointmentId == null || appointmentId.isEmpty()) {
            throw new IllegalArgumentException("Appointment ID cannot be null or empty!");
        }

        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDateTime = dateTime;
        this.status = AppointmentStatus.SCHEDULED;
    }


    // Behaviour methods
    public boolean markCompleted() {
        if (status == AppointmentStatus.CANCELLED) {
            System.out.println("Cannot complete a cancelled appointment");
            return false;
        }

        status = AppointmentStatus.COMPLETED;
        return true;
    }


    public boolean cancelAppointment() {
        if (status == AppointmentStatus.COMPLETED) {
            System.out.println("Cannot cancel a completed appointment");
            return false;
        }

        status = AppointmentStatus.CANCELLED;
        return true;
    }
}