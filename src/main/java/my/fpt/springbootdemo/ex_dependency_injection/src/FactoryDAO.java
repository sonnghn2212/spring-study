package my.fpt.springbootdemo.ex_dependency_injection.src;

import my.fpt.springbootdemo.ex_dependency_injection.src.repository.AbstractDAO;
import my.fpt.springbootdemo.ex_dependency_injection.src.repository.impl.MSSQLDAO;
import my.fpt.springbootdemo.ex_dependency_injection.src.repository.impl.MySQLDAO;
import my.fpt.springbootdemo.ex_dependency_injection.src.repository.impl.PostgreDAO;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class FactoryDAO {
    public static AbstractDAO getDAO() {
        Properties prop = new Properties();
        InputStream input = null;

        try {
            input = new FileInputStream("src/main/java/my/fpt/springbootdemo/ex_dependency_injection/application.properties");
            prop.load(input);
            System.out.println(prop);

            String database = prop.getProperty("database");
            if(database.equals("1")){
                return new MySQLDAO();
            }
            if(database.equals("2")){
                return new PostgreDAO();
            }
            if(database.equals("3")){
                return new MSSQLDAO();
            }

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return null;
    }
}
