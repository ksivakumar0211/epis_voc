package controller.finance.transaction.refundOrderGeneration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.finance.transaction.refundOrderGeneration.IReportRefundOrderGenerationSBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoEndorsementViewEBean;
import model.vessel.common.VesselInfoViewEBean;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ReportRefundOrderGenerationAction extends CommonActionHandler  {
    
	private static final long serialVersionUID = 1L;
	
	private static final String EDIT_PAGE_NAME ="Finance.Transaction.Refund Order Printing.Generate";
	
	IReportRefundOrderGenerationSBean objLocalRemote = null;
	
	private CounterPaymentEBean bean;
	
	private ArrayList<CntCombo> refAssessDdCashChqFlgDesc;
	private ArrayList<CntCombo> refActualDdCashChqFlgDesc;
	private ArrayList<CntCombo> refRefundDdCashChqFlgDesc;
	private ArrayList<CntCombo> referenceDdCashChqFlgDesc;
	
	
	public ReportRefundOrderGenerationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {

		refAssessDdCashChqFlgDesc = new ArrayList<CntCombo>();
		refActualDdCashChqFlgDesc = new ArrayList<CntCombo>();
		refRefundDdCashChqFlgDesc = new ArrayList<CntCombo>();
		referenceDdCashChqFlgDesc = new ArrayList<CntCombo>();
		
		refAssessDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		refActualDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refActualDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refActualDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refActualDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		refRefundDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		referenceDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		referenceDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		referenceDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		referenceDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));

		return null;
	}
	
	
	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.railwayOperation.transaction.counterPayment.ICounterPaymentSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IReportRefundOrderGenerationSBean getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ReportRefundOrderGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IReportRefundOrderGenerationSBean) obj;
	}
	
	 
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		return "show";
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Edit
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		/*String strPK = (String) request.getParameter("pk");
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		CounterPaymentEBean counter = (CounterPaymentEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((BillGenAction) actn).setBean(counter);
		}*/
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		23-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Edit
	*
	********************************************************************/
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		/*String strPK = (String) request.getParameter("pk");
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		CounterPaymentEBean counter = (CounterPaymentEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((BillGenAction) actn).setBean(counter);
		}*/
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";// M.E. ************************
	}
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String billToPartyDesc= request.getParameter("bill_to_party_desc_rs");
		String cfsNo= request.getParameter("ref_cfs_no_rs");
		String refEndorsementNo= request.getParameter("ref_endorsement_no_rs");
		String refRefundNo= request.getParameter("ref_refund_no_rs");
		String refAssessTotAmt= request.getParameter("ref_assess_tot_amt_rs");
		String refActualTotAmt= request.getParameter("ref_actual_tot_amt_rs");
		String refRefundTotAmt= request.getParameter("ref_refund_tot_amt_rs");
		
		
		if(billToPartyDesc == null)
		{
			billToPartyDesc = "";
		}
		if(cfsNo == null)
		{
			cfsNo = "";
		}
		if(refEndorsementNo == null)
		{
			refEndorsementNo = "";
		}
		if(refRefundNo == null)
		{
			refRefundNo = "";
		}
		if(refAssessTotAmt == null)
		{
			refAssessTotAmt = "";
		}
		if(refActualTotAmt == null)
		{
			refActualTotAmt = "";
		}
		if(refRefundTotAmt == null)
		{
			refRefundTotAmt = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				billToPartyDesc,
				cfsNo,
				refEndorsementNo,
				refRefundNo,
				refAssessTotAmt,
				refActualTotAmt,
				refRefundTotAmt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CounterPaymentEBean.class.getName());
		}
	//	ControllerUtil.setPageName(request, "Railway Operation.Transaction.Counter Payment.Show");
		return "show"; // Forward name

	}

	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		return null;
	}

	/*********************************************************************
	 *
	 * Method Name:			lookupAgent
	 * Date of Creation:	28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	public String lookUpAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent();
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
	 * Method Name:			lookupVessel
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	public String lookUpVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("unused")
		String paramLists = (String) request.getParameter("paramLists");
		
		@SuppressWarnings("rawtypes")
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVessel(zoneId,paramLists);
		
		if (ret != null)
			try {
				//vessel lookup view changed on 13.02.2013 as instructed by Subhabrata da.
				
				//ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoEndorsementViewEBean.class.getName());
			
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	
	/*********************************************************************
	 *
	 * Method Name:			ajaxCall
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				Get records through ajax call
	 *
	 ********************************************************************/

	public Object ajaxCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		String agentId =request.getParameter("agent_code");
		String vesselNo =request.getParameter("vessel_no");
		String rptType =request.getParameter("report_type");
		String frmDt =request.getParameter("from_date_s");
		String toDt =request.getParameter("to_date_s");
				
		/*if(billToPartyId == null)
			billToPartyId = "";*/
		if(agentId == null)
			agentId = "";
		if(vesselNo == null)
			vesselNo = "";
		if(rptType == null)
			rptType = "";
		if(frmDt == null)
			frmDt = "";
		if(toDt == null)
			toDt = "";
		
		DecimalFormat df = new DecimalFormat("#0.00");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String extIntFlag = sesInfo.getUserInfo().getExt_int_flag();
	
		@SuppressWarnings("rawtypes")
	//	ArrayList result= (ArrayList) objLocalRemote.createTableWithEndorseData(agentId,vesselNo,rptType,frmDt,toDt);
		ArrayList result= (ArrayList) objLocalRemote.createTableWithEndorseData(agentId,vesselNo,rptType,frmDt,toDt, agentCd, extIntFlag);
		Gson gson = new GsonBuilder().serializeNulls().create();
		request.setAttribute("AjaxData",gson.toJson(result) );
		
		return "ajaxReturn";
		
	}
	
	/*public Object ajaxCall2(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
				
		String rpt_id=request.getParameter("report_id");
		String sub_rpt_id=request.getParameter("sub_report_id");
		
		if(rpt_id == null)	rpt_id = "";
		if(sub_rpt_id == null)	sub_rpt_id = "";
		
		DecimalFormat df = new DecimalFormat("#0.00");
		
		@SuppressWarnings("rawtypes")
		ArrayList result= (ArrayList) objLocalRemote.getEndorseData(rpt_id,sub_rpt_id);
		Gson gson = new GsonBuilder().serializeNulls().create();
		request.setAttribute("AjaxData",gson.toJson(result) );
		
     
		return "ajaxReturn";
       
	}*/
	public Object billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		//System.out.println("In Action");
		String billNo = request.getParameter("bill_no");
		String sub_rptId = request.getParameter("sub_report_id");
		
		if(billNo == null)	billNo = "";
		if(sub_rptId == null)	sub_rptId = "";
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		//String sql="SELECT PO_COMMON_UTILITY_PKG.DUP_CHK_IN_TAB_FN('PO_TH_CALINF_PCS','"+obj.getVoyage_number()+obj.getImo_number()+obj.getCall_sign()+"') FROM DUAL";
		String sql="SELECT REPORT_PATH FROM GN_MD_RPT_NO_DESC_MAPPING WHERE REPORT_ID='GN021' AND SUB_REPORT_ID = '"+sub_rptId+"'";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		//String pk[]={query,billNo};
		if(query.isEmpty()==false){
		request.getSession().setAttribute("PARAM1", billNo);
		request.getSession().setAttribute("PARAM2", query);
		return "bill";
		}
		else{
			ControllerUtil.setPageErrorMessage(request, "Error: Bill Not Exist");
			return "edit";
		}
		//return query;
		//return "ajaxReturn";
	}// End of Method.
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		03-DECEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	/*public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String[] pk = strPKs.split(",");
		request.getSession().setAttribute("PARAM", pk[0]);
		return "bill";
	}*/
	
	
	public CounterPaymentEBean getBean() {
		return bean;
	}


	public void setBean(CounterPaymentEBean bean) {
		this.bean = bean;
	}


	public ArrayList<CntCombo> getRefAssessDdCashChqFlgDesc() {
		return refAssessDdCashChqFlgDesc;
	}


	public void setRefAssessDdCashChqFlgDesc(
			ArrayList<CntCombo> refAssessDdCashChqFlgDesc) {
		this.refAssessDdCashChqFlgDesc = refAssessDdCashChqFlgDesc;
	}


	public ArrayList<CntCombo> getRefActualDdCashChqFlgDesc() {
		return refActualDdCashChqFlgDesc;
	}


	public void setRefActualDdCashChqFlgDesc(
			ArrayList<CntCombo> refActualDdCashChqFlgDesc) {
		this.refActualDdCashChqFlgDesc = refActualDdCashChqFlgDesc;
	}


	public ArrayList<CntCombo> getRefRefundDdCashChqFlgDesc() {
		return refRefundDdCashChqFlgDesc;
	}


	public void setRefRefundDdCashChqFlgDesc(
			ArrayList<CntCombo> refRefundDdCashChqFlgDesc) {
		this.refRefundDdCashChqFlgDesc = refRefundDdCashChqFlgDesc;
	}


	public ArrayList<CntCombo> getReferenceDdCashChqFlgDesc() {
		return referenceDdCashChqFlgDesc;
	}


	public void setReferenceDdCashChqFlgDesc(
			ArrayList<CntCombo> referenceDdCashChqFlgDesc) {
		this.referenceDdCashChqFlgDesc = referenceDdCashChqFlgDesc;
	}
	




}
