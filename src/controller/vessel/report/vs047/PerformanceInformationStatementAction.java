package controller.vessel.report.vs047;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.transaction.containerGateIn.ContainerVesselInfoEBean;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.report.vs047.IPerformanceInformationStatementSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PerformanceInformationStatementAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Vessel.Report.Vessel Performance.Performance Information Statement 'A'";
	IPerformanceInformationStatementSBeanGeneric objLocalRemote = null;
	public PerformanceInformationStatementAction()  // No Argument Constructor of The Class
	{
		super();
		objLocalRemote = getSBean();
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
	
	private IPerformanceInformationStatementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PersormanceInformationStatementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPerformanceInformationStatementSBeanGeneric) obj;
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
	
	public String lookupVesselNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//String paramLists = (String) request.getParameter("paramLists");
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupVesselNo(null);

		if (ret != null)
			try {
				//ControllerUtil.setLookupResult(request, response, ret, ContainerVesselInfoEBean.class.getName());
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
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
}
