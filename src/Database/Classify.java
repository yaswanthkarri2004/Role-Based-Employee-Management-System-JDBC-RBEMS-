package Database;

import java.sql.*;
import java.util.Scanner;

//import Database.DB_Ops;

public class Classify {
	
	public static void Classifier(String role,Connection c,Scanner sc) throws Exception {
		if(role.equals("Manager")) {
			Manager(c,sc);
		}
		else if(role.equals("TL")) {
			TL(c,sc);
		}
		else if(role.equals("HR")) {
			HR(c,sc);
		}
	}

	public static void Manager(Connection c, Scanner sc) throws Exception {
		System.out.println();
		int n=4;
		int o=0;
		while(n!=0) {
			System.out.println("=========> Welcome Manager!");
			System.out.println("1.show_Data     2.Remove        3.ADD");
			System.out.print("Enter Your Choise : ");
			o=sc.nextInt();
			sc.nextLine();
			switch(o) {
			case 1:Show(c,sc);break;
			case 2:DB_Ops.delete(c, sc);break;
			case 3:DB_Ops.insert(c, sc);break;
			default : n=0;
			}
			
		}
	}
	
	public static void HR(Connection c,Scanner sc)throws Exception {
		System.out.println();
		int n=4;
		int o=0;
		while(n!=0) {
			System.out.println("=========> Welcome HR!");
			System.out.println("1.show_Data     2.Remove        3.ADD      4.Update_Data");
			System.out.print("Enter Your Choise : ");
			o=sc.nextInt();
			sc.nextLine();
			switch(o) {
			case 1:Show(c,sc);break;
			case 2:DB_Ops.delete(c, sc);break;
			case 3:DB_Ops.insert(c, sc);break;
			case 4:Update(sc,c);break;
			default : n=0;
			}
			
		}
	}
	
	public static void TL(Connection c,Scanner sc)throws Exception {
		
		System.out.println();
		int n=4;
		int o=0;
		while(n!=0) {
			System.out.println("=========> Welcome TL!");
			System.out.println("1.show_Data     2.Remove");
			System.out.print("Enter Your Choise : ");
			o=sc.nextInt();
			sc.nextLine();
			switch(o) {
			case 1:Show(c,sc);break;
			case 2:DB_Ops.delete(c, sc);break;
			default : n=0;
			}
			System.out.println();
		}
		}
	
	public static void Update(Scanner sc,Connection c) throws Exception {
		System.out.println();
		boolean h = true;
		while(h) {
			System.out.println("   1.Udate_Salary    2.Update_Name    3.Update_Role    4.Update_Exp");
			System.out.print("Enter Your Choise : ");
			int n =sc.nextInt();
			sc.nextLine();
			switch(n) {
			case 1:DB_Ops.Update_Salary(c, sc);break;
			case 2:DB_Ops.Update_Name(c, sc);break;
			case 3:DB_Ops.Update_Role(c, sc);break;
			case 4:DB_Ops.Update_Exp(c, sc);break;
			default :h=false;
			}
			System.out.println();
		}
		System.out.println();
	}
	
	public static void Show(Connection c,Scanner sc)throws Exception{
		System.out.println();
		boolean h = true;
		while(h) {
			System.out.println("   1.Show_All    2.Show_ID     3.Show_Names_with_Roles     4.Show_Only_Emp_Names");
			System.out.print("Enter Your Choise : ");
			int n= sc.nextInt();
			
			switch(n) {
			case 1:DB_Ops.showAll(c);break;
			case 2:DB_Ops.Show_id(c, sc);break;
			case 3:DB_Ops.Show_Names_Roles(c, sc);break;
			case 4:DB_Ops.Show_Names(c, sc);break;
			default:h=false;
			}
			System.out.println();
		}
		System.out.println();
		
	}
	
}
