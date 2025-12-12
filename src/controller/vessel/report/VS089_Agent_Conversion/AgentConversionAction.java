package controller.vessel.report.VS089_Agent_Conversion;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
public class AgentConversionAction  extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    
	/* Achintya Start - 26082013 
	 * Type of Change: Page Name Altered
	 * Reason for Change: As per Menu Name */
//	private static final String REPORT_PAGE_NAME = "Vessel.Vessel Registration.Agent Conversion for a Period";
//	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Bill and Payment.Berthwise Vessels Handle"; // commentted by subhajit
	/* Achintya End - 26082013 */
	//Subhajit
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Vessel Performance.Agent Conversion for a Period";	
	//subhajit
	public AgentConversionAction()  // Default Constructor
	{
		super();		
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		10-MAY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {		
						
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		10-MAY-2013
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
	* Date of Creation:		10-MAY-2013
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
	* Date of Creation:		10-MAY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 
		request.getSession().setAttribute("param", zoneID);
		 
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}

}



