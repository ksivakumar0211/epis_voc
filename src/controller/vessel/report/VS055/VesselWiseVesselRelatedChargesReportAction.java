package controller.vessel.report.VS055;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.vessel.report.vs055.IVS055SBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselWiseVesselRelatedChargesReportAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	/* Achintya Start - 12082013 
	 * Page Name Altered as per New Menu name*/
	/*private static final String REPORT_PAGE_NAME = "Vessel.Report.Vessel Wise Vessel Related Charges Report";*/
	private static final String REPORT_PAGE_NAME = "Vessel.Report.Agentwise Vesselwise Related Charges Report";
	/* Achintya End - 12082013 */
	/* Achintya Start - 12082013 
	 * Reason For change: To Add Agent LOV in Report Page.*/
	IVS055SBeanGeneric objLocalRemote = null;
	/* Achintya End - 12082013 */
	
	public VesselWiseVesselRelatedChargesReportAction()  // No Argument Constructor of The Class
	{
		super();
		/* Achintya Start - 12082013 
		 * Reason For change: To Add Agent LOV in Report Page.*/
		objLocalRemote = getSBean();
		/* Achintya End - 12082013 */
	}
	

	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		10-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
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
	
	/* Achintya Start - 12082013
	 * Type of change: Add Agent LOV in Corresponding LOV Page. */
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPageSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVS055SBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VS055SBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVS055SBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Module lookup table.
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
	/* Achintya End - 12082013 */
}
