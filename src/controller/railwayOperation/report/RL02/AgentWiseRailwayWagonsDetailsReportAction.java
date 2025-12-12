package controller.railwayOperation.report.RL02;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.report.RL02.IAgentWiseRailwayWagonsDetailsReportSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AgentWiseRailwayWagonsDetailsReportAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IAgentWiseRailwayWagonsDetailsReportSBeanGeneric objLocalRemote = null;
		
	private static final String REPORT_PAGE_NAME = "Reports.Railway Operation.Transactional.Agent Wise Railway Wagons Details";
	
	public AgentWiseRailwayWagonsDetailsReportAction()  // Default Constructor
	{
		super();		
		objLocalRemote = getSBean();
	}
	
		
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAgentWiseRailwayWagonsDetailsReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AgentWiseRailwayWagonsDetailsReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAgentWiseRailwayWagonsDetailsReportSBeanGeneric) obj;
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

		
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		17-DEC-2012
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
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Employee lookup table.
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
}
