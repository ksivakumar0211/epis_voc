package controller.util;
import java.io.IOException;
import java.lang.reflect.Method;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DataService
 */
@WebServlet("/DataService")
public class DataService extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DataService() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		loadData(request, response);
	}
	
	private void loadData(HttpServletRequest request, HttpServletResponse response){
		try {
			 
			Object dao = Class.forName(request.getParameter("ClassName")).newInstance();
			Method m = dao.getClass().getMethod(request.getParameter("MethodName"), HttpServletRequest.class);
			String result = (String)m.invoke(dao, (Object)request);
			response.setContentType("text/plain");
			response.getOutputStream().print(result);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
