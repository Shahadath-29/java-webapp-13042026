package com.codegnan.javawebapp13042026.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignUpProcess extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		int employeeId = Integer.parseInt(req.getParameter("empid"));
		String firstName = req.getParameter("fname");
		String laststName = req.getParameter("lname");
		String dateOfJoin = req.getParameter("doj");
		String emailAddress = req.getParameter("emadd");
		String password = req.getParameter("lpass");
		
		out.println("EmployeeId:" + employeeId);
		out.println("<br>FirstName:" + firstName);
		out.println("<br>LastName:" + laststName);
		out.println("<br>DateOfJoining:" + dateOfJoin);
		out.println("<br>EmailAddress:" + emailAddress);
		out.println("<br>Password:" + password);
		
		
	}

}
