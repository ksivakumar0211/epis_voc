package controller.portOperation.reports.po23g;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PO23gAction extends CommonActionHandler  {
	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME_BER = "Port Operation.Reports.Berth Wise Tonnage Handled";
	private static final String REPORT_PAGE_NAME_CHA = "Port Operation.Reports.CH Agent Wise Tonnage Handled";
	private static final String REPORT_PAGE_NAME_CAR = "Port Operation.Reports.Cargo Wise Tonnage Handled";
	private static final String REPORT_PAGE_NAME_OPR = "Port Operation.Reports.Operator Wise Tonnage Handled";
	private static final String REPORT_PAGE_NAME_STV = "Port Operation.Reports.Strvedore Agent Wise Tonnage Handled";
	public PO23gAction()  // No Argument Constructor of The Class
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
       
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME_STV);
		
		return "report";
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
