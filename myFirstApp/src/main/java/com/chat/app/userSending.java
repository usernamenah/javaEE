//package com.chat.app;
//





package com.chat.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
<<<<<<< HEAD
import java.sql.Connection;
import java.sql.PreparedStatement;
=======
import jakarta.servlet.ServletContext;
>>>>>>> 1b605eb57b74b631b85a0da2b50b5f66af4f67b2

@WebServlet("/userSending")
public class userSending extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Get parameters from index.html
        String user = "Sujith";
        String msg = request.getParameter("message");

        // 2. Use JDBC to save to the database
        // The table columns must match your SQL script: username, message
        String sql = "INSERT INTO messages (username, message) VALUES (?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user);
            pstmt.setString(2, msg);
            
            // Execute the insert
            pstmt.executeUpdate();
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. Redirect to the viewer to see the message
        response.sendRedirect("userReceiver");
    }

<<<<<<< HEAD
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
=======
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

>>>>>>> 1b605eb57b74b631b85a0da2b50b5f66af4f67b2
}






//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
///**
// * Servlet implementation class userSending
// */
//@WebServlet("/userSending")
//public class userSending extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//       
//    /**
//     * @see HttpServlet#HttpServlet()
//     */
//    public userSending() {
//        super();
//        // TODO Auto-generated constructor stub
//    }
//
//	/**
//	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
////		response.getWriter().append("Served at: ").append(request.getContextPath());
////		String user = request.getParameter("username");
//		
//		
//		
//		
//		//==> message in the request.getParameter("") its the name in htmlfor the text area
//		String user = "Sujith" ;
//	    String msg = request.getParameter("message");
//	    String chatEntry = user + ": " + msg;
//	    
//	    
//	    
//	    //==> this is creating a global 
//	    jakarta.servlet.ServletContext context = getServletContext();
//	    
//	    
//	    
//	    
//	    java.util.List<String> messages = (java.util.List<String>) context.getAttribute("chatList");
//	    if (messages == null) {
//	        messages = new java.util.ArrayList<>();
//	    }
//	    
//	    
//	    messages.add(chatEntry);
//	    context.setAttribute("chatList", messages);
//	    
//	    response.sendRedirect("userReceiver");
//	}
//
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		doGet(request, response);
//	}
//
//}
