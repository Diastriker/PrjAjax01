package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import member.MemberDao;
import member.MemberVo;

@WebServlet("/user")
public class GetTUser extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//request
		request.setCharacterEncoding("utf-8");
		String      userid  =  request.getParameter("userid");
		System.out.println(userid + "ㅇㅇㅇㅇ;;;;;;;;;;");
		MemberDao   mDao    =  new MemberDao();
		MemberVo    member  =  mDao.getUser(userid);
		String      json    =  member.toJSON();
		
		//response
		response.setContentType("application/json;charset=utf-8");
		PrintWriter out  = response.getWriter();
		out.print(json);
		out.flush();		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}





