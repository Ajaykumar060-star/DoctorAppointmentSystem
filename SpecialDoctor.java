package DoctorAppointmentSystem;

public class SpecialDoctor extends Doctor implements SpecialDoctorInterface{

    public SpecialDoctor(String appointmentId,int consultationFee, PatientInterface patient){
        this.setAppointmentId(appointmentId);
        this.setConsultationFee(consultationFee);
        this.setPatient(patient);
    }
    public SpecialDoctor(){

    }


}
