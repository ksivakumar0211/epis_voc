/*********************************************************************
*
* File  Name:				PreBerthingDetentionRptAction.java 
* Date of Creation:		    13-MAY-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "PreBerthingDetention" Page's request 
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
package controller.vessel.report.VS091_PreBerthingDetention;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.master.detention.DetentionEBean;
import model.vessel.report.VS091_PreBerthingDetention.IPreBerthingDetentionRptSBeanGeneric;
import model.vessel.report.berthPlanReport.IBerthPlanReportSBeanGeneric;
import model.vessel.transaction.vesselAssessment.VesselAssessmentEBean;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class PreBerthingDetentionRptAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<CntCombo> ReasonDesc;
	
	public ArrayList<CntCombo> getReasonDesc() {
		return ReasonDesc;
	}

	private static final String REPORT_PAGE_NAME = "Vessel.Vessel Performance.Pre Berthing Detention";
	IPreBerthingDetentionRptSBeanGeneric objLocalRemote = null;
	
	public PreBerthingDetentionRptAction()  // Default Constructor
	{
		super();		
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPreBerthingDetentionRptSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PreBerthingDetentionRptSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPreBerthingDetentionRptSBeanGeneric) obj;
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
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}

	/*********************************************************************
	*
	* Method Name:			lookUpReasonDesc
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String lookUpReasonDesc(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
		//String param=null;
		//Object[] prm ={param,zoneFiltr};
		
		ArrayList ret = (ArrayList) objLocalRemote.lookupReasonDesc(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, DetentionEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	

}






	
	