/*********************************************************************
*
* File  Name:				ReportVS108Action.java 
* Date of Creation:		    07-AUG-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Vessel wise/Agent wise Pre Berthing Detention" Report Page's request 
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package controller.vessel.report.reportVS108;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ReportVS108Action extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Vessel Performance.Vesselwise/Agent wise Pre berthing detention";
	
	public ReportVS108Action()  // Default Constructor
	{
		super();		
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		07-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		07-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		07-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		System.out.println("\nReport Name:Vesselwise/Agent wise Pre berthing detention\nReport ID:VS108\nReport Desig:RPT_VS108.rptdesign");
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}
}//End of ReportVS108Action Class.
