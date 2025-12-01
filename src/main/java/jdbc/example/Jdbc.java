package jdbc.example;

import java.sql.*;

public class Jdbc {
    public static void main(String[] args) {
        String url="jdbc:postgresql://localhost:5432/my_sql";
        String username="postgres";
        String password="********";

        try{
            Connection connect =  DriverManager.getConnection(url,username,password);
            System.out.println("Connection successful");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
