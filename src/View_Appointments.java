import java.util.*;
import java.sql.*;
import java.util.Date;
public class View_Appointments {
    public static void main(String[] args){
        try{
            Connection con=DBconnect.getConnection();
            String sql="select*from Appointment";
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(sql);

            System.out.println("------ Appointment Records ------");
            System.out.printf("%-15s %-12s %-15s %-14s %-12s\n","Appointment Id","Patient Id","Doctor ID","Date","Time");
            System.out.println("------------------------------------------------------------------------");

            while(rs.next()){
                int id=rs.getInt("id");
                int patient_id =rs.getInt("patient_id");
                int doctor_id=rs.getInt("doctor_id");
                Date apptdate=rs.getDate("appointment_date");
                Time appttime=rs.getTime("appointment_time");

                System.out.printf("%-15d %-12d %-12d %-15s %-10s\n",id,patient_id,doctor_id,apptdate,appttime);
            }
            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
