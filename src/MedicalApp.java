import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        boolean logIn=false;
        while(!logIn){
            logIn=LoginSystem.authenticate();
        }
        int choice;
        do{
            System.out.println("\n----------- MEDICAL APPOINMENT SYSTEM----------");
            System.out.println("1. Manage Patients");
            System.out.println("2. Manage Doctors");
            System.out.println("3. Manage Appointments");
            System.out.println("4. Search Appoinments");
            System.out.println("5. View Appoinments");
            System.out.println("6. Update");
            System.out.println("7. Delete Appointments");
            System.out.println("8. Search In Different Way");
            System.out.println("Enter you choice : ");
            choice =obj.nextInt();

            switch(choice){
                case 1:
                    Insert_Patient.main(new String[0]);
                    break;
                case 2:
                    Insert_Doctor.main(new String[0]);
                    break;
                case 3:
                    Appointment.main(new String[0]);
                    break;
                case 4:
                    Search_Appointments.main(new String[0]);
                    break;
                case 5:
                    View_Appointments.main(new String[0]);
                    break;
                case 6:
                    Update.main(new String[0]);
                    break;
                case 7:
                    Delete_Appointment.main(new String[0]);
                    break;
                case 8:
                    System.out.println("Choose the Search : ");
                    System.out.println("1. Patient search");
                    System.out.println("2. Doctor search");
                    int choice1=obj.nextInt();
                    switch(choice1) {
                        case 1:
                            search.patientsearch();
                            break;
                        case 2:
                            search.doctorsearch();
                            break;
                        default:
                            System.out.println("Invalid search choice!");
                    }
                    break;
                default:
                    System.out.println("Invalid choice! Try again");
            }
        }while(choice!=9);
        obj.close();
    }
}