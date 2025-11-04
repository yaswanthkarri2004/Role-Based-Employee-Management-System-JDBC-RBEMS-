package Database;


import java.sql.*;
import java.util.Scanner;



//import Database.Classify;

public class DB_Ops {
	
	public static String Login(Connection c,Scanner sc) throws Exception {
		System.out.println();
		System.out.println("        Login Page           ");
		
		System.out.print("Enter your Id :");
		String id = sc.nextLine();
//		sc.nextLine();
		System.out.print("Enter your Password : ");
		String password= sc.next();
		
		PreparedStatement ps = c.prepareStatement("Select * from USer where U_id = ?");
		ps.setString(1, id);
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
//			String U_id = rs.getString(1);
			String Pass = rs.getString(2);
			String role = rs.getString(3);
			
			if(password.equals(Pass)) {
				System.out.println("Login Successful...");
				Classify.Classifier(role, c, sc);
				return role;
			}
			
		}
		
		return null;
	}

	public static void Register(Connection c, Scanner pc) throws Exception {
		System.out.println();
		System.out.println("        Register Page            ");
		
		String U_id,Password,role;
		
		System.out.print("Enter Id ");
		U_id = pc.nextLine();
		System.out.print("Enter Password");
		Password = pc.next();
		System.out.print("Role :");
		role = pc.next();
		pc.nextLine();
		
		if(role.equals("Manager")||role.equals("TL")||role.equals("HR")) {
			PreparedStatement ps = c.prepareStatement("insert into User values(?,?,?)");
			ps.setString(1, U_id);
			ps.setString(2, Password);
			ps.setString(3, role);
			int i = ps.executeUpdate();
			if(i>=1) {
				System.out.println("Register successful...");
				System.out.println("Now you can login...");
				Login(c, pc);
			}
			else {
				System.out.println("Unable to Register use unique values:");
			}
		}
		else {
			System.out.println("Invalid role");
		}
	
		
	}
	
	
	//Employee DB's
	
	public static void showAll(Connection c) throws SQLException {
		System.out.println();
		System.out.println("------------------------Showing Data---------------------------");
		System.out.println("E_id  "+"Name  "+"Role     "+"Salary   "+"Exp");
		PreparedStatement ps = c.prepareStatement("Select * from Employee");
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getString(1)+"   "+rs.getString(2)+" "+rs.getString(4)+" "+rs.getInt(3)+" "+rs.getInt(5));
			System.out.println();
		}
	System.out.println();
		
	}
	
	public static void insert(Connection c,Scanner sc)throws Exception{
		System.out.println();
		PreparedStatement ps = c.prepareStatement("insert into Employee values(?,?,?,?,?)");
		
		
		System.out.print("ENter E_ID : ");
		String id=sc.next();
		sc.nextLine();
		System.out.print("Enter name : ");
		String name = sc.nextLine();
		System.out.print("Enter Salary :");
		int salary = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter role : ");
		String role = sc.next();
		System.out.print("Enter Experience :");
		int exp = sc.nextInt();
		
		
		ps.setString(1, id);
		ps.setString(2, name);
		ps.setInt(3, salary);
		ps.setString(4, role);
		ps.setInt(5, exp);
		
		int i=ps.executeUpdate();
		if(i==1) {
			System.out.println("Employee Register Successful....");
		}
		else {
			System.out.println("Employee Register unSuccessful...");
		}
		System.out.printf("\n \n");
		
				
	}
	
	
	public static void delete(Connection c,Scanner sc)throws Exception{
		System.out.println();
		System.out.println("Enter E_id to delete : ");
		String id = sc.nextLine();
		PreparedStatement ps = c.prepareStatement("delete from Employee where E_id=?");
		ps.setString(1, id);
		int i=ps.executeUpdate();
		if(i==1) {
			System.out.println("Deletion operation successful.....");
		}
		else {
			System.out.println("Deletion unsuccessful..... "+i);
		}
		System.out.printf("\n \n");
	}
	
	public static void Update_Salary(Connection c,Scanner sc)throws Exception {
		System.out.println();
		System.out.println("        Update_Salary           ");
		System.out.print("Enter E_id to Update_salary");
		String id = sc.nextLine();
		System.out.print("Enter New Salary : ");
		int sal = sc.nextInt();
		int old_s =0;
		
		
		PreparedStatement os = c.prepareStatement("Select * from Employee where E_id=?");
		os.setString(1, id);
		ResultSet rs = os.executeQuery();
		while(rs.next()) {
			old_s=rs.getInt(3);
		}
		
		PreparedStatement ps = c.prepareStatement("Update Employee set Salary=? where E_id=?");
		ps.setInt(1, sal);
		ps.setString(2, id);
		
		int i = ps.executeUpdate();
		if(i==1) {
			System.out.println("Salary Updated  "+old_s+"------->"+sal);
		}
		else {
			System.out.println("Some error in salary update");
		}
		System.out.printf("\n \n");
	}
	
	
	public static void Update_Exp(Connection c, Scanner sc)throws Exception{
		System.out.println();
		System.out.println("        Update_Exp");
		System.out.println("Enter E_id for Update Exp");
		String id= sc.next();
		int old_e = 0,new_e;
		System.out.println("Enter Updated Exp : ");
		new_e = sc.nextInt();
		
		PreparedStatement os = c.prepareStatement("Select * from Employee where E_id=?");
		os.setString(1, id);
		ResultSet rs = os.executeQuery();
		while(rs.next()) {
			old_e=rs.getInt(5);
		}
		
		PreparedStatement ps = c.prepareStatement("Update Employee set Experience_in_Years=? where E_id=?");
		ps.setInt(1, new_e);
		ps.setString(2, id);
		int i=ps.executeUpdate();
		if(i>0) {
			System.out.println("Experience updated...."+old_e+"-------->"+new_e);
			
		}
		else {
			System.out.println("Experience Update Unsuccessfull.....");
		}
		System.out.printf("\n \n");
	}
	
	
	public static void Update_Name(Connection c,Scanner sc)throws Exception{
		System.out.println();
		System.out.println("        Update_Emp_Nmae");
		System.out.println("Enter E_id for Update Name");
		String id= sc.next();
		String old_e = null;
		System.out.println("Enter Updated Name : ");
		String new_n = sc.next();
		
		PreparedStatement os = c.prepareStatement("Select * from Employee where E_id=?");
		os.setString(1, id);
		ResultSet rs = os.executeQuery();
		while(rs.next()) {
			old_e=rs.getString(2);
		}
		
		PreparedStatement ps = c.prepareStatement("Update Employee set E_name=? where E_id=?");
		ps.setString(1, new_n);
		ps.setString(2, id);
		int i=ps.executeUpdate();
		if(i>0) {
			System.out.println("Name updated...."+old_e+"-------->"+new_n);
			
		}
		else {
			System.out.println("Name Update Unsuccessfull.....");
		}
		System.out.printf("\n \n");
	}
	

	public static void Update_Role(Connection c,Scanner sc)throws Exception{
		System.out.println();
		System.out.println("        Update_Emp_Role");
		System.out.println("Enter E_id for Update Role");
		String id= sc.next();
		String old_e = null;
		System.out.println("Enter Updated Role : ");
		String new_n = sc.next();
		
		PreparedStatement os = c.prepareStatement("Select * from Employee where E_id=?");
		os.setString(1, id);
		ResultSet rs = os.executeQuery();
		while(rs.next()) {
			old_e=rs.getString(4);
		}
		
		PreparedStatement ps = c.prepareStatement("Update Employee set role=? where E_id=?");
		ps.setString(1, new_n);
		ps.setString(2, id);
		int i=ps.executeUpdate();
		if(i>0) {
			System.out.println("Role updated...."+old_e+"-------->"+new_n);
			
		}
		else {
			System.out.println("Role Update Unsuccessfull.....");
		}
		System.out.printf("\n \n");
	}
	
	
	
	public static void Show_id(Connection c, Scanner sc)throws Exception{
		System.out.println();
		sc.nextLine();
		System.out.println("        Show By Id");
		System.out.printf("\n \n");
		
		System.out.printf("Enter Id to Search : ");
		String id = sc.nextLine();
		
		PreparedStatement ps = c.prepareStatement("Select * from Employee where E_id=?");
		ps.setString(1, id);
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getInt(3)+"  "+rs.getString(4)+"  "+rs.getInt(5));
		}
		System.out.printf("\n \n");
		
	}
	
	public static void Show_Names(Connection c,Scanner sc)throws Exception{
		System.out.println();
		System.out.println("          Show only Emp_names");
		PreparedStatement ps = c.prepareStatement("Select E_name from Employee");
		ResultSet rs = ps.executeQuery();
		System.out.println("Names :-");
		while(rs.next()) {
			System.out.println(rs.getString(1));
		}
		System.out.printf("\n \n");
	}
	
	public static void Show_Names_Roles(Connection c,Scanner sc)throws Exception{
		System.out.println();
		System.out.println("          Show only Emp_names and Roles");
		PreparedStatement ps = c.prepareStatement("Select E_name,role from Employee");
		ResultSet rs = ps.executeQuery();
		System.out.println("Names    Roles :-");
		while(rs.next()) {
			System.out.println(rs.getString(1)+"    "+rs.getString(2));
		}
		System.out.printf("\n \n");
	}
	
	
}
