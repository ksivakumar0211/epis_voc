package controller.vessel.report.vesselWaiting;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselWaitingAction  extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
			
	/* Achintya Start - 30082013 
	 * Type of Change: Block the following code and re-write it.
	 * Reason for Change: Page Name Corrected as per Menu. */
//	private static final String REPORT_PAGE_NAME = "Vessel.Reports.Vessel Waiting Report";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Vessel Movement.Vessel Waiting at Anchorage";
	/* Achintya Start - 30082013 */
	
	public VesselWaitingAction()  // No Argument Constructor of The Class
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
