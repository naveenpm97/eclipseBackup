package advanced_Selenium;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;

public class Passs_Data_Using_DataBase_JDBCTest {
	
	@Test
	
	public void passData_Using_Jdbc_DataBase() throws SQLException {
		
		Connection conn = null;
		
		try {
		//1. Load or Register Driver
		
		Driver mydriver = new Driver();  // class take from Database Vender import com.mysql.cj.jdbc.Driver(My sql) 
		
		DriverManager.registerDriver(mydriver);  // pass driver object of my sql to register driver
		
		//2. Establish Connection
		// url Syntax = 
		 conn= DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root@%","root");
	
		//3. Create sql statement
		 
		 Statement st = conn.createStatement();
		 
		 //4. Use ExecuteQuery() to pass Query
	
		ResultSet res = st.executeQuery("select * from project"); // returns table(ResultSet ) structure like HashSet
		// int res = st.executeUpdate("for non select queries like update, insert, delete")
		
		boolean flag = false;
		while(res.next()){
			
	/*System.out.println(res.getString(1)); // pass column index*/
			
			// for int use ref.getInt(cl index) 
			//to check whether a particular value is present in table 
			
			if(res.getString(1).equals("PR_01")) {
				System.out.println("The value PR_01 is present in the table");
				flag=true;
			}
		}
		if(flag==false) {
			System.out.println("The value PR_01 is not present in the table");
			Assert.fail();
		}
		
		}
	catch(Exception e) {
		System.out.println("Exception Handled");
	}
		finally {
			conn.close();
			System.out.println("======Connection closed Successfully======");
		}
	}

	
}
