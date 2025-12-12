package controller.general.reports.billReprint;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.finance.transaction.reportGeneration.ReportTypeViewEBean;
import model.portOperation.report.billReprint.BillReprintingOptionEBean;
import model.portOperation.report.billReprint.IBillReprintingOptionSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BillReprintingOptionAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	private static final String REPORT_PAGE_NAME = "Port Operation.Reports.Bill Reprint";
	
	IBillReprintingOptionSBeanGeneric objLocalRemote = null;
	

	public BillReprintingOptionAction()  // No Argument Constructor of The Class
	{		
		super();	
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	public String populateDropDown() {
				
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		26-December-2012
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
	* Method Name:			getSBean
	* Date of Creation:		27-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private IBillReprintingOptionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BillReprintingOptionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBillReprintingOptionSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupChart
	* Date of Creation:		27-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICH022SBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	public String lookupChargesType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupChargesType(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ReportTypeViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	public String lookUpAutoChargesType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,
					objLocalRemote.lookUpAutoChargesType(new String[]{"bill","%"+request.getParameter("term")+"%"}));
		
		return "ajaxReturn";
	}
	
	public String lookupBillNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		/*Added by Soumita for Agent Filteration*/
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String extIntFlg = sesInfo.getUserInfo().getExt_int_flag();
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupBillNo(paramLists,agentCd,extIntFlg);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, BillReprintingOptionEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookUpAutoBillNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,
					objLocalRemote.lookupAutoBillNo(new String[]{"bill","%"+request.getParameter("term")+"%","type",request.getParameter("type_cd")}));
		
		return "ajaxReturn";
	}
	
	public Object billGenerate (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		System.out.println("In Action");
		String billNo = request.getParameter("bill_no");
		//String billDt = request.getParameter("bill_date");
		//String sub_rptId = request.getParameter("sub_report_id");
		//String vesNo = request.getParameter("ves_no");
		String typeCd = request.getParameter("type_cd");
		//String sub_rptId = request.getParameter("bill_type");
		
		//if(billNo == null)	billNo = "";
		//if(sub_rptId == null)	sub_rptId = "";
		
		String billNoExist = "";
		//billNoExist = objLocalRemote.billExist(billNo);
		
		//if(billNoExist != "" || !billNoExist.isEmpty() ){ 	[ 30.07.2013
			Connection conn = ModelUtil.getDSConnection();
			PreparedStatement pstmt = null;
			Statement stmt1 = null;
			ResultSet rs1 = null;
					
			//String sql="SELECT PO_COMMON_UTILITY_PKG.DUP_CHK_IN_TAB_FN('PO_TH_CALINF_PCS','"+obj.getVoyage_number()+obj.getImo_number()+obj.getCall_sign()+"') FROM DUAL";
			String sql="SELECT REPORT_PATH FROM GN_MD_RPT_NO_DESC_MAPPING WHERE REPORT_ID='GN020' AND SUB_REPORT_ID = '"+typeCd+"'";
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
				
				/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				String userId = sesInfo.getUserInfo().getUser_id();*/
				
				//flagToCountPrintBill(String s);
				//objLocalRemote.flagToCountPrintBill(billNo,billDt,vesNo,agntCd,userId);
				
				return "bill";
		
				//request.setAttribute("AjaxData",query);
				
				//return "ajaxReturn";
			}
			else{
				ControllerUtil.setPageErrorMessage(request, "Error: Bill Not Exist");
				//return "edit";
				return "report";
			}
			//return query;
			//return "ajaxReturn";
		
		/*}
		else{
			ControllerUtil.setPageErrorMessage(request, "Error: Bill Not Exist");
			return "report";
		}*/
			
		
	 }

}
