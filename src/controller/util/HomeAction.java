package controller.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.UserEBean;

public class HomeAction  extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	private static final String VOC_SITE = ClientProperties.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_URL);
		                                  //"http://localhost:8080/epis_voc";
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		String newPortCode= request.getParameter("newlySelectedPortCode");
		
		if(newPortCode!=null){
		
			model.util.SessionInfo sesInfo = 
				(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
//			model.sa.user.UserEBean1 usrInfo =sesInfo.getUserInfo();
			
			UserEBean usrInfo =sesInfo.getUserInfo(); 
			
//			java.util.ArrayList portList=usrInfo.getUserPorts();
//			for(int i=0;portList!=null && portList.size()>0&& i<portList.size();i++){
//			  String[] portArr=(String[])portList.get(i);
//			  if(portArr[0].equals(newPortCode)){
//				  usrInfo.setSelected_port_cd(portArr[0]);
//				  usrInfo.setSelected_manual_port_cd(portArr[1]);
//				  usrInfo.setSelected_port_name(portArr[2]);
//				  
//			  }
			}
			//request.getSession().setAttribute("_PORT_ID_CHANGED","Y");
//		}
		//response.sendRedirect(VOC_SITE);
		return "home_page";
		//return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {

		
		return null;
	}

}
