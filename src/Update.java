
import java.sql.*;
import java.util.*;
import java.sql.Date;
public class Update {
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        try{
            Connection con=DBconnect.getConnection();
            System.out.print("Enter the Appointment ID:");
            int ID=obj.nextInt();
            obj.nextLine();

            String sql="select* from Appointment where ID=?";
            PreparedStatement st=con.prepareStatement(sql);
            st.setInt(1,ID);
            ResultSet rs=st.executeQuery();
            if(!rs.next()) {
                System.out.println("Appointment not Found ");
                return;
            }
            System.out.println("Choose an Option to Update : ");
            System.out.println("1. Date");
            System.out.println("2. Time");
            System.out.println("3. Doctor");
            int choice=obj.nextInt();
            obj.nextLine();

            String updatequery="";
            PreparedStatement updatestatement=null;
            switch(choice){
                case 1:
                    System.out.println("Enter the Date (YYYY-MM-DD) : ");
                    String newDate=obj.nextLine();
                    updatequery="update appointment set Appointment_date = ? where ID = ?";
                    updatestatement=con.prepareStatement(updatequery);
                    updatestatement.setDate(1,Date.valueOf(newDate));
                    updatestatement.setInt(2,ID);
                    break;

                case 2:
                    System.out.println("Enter the Time (HH:MM:SS) ");
                    String newTime=obj.nextLine();
                    updatequery="update appointment set Appointment_time = ? where ID = ?";
                    updatestatement=con.prepareStatement(updatequery);
                    updatestatement.setTime(1,Time.valueOf(newTime));
                    updatestatement.setInt(2,ID);
                    break;

                case 3:
                    System.out.println("Enter the Doctor ID : ");
                    int newDoctor=obj.nextInt();
                    updatequery="update Appointment set Doctor_ID= ? where ID = ?";
                    updatestatement=con.prepareStatement(updatequery);
                    updatestatement.setInt(1,newDoctor);
                    updatestatement.setInt(2,ID);
                    break;

                default:
                    System.out.println("Invalid choice!");
                    return;
            }
            int result=updatestatement.executeUpdate();
            if(result>0) System.out.println("Appointment update successfully!");
            else System.out.println("update failed");

        }catch(Exception e){
            System.out.println("Database error: "+e.getMessage());
        }
    }
}
