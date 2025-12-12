package controller.systemAdministration.transaction.accessControl;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.report.ch023.ICH023SBeanGeneric;
import model.systemAdministration.master.user.UserEBean;
import model.systemAdministration.transaction.accessControl.IAccessControlSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AccessControlAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IAccessControlSBeanGeneric objLocalRemote = null;
	
	
	private static final String REPORT_PAGE_NAME = "Reports.User Specific Access Control";
	
	public AccessControlAction()  // Default Constructor
	{
		super();		
		objLocalRemote = getSBean();
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH023SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAccessControlSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AccessControlSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAccessControlSBeanGeneric) obj;
	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}


	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		07-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}
	

	/*********************************************************************
	*
	* Method Name:			lookupUSER
	* Date of Creation:		
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked" })
	public String lookupUSER(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
	//	String params=request.getParameter("paramLists");
		
	/*	StringTokenizer paramsValues = new StringTokenizer(params, ",");
		String[] pkValArry = new String[paramsValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (paramsValues.hasMoreTokens())
			pkValArry[i++] = paramsValues.nextToken();
		}
		
		Object paramArray[]={pkValArry[0],pkValArry[1]};*/
		ArrayList<UserEBean> ret = (ArrayList<UserEBean>)objLocalRemote.lookupUSER(null);
		//ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.lookupUSER(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UserEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
}

