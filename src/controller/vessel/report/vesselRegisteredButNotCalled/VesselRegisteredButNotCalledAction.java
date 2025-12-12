package controller.vessel.report.vesselRegisteredButNotCalled;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselRegisteredButNotCalledAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	/* Achintya Start - 28082013 
	 * Type of Change: Block the following code and re-write it.
	 * Reason for Change: Page Name Corrected as per Menu. */
//	private static final String REPORT_PAGE_NAME = "Vessel.Report.Vessel Registered But Not Called";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Vessel Movement.Vessels not Called";
	/* Achintya End - 28082013 */
	
	
	
	public VesselRegisteredButNotCalledAction()  // No Argument Constructor of The Class
	{
		super();
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		19-NOV-2012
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
