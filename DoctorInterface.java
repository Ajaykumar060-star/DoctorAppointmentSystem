package DoctorAppointmentSystem;

public interface DoctorInterface {
    public void bookAppointment();
    public String getAppointmentId();
    public void setAppointmentId(String appointmentId);
    public int getConsultationFee();
    public void setConsultationFee(int consultationFee);
    public PatientInterface getPatient() ;
    public void setPatient(PatientInterface patient);
}
