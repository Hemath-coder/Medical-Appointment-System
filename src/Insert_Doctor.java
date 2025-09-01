
import java.util.*;
import java.sql.*;
public class Insert_Doctor {
    public static void main(String[] args){
        try{
            Connection con=DBconnect.getConnection();
            Scanner obj=new Scanner(System.in);
            System.out.print("Enter the doctor name : ");
            String name=obj.next();
            System.out.println();
            System.out.print("Enter the Specialization : ");
            String specialization=obj.next();
            System.out.println();
            System.out.print("Enter the contact : ");
            long contact=obj.nextLong();
            System.out.println();

            String sql="insert into doctors(name,specialization,contact_number) values(?,?,?)";
            PreparedStatement st=con.prepareStatement(sql);
            st.setString(1,name);
            st.setString(2,specialization);
            st.setLong(3,contact);
            int res=st.executeUpdate();
            if(res>0) System.out.println("Doctor Data Added Successfully");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
