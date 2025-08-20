package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/friends")
public class FriendList extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// 이름으로 검색하여 과목을 출력
	// /friends?name=강호동
	// JSP
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		
		//입력
		request.setCharacterEncoding("utf-8");
		String  name = request.getParameter("name");
		System.out.println(name);
		
		Map<String, String> map = new HashMap<>();
		map.put("강호동", "JSP");
		map.put("유재석", "Spring");
	    map.put("신동엽", "JAVA");
		map.put("서장훈", "자바스크립트");
		map.put("김연아", "HTML");
		map.put("아이유", "오라클");
			
		// 출력
		//String result = "<h2>" + name + "</h2>";
		String language = map.get(name);
		String fmt   = "{\r\n"
				+ "  \"name\"     : \"%s\",\r\n"
				+ "  \"language\" : \"%s\"\r\n"
				+ "}";
		String  result = String.format(fmt, name, language);
				
		// mime-type : text/html, application/xml, application/json
		//response.setContentType("text/html;charset=utf-8");
		response.setContentType("application/json;charset=utf-8");
		PrintWriter out = response.getWriter();
		out.append(result);
		out.flush();
		out.close();
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}







