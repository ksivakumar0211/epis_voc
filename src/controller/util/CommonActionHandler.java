package controller.util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.systemAdministration.master.user.UserEBean;

import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.ServletResponseAware;

import com.opensymphony.xwork2.ActionSupport;


public abstract class CommonActionHandler extends ActionSupport implements
		ServletRequestAware, ServletResponseAware {

	private static final long serialVersionUID = 1L;
	private HttpServletRequest request;
	private HttpServletResponse response;
	
	private static ArrayList<String[]> listOfallUsersInTheSystem=new ArrayList<String[]>();
	
	protected void addOrReplaceUserInThe_ListOfallUsersInTheSystem(String userId,HttpServletRequest request){
		
		if(listOfallUsersInTheSystem!=null && listOfallUsersInTheSystem.size()==0){
			
			String[] s = new String[]{userId,request.getSession().getId()};
			listOfallUsersInTheSystem.add(s);
		}else{
			String[] s =null;
			for(int i=0;i<listOfallUsersInTheSystem.size();i++){
				s = (String[])listOfallUsersInTheSystem.get(i);
				if(s[0].equals(userId)){
					listOfallUsersInTheSystem.set(i,new String[]{userId,request.getSession().getId()});
					break;
				}
			}
		}
		
	}
	
	/**
	 * return true if given user found in the list with new Session Id
	 * @param userId
	 * @param request
	 * @return
	 */
	protected boolean findUserWithNewSessionIdThe_ListOfallUsersInTheSystem(){
		
		
		model.util.SessionInfo sesInfo = controller.util.ControllerUtil.getSessionInfo(request);
		if(sesInfo!=null){
//			model.sa.user.UserEBean1 usrInfo =sesInfo.getUserInfo();
		
			UserEBean usrInfo = sesInfo.getUserInfo(); 
			if(listOfallUsersInTheSystem!=null && listOfallUsersInTheSystem.size()==0){
				return false;
			}else{
				String[] s =null;
				for(int i=0;i<listOfallUsersInTheSystem.size();i++){
					s = (String[])listOfallUsersInTheSystem.get(i);
					if(s[0].equals(usrInfo.getUser_id()) && (!  s[1].equals(request.getSession().getId()))){
						request.getSession().invalidate();
						return true;
					}
				}
			}
		}
		
		return false;
	}

	public abstract String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception;

	public abstract Object formValidate(HttpServletRequest request,
			HttpServletResponse response,Object atn);

	public String execute() throws Exception {
		
		System.out.println("IN COMMON ACTION HANDLER..");
		
		String task = "";
		
		 String  rawSAMLResponseString =(String)request.getSession().getAttribute("_SAMLResponse");
		 String  relayStateString      =(String)request.getAttribute("_RelayState");
		
		 String XsamlRes= request.getParameter("SAMLResponse");
		 String XsamlRelay= request.getParameter("RelayState");
		 
		 rawSAMLResponseString=XsamlRes;
		 relayStateString=XsamlRelay;
		 
		 if(rawSAMLResponseString==null)
			task=(String) request.getParameter("task");
		 else
			task=relayStateString;

		
		boolean oldUser = findUserWithNewSessionIdThe_ListOfallUsersInTheSystem();
		if(oldUser){
			
			return "logout_voc_global";
		}
		
		Object sessInfo=ControllerUtil.getSessionInfo(request);
		
		
//		String taskFromWelcomePage = (String) request.getParameter("task");
//		String taskFromWelcomePage = task;
//		if(RelayStateIgnore==null && sessInfo==null && taskFromWelcomePage!=null && !(taskFromWelcomePage.equalsIgnoreCase("numAuthReq"))&& !(taskFromWelcomePage.equalsIgnoreCase("numAuthRet")))
//		if(sessInfo==null && task!=null && !(task.equalsIgnoreCase("numAuthReq"))&& !(task.equalsIgnoreCase("numAuthRet"))&& !(task.equalsIgnoreCase("numAuthReqSimulstor"))&& !(task.equalsIgnoreCase("numAuthRetSimulator")))  
//			return "logout_ps_global";
		
		if(sessInfo==null && task!=null)  
			return "logout_voc_global";
		
		if(!"controller.util.LoginAction".equals(this.getClass().getName())){
			Object ob = request.getSession().getAttribute("sessionInfo");
			if(ob==null){
				request.getSession().setAttribute("sessionInfo", null);
				request.getSession().setAttribute("logOutAction", "SO");
				return "sessionOut";
			}			
		}
		

		// ************************************************************************************************************		
		// *****************************************     FOR ROOT SEARCH : START *********************************************  
		// ************************************************************************************************************
		
		
		if(request.getParameter("_sys_root_search_performed")!=null && request.getParameter("_sys_root_search_performed").equals("Y")){
			
			Enumeration  enm = (Enumeration)request.getParameterNames();
			String rootSearchString="";
			while(enm.hasMoreElements()){
				String s = (String)enm.nextElement();
				if(s!=null && !s.equals("task")&& !s.equals("_sys_root_search_performed")){
					request.getSession().setAttribute(s,request.getParameter(s));
					System.out.println("ALL REQ PARAMETER="+s+"="+request.getParameter(s));
				}
			
			}
			
			request.getSession().setAttribute("_sys_root_search_performed", "Y");
		}
		
		// ************************************************************************************************************		
		// *****************************************     FOR ROOT SEARCH : END *********************************************  
		// ************************************************************************************************************
		
		
		
// ************************************************************************************************************		
// *****************************************     FOR SEARCH : START *********************************************  
// ************************************************************************************************************

		String ss = (String)request.getSession().getAttribute("Name");
		//String ss = (String)request.getAttribute("Name");
		request.getSession().setAttribute("Name",null);
		
		String gridSearchTask = (String) request.getParameter("_sys_grid_search_task");
		String gridSearchCondval = (String) request.getParameter("_sys_grid_search_cond_val");
		String gridSearchPageLabel = (String) request.getParameter("_sys_grid_search_page_label");
		
		
		if(gridSearchTask != null && gridSearchTask.equals("_sYS_PerformSearch")){
			
			_sYS_PerformSearch(gridSearchCondval);
			ControllerUtil.setPageName(request,gridSearchPageLabel);
			return (String)request.getSession().getAttribute("_SYS_PAGE_FORWARD_NAME");
		}else if(gridSearchTask != null && gridSearchTask.equals("_sYS_RemoveSearch")){
			_sYS_RemoveSearch();
			ControllerUtil.setPageName(request,gridSearchPageLabel);
			return (String)request.getSession().getAttribute("_SYS_PAGE_FORWARD_NAME");
		}
		
// ************************************************************************************************************		
// *****************************************     FOR SEARCH : END *********************************************  
// ************************************************************************************************************
		
		//String task = (String) request.getParameter("task");
		
		
		String output = "";
		if (task != null && task.length() > 0) {
			
			// ******************************************************************
			// *************** AB BLOCKED: START ** OLD IMPLEMENTATION *****************
			// ******************************************************************
			/*
			try {
				CommonActionHandler cah = null;
				Class cls = Class.forName(this.getClass().getName());
				cah = (CommonActionHandler) cls.newInstance();
				Object[] input = { request, response, this };
				Class[] parmtypes = new Class[] { HttpServletRequest.class,
						HttpServletResponse.class, Object.class };
				
				Method meth = cls.getMethod("formValidate", parmtypes);
				Object outputValidate = meth.invoke(cah, input);
				if(outputValidate==null){
					meth = cls.getMethod(task, parmtypes);
					output = (String) meth.invoke(cah, input);
				}else{
					setFieldErrors((Map)( (Object[])outputValidate  )[1]);
					return (String)( (Object[])outputValidate  )[0]; 
				}

			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			} catch (SecurityException e) {
				e.printStackTrace();
			} catch (NoSuchMethodException e) {
				e.printStackTrace();
			} catch (IllegalArgumentException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				e.printStackTrace();
			}
			*/
			// ******************************************************************
			// *************** AB BLOCKED:END ** OLD IMPLEMENTATION *****************
			// ******************************************************************
			
			// ******************************************************************
			// *************** AB NEW IMPLEMENTATION : START ************************
			// ******************************************************************
			try {
				CommonActionHandler cah = null;
				Object[] input = { request, response, this };
				Class[] parmtypes = new Class[] { HttpServletRequest.class,
						HttpServletResponse.class, Object.class };
				
				Method meth = this.getClass().getMethod("formValidate", parmtypes);
				Object outputValidate = meth.invoke(this, input);
				if(outputValidate==null){
					meth = this.getClass().getMethod(task, parmtypes);
					output = (String) meth.invoke(this, input);
				}else{
					setFieldErrors((Map)( (Object[])outputValidate  )[1]);
					return (String)( (Object[])outputValidate  )[0]; 
				}
			} catch (SecurityException e) {
				e.printStackTrace();
			} catch (NoSuchMethodException e) {
				e.printStackTrace();
			} catch (IllegalArgumentException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				e.printStackTrace();
			}
			// ******************************************************************
			// *************** AB NEW IMPLEMENTATION : END **************************
			// ******************************************************************
			
			
			
			return output;
		} else {
			return execute(request, response);
		}
	}

	public void validate() {

	}
	
	protected String _sYS_PerformSearch(String gridSearchCondVal)throws Exception {// SEARCH
		
		Object ob = request.getSession().getAttribute("SYS_SHOW_PAGE_GRID_DATA_SEARCH_ORIGINAL");
		StringTokenizer gridSearchCondValTkn = new StringTokenizer(gridSearchCondVal, ",");
		if(gridSearchCondValTkn.countTokens()<=2){
			request.setAttribute("showPageGridData",ob);
			return null;
		}
		
		String fldName= gridSearchCondValTkn.nextToken();
		String fldVal= gridSearchCondValTkn.nextToken();
		String condType= gridSearchCondValTkn.nextToken();
		
		ArrayList hashtableArrLst = (ArrayList)ob;
		ArrayList filteredArrLst = new ArrayList();
		
		if(condType!=null && condType.equals("s")){
			for(int i=0;hashtableArrLst!=null && i<hashtableArrLst.size();i++){
				
				Hashtable ht = (Hashtable)hashtableArrLst.get(i);
	            String val = (String)ht.get(fldName);

	            if(val!=null && val.toUpperCase().startsWith(fldVal.toUpperCase())){            		
	            	filteredArrLst.add(ht);
	            }
			}
		}else if(condType!=null && condType.equals("i")){
			for(int i=0;i<hashtableArrLst.size();i++){
				
				Hashtable ht = (Hashtable)hashtableArrLst.get(i);
	            String val = (String)ht.get(fldName);

	            if(val!=null && val.toUpperCase().indexOf(fldVal.toUpperCase())>=0){            		
	            	filteredArrLst.add(ht);
	            }
			}
		}
		
		
		request.setAttribute("showPageGridData", filteredArrLst);
		request.setAttribute("_sys_grid_search_optn_key",fldName);
		request.setAttribute("_sys_grid_search_optn_val",fldVal);
		request.setAttribute("_sys_grid_search_cond_type",condType);

		return null;
	}
	protected String _sYS_RemoveSearch()throws Exception {// SEARCH
		
		Object ob = request.getSession().getAttribute("SYS_SHOW_PAGE_GRID_DATA_SEARCH_ORIGINAL");
		request.setAttribute("showPageGridData", ob);
		
		return null;
	}

	public void setServletRequest(HttpServletRequest request) {
		this.request = request;
	}

	public HttpServletRequest getServletRequest() {
		return request;
	}

	public void setServletResponse(HttpServletResponse response) {
		this.response = response;
	}

	public HttpServletResponse getServletResponse() {
		return response;
	}
}
