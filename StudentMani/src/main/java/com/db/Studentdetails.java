package com.db;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * Servlet implementation class Studentdetails
 */
@WebServlet("/Studentdetails")
public class Studentdetails extends HttpServlet {
	 static Map<Integer,Student> stdmap=new HashMap<Integer,Student>();
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	int id=Integer.parseInt(request.getParameter("id"));
	String name=request.getParameter("name");
	String email=request.getParameter("email");
	String branch=request.getParameter("branch");
	
	PrintWriter out=response.getWriter();
	
	Student std=new Student(id,name,email,branch);
	stdmap.put(id,std);
	
	
	out.print("data added successfully---------");
}
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		Student std=stdmap.get(id);
		
		PrintWriter out= resp.getWriter();
		
		out.println("id: "+std.getId());
		out.println("name: "+std.getName());
		out.println("email: "+std.getEmail());
		out.println("branch: "+std.getBranch());
	}

}
