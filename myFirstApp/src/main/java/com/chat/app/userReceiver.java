package com.chat.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class userReceiver
 */
@WebServlet("/userReceiver")
public class userReceiver extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public userReceiver() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		response.setContentType("text/html");
	    java.io.PrintWriter out = response.getWriter();
	    
	    
	    
	    
	    
	    java.util.List<String> messages = (java.util.List<String>) getServletContext().getAttribute("chatList");

	    out.println("<html><body><h2> kindha choodu untadhi..! </h2>");
	    
	    
	    
	    
	    
	    
	    if (messages != null && !messages.isEmpty()) {
	        for (String m : messages) {
	            out.println("<p style='border-bottom: 1px solid #ccc;'>" + m + "</p>");
	        }
	    } else {
	        out.println("<p>No messages yet! Be the first to type.</p>");
	    }
	    
	    
	    
	    
	   
	    out.println("</body></html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
