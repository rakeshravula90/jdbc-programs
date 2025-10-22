package com.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertTableRecords {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
				Statement statement=connection.createStatement()){
			String insertSql="insert into employee(eno,ename,esal,eaddr)"
				+"values(222,'tarun',50000,'banglore')";
			int rowsAffected=statement.executeUpdate(insertSql);
			if(rowsAffected==1) {
				System.out.println("Record Inserted Succesfully");
				
			}else {
				System.out.println("Failed to insert record");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
