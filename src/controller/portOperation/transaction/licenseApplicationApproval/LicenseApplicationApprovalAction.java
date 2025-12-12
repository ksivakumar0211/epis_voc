/*********************************************************************
*
* File Name:				LicenseApplicationAction.java 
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


package controller.portOperation.transaction.licenseApplicationApproval;

//import java.sql.CallableStatement;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.licenseApplication.LicenseApplicationEBean;
import model.portOperation.transaction.licenseApplicationApproval.ILicenseApplicationApprovalSBeanGeneric;
import model.portOperation.transaction.licenseApplicationApproval.LicenseApprovalShowViewEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class LicenseApplicationApprovalAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//private static final String ADD_PAGE_NAME ="Port Operation.Transaction.License Application Approval.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.License Application Approval.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.License Application Approval.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.License Application Approval.View";
	//private static final String UPLOAD_PAGE_NAME="Port Operation.Transaction.License Application Approval.Upload";
	
	ILicenseApplicationApprovalSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusDesc;
	private ArrayList<CntCombo> approvalDesc;
	private ArrayList<CntCombo> concessionDesc;
	
	private LicenseApplicationEBean bean;
	
	
		
	public ArrayList<CntCombo> getApprovalDesc() {
		return approvalDesc;
	}
	public void setApprovalDesc(ArrayList<CntCombo> approvalDesc) {
		this.approvalDesc = approvalDesc;
	}
	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}
	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}
	public LicenseApplicationEBean getBean() {
		return bean;
	}
	public void setBean(LicenseApplicationEBean bean) {
		this.bean = bean;
	}
			
	public ArrayList<CntCombo> getConcessionDesc() {
		return concessionDesc;
	}
	public void setConcessionDesc(ArrayList<CntCombo> concessionDesc) {
		this.concessionDesc = concessionDesc;
	}
	
	// Default Constructor
	public LicenseApplicationApprovalAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		statusDesc = new ArrayList<CntCombo>();
		concessionDesc = new ArrayList<CntCombo>();
		approvalDesc = new ArrayList<CntCombo>();
		/*licenseFeeDesc = new ArrayList<CntCombo>();
		appRejectDesc = new ArrayList<CntCombo>(); 
		surrenderDesc = new ArrayList<CntCombo>();
		terminationDesc = new ArrayList<CntCombo>();*/
		
		
		statusDesc.add(new CntCombo("D", "Draft"));
		statusDesc.add(new CntCombo("S", "Submit"));		
		
		approvalDesc.add(new CntCombo("N", "Pending"));
		approvalDesc.add(new CntCombo("A", "Approved"));
		approvalDesc.add(new CntCombo("R", "Rejected"));
		
		concessionDesc.add(new CntCombo("N", "No"));
		concessionDesc.add(new CntCombo("Y", "Yes"));
		
		/*licenseFeeDesc.add(new CntCombo("N", "No"));
		licenseFeeDesc.add(new CntCombo("Y", "Yes"));
		
		appRejectDesc.add(new CntCombo("N", "No"));
		appRejectDesc.add(new CntCombo("Y", "Yes"));
		
		//tradeChangeDesc.add(new CntCombo("S", "Select"));
		surrenderDesc.add(new CntCombo("N", "No"));
		surrenderDesc.add(new CntCombo("Y", "Yes"));
		
		terminationDesc.add(new CntCombo("N", "No"));
		terminationDesc.add(new CntCombo("Y", "Yes"));*/
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILicenseApplicationApprovalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LicenseApplicationApprovalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILicenseApplicationApprovalSBeanGeneric) obj;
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
	* Author Name:			Prosenjit Dutta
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
	
//	public String add(HttpServletRequest request, HttpServletResponse response,
//			Object actn) throws Exception {
//       
//		ControllerUtil.multiEntryClean(request);	// M.E. *************
//		
//		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		
//		
//		return ControllerUtil.multiEntrySetForward(request, "add"); 	// M.E. ************
//		
//		
//	}
	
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
//	public String addSave(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		if (actn != null) {
//			bean = ((LicenseApplicationAction) actn).getBean();
//		}
//		ControllerUtil.setAuditInfo(request, bean);
//		
//		///Added for ZONE-Id
//		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
//		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		 bean.setZone_id(zoneID);
//		 ///End
//        
//		 
//        //  Detail Part
////		@SuppressWarnings("rawtypes")
////		ArrayList detailList = ControllerUtil.multiEntryCollectAll("CalinfDetail_grid_id",request); 	// M.E. *******
//		
//		//bean.setCalinfDetailEBean(detailList);		
//		
//		
//		// Duplicate checking starts of Application Number in the table for Manual Entry 
////		Object ret = null;
////		String rtn = duplicateEntryCheck(bean);
////		
////		if(rtn.equalsIgnoreCase("Y")){
////			ControllerUtil.setPageErrorMessage(request, "License Application Number is already Exist");
////			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
////			return ControllerUtil.multiEntrySetForward(request, "add");
////		}
////		else if(rtn.equalsIgnoreCase("N")){
////			ret = objLocalRemote.add(bean);
////		}
//		// Duplicate checking ends of Application Number in the table for Manual Entry 
//		
//		// Duplicate checking starts for Permit Description in the table for Manual Entry 
//				Object ret = null;
//				Boolean val = objLocalRemote.duplicatePermitDescription(bean);
//				if(val){
//					ControllerUtil.setPageErrorMessage(request, "License Application Number is already Exist");
//					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//					return ControllerUtil.multiEntrySetForward(request, "add");
//				}
//				else {
//					ret = objLocalRemote.add(bean);
//				}
//		// Duplicate checking ends for Permit Description in the table for Manual Entry
//				
//						
//		if (((String[])ret)[0].equals("success"))
//		{	
//			ControllerUtil.setPageSuccessMessage(request,
//					"License Application Added Successfully");
//		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);			
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
//		}
//		
//		ControllerUtil.multiEntryClean(request);
//		((LicenseApplicationAction) actn).setBean(null);
//		
//		return show(request,response,actn); // Forward name
//	}
	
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
		
		LicenseApplicationEBean ret = (LicenseApplicationEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		if (actn != null)
		{
			((LicenseApplicationApprovalAction) actn).setBean(ret);
		}
		
//		@SuppressWarnings("rawtypes")
//		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getCalinfDetailEBean().toArray(), CALINFDetailEBean.class.getName());
//				
//		ret.setCalinfDetailEBean(null);
				
//		if (ret != null) {
//						
//			ControllerUtil.setShowPageGridData(request,"CalinfDetail_grid_id",detailList,CALINFDetailEBean.class.getName());			
//		}
//		
//		ControllerUtil.multiEntryArrangeAll("CalinfDetail_grid_id", request, detailList,actn); // M.E. *******
		
		//ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * CALINF Approval Status will be either any of the following
		 * S ->Submit
		 * D ->Draft
		 * */
		
		if( ret.getApproval_rejection_flag().equals("N") )
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);			
		}
		else if( ret.getApproval_rejection_flag().equals("A") || ret.getApproval_rejection_flag().equals("R") )
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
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
			bean = ((LicenseApplicationApprovalAction) actn).getBean();
		}
		LicenseApplicationEBean oldBean = (LicenseApplicationEBean) objLocalRemote.getByPK(new String[]{bean.getLicense_document_number(),bean.getLicense_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		///Added for ZONE-Id
		ControllerUtil.setAuditInfo(request, bean);
	
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);		
		///End
		 
		 
//		@SuppressWarnings("rawtypes")
//		ArrayList detailList = ControllerUtil.multiEntryCollectAll("CalinfDetail_grid_id",request); // M.E. ******
//		bean.setCalinfDetailEBean(detailList);
			
		Object ret = objLocalRemote.edit(bean);
				
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"License Application Approval Modified Successfully");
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
	* Method Name:			upload
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
//	
//	public String upload(HttpServletRequest request, HttpServletResponse response,
//			Object actn) throws Exception {
//       
//		ControllerUtil.multiEntryClean(request);		// M.E. *************
//		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
//		return ControllerUtil.multiEntrySetForward(request, "upload"); 		// M.E. ***************
//	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				xml UPLOAD
	*
	********************************************************************/

//	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
//			Object actn) throws Exception 
//	{
//		if (actn != null) {
//			bean = ((LicenseApplicationApprovalAction) actn).getBean();
//		}
//		ControllerUtil.setAuditInfo(request, bean);
//		
//		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);		 
//		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
//		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();		 
//		 //bean.setZone_id(zoneID);	
//		
//		Object ret = objLocalRemote.upload(bean);		
//		
//		if (((String[])ret)[0].equals("success")) {
//			//Procedure Call
//			Object ret1 = procCall();
//			if (((String[])ret1)[0].equals("success")) {
//				System.out.println("****procedure called successfully****");
//			}
//			//Procedure Call Complete
//			
//			ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully ");
//		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
//		}
//		
//		((LicenseApplicationApprovalAction) actn).setBean(null);
//		return show(request,response,actn);
//	}
	

	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
//	public Object procCall() {
//		// TODO Auto-generated method stub
//		try {
//			
//			try {
//				Connection conn = ModelUtil.getDSConnection();
//				CallableStatement cs = null;
//				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CALINF')}");
//				cs.execute();
//				conn.close();
//									
//				return new String[] { "success",""};
//				
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();				
//				return new String[] { "err", e.getMessage() };
//				
//			}
//		} catch (IllegalStateException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			return new String[] { "err", e.getMessage() };
//			
//		} catch (SecurityException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			return new String[] { "err", e.getMessage() };
//			
//		}
//	}// End of Method.
	
	
	/*********************************************************************
	*
	* Method Name:			duplicateXMLCheck
	* Date of Creation:		20-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Function Call To Check duplicate data from Main table.
	*
	********************************************************************/
//	private String duplicateEntryCheck (Object ob)
//	{
//		CALINFHeaderEBean obj = (CALINFHeaderEBean)ob;
//		Connection conn = ModelUtil.getDSConnection();
//		PreparedStatement pstmt = null;
//		Statement stmt1 = null;
//		ResultSet rs1 = null;
//				
//		String sql="SELECT PO_COMMON_UTILITY_PKG.DUP_CHK_IN_TAB_FN('PO_TH_CALINF_PCS','"+obj.getVoyage_number()+obj.getImo_number()+obj.getCall_sign()+"') FROM DUAL";
//		String query="";
//		try 
//		{
//			pstmt = conn.prepareStatement(sql);
//		} 
//		catch (SQLException e1) 
//		{
//			e1.printStackTrace();
//		}
//		try 
//		{
//			stmt1 = conn.createStatement();
//			rs1 = pstmt.executeQuery(sql);
//			
//			while(rs1!=null && rs1.next()){
//			query = rs1.getString(1);
//			}
//			
//			rs1.close();
//			stmt1.close();
//			
//		} 
//		catch (SQLException e) 
//		{
//			e.printStackTrace();
//		}		
//		try 
//		{
//			conn.close();
//		} 
//		catch (SQLException e) 
//		{
//			e.printStackTrace();
//		}
//		
//		return query;
//	}// End of Method.
	//XML Upload ends	
	
	/*********************************************************************
	*
	* Method Name:			okClickForAddCalinf
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on CALINF Application Detail Tab of Add Page.
	*
	********************************************************************/	
//	public String okClickForAddCalinf(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
//		ControllerUtil.multiEntrySetForward(request,"add");
//		
//		String ret = onOkClickForCalinfDetail(request,response,actn);
//		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		return ret;
//		
//	}	
	
	/*********************************************************************
	*
	* Method Name:			okClickForEditCalinf
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Cfs Application Detail  Tab of Edit Page.
	*
	********************************************************************/	
//	public String okClickForEditCalinf(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
//		ControllerUtil.multiEntrySetForward(request,"edit");
//		
//		String ret = onOkClickForCalinfDetail(request,response,actn);
//		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//		return ret;
//		
//	}
	/*********************************************************************
	*
	* Method Name:			onOkClickForCalinfDetail
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForCfsDetailOnAddPage() and onOkClickForCfsDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/	
//	private String onOkClickForCalinfDetail(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		detailBean = ((CALINFAction) actn).getDetailBean();
//		
//		String[] otherGridIds = null;
//		String[] otherEBeans = null;
//			
//		ControllerUtil.multiEntryAddEdit(actn,detailBean,"CalinfDetail_grid_id",request,
//				CALINFDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
//		
//		((CALINFAction) actn).setDetailBean(null);
//		ControllerUtil.setActiveTag(request, "1");
//		
//		return ControllerUtil.multiEntryGetForward(request);//M.E.
//	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForCalinfDetail
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/		
//	public String onGridClickForCalinfDetail(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		ControllerUtil.multiEntryGet(actn, ((CALINFAction)actn).getDetailBean(), "CalinfDetail_grid_id", "bean", "detailBean", request);//AB:ME
//		ControllerUtil.setActiveTag(request, "1");
//		
//		String otherGrid[]= null;
//		String otherEbean[]= null;
//		
//		// for view 
//		String strPKs = (String) request.getParameter("pk");
//		if(strPKs.equals(","))
//			{
//				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//				return ControllerUtil.multiEntryGetForward(request);//M.E.
//			}
//		else{
//			StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//			String[] pkValArry = new String[stPkValues.countTokens()];
//			if(pkValArry.length > 0)
//			{
//				int i = 0;
//				while (stPkValues.hasMoreTokens())
//					pkValArry[i++] = stPkValues.nextToken();
//			}
			
			//CALINFHeaderEBean ret = (CALINFHeaderEBean)objLocalRemote.getByPK(pkValArry[0]);
			//CALINFHeaderEBean ret = (CALINFHeaderEBean)objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		// Added for View-mode 
//		CALINFHeaderEBean ret = (CALINFHeaderEBean)((CALINFAction)actn).getBean();
//			if(ret.getStatus_flag().equals("S") )
//				{
//					ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//					ControllerUtil.enableViewMode(request);			
//					ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
//					return ControllerUtil.multiEntrySetForward(request, "edit");
//				}// Added for View-mode 
//			else{
//				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//				}
//			ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
//			return ControllerUtil.multiEntryGetForward(request);//M.E.
//			
//	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForCalinfDetail
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Cfs Application Detail Tab
	*
	********************************************************************/	
	
//	public String onGridDeleteClickForCalinfDetail(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		ControllerUtil.multiEntryDelete(actn, CALINFDetailEBean.class, "CalinfDetail_grid_id", "bean", request);	//M.E.
//		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//		
//		String strPKs = (String) request.getParameter("pk");
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens() + 1];
//		Object ret = null;
//		
//		if(pkValArry.length > 1)
//		{
//			int i = 0;
//			while (stPkValues.hasMoreTokens())
//				pkValArry[i++] = stPkValues.nextToken();
//						
//			pkValArry[i] = "CALINFDetailEBean";
//			
//			ret = objLocalRemote.delete(pkValArry);
//		}
//		
//		if (ret == null || ((String[])ret)[0].equals("success"))
//		{						
//			
//			ArrayList al = new ArrayList();
//			al.add("CALINF Application Detail Deleted Successfully");
//			System.out.println(al);
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
////			ControllerUtil.setPageSuccessMessage(request,
////					"CALINF Application Detail Deleted Successfully");
//		} 
//		else
//		{			
//			
//			ArrayList al = new ArrayList();
//			al.add("Cannot Deleted CALINF Application Detail");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
////			ControllerUtil.setPageErrorMessage(request, "Error:"
////					+ ((Object[]) ret)[1]);	
//		}
//		
//		ControllerUtil.setActiveTag(request, "1");				
//		
//		//Added
////		String gridIds[]={"CalinfDetail_grid_id"};
////		String ebeanClassName[]={CALINFDetailEBean.class.getName()};				
////		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
//		//Added
//		return ControllerUtil.multiEntryGetForward(request);
//	}
	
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
       
//		String strPKs = (String) request.getParameter("pk");
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		Object ret =null;
//		if(pkValArry.length > 0)
//			{
//				int i = 0;
//				while (stPkValues.hasMoreTokens())
//				 pkValArry[i++] = stPkValues.nextToken();			
//			}		
//			
//		String[] pk = {pkValArry[0],pkValArry[1]};
//		
//		if(pkValArry[2].equals("D"))
//		{
//			ret = objLocalRemote.delete(pk);
//			
//			if (((String[])ret)[0].equals("success"))
//			{
//				@SuppressWarnings("rawtypes")
//				ArrayList al = new ArrayList();
//				al.add("License Application Deleted Successfully");
//				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
////				ControllerUtil.setPageSuccessMessage(request,
////								"CALINF Application Deleted Successfully");
//			} 
//			else {
//				@SuppressWarnings("rawtypes")
//				ArrayList al = new ArrayList();
//				al.add("License Application");
//				al.add("Error:"+((String[])ret)[1]);
//				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
////				ControllerUtil.setPageErrorMessage(request, "Error:"
////						+ ((Object[]) ret)[1]);	
//			}
//		}
//		else
//		{
////			ControllerUtil.setPageErrorMessage(request, "Can not Delete this CALINF, the Application Status is not in Draft mode...");
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Can't Delete License Application...");
//			al.add("Application Status is not in Draft Mode");
//			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
//		}
//			
//			
//		return show(request,response,actn);
		return null;
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpLicenseCategory
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
	
//		public String lookUpLicenseCategory(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		@SuppressWarnings("rawtypes") 
//		ArrayList ret = (ArrayList) objLocalRemote.populateLicenseCategoryLookUp(null);
//		
//		if (ret != null)
//			try {
//			ControllerUtil.setLookupResult(request, response, ret, LicenseCategoryViewEBean.class.getName());
//		
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; 				// Forward name
//	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLicenseType
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
//	public String lookUpLicenseType(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//		
////		String paramLists = (String) request.getParameter("paramLists");
//
//		 @SuppressWarnings("rawtypes")
//		 ArrayList ret = (ArrayList) objLocalRemote.populateLicenseTypeLookup(null);
//		
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, LicenseTypeViewEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpIDProof
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
//	public String lookUpIDProof(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		//String params=request.getParameter("paramLists");
//		
//		@SuppressWarnings(value = "rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateIDProofLookUp(null);
//		//ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateAgentCodeLookUp(params);
//		
//		if (ret != null)
//			try {
//			ControllerUtil.setLookupResult(request, response, ret, IdProofViewEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpPartyCode
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
//	public String lookUpPartyCode(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populatePartyLookUp(null);
//		if (ret != null)
//			try {
//			ControllerUtil.setLookupResult(request, response, ret, PartyView1EBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLicenseArea
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
//	public String lookUpLicenseArea(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateLicenseAreaLookUp(null);
//		if (ret != null)
//			try {
//			ControllerUtil.setLookupResult(request, response, ret, PermitAreaView1EBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}

	/*********************************************************************
	*
	* Method Name:			lookUpOperation
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
//	public String lookUpOperation(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateOperationLookUp(null);
//		if (ret != null)
//			try {
//			ControllerUtil.setLookupResult(request, response, ret, OperationModeViewEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}

	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		03-july-2012
	* Author Name:			Prosenjit Dutta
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
//		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
//		{
//			return validateAddEdit(request, response, actn, "add");
//		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
//		if (vTask != null && vTask.equals("okClickForAddCalinf")) 
//		{
//			return validateCalinfDetailAddEdit(request, response, actn, "add");
//		}
		
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
//		if (vTask != null && vTask.equals("okClickForEditCalinf")) 
//		{
//		return validateCalinfDetailAddEdit(request, response, actn, "edit");
//		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		if (actn != null)
		{
			bean = ((LicenseApplicationApprovalAction) actn).getBean();
		}
		
		if (bean != null) {
			
			if(pageName.equals("edit")){
				if(bean.getApproval_rejection_flag() != null || bean.getApproval_rejection_flag().isEmpty() == false){
					if(bean.getApproval_rejection_flag().equalsIgnoreCase("R")){
						if(bean.getRejection_reason()==null || bean.getRejection_reason().isEmpty()==true){
							addFieldError("bean.rejection_reason","Rejection Reason is required if rejected.");
							found = true;
						}
						bean.setApproval_rejection_flag("N");
					}					
				}
				
			}
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Voyage Number' Field validation Starts */
//			if (bean.getApplication_number() == null || bean.getApplication_number().length() <= 0) {
//				addFieldError("bean.application_number","Application Number is Required.");
//				found = true;
//			}
//			/* 'Voyage Number' Field validation Ends */
//			
//			if (bean.getApplicant_name() == null || bean.getApplicant_name().length() <= 0) {
//				addFieldError("bean.applicant_name","Applicant Name is Required.");
//				found = true;
//			}
//			
//			if (bean.getLicense_category() == null || bean.getLicense_category().length() <= 0) {
//				addFieldError("bean.license_category","License Category is Required.");
//				found = true;
//			}
//			
//			if (bean.getLicense_type_id() == null || bean.getLicense_type_id().length() <= 0) {
//				addFieldError("bean.license_type_id","License Type Id is Required.");
//				found = true;
//			}
//			
//			if (bean.getId_proof() == null || bean.getId_proof().length() <= 0) {
//				addFieldError("bean.id_proof","ID Proof is Required.");
//				found = true;
//			}
//			
//			if (bean.getId_proof_type() == null || bean.getId_proof_type().length() <= 0) {
//				addFieldError("bean.id_proof_type","ID Proof Type  is Required.");
//				found = true;
//			}
//			
//			if (bean.getOrganization_name() == null || bean.getOrganization_name().length() <= 0) {
//				addFieldError("bean.organization_name","Organization Name is Required.");
//				found = true;
//			}
//			
//			if (bean.getReg_no() == null || bean.getReg_no().length() <= 0) {
//				addFieldError("bean.reg_no","Registration Number is Required.");
//				found = true;
//			}
//			if (bean.getParty_code() == null || bean.getParty_code().length() <= 0) {
//				addFieldError("bean.party_code","Party Code is Required.");
//				found = true;
//			}
//			
//			if (bean.getLicense_area_id() == null || bean.getLicense_area_id().length() <= 0) {
//				addFieldError("bean.license_area_id","License Area Id is Required.");
//				found = true;
//			}
//			
//			if (bean.getOperation_code() == null || bean.getOperation_code().length() <= 0) {
//				addFieldError("bean.operation_code","Operation Code is Required.");
//				found = true;
//			}
//			
//			if (bean.getLicense_purpose() == null || bean.getLicense_purpose().length() <= 0) {
//				addFieldError("bean.license_purpose","License Purpose is Required.");
//				found = true;
//			}
//			
//			
//			/* Date field Mandatory validation starts */
//			if (bean.getValid_from()== null || bean.getValid_from_s()== null || bean.getValid_from_s().trim().length() <= 0) {
//				addFieldError("bean.valid_from_s","Valid From Date is Required.");
//				found = true;
//			}
//			if (bean.getValid_till()== null || bean.getValid_till_s()== null || bean.getValid_till_s().trim().length() <= 0) {
//				addFieldError("bean.valid_till_s","Valid Till Date is Required.");
//				found = true;
//			}
//			if (bean.getApplication_date()== null || bean.getApplication_date_s()== null || bean.getApplication_date_s().trim().length() <= 0) {
//				addFieldError("bean.application_date_s","Application Date is Required.");
//				found = true;
//			}
//			/* Date field Mandatory validation ends */
//			
//			/* 'Valid From & Valid Till' field validation starts */
//			
//			String s= ModelUtil.dateYYYYToString(new Date());			
//						
//			
//			if (bean.getValid_from()!= null && bean.getValid_till()!= null ){
//				if(bean.getValid_from().after(bean.getValid_till()))
//				{
//				addFieldError("bean.valid_from_s","Valid From Date should be before Valid Till Date");
//				found = true;
//				}
//				if( bean.getValid_from_s().equals(s)){
//				System.out.println(bean.getValid_from());
//				}
//				else if (bean.getValid_from().before(new Date()) ) {
//				addFieldError("bean.valid_from_s","Valid From Date should not be before the Current Date");
//				found = true;
//				}
//			}
//			
//			if (bean.getApplication_date()!= null || bean.getApplication_date_s()!= null || bean.getApplication_date_s().trim().length() > 0 ){
//				
//				if( bean.getApplication_date_s().equals(s)){
//					System.out.println(bean.getValid_from());
//					}
//				else if (bean.getApplication_date().after(new Date()) ) {
//					addFieldError("bean.application_date_s","Application Date should not be Future Date");
//					found = true;
//					}			
//			}
//			
////			if (bean.getExpected_departure_date()!= null && bean.getExpected_departure_date_s().trim().length() <= 0 ){
////				if( bean.getExpected_arrival_date_s().equals(s)){
////					System.out.println(bean.getExpected_arrival_date_s());
////					}
////				else if (bean.getExpected_arrival_date().before(new Date()) ) {
////				addFieldError("bean.expected_departure_date_s","Expected Date & Time of Departure should not be before the System Date.");
////				found = true;
////				}
////				
////			}
//			
//			/* 'Expected Date & Time of Departure' field validation ends */
//							
//			
//			/* ***************************************
//			 * Mandatory Field Validation Ends 
//			 * *************************************** */
//			
//			
//			/* 'Concession Percentage' DECIMAL Field validation Starts */	        
//	        if( bean.getConcession_pct() != null && bean.getConcession_pct().trim().length() > 0  )  //|| !bean.getExpected_draft().equals("")
//			{
//	        	try {
//					Long var = Long.parseLong(bean.getConcession_pct());
//					if(var < 0)
//					{
//						addFieldError("bean.concession_pct", "Please Enter positive value for Concession Percentage");
//						found = true;
//					}
//					else if(bean.getConcession_pct().length() > 8)
//					{
//						addFieldError("bean.concession_pct", "Please Enter maximum 8 digits for Numeric value");
//						found = true;
//					}
//	        	}
//				catch(Exception e){
//		        try {
//					Double expDouble = Double.parseDouble(bean.getConcession_pct());
//					if(expDouble < 0.0)
//					{
//						addFieldError("bean.concession_pct", "Please Enter positive value for Concession Percentage");
//						found = true;
//					}
//					else
//					{
//						String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
//						CharSequence inputStr = bean.getConcession_pct().toString();
//				        //CharSequence inputStr = "write your input string that need to be validated";
//				        Pattern pattern = Pattern.compile(rgString);
//				        Matcher matcher = null;
//				        matcher = pattern.matcher(inputStr);
//			        
//			        if (matcher.matches()) {
//			            System.out.println("Matched");
//			        } else {
//			            System.out.println("Not Matched");
//			            //addFieldError("bean.expected_draft","Please enter maximum 2 digit after Decimal point");
//			            addFieldError("bean.concession_pct","Please enter in \"xxxxxxxx.xx\" Format for Decimal value");
//						found = true;				
//			        		}
//						}
//					}
//					catch(NumberFormatException ex)
//					{
//						found = true;
//					}
//				}	
//			}
	        /* 'Concession Percentage' Decimal Field validation ends */	  
	        
	        
			
		
		}
	       			
		if (found)
		{		
//			String[] gridId={"CalinfDetail_grid_id"};
//			String[] ebeanClassName={CALINFDetailEBean.class.getName()};
			
			try {
				//ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
				System.out.println(found);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
//			if(pageName.equals("add"))
//			{
//			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
//			}
//			
//			else 
				
			if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			
			return (Object) new Object[] {pageName,getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	 
		
	}
	
	/*********************************************************************
	*
	* Method Name:			validateCalinfDetailAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
//	private Object validateCalinfDetailAddEdit(HttpServletRequest request,
//			HttpServletResponse response, Object actn, String pageName) {
//		
//		boolean found = false;
//		
//		if (actn != null)
//		{
//			detailBean = ((CALINFAction) actn).getDetailBean();
//		}
//				
//		if (detailBean != null) {
//			
//			/* ***************************************
//			 * Mandatory Field Validation Starts 
//			 * *************************************** */
//			
//			if (detailBean.getCargo_type()== null || detailBean.getCargo_type().length() <= 0) {
//				addFieldError("detailBean.cargo_type","Cargo Type is Required.");
//				found = true;
//			}
//						
//		}
//		
//		ControllerUtil.setActiveTag(request, "1");
//		
//		if (found)
//		{		
//			String[] gridId={"CalinfDetail_grid_id"};
//			String[] ebeanClassName={CALINFDetailEBean.class.getName()};
//			
//			try {
//				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}			
//			if(pageName.equals("add"))
//			{
//			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
//			}
//			else if(pageName.equals("edit"))
//			{
//			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
//			}
//			return (Object) new Object[] { pageName, getFieldErrors() };
//		} 
//		else
//		{
//			return null;
//		}
//						
//		}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String applicationNO= request.getParameter("application_number_rs");
		String applicationDate= request.getParameter("application_date_s_rs");
		String applicantName= request.getParameter("applicant_name_rs");
		String licenseCat= request.getParameter("license_category_rs");
		String licenseType= request.getParameter("license_type_rs");
		String party= request.getParameter("party_rs");
		String permitArea= request.getParameter("license_area_id_rs");
		String operation = request.getParameter("operation_rs");
		String validFrom= request.getParameter("valid_from_s_rs");
		String validTo = request.getParameter("valid_till_s_rs");
		String statusFlag= request.getParameter("status_flag_rs");
		String approveFlag= request.getParameter("approval_rejection_flag_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(applicationNO == null)
		{
			applicationNO = "";
		}
		if(applicationDate == null)
		{
			applicationDate = "";
		}		
		if(applicantName == null)
		{
			applicantName = "";
		}
		if(licenseCat == null)
		{
			licenseCat = "";
		}
		if(licenseType == null)
		{
			licenseType = "";
		}		
		if(party == null)
		{
			party = "";
		}		
		if(permitArea == null)
		{
			permitArea = "";
		}
		if(operation == null)
		{
			operation = "";
		}
		if(validFrom == null)
		{
			validFrom = "";
		}
		if(validTo == null)
		{
			validTo = "";
		}
		if(statusFlag == null)
		{
			statusFlag = "";
		}	
		if(approveFlag == null)
		{
			approveFlag = "";
		}	
		
		String[] obArry = {
				applicationNO,
				applicationDate,
				applicantName,
				licenseCat,
				licenseType,
				party,
				permitArea,
				operation,
				validFrom,
				validTo,
				statusFlag,	
				approveFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LicenseApprovalShowViewEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
}