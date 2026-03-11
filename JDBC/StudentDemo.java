import java.sql.*;

public class StudentDemo {
    public static void main(String[] args)  {

        StudentDAO dao = new StudentDAO();
        Student s = dao.getStudent(1);
        System.out.println(s.name);
        
    }
}

class StudentDAO {
    public Student getStudent (int id){
        Student s = new Student();
        s.id = id;
        try{
            String query = "select name from student where id = " + id;

            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "234");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            rs.next();

            s.name = rs.getString(1);
        } catch (Exception ex){
            System.out.println(ex);
        }
        return s;
    }
}

class Student {
    int id;
    String name;
}