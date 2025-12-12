package controller.vessel.report.vs048;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CFSNotBilledAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	/* Achintya Start - 09092013
	 * Type of Change: Block the following code and re-write it with appropriate one.
	 * Reason for change: Alter the Page Name as per Menu. */
//	private static final String REPORT_PAGE_NAME = "Vessel.Report.CFS Not Billed For Marine Charges Report";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Bill and Payment.CFS Not Billed For Marine Charges Report";
	/* Achintya End - 09092013*/
	
	public CFSNotBilledAction()  // No Argument Constructor of The Class
	{
		super();
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		07-DECEMBER-2012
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
