package controller.vessel.report.VS112_AgentWiseMarinePendingCharges;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.vessel.report.VS112_AgentWiseMarinePendingCharges.IAgentWiseMarinePendingChargesReportSBeanGeneric;


import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AgentWiseMarinePendingChargesReportAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	private static final String REPORT_PAGE_NAME = "Vessel.Report.Agent Wise Marine Pending Charges";
	IAgentWiseMarinePendingChargesReportSBeanGeneric objLocalRemote = null;
	public AgentWiseMarinePendingChargesReportAction()  // No Argument Constructor of The Class
	{
		super();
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
		
		private IAgentWiseMarinePendingChargesReportSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("AgentWiseMarinePendingChargesReportSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (IAgentWiseMarinePendingChargesReportSBeanGeneric) obj;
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
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupAgent(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CounterPaymentEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}
