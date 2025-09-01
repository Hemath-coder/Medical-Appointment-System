import java.sql.*;
import java.util.*;
public class Insert_Patient {
    public static void main(String[] args){
        try{
            Connection con=DBconnect.getConnection();
            Scanner obj=new Scanner(System.in);
            System.out.print("Enter the patient name : ");
            String name=obj.next();
            System.out.println();
            System.out.print("Enter the patient age : ");
            int age=obj.nextInt();
            System.out.println();
            System.out.print("Enter the patient gender : ");
            String gender=obj.next();
            System.out.println();
            System.out.print("Enter the patient contact number : ");
            long contact=obj.nextLong();

            String sql="insert into patients(name,age,gender,contact_number) values(?,?,?,?)";
            PreparedStatement st=con.prepareStatement(sql);
            st.setString(1,name);
            st.setInt(2,age);
            st.setString(3,gender);
            st.setLong(4,contact);

            int res=st.executeUpdate();
            if(res>0) System.out.println("Patient Data Added Successfully");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
