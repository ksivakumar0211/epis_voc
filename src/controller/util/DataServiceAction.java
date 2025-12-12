package controller.util;

import java.lang.reflect.Method;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DataServiceAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		loadData(request, response);
		return "ajaxReturn";
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}

	private void loadData(HttpServletRequest request, HttpServletResponse response){
		try {
			Object dao = Class.forName(request.getParameter("ClassName")).newInstance();
			Method m = dao.getClass().getMethod(request.getParameter("MethodName"), HttpServletRequest.class);
			String result = (String)m.invoke(dao, (Object)request);
			request.setAttribute("AjaxData",result);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
