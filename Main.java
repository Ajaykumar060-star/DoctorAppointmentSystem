package DoctorAppointmentSystem;


import java.util.Scanner;
public class Main {
    //always execution starts with main class
    public static void main(String[] args) {
        // ststic- no object created
        PatientInterface patient1=new Patient();// creating object

        Scanner scanner=new Scanner(System.in);// Create Scanner object to get input from terminal

        System.out.println("Enter the symptoms");
        String inputSymptoms=scanner.nextLine();  // get input line from terminal and store it in inputSymptoms variable

        patient1.setSymptoms(inputSymptoms); // Store symptoms value inside patient1 object using setter
        System.out.println("Enter the doctorType");
        String inputDoctorType=scanner.nextLine();  // get doctor type input and store in variable
        patient1.setDoctorType(inputDoctorType);//Store doctorType value inside patient1 object

        PatientInterface patient2=new Patient();//creating object
        System.out.println("Enter the symptoms");
        String symptoms=scanner.nextLine();// get input line from terminal and stoire itr on input symptoms
        patient2.setSymptoms(symptoms); // Store symptoms value inside patient2object using setter
        System.out.println("Enter the doctorType:");
        String doctorType=scanner.nextLine();// get doctor type input and storte it on the variable

        patient2.setDoctorType(doctorType);// stoire doctor type inside patient2


        if(patient1.getDoctorType()=="GeneralDoctor"){
            System.out.println("patient-1");
            // Create SpecialDoctor object
            // Pass appointmentId, fee, and patient to constructor
            SpecialDoctorInterface specialDoctor=new SpecialDoctor("Z123",500,patient1);//Hard code
            patient1.setSpecialDoctor(specialDoctor);// Storing specialDoctor object
            // Call bookAppointment method
            // Method prints symptoms and consultation fee
            specialDoctor.bookAppointment();
            System.out.println("AppointmentId");
            System.out.println(patient1.getSpecialDoctor().getAppointmentId()); // Get appointmentId from specialDoctor

        }
        else{
            System.out.println("patient1");
            GeneralDoctorInterface generalDoctor=new GeneralDoctor("C123",1000,patient1);
            patient1.setGeneralDoctor(generalDoctor);
            generalDoctor.bookAppointment();
            System.out.println("AppointmentId");
            System.out.println(patient1.getGeneralDoctor().getAppointmentId());
            System.out.println("Fee");
            System.out.println(patient1.getGeneralDoctor().getConsultationFee());
        }
        if(patient2.getDoctorType()=="GeneralDoctor"){
            System.out.println("patient-2");
            SpecialDoctorInterface specialDoctor=new SpecialDoctor("M123",500,patient2);
            patient2.setSpecialDoctor(specialDoctor);
            specialDoctor.bookAppointment();
            System.out.println("AppointmentId");
            System.out.println(patient2.getSpecialDoctor().getAppointmentId());
            System.out.println("Fee");
            System.out.println(patient2.getSpecialDoctor().getConsultationFee());
        }
        else{
            System.out.println("patient2");
            GeneralDoctorInterface generalDoctor=new GeneralDoctor("N123",1000,patient2);
            patient2.setGeneralDoctor(generalDoctor);
            generalDoctor.bookAppointment();
            System.out.println("AppointmentId");
            System.out.println(patient2.getGeneralDoctor().getAppointmentId());

        }



    }
}


