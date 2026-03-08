package BankManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Account {
	Connection con;
	Scanner input;
	public Account(Connection con,Scanner input) {
		this.con=con;
		this.input=input;
	}
	public boolean accountExists(String mail) {
		String query="select * from account_details where email=?";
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
	public long openAccount(String mail) {
		long accNum=generateAccountNumber();
		input.nextLine();
		System.out.println("Enter your Full Name:");
		String name=input.nextLine();
		System.out.println("Enter initial Balance:");
		double bal=input.nextDouble();
		System.out.println("Set your securityPin:");
		input.nextLine();
		String pin=input.nextLine();
		String query="INSERT into account_details(acc_num,full_name,email,balance,pin) values(?,?,?,?,?)";
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setLong(1,accNum);
			pstmt.setString(2,name);
			pstmt.setString(3, mail);
			pstmt.setDouble(4, bal);
			pstmt.setString(5, pin);
			int rows=pstmt.executeUpdate();
			if(rows>0)
				System.out.println("Account Created Successfully!");
			else
				System.out.println("Failed to create account!");
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		return accNum;
	}
	public long generateAccountNumber() {
		String query="select * from account_details order by acc_num DESC limit 1";
		long numb=10000100;
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next()) {
				numb=rs.getLong("acc_num");
				numb+=1;
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		return numb;
	}
	public long getAccountNumber(String mail) {
		String query="select * from account_details where email=?";
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setString(1, mail);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next())
				return rs.getLong("acc_num");
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}throw new RuntimeException("Account Number Doesn't Exist!");
	}
}
