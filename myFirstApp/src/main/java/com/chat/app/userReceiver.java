//package com.chat.app;
//





package com.chat.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@WebServlet("/userReceiver")
public class userReceiver extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Chat Feed</title></head>");
        out.println("<body style='font-family: Arial; padding: 20px;'>");
        out.println("<h2>Live Chat History</h2><hr>");

        // 1. Connect and Fetch Data
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT username, message, created_at FROM messages ORDER BY id DESC";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // 2. Loop through the results
            while (rs.next()) {
                String name = rs.getString("username");
                String message = rs.getString("message");
                String time = rs.getString("created_at");

                out.println("<p>[" + time + "] <b>" + name + ":</b> " + message + "</p>");
            }
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error fetching messages: " + e.getMessage() + "</p>");
            e.printStackTrace();
        }

        out.println("<br><a href='index.html'>Send a new message</a>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}






//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
///**
// * Servlet implementation class userReceiver
// */
//@WebServlet("/userReceiver")
//public class userReceiver extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//       
//    /**
//     * @see HttpServlet#HttpServlet()
//     */
//    public userReceiver() {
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
//		
//		response.setContentType("text/html");
//	    java.io.PrintWriter out = response.getWriter();
//	    
//	    
//	    
//	    
//	    
//	    java.util.List<String> messages = (java.util.List<String>) getServletContext().getAttribute("chatList");
//
//	    out.println("<html><body><h2> kindha choodu untadhi..! </h2>");
//	    
//	    
//	    
//	    
//	    
//	    
//	    if (messages != null && !messages.isEmpty()) {
//	        for (String m : messages) {
//	            out.println("<p style='border-bottom: 1px solid #ccc;'>" + m + "</p>");
//	        }
//	    } else {
//	        out.println("<p>No messages yet! Be the first to type.</p>");
//	    }
//	    
//	    
//	    
//	    
//	   
//	    out.println("</body></html>");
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
