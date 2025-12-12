package controller.vessel.report.VS088_Voyage_Conversion;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VoyageConversionAction extends CommonActionHandler  {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*private ArrayList<CntCombo> BerthTypeDesc;
	
	public ArrayList<CntCombo> getBerthTypeDesc() {
		return BerthTypeDesc;
	}*/

	/* Achintya Start - 29082013 
	 * Type of Change: Block the following code and re-write it.
	 * Reason for Change: Page Name Corrected as per Menu. */
//	private static final String REPORT_PAGE_NAME = "Vessel.Vessel Registration.Vessel Registered For a Period";
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Vessel Performance.Voyage Conversion for a Period";
	/* Achintya End - 29082013 */
	
	
	public VoyageConversionAction()  // Default Constructor
	{
		super();		
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-MAY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {		
		/*BerthTypeDesc = new ArrayList<CntCombo>();
		
	
		BerthTypeDesc.add(new CntCombo("Normal", "Normal"));
		BerthTypeDesc.add(new CntCombo("Priority", "Priority"));
		BerthTypeDesc.add(new CntCombo("Ousting Priority", "Ousting Priority"));*/
				
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		07-MAY-2013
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
	* Date of Creation:		07-MAY-2013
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
	* Date of Creation:		07-MAY-2013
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



