import java.util.*;
import java.sql.*;
public class Delete_Appointment {
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        try{
            Connection con=DBconnect.getConnection();
            System.out.println("Enter the Appication ID to Delete : ");
            int id=obj.nextInt();
            obj.nextLine();

            String sql="delete from appointment where ID = ? ";
            PreparedStatement st=con.prepareStatement(sql);
            st.setInt(1,id);
            int rs=st.executeUpdate();
            if(rs>0) System.out.println("Deleted Successfully");
            else System.out.println("Appointment ID not Found");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
