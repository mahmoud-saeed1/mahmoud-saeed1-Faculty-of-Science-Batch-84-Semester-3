package hotelreservationsystem;

import java.sql.Connection;
import java.sql.DriverManager;

// كلاس الاتصال بقاعدة بيانات Oracle XE بنفس أسلوب شيت 6 وشيت 7
public class dbConn {

    public static Connection DBConnection() {
        Connection conn = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            // نفس اليوزر والباسورد المعتمد في شيت 7 لتفادي تعارض الصلاحيات في المعمل
            conn = DriverManager.getConnection("jdbc:oracle:thin:students/123@localhost:1521/XE");
        } catch (Exception ex) {
            System.out.println("Database connection error: " + ex.toString());
        }
        return conn;
    }
}
