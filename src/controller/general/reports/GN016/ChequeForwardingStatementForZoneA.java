package controller.general.reports.GN016;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentBankDetailsEBean;
import model.vessel.master.detention.DetentionEBean;
import model.vessel.report.VS091_PreBerthingDetention.IPreBerthingDetentionRptSBeanGeneric;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ChequeForwardingStatementForZoneA extends CommonActionHandler{
private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "General.Reports.Cheque Forwarding Statement for Zone A";
	private ArrayList<CntCombo>paymentRefundList,paymentModeList,zoneList;
	IPreBerthingDetentionRptSBeanGeneric objLocalRemote = null;
	public ArrayList<CntCombo> getZoneList() {
		return zoneList;
	}
	public void setZoneList(ArrayList<CntCombo> zoneList) {
		this.zoneList = zoneList;
	}
	public ArrayList<CntCombo> getPaymentRefundList() {
		return paymentRefundList;
	}
	public void setPaymentRefundList(ArrayList<CntCombo> paymentRefundList) {
		this.paymentRefundList = paymentRefundList;
	}
	public ArrayList<CntCombo> getPaymentModeList() {
		return paymentModeList;
	}
	public void setPaymentModeList(ArrayList<CntCombo> paymentModeList) {
		this.paymentModeList = paymentModeList;
	}
	public ChequeForwardingStatementForZoneA()  // No Argument Constructor of The Class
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
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		
	
		
		paymentRefundList = new ArrayList<CntCombo>();
		paymentRefundList.add(new CntCombo("DEBIT", "Payment"));
		paymentRefundList.add(new CntCombo("CREDIT", "Refund"));
		
		paymentModeList = new ArrayList<CntCombo>();
		paymentModeList.add(new CntCombo("A", "All"));
		paymentModeList.add(new CntCombo("EDI", "EDI"));
		paymentModeList.add(new CntCombo("PCS", "PCS"));
		paymentModeList.add(new CntCombo("DDQ", "Cheque & DD"));
	//	paymentModeList.add(new CntCombo("DD", "Demand Draft"));
		
		
		zoneList = new ArrayList<CntCombo>();
		zoneList.add(new CntCombo("ZONE/1", "Zone A"));
		zoneList.add(new CntCombo("ZONE/2", "Zone B"));
		zoneList.add(new CntCombo("CHD", "CHD"));
		
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		04-Feb-2013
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
	* Method Name:			lookUpBank
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("unchecked")
	public String lookUpBank(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList<AgentBankDetailsEBean> ret = (ArrayList<AgentBankDetailsEBean>) objLocalRemote.lookUpBank(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentBankDetailsEBean.class.getName());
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
