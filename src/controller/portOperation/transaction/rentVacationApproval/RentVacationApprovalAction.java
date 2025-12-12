/*********************************************************************
*
* File Name:				RentVacationApprovalAction.java 
* Date of Creation:		    03-july-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Country Page's request 
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package controller.portOperation.transaction.rentVacationApproval;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.rentVacationApplication.AllotmentOrderVWEBean95;
import model.portOperation.transaction.rentVacationApplication.RentVacationApplicationEBean;
import model.portOperation.transaction.rentVacationApproval.IRentVacationApprovalSBeanGeneric;
import model.portOperation.transaction.rentVacationApproval.RentVacationApprovalShowVWEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RentVacationApprovalAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	IRentVacationApprovalSBeanGeneric objLocalRemote = null;
	RentVacationApplicationEBean bean;
	/*RentVacationApprovalShowVWEBean bean;*/
	RentVacationApprovalShowVWEBean showBean;
	
	
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Rent Vacation Approval.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Rent Vacation Approval.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Rent Vacation Approval.View";
	
	private ArrayList<CntCombo> statusFlagDesc;

	public RentVacationApplicationEBean getBean() {
		return bean;
	}

	public void setBean(RentVacationApplicationEBean bean) {
		this.bean = bean;
	}

	public RentVacationApprovalShowVWEBean getShowBean() {
		return showBean;
	}

	public void setShowBean(RentVacationApprovalShowVWEBean showBean) {
		this.showBean = showBean;
	}

	
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	/* Default Constructor */
	public RentVacationApprovalAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
		
	public String populateDropDown() {
		
		statusFlagDesc = new ArrayList<CntCombo>();
		/*statusFlagDesc.add(new CntCombo("D", "Draft"));*/
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		statusFlagDesc.add(new CntCombo("A", "Approved"));
		statusFlagDesc.add(new CntCombo("R", "Rejected"));
		statusFlagDesc.add(new CntCombo("T", "Return"));
		statusFlagDesc.add(new CntCombo("N", "Pending"));
		
		return null;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRentVacationApprovalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentVacationApprovalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentVacationApprovalSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getAgent_cd(),
					sesInfo.getUserInfo().getSelectedZoneID()					
					  };
		
		@SuppressWarnings("rawtypes")
		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
		//Object ret = (CALINFHeaderEBean)ret1;
		
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CALINFHeaderEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);	// M.E. *************
		
		/*ControllerUtil.setPageName(request, ADD_PAGE_NAME);*/
		
		
		return ControllerUtil.multiEntrySetForward(request, "add"); 	// M.E. ************
			
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((RentVacationApprovalAction) actn).getBean();
		}
		/*ControllerUtil.setAuditInfo(request, bean);*/
		
		/*Added for ZONE-Id*/
/*		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);*/
		 ///End
		 
		 /* Hard Code Start */
			//bean.setCreated_by("A0001");
			//bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = null;		
		ret = objLocalRemote.add(bean);
						
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Rent Vacation Application Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
			/*ControllerUtil.setPageName(request, ADD_PAGE_NAME);*/
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}
		
		ControllerUtil.multiEntryClean(request);
		((RentVacationApprovalAction) actn).setBean(null);
		
		return show(request,response,actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request); // M.E. ***********
		
		RentVacationApplicationEBean ret = (RentVacationApplicationEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		/*RentVacationApprovalShowVWEBean ret2 = (RentVacationApprovalShowVWEBean) this.getShowBeanQuery(ret,showBean);*/
		
		/*RentVacationApprovalShowVWEBean ret2 = (RentVacationApprovalShowVWEBean) objLocalRemote.getByViewPK(new String[]{pkValArry[0],pkValArry[1]});*/
		
		
		if (actn != null)
		{
			((RentVacationApprovalAction)actn).setBean(ret);
			
			/*((RentVacationApprovalAction)actn).setShowBean(ret2);*/
			
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * CALINF Approval Status will be either any of the following
		 * S ->Submit
		 * D ->Draft
		 * */
		
		/*if( ret.getStatus_flag().equals("S") )
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}*/
		return ControllerUtil.multiEntrySetForward(request, "edit"); // M.E. ***********
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((RentVacationApprovalAction) actn).getBean();
			/*showBean = ((RentVacationApprovalAction) actn).getShowBean();*/
		}
		
		RentVacationApplicationEBean oldBean = (RentVacationApplicationEBean) objLocalRemote.getByPK(new String[]{bean.getRent_vac_document_no(),bean.getRent_vac_amend_no()});
	

		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		/*Added for ZONE-Id*/
		 ControllerUtil.setAuditInfo(request, bean);
	
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);		
		/*End*/
		 bean.setParty_code(oldBean.getParty_code()); /*Manually setting the party_code as it is getting removed in each modification */ 
		 Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Rent Vacation Approval Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return edit(request, response, actn);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
			{
				int i = 0;
				while (stPkValues.hasMoreTokens())
				 pkValArry[i++] = stPkValues.nextToken();			
			}		
			
		String[] pk = {pkValArry[0],pkValArry[1]};
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Rent Vacation Application Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			} 
			else {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Rent Vacation Application");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't Delete Rent Vacation Application...");
			al.add("Rent Vacation Application is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
			
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,
	* 						Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		return null;	
	}
	
	/********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,
	* 						Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page 
	* 						Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String allotmentOrderNO= request.getParameter("allotment_order_no_rs");
		String allotmentOrderDate= request.getParameter("allotment_order_date_rs");
		String partyCode= request.getParameter("party_code_rs");
		String applicationNo = request.getParameter("application_no_rs");
		String applicationDate= request.getParameter("application_date_s_rs");
		String applicantName= request.getParameter("applicant_name_rs");
		String partyName = request.getParameter("party_name_rs");
		String vacationReason = request.getParameter("vacation_reason_rs");
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		/*String routedTo = request.getParameter("routed_to_rs");*/
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(allotmentOrderNO == null)
		{
			allotmentOrderNO = "";
		}
		if(allotmentOrderDate == null)
		{
			allotmentOrderDate = "";
		}		
		if(partyCode == null)
		{
			partyCode = "";
		}
		if(applicationNo == null)
		{
			applicationNo = "";
		}
		if(applicationDate == null) {
			applicationDate = "";
		}
		if(applicantName == null)
		{
			applicantName = "";
		}
		if(partyName == null)
		{
			partyName = "";
		}
		if(vacationReason == null) {
			vacationReason = "";
		}
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		/*if(routedTo == null)
		{
			routedTo = "";
		}*/
		
		String[] obArry = {
				allotmentOrderNO,
				allotmentOrderDate,
				partyCode,
				applicationNo,
				applicationDate,
				applicantName,
				partyName,
				vacationReason,
				statusFlag,
				/*routedTo,*/			
				/*sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()*/
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,RentVacationApprovalShowVWEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/********************************************************************
	*
	* Method Name:			lookUpAllotMentOrder
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	public Object lookUpAllotMentOrder(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAllotMentOrder(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, AllotmentOrderVWEBean95.class.getName());
			
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; 				// Forward name
	}
	
	/*private Object getShowBeanQuery(Object obj,Object objShow)
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		bean = (RentVacationApplicationEBean)obj;
		showBean = (RentVacationApprovalShowVWEBean) objShow;
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		String sql = "SELECT * FROM PO_T_RENT_VAC_APP_TR_VW172 WHERE RENT_VAC_DOCUMENT_NO = '" + bean.getRent_vac_document_no()+ "'";
		String query = "";
		String rentReqDocNo="";
		String rentReqAmndNo="";
		String partyCode = "";
		String partyName = "";
		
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
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				
				partyName = rs1.getString("party_name");
				
				showBean.setParty_name(partyName);
				 rentReqDocNo = rs1.getString("rent_req_document_no");
				   rentReqAmndNo = rs2.getString("rent_req_amend_no");
				   partyCode = rs1.getString("party_code");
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
		return (RentVacationApprovalShowVWEBean)showBean;
	}*/
	
}
