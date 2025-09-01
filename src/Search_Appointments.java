import java.util.*;
import java.sql.*;
public class Search_Appointments {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        try {
            Connection con = DBconnect.getConnection();
            System.out.println("Choose your choice :");
            System.out.println("1.Patient ID");
            System.out.println("2.Doctor ID");
            System.out.println("Enter the choice :");
            int choice = obj.nextInt();
            String sql = "";
            if (choice == 1) {
                System.out.println("Enter the patient ID : ");
                int id = obj.nextInt();
                sql = "select*from Appointment where patient_Id = ?";
                PreparedStatement st = con.prepareStatement(sql);
                st.setInt(1, id);
                ResultSet rs = st.executeQuery();
                result(rs);
            } else if (choice == 2) {
                System.out.println("Enter the Doctor ID : ");
                int id = obj.nextInt();
                sql = "select*from Appointment where Doctor_Id = ?";
                PreparedStatement st = con.prepareStatement(sql);
                st.setInt(1, id);
                ResultSet rs = st.executeQuery();
                result(rs);
            } else {
                System.out.println("Invalid Data Found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        private static void result(ResultSet rs) throws SQLException{
            System.out.printf("%-15s %-12s %-12s %-15s %-10s\n",
                    "Appointment Id", "Patient Id", "Doctor Id", "Date", "Time");
            System.out.println("------------------------------------------------------------------");
            boolean found=false;
            while(rs.next()){
                found = true;
                System.out.printf("%-15d %-12d %-12d %-15s %-10s\n",
                        rs.getInt("ID"),
                        rs.getInt("Patient_id"),
                        rs.getInt("Doctor_id"),
                        rs.getDate("Appointment_date"),
                        rs.getTime("Appointment_time"));
            }
            if(!found) System.out.println("No Appointment Found");
        }
    }
