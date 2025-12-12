/*********************************************************************
*
* File  Name:				CH023Action.java 
* Date of Creation:		    07-DEC-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process "Shore Data Sheet" Page's request 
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
package controller.chlp.report.ch023;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.master.location.LocationEBean;
import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.report.ch023.ICH023SBeanGeneric;
import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CH023Action extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	ICH023SBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo>shiftDesc;
	
	private static final String REPORT_PAGE_NAME = "Reports.CHD-Call Point Operation.Transactional.Shore Data Sheet";
	
	public CH023Action()  // Default Constructor
	{
		super();		
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
		
      public String populateDropDown() {
		
		shiftDesc = new ArrayList<CntCombo>();
				
		shiftDesc.add(new CntCombo("1", "I-SHIFT"));
		shiftDesc.add(new CntCombo("2", "II-SHIFT"));
		shiftDesc.add(new CntCombo("3", "III-SHIFT"));
		
		return null;
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH023SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICH023SBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CH023SBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICH023SBeanGeneric) obj;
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

	/*public ArrayList<CntCombo> getDayDesc() {
		return dayDesc;
	}

	public void setDayDesc(ArrayList<CntCombo> dayDesc) {
		this.dayDesc = dayDesc;
	}*/

	public ArrayList<CntCombo> getShiftDesc() {
		return shiftDesc;
	}

	public void setShiftDesc(ArrayList<CntCombo> shiftDesc) {
		this.shiftDesc = shiftDesc;
	}

	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		07-DEC-2012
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
	
	
//	/*********************************************************************
//	*
//	* Method Name:			lookupLocation
//	* Date of Creation:		07-DEC-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
//	* Outputs:				java.lang.String
//	* Purpose:				To display the Location lookup table.
//	*
//	********************************************************************/
//	
//	public String lookupLocation(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookup(null);
//
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		07-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Cargo lookup table.
	*
	********************************************************************/
	
//	public String lookupCargo(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateCargoLookup(null);
//
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
//	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		07-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
//	public String lookupAgent(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateAgentLookup(null);
//
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	/*********************************************************************
	*
	* Method Name:			lookupResourceIndent
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked" })
	public String lookupResourceIndent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		
		StringTokenizer paramsValues = new StringTokenizer(params, ",");
		String[] pkValArry = new String[paramsValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (paramsValues.hasMoreTokens())
			pkValArry[i++] = paramsValues.nextToken();
		}
		
		Object paramArray[]={pkValArry[0],pkValArry[1]};
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>)objLocalRemote.lookupResourceIndent(paramArray);
		//ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.lookupResourceIndent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPAgentIndentHeaderEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
}

