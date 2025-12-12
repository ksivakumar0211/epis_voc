/*********************************************************************
*
* File  Name:				StatementForCoastalVesselStatusRptAction.java 
* Date of Creation:		    14-AUG-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Statement for Coastal Vessel Status" Report Page's request 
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
package controller.vessel.report.VS255StatementForCoastalVesselStatus;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.report.VS255StatementForCoastalVesselStatus.IVS255SBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class StatementForCoastalVesselStatusRptAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	IVS255SBeanGeneric objLocalRemote = null;
	
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Bill and Payment.Statement for Coastal Vessel Status";
	
	public StatementForCoastalVesselStatusRptAction()  // Default Constructor
	{
		super();		
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		14-AUG-2013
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
	* Date of Creation:		14-AUG-2013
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
	* Method Name:			getSBean
	* Date of Creation:		14-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IVS116SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVS255SBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VS255SBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVS255SBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVessel
	* Date of Creation:		14-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Vessel lookup table.
	*
	********************************************************************/
	
	public String lookupVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVesselLookup(zoneFiltr);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		14-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		System.out.println("\nReport Name:GENERAL ABSTRACT\nReport ID:VS255_StatementForCoastalVesselStatus\nReport Desig:StatementForCoastalVesselStatus.rptdesign");		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}
}//End of StatementForCoastalVesselStatusRptAction Class.	




