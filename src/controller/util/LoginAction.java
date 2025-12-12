package controller.util;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.IUserSBeanGeneric;
import model.systemAdministration.master.user.UserDetailZoneEBean;
import model.systemAdministration.master.user.UserEBean;
import model.util.SessionInfo;

public class LoginAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;	
	
	
	public String logOut(HttpServletRequest request,
			HttpServletResponse response,Object ob) throws Exception {
		
		System.out.println("LOGOUT REQUEST X**********************");

		
		try{
			request.getSession().invalidate();
			}catch(Exception e)
			{
				e.printStackTrace();
			}
			request.getSession().setAttribute("sessionInfo", null);
			return "logout_voc";
	}
	

	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		
		
		String zoneId= request.getParameter("newlySelectedPortCode");
		if(zoneId!=null){
			model.util.SessionInfo sesInfo = 
					(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
			UserEBean usrInfo =sesInfo.getUserInfo(); 
			for(UserDetailZoneEBean uzone:usrInfo.getUserDetailZones()){
				if(uzone.getZone_id().equals(zoneId)){
					usrInfo.setSelectedZoneID(uzone.getZone_id());
					usrInfo.setSelectedZoneName(uzone.getZoneDesc());
				}
			}
			System.out.println("home.......");
			return "home";
		}

		
		String isLogOutAction = request.getParameter("isLogOutAction");

		if (isLogOutAction != null && isLogOutAction.equals("T")) {
			try{
			request.getSession().invalidate();
			}catch(Exception e)
			{
				e.printStackTrace();
			}
			request.getSession().setAttribute("sessionInfo", null);
			request.getSession().setAttribute("logOutAction", "LO");
			return INPUT;
		}

		request.getSession().setAttribute("logOutAction", null);// ///
		String ss = (String) request.getSession()
				.getAttribute("isLoginSuccess");

		if (ss != null && ss.equals("T")) {
			request.getSession().setAttribute("isLoginSuccess", null);
			return INPUT;
		}
		String usrName = request.getParameter("username");
		String password = request.getParameter("password");
		if (usrName != null && password != null) {
			
			SessionInfo sesInfo = new SessionInfo();
			
			UserEBean usrEBean = new UserEBean();
			
			Object obj = ControllerUtil.getGenericSessionBean("UserSBean");
			IUserSBeanGeneric objLocalRemote = (IUserSBeanGeneric) obj;
			usrEBean.setLogin_id(usrName);

			UserEBean ret = (UserEBean) objLocalRemote.getByLoginID(usrEBean);
			
			if(ret==null){
				request.getSession().setAttribute("isLoginSuccess", "F");
				ControllerUtil.setAjaxReturnData(request,response, "ERROR:User Does Not Exists");
				return "ajaxReturn";
			}
			

			// Check Client By IP Address
			String client_ip = request.getHeader("x-forwarded-for");
			if(client_ip==null)client_ip = request.getHeader("CLIENTIP");
			if(client_ip==null)client_ip=request.getRemoteAddr();
			String[] ipcls = "127.0.0.1,192.168.,10.12.,10.1.".split(",");
			boolean extip = true;
			for(String cl: ipcls)if(client_ip.startsWith(cl))extip = false;
			System.out.println("Login ID: "+usrName+", Client IP:"+client_ip+", User Type:"+ret.getExt_int_flag()+", Is External:" + Boolean.toString(extip).toUpperCase());
			
			if(ret.getExt_int_flag().equals("I") && extip==true){
				request.getSession().setAttribute("isLoginSuccess", "F");
				ControllerUtil.setAjaxReturnData(request,response, "ERROR:Internal User Not Allowed From Internet");
				return "ajaxReturn";
			}
				
				
					
			
			System.out.println("Zone Size....."+ret.getUserDetailZones().size());
			
			/* Get Encrypted Password of given Password - Start */
			password = (String)objLocalRemote.generateEncryptedPassword(password);
			/* Get Encrypted Password of given Password - End */
			
			if (ret != null && ret.getLogin_password().equals(password)) {

				request.getSession().setAttribute("isLoginSuccess", "T");

				request.getSession().setAttribute("LOGINID_EQUALS_PASSWORD","false");
				if(((String)objLocalRemote.generateEncryptedPassword(ret.getLogin_id())).equals(password))
				{
					System.out.println("Login Password and Login ID is same...");
					request.getSession().setAttribute("LOGINID_EQUALS_PASSWORD","true");
				}	
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> al = (ArrayList<Object>) objLocalRemote
						.getAccessPKs(ret.getUser_id());
				sesInfo.setAccessList(al);

				ret.setLastLoginDate(new Date());
				sesInfo.setUserInfo(ret);
				request.getSession().setAttribute("sessionInfo", sesInfo);
				return SUCCESS;

			} else {
				request.getSession().setAttribute("isLoginSuccess", "F");
				ControllerUtil.setAjaxReturnData(request,response, "ERROR:Password Does Not Match");
				return "ajaxReturn";
				//return LOGIN;
			}
		} else {
			request.getSession().setAttribute("isLoginSuccess", "F");
			return LOGIN;
		}

	}

	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	public String getLog(HttpServletRequest request,
			HttpServletResponse response,Object ob) throws Exception {
	
		String path = request.getParameter("PATH");
		int lines =  Integer.parseInt(request.getParameter("LINES"));
		String str = MessageUtil.TAIL(new java.io.File(path), lines);
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,  str);
	}
	
	
}
