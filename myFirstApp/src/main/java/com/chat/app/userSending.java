package com.chat.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import jakarta.servlet.ServletContext;

/**
 * Servlet implementation class userSending
 */
@WebServlet("/userSending")
public class userSending extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public userSending() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
//		String user = request.getParameter("username");
		
		
		
		
		//==> message in the request.getParameter("") its the name in htmlfor the text area
		String user = "Sujith" ;
	    String msg = request.getParameter("message");
	    String chatEntry = user + ": " + msg;
	    
	    
	    
	    //==> this is creating a global 
	    jakarta.servlet.ServletContext context = getServletContext();
		// ServletContext context = getServletContext();
	    
	    
	    
	    
	    java.util.List<String> messages = (java.util.List<String>) context.getAttribute("chatList");
	    if (messages == null) {
	        messages = new java.util.ArrayList<>();
	    }
	    
	    
	    messages.add(chatEntry);
	    context.setAttribute("chatList", messages);
	    
	    response.sendRedirect("userReceiver");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
