class Patient {
    // Instance variables
    private String patientId;
    private String name;
    private int age;
    private String[] medicalHistory;
    private int medicalHistoryCount;

    private static final int MAX_HISTORY = 20;

    // No-argument Constructor
    public Patient() {
        this.patientId = "UNASSIGNED";
        this.name = "UNKNOWN";
        this.age = 0;
        this.medicalHistory = new String[MAX_HISTORY];
        this.medicalHistoryCount = 0;
    }

    // Overloaded Constructor
    public Patient(String patientId, String name, int age) {
        this();
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }


    // Behaviour methods
    public boolean addMedicalHistory(String record) {
        if (record == null || record.isEmpty()) {
            throw new IllegalArgumentException("Record cannot be null or empty!");
        }

        for (int i = 0; i < medicalHistoryCount; i++) {
            if (medicalHistory[i].equals(record)) {
                System.out.println("This record already exists!");
                return false;
            }
        }

        if (medicalHistoryCount >= medicalHistory.length) {
            System.out.println("Medical history is full");
            return false;
        }

        medicalHistory[medicalHistoryCount] = record;
        medicalHistoryCount++;
        return true;
    }


    public String getMedicalHistory() {
        if (medicalHistoryCount == 0) {
            return "No medical history available";
        }

        String result = "";
        for (int i = 0; i < medicalHistoryCount; i++) {
            result += "- " + medicalHistory[i] + "\n";
        }

        return result;

    }


    // Getters
    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}