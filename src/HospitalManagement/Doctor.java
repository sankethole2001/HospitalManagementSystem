package HospitalManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor {
	private Connection C;
	private Scanner sc;
	
	public Doctor(Connection C ,Scanner sc) {
		this.C=C;
		this.sc=sc;
	}
	
	public void viewDoctor() {
	    String query = "SELECT * FROM Doctor";
	    
	    try (PreparedStatement ps = C.prepareStatement(query);
	         ResultSet rs = ps.executeQuery()) {
	        
	        System.out.println(" -> -> ->  DOCTORS  <- <- <-");
	        System.out.println("+-----+--------------------------+------------------+");
	        System.out.println("| ID  | NAME                     | SPECIALIZATION   |");
	        System.out.println("+-----+--------------------------+------------------+");

	        while (rs.next()) {
	            int id = rs.getInt("id");
	            String name = rs.getString("name");
	            String specialization = rs.getString("specilization");

	            System.out.printf("| %-3d | %-24s | %-16s |\n", id, name, specialization);
	            System.out.println("+-----+--------------------------+------------------+");

	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	public boolean getDoctorById(int id) {
		String query="SELECT * FROM Doctor WHERE Id=?";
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
