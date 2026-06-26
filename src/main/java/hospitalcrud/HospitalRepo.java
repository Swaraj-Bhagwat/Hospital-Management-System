package hospitalcrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class HospitalRepo {

	private static Connection conn;
	private static Scanner sc = new Scanner(System.in);
	
	static{
		
		try {
			
//			Load Driver Class
			
			Class.forName("org.postgresql.Driver");
			System.out.println("Class Loaded!........");
			
//			Create Connection
			
			String url = "jdbc:postgresql://localhost:5432/hospitalcrud";
			String username = "postgres";
			String password = "root";
			
			conn = DriverManager.getConnection(url, username, password);
			System.out.println("Connection Established: " + conn);
			
			
			}catch(ClassNotFoundException e){
				System.out.println("Exception ocurred....");
				e.printStackTrace();
			}catch(SQLException e) {
				System.out.println("Connection not created.......");
				e.printStackTrace();
		}
		
	}	
		
		
		
		public static void insertHospital(){
			String sql = "INSERT INTO hospital VALUES(?,?,?,?,?,?,?)";
			
//			Insert Querry
		try {
	
			PreparedStatement st = conn.prepareStatement(sql);
			System.out.print("Enter the Number of Times the data to be Enter: "); 
			int response = sc.nextInt();
			
	    for(int i=1; i<=response; i++){
			
			System.out.print("Enter ID: "); 
			int id = sc.nextInt();
			
			System.out.print("Enter Name: "); 
			String name = sc.next();
			
			System.out.print("Enter Type: "); 
			String type = sc.next();
			
			System.out.print("Enter Address: "); 
			String address = sc.next();
			
			System.out.print("Enter Contact No: "); 
			long contactno = sc.nextLong();
			
			System.out.print("Enter Email: "); 
			String email = sc.next();
			
			System.out.print("Enter Accreditation Status: "); 
			String accreditationstatus = sc.next();
			
				 st.setInt(1, id); 
				 st.setString(2, name); 
				 st.setString(3, type);
				 st.setString(4, address);
				 st.setLong(5, contactno); 
				 st.setString(6, email); 
				 st.setString(7, accreditationstatus);
				 st.execute();
	    }
	 
	    System.out.println("Data inserted....");
			}catch(SQLException e) {
				e.printStackTrace();
			}	
	}
		
//		Update Query
	 public static void updateHospital(){
		 
		 try{
			 
			 
				 String sql = "UPDATE hospital SET name=? WHERE id=?";
				 PreparedStatement st = conn.prepareStatement(sql);
				 
				 
				 System.out.print("Enter Name: ");
				 String name = sc.next();

				 System.out.print("Enter ID: ");
				 int id = sc.nextInt();
					
					st.setString(1, name);
					st.setInt(2, id);
					st.execute();
					
					System.out.println("Data updated....");
			 }
		 
		 catch(SQLException e){
			 e.printStackTrace();
		 }
		 
		 
		 
	 }
	 
//	 Delete Query
	 public static void deleteHospital(){
		 
		 try {
			 
			 String sql ="DELETE FROM hospital WHERE id=?";
			 PreparedStatement st = conn.prepareStatement(sql);
			 
			 System.out.print("Enter ID: ");
			 int id = sc.nextInt();
			 
			 st.setInt(1, id);
			 st.execute();
			 System.out.println("Data Deleted....");
			 
		 }catch(SQLException e){
			 e.printStackTrace();
		 }
	 }
	 
//	 Read/Select Query
	 
	 public static void readHospital(){
		 
		 try {
			 
		 String sql = "SELECT * from hospital";
		 PreparedStatement st = conn.prepareStatement(sql);
		 st.execute();
		 ResultSet re = st.getResultSet();
			
			while(re.next()){
				
				int id = re.getInt(1);
				String name = re.getString(2);
				String type = re.getString(3);
				String address = re.getString(4);
				long contactno = re.getLong(5);
				String email = re.getString(6);
				String accreditationstatus = re.getString(7);
				
				System.out.println("ID: "+id);
				System.out.println("Name: "+name);
				System.out.println("Type: "+type);
				System.out.println("Address: "+address);
				System.out.println("Contact No: "+contactno);
				System.out.println("Email: "+email);
				System.out.println("Accreditation Status: "+accreditationstatus);

				
				System.out.println("--------------------------------");

			}
		 
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }
		 
	 }
		
	

}
