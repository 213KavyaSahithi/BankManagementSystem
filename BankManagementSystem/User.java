package BankManagementSystem;

import java.sql.*;
import java.util.*;
public class User {
	Connection con;
	Scanner input;
	public User(Connection con,Scanner input) {
		this.con=con;
		this.input=input;
	}
	public void register() {
		System.out.println("Enter Full Name:");
		input.nextLine();
		String name=input.nextLine();
		System.out.println("Enter email-Id:");
		String mail=input.nextLine();
		System.out.println("Set your Password:");
		String pass=input.nextLine();
		if(userExists(mail)) {
			System.out.println("User with this email-Id already exists.");
		}else {
			try {
				String query="INSERT into user_credentials(full_name,email,password) values(?,?,?)";
				PreparedStatement pstmt=con.prepareStatement(query);
				pstmt.setString(1, name);
				pstmt.setString(2, mail);
				pstmt.setString(3, pass);
				int rows=pstmt.executeUpdate();
				if(rows>0)
					System.out.println("User successfully Registered");
				else
					System.out.println("Registration Failed!");
			}catch(SQLException e) {
				System.out.println(e.getMessage());
			}
		}
	}
	public boolean userExists(String mail) {
		String query="SELECT * from user_credentials where email=?";
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setString(1, mail);
			ResultSet rs=pstmt.executeQuery();
			return rs.next();
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		return false;
	}
}
