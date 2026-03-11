import java.sql.*;

// 1. import
// 2. load and register the driver
// 3. create conn
// 4. create a statement
// 5. execute the query
// 6. process the result
// 7. close
class PQR {
    static{
        System.out.println("hmm");
    }
}

public class ForName {
    public static void main(String[] args)  throws Exception
    {
        // DriverManager.registerDriver(new org.postgresql.Driver());  these both lines do the same thing
        Class.forName("org.postgresql.Driver");  // Loads the class's Static block
    }
}
