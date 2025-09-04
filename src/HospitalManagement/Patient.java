package HospitalManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
	private Connection C;
	private Scanner Sc;
	
	public Patient(Connection C , Scanner Sc) {
		this.C=C;
		this.Sc=Sc;
	}
	public void AddPatient() {
		System.out.println("ENTER PATIENT NAME");
		String name=Sc.next();
		System.out.println("ENTER PATIENT AGE");
		int age=Sc.nextInt();
		System.out.println("ENTER PATIENT GENDER");
		String gender=Sc.next();
		
		try{
			String query="Insert Into Patient(name , age ,gender)values(?,?,?)";
			PreparedStatement Ps=C.prepareStatement(query);
			Ps.setString(1,name);
			Ps.setInt(2,age);
			Ps.setString(3,gender);
			int setResult=Ps.executeUpdate();
			
			if(setResult>0) {
				System.out.println("! ! ! ! ! PATIENT ADDED SUCCESSFULLY ! ! ! ! !");
			}
			else {
				System.out.println(" ? ? ? FAILED TO ADD PATIENT ?  ? ?");
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
	public void viewPatient() {
		String query="Select * from Patient";
		
		try (PreparedStatement ps = C.prepareStatement(query);
		         ResultSet rs = ps.executeQuery()){
			
			 System.out.println(" -> -> ->  PATIENT  <- <- <-");
		        System.out.println("+-----+--------------------------+------+----------+");
		        System.out.println("| ID  | NAME                     | AGE  | GENDER   |");
		        System.out.println("+-----+--------------------------+------+----------+");

		        while (rs.next()) {
		            int id = rs.getInt("id");
		            String name = rs.getString("name");
		            int age = rs.getInt("age");
		            String gender = rs.getString("gender");

		            System.out.printf("| %-3d | %-24s | %-4d | %-8s |\n", id, name, age, gender);
		        }

		        System.out.println("+-----+--------------------------+------+----------+");

		    
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public boolean getPatientById(int id) {
		String query="SELECT * FROM Patient WHERE Id=?";
		try {
			PreparedStatement Ps=C.prepareCall(query);
			Ps.setInt(1, id);
			ResultSet rs=Ps.executeQuery();
			if(rs.next()) {
				return true;
			}
			else {
				return false;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}
