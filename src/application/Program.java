package application;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DB;


public class Program {
	
	public static void main(String[] args) throws SQLException {
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		
		try {
			conn = DB.getConnection();
		
			st = conn.createStatement();
			rs = st.executeQuery("select * from department");
			
			while (rs.next()) {
				System.out.print(rs.getInt("Id") + ", "+rs.getString("Name")+"\n");
			}
			
		}catch(SQLException e) {
			System.out.println("excepcao: "+e.getMessage());
		}finally {
			DB.closeResult(rs);
			DB.closeStatement(st);
			DB.closeConnection();
		}
	}
}
