package DoctorAppointmentSystem;

public class Patient implements PatientInterface {
    private String symptoms;
    private String doctorType;
    private GeneralDoctorInterface generalDoctor;
    private SpecialDoctorInterface specialDoctor;

    public Patient(String symptoms,String doctorType){
        this.symptoms=symptoms;
        this.doctorType=doctorType;
    }
    public Patient(){

    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getDoctorType() {
        return doctorType;
    }

    public void setDoctorType(String doctorType) {
        this.doctorType = doctorType;
    }



    public GeneralDoctorInterface getGeneralDoctor() {
        return generalDoctor;
    }

    public void setGeneralDoctor(GeneralDoctorInterface generalDoctor) {
        this.generalDoctor = generalDoctor;
    }


    public SpecialDoctorInterface getSpecialDoctor() {
        return specialDoctor;
    }

    public void setSpecialDoctor(SpecialDoctorInterface specialDoctor) {
        this.specialDoctor = specialDoctor;
    }
}

