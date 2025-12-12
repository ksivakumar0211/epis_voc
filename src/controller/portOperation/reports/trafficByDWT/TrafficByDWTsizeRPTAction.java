package controller.portOperation.reports.trafficByDWT;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class TrafficByDWTsizeRPTAction   extends CommonActionHandler{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* AKD Start - 20122013 
	 * Type of Change: Report Page Name Altered as per Current Menu.
	 * Reason for Change: This menu has been moved from 'CargoOperation>Transaction' to 'General>Statistical' as per assignment given by Subhabrata Da */
	
//	private static final String REPORT_PAGE_NAME = "Transaction.Reports.Traffic By DWT Size Report";
	private static final String REPORT_PAGE_NAME = "Reports.General.Statistical.36-Traffic By DWT Size Report";
	/* AKD End - 20122013 */
	
	public TrafficByDWTsizeRPTAction()  // Default Constructor
	{
		super();		
	}
	
		
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		14-MAY-2013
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
	* Date of Creation:		14-MAY-2013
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
	* Date of Creation:		14-MAY-2013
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

	

}