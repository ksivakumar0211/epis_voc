package controller.vessel.report.VS100_AnalysisOfIncomeDetails;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AnalysisOfIncomeDetailsRptAction extends CommonActionHandler {
	private static final long serialVersionUID = 1L;
	
	/* Achintya Start - 03092013 
	 * Type of Change: Block the following code and re-write it with appropriate one.
	 * Reason for Change: Alter the page name as per Menu. */
//	private static final String REPORT_PAGE_NAME = "Vessel.Report.Analysis of Income Details";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Bill and Payment.Analysis of Income Details";
	/* Achintya End - 03092013 */
	
	public AnalysisOfIncomeDetailsRptAction()  // No Argument Constructor of The Class
	{
		super();
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		15-May-2013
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

