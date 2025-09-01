import java.sql.*;
import java.util.*;
public class LoginSystem {
    public static boolean  authenticate(){
        Scanner obj=new Scanner(System.in);
        System.out.println("----- Medical Appointment System Login -----");
        System.out.print("Enter Username : ");
        String username=obj.nextLine();
        System.out.print("Enter Password : ");
        String password=obj.nextLine();
        try{
            Connection con= DBconnect.getConnection();
            String sql="select role from users where username=? and password=?";
            PreparedStatement st=con.prepareStatement(sql);
            st.setString(1,username);
            st.setString(2,password);
            ResultSet r=st.executeQuery();
            if(r.next()){
                String role=r.getString("role");
                System.out.println("Login Successfully Role : "+role);
                return true;
            }else{
                System.out.println("Invalid Username or Password");
                return false;
            }
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
