package com.login;
import com.login.dao.*;
import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/Login")
public class Login extends HttpServlet {
	 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			String uname=request.getParameter("uname");
			String pass=request.getParameter("pass");
			LoginDao dao=new LoginDao();
			try {
				if(dao.check(uname,pass))
//			if(uname.equals("telusko") && pass.equals("learnings"))
				{
					HttpSession session=request.getSession();
					session.setAttribute("username", uname);
					response.sendRedirect("welcome.jsp");
				} 
				else {
					response.sendRedirect("login.jsp");
				}
			} catch (SQLException e) {
				
				e.printStackTrace();
			} catch (IOException e) {
				
				e.printStackTrace();
			}
		 }
}
