import java.sql.*;

// 1. import
// 2. load and register the driver
// 3. create conn
// 4. create a statement
// 5. execute the query
// 6. process the result
// 7. close

public class Insert {
    public static void main(String[] args)  {

        String url = "jdbc:postgresql://localhost:5432/postgres";
        String uname = "postgres";
        String password = "234";
        String query = "insert into student values (?, ?)";
        int userId = 2;
        String username = "anshu";
        try{

            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, uname, password); // or (url, uname, password);
            PreparedStatement st = conn.prepareStatement(query);
            st.setInt(1, userId);
            st.setString(2, username);

            int count = st.executeUpdate(); // DML

            System.out.println(count);

            st.close();
            conn.close();

        } catch(Exception e){
            e.printStackTrace();
        }

        
    }
}