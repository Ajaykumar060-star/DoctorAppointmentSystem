package DoctorAppointmentSystem;

public interface PatientInterface {
    public String getSymptoms();

    public void setSymptoms(String symptoms);

    public String getDoctorType();

    public void setDoctorType(String doctorType);

    public GeneralDoctorInterface getGeneralDoctor();

    public void setGeneralDoctor(GeneralDoctorInterface generalDoctor);

    public SpecialDoctorInterface getSpecialDoctor();

    public void setSpecialDoctor(SpecialDoctorInterface specialDoctor);
}