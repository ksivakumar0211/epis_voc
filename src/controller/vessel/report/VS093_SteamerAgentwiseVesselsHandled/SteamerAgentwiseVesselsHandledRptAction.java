package controller.vessel.report.VS093_SteamerAgentwiseVesselsHandled;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.util.SessionInfo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class SteamerAgentwiseVesselsHandledRptAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    
	private static final String REPORT_PAGE_NAME = "Vessel.Vessel Performance.Steamer Agentwise Vessels handled";
	
	public SteamerAgentwiseVesselsHandledRptAction()  // Default Constructor
	{
		super();		
	}
	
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
