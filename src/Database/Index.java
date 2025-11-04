package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class Index {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url="jdbc:mysql://localhost:3306/Company";
		String user = "root";      //username of mySQL
		String pass = "root@123";  //password of mySQL
		Connection c = DriverManager.getConnection(url,user,pass);
		
		
		Scanner sc = new Scanner(System.in);
		String role;
		
			System.out.println("1. Login  2.Register");
			int p = sc.nextInt();
			sc.nextLine(); 
			switch(p) {
			case 1:role =DB_Ops.Login(c,sc);break;
			case 2:DB_Ops.Register(c,sc);break;
			default : System.out.println("Invalid Option re-run-again");
			}
			
			System.out.println();
			System.out.println("Process Terminated......");
			sc.close();
			c.close();
			
		

	}

}
