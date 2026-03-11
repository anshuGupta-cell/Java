import java.sql.*;

// 1. import
// 2. load and register the driver
// 3. create conn
// 4. create a statement
// 5. execute the query
// 6. process the result
// 7. close

public class Main {
    public static void main(String[] args)  {

        String url = "jdbc:postgresql://localhost:5432/postgres";
        String uname = "postgres";
        String password = "234";

        try{

            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, uname, password); // or (url, uname, password);
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("select * from student");

            // rs.next();
            // System.out.println(rs.getString(2));

            while (rs.next()){    // rs.next() != NULL

                // System.out.print(rs.getInt(1) );
                // System.out.println(rs.getInt(1) + ' ' + rs.getString(2)); // 33anshu -> 1 + 32
                System.out.println(rs.getString(1) + ' ' + rs.getString(2)); // 1 anshu
            }

            st.close();
            conn.close();

        } catch(Exception e){
            e.printStackTrace();
        }

        
    }
}