package controller.portOperation.reports.po023;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PO023Action extends CommonActionHandler  {
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME_BER = "Port Operation.Reports.Berth Wise Tonnage Handled";
	private static final String REPORT_PAGE_NAME_CHA = "Port Operation.Reports.CH Agent Wise Tonnage Handled";
	private static final String REPORT_PAGE_NAME_CAR = "Port Operation.Reports.Cargo Wise Tonnage Handled";
	private static final String REPORT_PAGE_NAME_OPR = "Port Operation.Reports.Operator Wise Tonnage Handled";
	
	public PO023Action()  // No Argument Constructor of The Class
	{
		super();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-April-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String param=(String)request.getParameter("param");
		if(param!=null){
			request.getSession().setAttribute("PARAM1", param);
		}
		
		if(param.equalsIgnoreCase("BER"))
			ControllerUtil.setPageName(request, REPORT_PAGE_NAME_BER);
		else if(param.equalsIgnoreCase("CHA"))
			ControllerUtil.setPageName(request, REPORT_PAGE_NAME_CHA);
		else if(param.equalsIgnoreCase("CAR"))
			ControllerUtil.setPageName(request, REPORT_PAGE_NAME_CAR);
		else if(param.equalsIgnoreCase("OPR"))
			ControllerUtil.setPageName(request, REPORT_PAGE_NAME_OPR);
		
		return "reportPO023";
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
}
