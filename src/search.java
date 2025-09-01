import java.util.*;
import java.sql.*;
public class search {
    public static void patientsearch(){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter the name or contact number of the patient : ");
        String data=obj.next();
        String sql="select*from patients where Name like ? or Contact_Number = ?";
        try{
            Connection con=DBconnect.getConnection();
            PreparedStatement st=con.prepareStatement(sql);
            st.setString(1,"%"+data+"%");
            st.setString(2,data);
            ResultSet rs=st.executeQuery();
            System.out.printf("%-5s %-15s %-12s %-20s\n", "ID", "Name", "Age", "contact_number");
            System.out.println("----------------------------------------------------");
            while(rs.next()){
                System.out.printf("%-5s %-15s %-12s %-20s\n",
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getInt("Age"),
                        rs.getString("contact_number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void doctorsearch(){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter the doctor name or Specialisation : ");
        String data=obj.next();

        String sql="select*from doctors where Name like ? or Specialisation = ?";
        try{
            Connection con=DBconnect.getConnection();
            PreparedStatement st=con.prepareStatement(sql);

            st.setString(1,"%"+data+"%");
            st.setString(2,data);
            ResultSet rs=st.executeQuery();
            System.out.printf("%-5s %-15s %-20s %-20s\n", "ID", "Name", "Specialization", "contact_number");
            System.out.println("------------------------------------------------------------------");
            while(rs.next()){
                System.out.printf("%-5d %-15s %-20s %-20s\n",
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getString("Specialisation"),
                        rs.getString("contact_number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
