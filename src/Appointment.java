
import java.util.*;
import java.sql.*;
import java.sql.Date;

public class Appointment {
    public static void main(String[] args){
        try{
            Connection con=DBconnect.getConnection();
            Scanner obj=new Scanner(System.in);
            System.out.print("Enter Patient ID : ");
            int patient_id=obj.nextInt();
            System.out.println();
            System.out.print("Enter Doctor ID : ");
            int doctor_id=obj.nextInt();
            System.out.println();
            obj.nextLine();
            System.out.print("Enter Appointment_Date (YYYY-MM-DD) : ");
            String date=obj.nextLine();
            Date appointment_date = Date.valueOf(date);
            System.out.println();
            System.out.print("Enter Appointment_Time (HH:MM:SS) : ");
            String time=obj.nextLine();
            Time appointment_time=Time.valueOf(time);
            System.out.println();
            String sql="insert into appointment(patient_id,doctor_id,appointment_date,appointment_time) values(?,?,?,?)";
            PreparedStatement st=con.prepareStatement(sql);
            st.setInt(1,patient_id);
            st.setInt(2,doctor_id);
            st.setDate(3,appointment_date);
            st.setTime(4,appointment_time);
            int res=st.executeUpdate();
            if(res>0) System.out.println("Appointment Added Successfully");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
