package controller.portOperation.reports.PO504;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PO504NewAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME1 = "General.Reports.Weekly Report–Shipping Position–Under Proforma 100";
	private static final String REPORT_PAGE_NAME = "General.Reports.Weekly Report - Shipping Position - Under Proforma 100";
	
	public PO504NewAction()  // No Argument Constructor of The Class
	{
		super();	
		
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		System.out.println("AAA");
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "reportNew";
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
