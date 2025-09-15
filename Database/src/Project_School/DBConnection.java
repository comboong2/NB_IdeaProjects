package Project_School;

import java.sql.*;

public class DBConnection {
    Connection con;

    public DBConnection() {
        String Driver = "";
        String url = "jdbc:oracle:thin:@localhost:1521:orcl";
        String userid = "c##madang";
        String password = "madang";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            System.out.println("드라이버 로드 성공");
        } catch (ClassNotFoundException e) {
            System.out.println("드라이버 로드 오류");
        }

        try {
            System.out.println("데이터베이스 연결 준비...");
            con = DriverManager.getConnection(url, userid, password);
            System.out.println("데이버베이스 연결 성공");
        } catch (SQLException e) {
            System.out.println("연결 오류");
        }
    }

    private void sqlRun() {
        String query = "SELECT * FROM BOOK";
        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            System.out.println("BOOK NO \tBOOK NAME \t\tPUBLISHER \tPRICE");
            while(rs.next()) {
                System.out.print("\t" + rs.getInt(1));
                System.out.print("\t" + rs.getString(2));
                System.out.print("\t\t" + rs.getString(3));
                System.out.println("\t" + rs.getInt(4));
            }
            con.close();
        } catch (SQLException e) {
            System.out.println("sql 오류");
        }
    }

    public static void main(String[] args) {
        DBConnection db = new DBConnection();
        db.sqlRun();
    }
}
