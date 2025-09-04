package HospitalManagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {
	
	private static String url="jdbc:mysql://localhost:3306/Hospital";
	private static String username="root";
	private static String password="200119";
	
	
	public static void main(String x[]) {
		
		 try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
		 }catch(ClassNotFoundException e) {
			 e.printStackTrace();
		 }
		 
		 Scanner sc=new Scanner(System.in);
		 try {
			 Connection C =DriverManager.getConnection( url,username,password);
				Patient P =new Patient(C , sc);
				Doctor D =new Doctor(C , sc);
				
				do{
					System.out.println("--------------------------------------------------");
					System.out.println("----------> HOSPITAL MANAGEMENT SYSTEM <----------");
					System.out.println("--------------------------------------------------");
					System.out.println("1.ADD PATIENT");
					System.out.println("2.VIEW PATIENTS");
					System.out.println("3.VIEW DOCTORS");
					System.out.println("4.BOOK APPOINTMNETS");
					System.out.println("5.VIEW APPOINTMNETS");
					System.out.println("6.EXIT");
					System.out.println("--------------------------------------------------");
					
					System.out.println("Enter Your Choice");
					int choice=sc.nextInt();
					
					switch(choice) {
					case 1 :  
						P.AddPatient();
						System.out.println();
						break;
					case 2 :
						P.viewPatient();
						System.out.println();
						break;
					case 3 :
						D.viewDoctor();
						System.out.println();
						break;
					case 4 :
						bookAppointment(C, sc, P, D);
						System.out.println();
						break;
					case 5 :
						viewAppointment(C);
						System.out.println();
						break;
					case 6 :
						System.out.println("-> -> -> -> Thank You <- <- <- <-");
						System.exit(0);
						break;
						default : 
							System.out.println("=> => ENTER VALID CHOICE <= <=");
					}
				}while(true);
				
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
	}


	private static void viewAppointment(Connection C) {
		String query = "SELECT a.id, p.name AS patient_name, d.name AS doctor_name, a.appointment_date " +
                "FROM Appointment a " +
                "JOIN Patient p ON a.patient_id = p.id " +
                "JOIN Doctor d ON a.doctor_id = d.id";

 try (PreparedStatement Ps = C.prepareStatement(query);
      ResultSet rs = Ps.executeQuery()) {

     System.out.println("- | - | - | -> APPOINTMENTS <- | - | - | -");
     System.out.println("+----+-----------------+-----------------+------------------+");
     System.out.println("| ID | PATIENT NAME    | DOCTOR NAME     | APPOINTMENT DATE |");
     System.out.println("+----+-----------------+-----------------+------------------+");

     while (rs.next()) {
         int id = rs.getInt("id");
         String patientName = rs.getString("patient_name");
         String doctorName = rs.getString("doctor_name");
         String appointmentDate = rs.getString("appointment_date");

         System.out.printf("| %-2d | %-15s | %-15s | %-16s |\n", 
                           id, patientName, doctorName, appointmentDate);
     }

     System.out.println("+----+-----------------+-----------------+------------------+");

 } catch (SQLException e) {
     e.printStackTrace();
 }
		
	}


	private static void bookAppointment(Connection C, Scanner sc, Patient P, Doctor D) {
	    System.out.println("ENTER PATIENT ID");
	    int pid = sc.nextInt();
	    System.out.println("ENTER DOCTOR ID");
	    int did = sc.nextInt();
	    System.out.println("ENTER APPOINTMENT DATE (YYYY-MM-DD)");
	    String date = sc.next();
		
	    if (P.getPatientById(pid) && D.getDoctorById(did)) {
	        if (CheckDoctorAvilability(did, date, C)) {
	            String appointmentquery = "INSERT INTO Appointment (Patient_id, Doctor_id, appointment_date) VALUES (?, ?, ?)";
	            try {
	                PreparedStatement Ps = C.prepareStatement(appointmentquery);
	                Ps.setInt(1, pid);
	                Ps.setInt(2, did);
	                Ps.setString(3, date);

	                int ra = Ps.executeUpdate();
	                if (ra > 0) {
	                    System.out.println("- - - - ! ! ! ! ! Appointment Booked Successfully ! ! ! ! ! - - - -");
	                } else {
	                    System.out.println("- - - - ❌ Failed to Book Appointment ❌ - - - -");
	                }
	            } catch (SQLException e) {
	                e.printStackTrace();
	            }
	        } else {
	            System.out.println("- - - - ⚠ Doctor is NOT available on this date ⚠ - - - -");
	        }
	    } else {
	        System.out.println("- - - - ❌ Either the Doctor or Patient does not exist ❌ - - - -");
	    }
	}


	private static boolean CheckDoctorAvilability(int did, String date, Connection C) {
		 String sql = "SELECT COUNT(*) FROM  WHERE doctor_id = ? AND appointment_date = ?";
		    try {
		        PreparedStatement Ps = C.prepareStatement(sql);
		        Ps.setInt(1, did);
		        Ps.setString(2, date);
		        ResultSet rs = Ps.executeQuery();

		        if (rs.next()) {
		            int count = rs.getInt(1);
		            return count == 0;
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		return false;
	}

}
