package controller.vessel.report.CreditNoteRefundOrder;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.report.CreditNoteRefundOrder.ICreditNoteRefundOrderVesselRptSBeanGeneric;

import model.view.EnorsementReportVwEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CreditNoteRefundOrderVesselRptAction extends CommonActionHandler {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	ICreditNoteRefundOrderVesselRptSBeanGeneric objLocalRemote = null;
	
	private static final String REPORT_PAGE_NAME = "Reports.Vessel.Bill and Payment.Credit Note - Refund Order of Vessel";
	
	
	
	public CreditNoteRefundOrderVesselRptAction()  // Default Constructor
	{
		super();		
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICreditNoteRefundOrderVesselRptSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CreditNoteRefundOrderVesselRptSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICreditNoteRefundOrderVesselRptSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		21-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		/*
		String userId = sesInfo.getUserInfo().getUser_id();
		String agentCd = objLocalRemote.getAgentCd(userId);
		
		sesInfo.getUserInfo().setAgent_cd(agentCd);
		*/		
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
	* Method Name:			lookupVesselNo
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/

	
	public String lookupVesselNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {		
		@SuppressWarnings("rawtypes")
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		//String agentCd = objLocalRemote.getAgentCd(userId);
		
		ArrayList ret = (ArrayList) objLocalRemote.lookupVesselNo(agentCd);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CounterPaymentEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	

}
