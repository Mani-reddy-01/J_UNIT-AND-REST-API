package com.exdb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Servlet implementation class TestingClass
 */
@WebServlet("/TestingClass")
public class TestingClass extends HttpServlet {
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name");
		String branch=request.getParameter("branch");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =DriverManager.getConnection("jdbc:mysql.://localhost:3306/stdetails","root","707630");
			System.out.print(con);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


}
}