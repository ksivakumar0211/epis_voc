package controller.railwayOperation.report.RL05;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.report.RL05.IGateInOutPassRailwayWagonsReportSBeanGeneric;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakeEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GateOutInPassRailwayWagonsReportAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	IGateInOutPassRailwayWagonsReportSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> gateInOutDesc;

	private static final String REPORT_PAGE_NAME = "Reports.Railway Operation.Transactional.Gate Out/In Pass for Railway Wagons";
	
	public GateOutInPassRailwayWagonsReportAction()  // Default Constructor
	{
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		19-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		gateInOutDesc = new ArrayList<CntCombo>();
		
		gateInOutDesc.add(new CntCombo("I", "IN"));
		gateInOutDesc.add(new CntCombo("O", "OUT"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		19-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IGateInOutPassRailwayWagonsReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GateInOutPassRailwayWagonsReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGateInOutPassRailwayWagonsReportSBeanGeneric) obj;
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
	
	public ArrayList<CntCombo> getGateInOutDesc() {
		return gateInOutDesc;
	}

	public void setGateInOutDesc(ArrayList<CntCombo> gateInOutDesc) {
		this.gateInOutDesc = gateInOutDesc;
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		19-DEC-2012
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
	* Method Name:			lookupAgent
	* Date of Creation:		19-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateAgentLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupRakeNo
	* Date of Creation:		19-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the RakeNo lookup table.
	*
	********************************************************************/
	
	public String lookupRakeNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateRakeNoLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GatePassRakeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
}

