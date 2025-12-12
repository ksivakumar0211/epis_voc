package controller.finance.transaction.billPrintBatchMode;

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
import model.finance.transaction.billPrintBatchMode.IBillPrintBatchModeSBeanGeneric;
import model.finance.transaction.reportGeneration.ReportTypeViewEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoEndorsementViewEBean;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BillPrintBatchModeAction  extends CommonActionHandler {
    
	private static final long serialVersionUID = 1L;
	
	private static final String EDIT_PAGE_NAME ="Finance.Transaction.Bill Printing.Batch Mode Generate";
	
	IBillPrintBatchModeSBeanGeneric objLocalRemote = null;
	
	private CounterPaymentEBean bean;
	
	private ArrayList<CntCombo> refAssessDdCashChqFlgDesc;
	private ArrayList<CntCombo> refActualDdCashChqFlgDesc;
	private ArrayList<CntCombo> refRefundDdCashChqFlgDesc;
	private ArrayList<CntCombo> referenceDdCashChqFlgDesc;
	private ArrayList<CntCombo> showServiceList;
	
	
	public BillPrintBatchModeAction() {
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
		showServiceList 		  = new ArrayList<CntCombo>();
		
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
		
		showServiceList.add(new CntCombo("P", "--Please Select--"));
		showServiceList.add(new CntCombo("RLE", "Railway-(RLE)"));
		showServiceList.add(new CntCombo("EQE", "Equipment-(EQE)"));
		showServiceList.add(new CntCombo("WRE", "Port-(WRE)"));
		showServiceList.add(new CntCombo("PYT", "Container-(PYT)"));
		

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
	
	private IBillPrintBatchModeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BillPrintBatchModeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBillPrintBatchModeSBeanGeneric) obj;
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
		//request.getSession().setAttribute("param_rpt_id", "ABCD");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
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
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";// M.E. ************************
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
	 * Date of Creation:		28-AUGUST-2012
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
	
	public String lookUpAutoAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,
					objLocalRemote.lookUpAutoAgent(new String[]{"agent","%"+request.getParameter("term")+"%"}));
		
		return "ajaxReturn";
	}
	
	
	/*********************************************************************
	 *
	 * Method Name:			lookupVessel
	 * Date of Creation:	28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	@SuppressWarnings("rawtypes")
	public String lookUpVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVessel(zoneId,paramLists);
		
		if (ret != null)
			try {
				//vessel lookup view changed on 12.02.2013 as instructed by Subhabrata da.
				
				//ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
				if(paramLists.equalsIgnoreCase("VSL"))
					ControllerUtil.setLookupResult(request, response, ret, VesselInfoEndorsementViewEBean.class.getName());
				else
					ControllerUtil.setLookupResult(request, response, ret, CounterPaymentEBean.class.getName());
			
			} catch (Exception e) {
				e.printStackTrace();
			}
		//System.out.println(request.getSession().getAttribute("param_rpt_id").toString());
		request.getSession().setAttribute("param_rpt_id", paramLists);
		return "lookup"; // Forward name
	}
	
	public String lookUpAutoVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAjaxReturnData(request,response,
					objLocalRemote.lookUpAutoVessel(new String[]{"zoneId",zoneId,"vessel","%"+request.getParameter("term")+"%","rpt_type",request.getParameter("bean.report_type")}));
		
		return "ajaxReturn";
	}
	
	/*********************************************************************
	 *
	 * Method Name:			lookUpReportType
	 * Date of Creation:	06-February-2013
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	public String lookUpReportType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookUpReportType();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ReportTypeViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	public String lookUpAutoReportType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,
					objLocalRemote.lookUpAutoReportType(new String[]{"bill","%"+request.getParameter("term")+"%"}));
		
		return "ajaxReturn";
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

		//String billToPartyId=request.getParameter("bill_to_party_id");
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

	
		@SuppressWarnings("rawtypes")
		ArrayList result= (ArrayList) objLocalRemote.createTableWithEndorseData(agentId,vesselNo,rptType,frmDt,toDt);
		Gson gson = new GsonBuilder().serializeNulls().create();
		request.setAttribute("AjaxData",gson.toJson(result) );
		
		return "ajaxReturn";
		
	}
	
	
	public Object billGenerate (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		String billNo[] = request.getParameter("bill_no").split(",");
		String billDt[] = request.getParameter("bill_date").split(",");
		String sub_rptId[] = request.getParameter("sub_report_id").split(",");
		String vesNo[] = request.getParameter("ves_no").split(",");
		String agntCd[] = request.getParameter("agent_cd").split(",");
		/*String billNo[] = request.getParameter("bill_no_ary").split(",");
		String billDt[] = request.getParameter("bill_date_ary").split(",");
		String sub_rptId[] = request.getParameter("sub_report_id_ary").split(",");
		String vesNo[] = request.getParameter("ves_no_ary").split(",");
		String agntCd[] = request.getParameter("agent_cd_ary").split(",");*/
		
		String record = request.getParameter("record_cnt"); 	//added on 30.12.2013
		//String record = request.getParameter("record_count");	//added on 29.05.2014(parameter is any field mentioned in the jsp as name)
		System.out.println(billNo[0]);

		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		//added on 30.12.2013
		String sqlMl="SELECT REMARKS FROM PO_M_TABDET_PCS WHERE TABTYPE='WML'";
		String queryMl="";
//		try 
//		{
//			pstmt = conn.prepareStatement(sqlMl);
//		} 
//		catch (SQLException e1) 
//		{
//			e1.printStackTrace();
//		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = stmt1.executeQuery(sqlMl);
			
			while(rs1!=null && rs1.next()){
			queryMl = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
//		try 
//		{
//			conn.close();
//		} 
//		catch (SQLException e) 
//		{
//			e.printStackTrace();
//		}
		//add ends on 30.12.2013
		
		
		//if(billNo == null)	billNo = "";
		//if(sub_rptId == null)	sub_rptId = "";
		
		String sql="SELECT REPORT_PATH FROM GN_MD_RPT_NO_DESC_MAPPING WHERE REPORT_ID='GN20B' AND SUB_REPORT_ID = '"+sub_rptId[0]+"'";
		String query="";
//		try 
//		{
//			pstmt = conn.prepareStatement(sql);
//		} 
//		catch (SQLException e1) 
//		{
//			e1.printStackTrace();
//		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = stmt1.executeQuery(sql);
			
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
		try{
		if(Integer.parseInt(record)<=Integer.parseInt(queryMl)){
			if(query.isEmpty()==false){
				String param_bill_s = "";
				for(int i=0;i<billNo.length-1;i++){
					param_bill_s += billNo[i]+",";
				}
				param_bill_s = param_bill_s+billNo[billNo.length-1];
				
				//request.getSession().setAttribute("PARAM1", billNo);
				request.getSession().setAttribute("PARAM1", param_bill_s);
				request.getSession().setAttribute("PARAM2", query);
				
				SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				String userId = sesInfo.getUserInfo().getUser_id();
				
				//String param1[] = billNo;
				System.out.println(param_bill_s);
				
				objLocalRemote.flagToCountPrintBill(billNo,billDt,vesNo,agntCd,userId);
				
				return "bill";
				//return null;
			}
			else{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.setPageErrorMessage(request, "Error: Bill Not Exist");
				return "edit";
			}
		}else{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			ControllerUtil.setPageErrorMessage(request, "Please Print Maximum "+queryMl+" Bill Records in Batch Mode");
			return "edit";
		}
		}catch(Exception e){
			e.printStackTrace();
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			ControllerUtil.setPageErrorMessage(request, "Error: Null");
			return "edit";
		}
		//return null;
		//return query;
		//return "ajaxReturn";
	}
	
	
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

	public ArrayList<CntCombo> getShowServiceList() {
		return showServiceList;
	}

	public void setShowServiceList(ArrayList<CntCombo> showServiceList) {
		this.showServiceList = showServiceList;
	}
	

}
