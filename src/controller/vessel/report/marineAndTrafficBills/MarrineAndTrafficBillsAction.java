package controller.vessel.report.marineAndTrafficBills;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class MarrineAndTrafficBillsAction extends CommonActionHandler{
private static final long serialVersionUID = 1L;
	
	/* Achintya Start - 26082013 
	 * Type of Change: Page Name Altered
	 * Reason for Change: As per Menu Name */
//	private static final String REPORT_PAGE_NAME = "Vessel.Reports.Marine & Traffic Bills";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Bill and Payment.Bill for a period";
	/* Achintya End - 26082013 */
	
	public MarrineAndTrafficBillsAction()  // No Argument Constructor of The Class
	{
		super();
	}
	
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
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
