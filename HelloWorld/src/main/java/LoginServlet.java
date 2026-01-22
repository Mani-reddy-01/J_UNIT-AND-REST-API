import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	//	doGet(request, response);
		String name = request.getParameter("username");
		String pass= request.getParameter("password");
		
		
		
		if(name.equals("admin")&& pass.equals("admin123")) {
			response.getWriter().append("Login Success Full");
			response.getWriter().append(" Name: "+name+"  password : "+pass);
		}else {
			response.getWriter().append("Login Failed");		}
	}

}