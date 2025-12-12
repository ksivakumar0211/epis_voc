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


package controller.portOperation.transaction.licenseApplication;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.licenseApplication.ILicenseApplicationSBeanGeneric;
import model.portOperation.transaction.licenseApplication.IdProofViewEBean60;
import model.portOperation.transaction.licenseApplication.LicenseApplicationEBean;
import model.portOperation.transaction.licenseApplication.LicenseCategoryViewEBean;
import model.portOperation.transaction.licenseApplication.LicenseShowViewEBean;
import model.portOperation.transaction.licenseApplication.LicenseTypeViewEBean;
import model.portOperation.transaction.licenseApplication.OperationModeViewEBean61;
import model.portOperation.transaction.licenseApplication.PartyView1EBean59;
import model.portOperation.transaction.licenseApplication.PermitAreaView1EBean62;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class LicenseApplicationAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Application.Port Entry Permit Issue.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Application.Port Entry Permit Issue.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Application.Port Entry Permit Issue.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Application.Port Entry Permit Issue.View";
	//private static final String UPLOAD_PAGE_NAME="Port Operation.Application.License Application.Upload";
	
	ILicenseApplicationSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusDesc;
	private ArrayList<CntCombo> concessionDesc;
	
	
	private LicenseApplicationEBean bean;
	//private CALINFDetailEBean detailBean;
	
	
		
	public ArrayList<CntCombo> getConcessionDesc() {
		return concessionDesc;
	}
	public void setConcessionDesc(ArrayList<CntCombo> concessionDesc) {
		this.concessionDesc = concessionDesc;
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
		
	
	
	// Default Constructor
	public LicenseApplicationAction() {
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
		/*licenseFeeDesc = new ArrayList<CntCombo>();
		appRejectDesc = new ArrayList<CntCombo>(); 
		surrenderDesc = new ArrayList<CntCombo>();
		terminationDesc = new ArrayList<CntCombo>();*/
		
		
		statusDesc.add(new CntCombo("D", "Draft"));
		statusDesc.add(new CntCombo("S", "Submit"));
		
		/* Achintya Start - 24112012 - Bug Fixed
		 * Action Taken: Blocked Red Color Error full Code; 
		 *         		  and re-write the Code with nearest possible option, which is error free*/
//		statusFlagDesc.add(new CntCombo("A", "Approve")); //Priyanka Added
		statusDesc.add(new CntCombo("A", "Approve")); //Priyanka Added
		/* Achintya End - 24112012 - Bug Fixed */
		
		concessionDesc.add(new CntCombo("S", "--Select--"));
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
	
	private ILicenseApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LicenseApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILicenseApplicationSBeanGeneric) obj;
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
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				//"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,LicenseApplicationEBean.class.getName());
		
		return "add"; // Forward name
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
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);	// M.E. *************
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		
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
			bean = ((LicenseApplicationAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		///Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
        
		 
        //  Detail Part
//		@SuppressWarnings("rawtypes")
//		ArrayList detailList = ControllerUtil.multiEntryCollectAll("CalinfDetail_grid_id",request); 	// M.E. *******
		
		//bean.setCalinfDetailEBean(detailList);		
		
		
		// Duplicate checking starts of Application Number in the table for Manual Entry 
//		Object ret = null;
//		String rtn = duplicateEntryCheck(bean);
//		
//		if(rtn.equalsIgnoreCase("Y")){
//			ControllerUtil.setPageErrorMessage(request, "License Application Number is already Exist");
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//			return ControllerUtil.multiEntrySetForward(request, "add");
//		}
//		else if(rtn.equalsIgnoreCase("N")){
//			ret = objLocalRemote.add(bean);
//		}
		// Duplicate checking ends of Application Number in the table for Manual Entry 
		
		// Duplicate checking starts for Permit Description in the table for Manual Entry 
				Object ret = null;
				Boolean val = objLocalRemote.duplicatePermitDescription(bean);
				if(val){
					ControllerUtil.setPageErrorMessage(request, "License Application Number is already Exist");
					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
					return ControllerUtil.multiEntrySetForward(request, "add");
				}
				else {
					ret = objLocalRemote.add(bean);
				}
		// Duplicate checking ends for Permit Description in the table for Manual Entry
				
						
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"License Application Added Successfully - "+((String[])ret)[1]);
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);		
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}
		
		ControllerUtil.multiEntryClean(request);
		((LicenseApplicationAction) actn).setBean(null);
		
		showForAdd(request, response);
		return "add";
		//return show(request,response,actn); // Forward name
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
		
		LicenseApplicationEBean ret = (LicenseApplicationEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		if (actn != null)
		{
			((LicenseApplicationAction) actn).setBean(ret);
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
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * License Application Status will be either any of the following
		 * S ->Submit {view-mode}
		 * D ->Draft  {edit-mode}
		 * */
		
		if( ret.getStatus_flag().equals("S") )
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
			bean = ((LicenseApplicationAction) actn).getBean();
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
			ControllerUtil.setPageSuccessMessage(request,"License Application Modified Successfully");
		}
		else
		{		
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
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
	
	/*public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);		// M.E. *************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); 		// M.E. ***************
	}	*/
	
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

	/*public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((LicenseApplicationAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);		 
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();		 
		 //bean.setZone_id(zoneID);	
		
		Object ret = objLocalRemote.upload(bean);		
		
		if (((String[])ret)[0].equals("success")) {
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
			//Procedure Call Complete
			
			ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		((LicenseApplicationAction) actn).setBean(null);
		return show(request,response,actn);
	}*/
	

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
	
	/*public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CALINF')}");
				cs.execute();
				conn.close();
									
				return new String[] { "success",""};
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();				
				return new String[] { "err", e.getMessage() };
				
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		}
	}// End of Method.
*/	
	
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
		
		if(pkValArry[2].equalsIgnoreCase("D") || pkValArry[2].equalsIgnoreCase("Draft"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("License Application Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//				ControllerUtil.setPageSuccessMessage(request,
//								"CALINF Application Deleted Successfully");
			} 
			else {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("License Application");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
			}
		}
		else
		{
//			ControllerUtil.setPageErrorMessage(request, "Can not Delete this CALINF, the Application Status is not in Draft mode...");
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			/*al.add("Can't Delete License Application...");
			al.add("Status is not in Draft Mode");*/
			al.add("Only Draft Records can be deleted");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
			
			
		return show(request,response,actn);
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
	
		public String lookUpLicenseCategory(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateLicenseCategoryLookUp(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, LicenseCategoryViewEBean.class.getName());
		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	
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
	public String lookUpLicenseType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		String paramLists = (String) request.getParameter("paramLists");

		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populateLicenseTypeLookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LicenseTypeViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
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
	public String lookUpIDProof(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings(value = "rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIDProofLookUp(null);
		//ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateAgentCodeLookUp(params);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, IdProofViewEBean60.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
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
	public String lookUpPartyCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePartyLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PartyView1EBean59.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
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
	public String lookUpLicenseArea(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLicenseAreaLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PermitAreaView1EBean62.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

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
	public String lookUpOperation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateOperationLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, OperationModeViewEBean61.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	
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
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((LicenseApplicationAction) actn).getBean();
		}
		
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Voyage Number' Field validation Starts */
			/*if (bean.getApplication_number() == null || bean.getApplication_number().length() <= 0) {
				addFieldError("bean.application_number","Application Number is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getApplication_number(),"Application Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.application_number",chkFldErrMsg);
				found = true;
			}
			/* 'Voyage Number' Field validation Ends */
			
			/*if (bean.getApplicant_name() == null || bean.getApplicant_name().length() <= 0) {
				addFieldError("bean.applicant_name","Applicant Name is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getApplicant_name(),"Applicant Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.applicant_name",chkFldErrMsg);
				found = true;
			}
			
			/*if (bean.getLicense_category() == null || bean.getLicense_category().length() <= 0) {
				addFieldError("bean.license_category","License Category is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLicense_category(),"License Category","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.license_category",chkFldErrMsg);
				found = true;
			}
			
			/*if (bean.getLicense_type_id() == null || bean.getLicense_type_id().length() <= 0) {
				addFieldError("bean.license_type_id","License Type is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLicense_type_id(),"License Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.license_type_id",chkFldErrMsg);
				found = true;
			}
			
			/*if (bean.getId_proof() == null || bean.getId_proof().length() <= 0) {
				addFieldError("bean.id_proof","ID Proof is Required.");
				found = true;
			}*/
			//Commented By Nivedita as instructed by Subhabrata da
		/*	chkFldErrMsg = ValidateUtil.chkFld(bean.getId_proof(),"ID Proof","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.id_proof",chkFldErrMsg);
				found = true;
			}*/
			
			/*if (bean.getId_proof_type() == null || bean.getId_proof_type().length() <= 0) {
				addFieldError("bean.id_proof_type","ID Proof Type  is Required.");
				found = true;
			}*/
			
			//Commented By Nivedita as instructed by Subhabrata da
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getId_proof_type(),"ID Proof Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.id_proof_type",chkFldErrMsg);
				found = true;
			}*/
			
			/*if (bean.getOrganization_name() == null || bean.getOrganization_name().length() <= 0) {
				addFieldError("bean.organization_name","Organization Name is Required.");
				found = true;
			}*/
			//Commented By Nivedita as instructed by Subhabrata da
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getOrganization_name(),"Organization Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.organization_name",chkFldErrMsg);
				found = true;
			}*/
			
			/*if (bean.getReg_no() == null || bean.getReg_no().length() <= 0) {
				addFieldError("bean.reg_no","Registration Number is Required.");
				found = true;
			}*/
			
			//Commented By Nivedita as instructed by Subhabrata da
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getReg_no(),"Registration Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.reg_no",chkFldErrMsg);
				found = true;
			}*/
			
			/*if (bean.getParty_code() == null || bean.getParty_code().length() <= 0) {
				addFieldError("bean.party_code","Party Code is Required.");
				found = true;
			}*/
			
			//Commented By Nivedita as instructed by Subhabrata da
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getParty_code(),"Party","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.party_code",chkFldErrMsg);
				found = true;
			}*/
			
			/*if (bean.getLicense_area_id() == null || bean.getLicense_area_id().length() <= 0) {
				addFieldError("bean.license_area_id","License Area is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLicense_area_id(),"License Area","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.license_area_id",chkFldErrMsg);
				found = true;
			}
			
			/*if (bean.getOperation_code() == null || bean.getOperation_code().length() <= 0) {
				addFieldError("bean.operation_code","Operation is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOperation_code(),"Operation","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.operation_code",chkFldErrMsg);
				found = true;
			}
			
			/*if (bean.getLicense_purpose() == null || bean.getLicense_purpose().length() <= 0) {
				addFieldError("bean.license_purpose","License Purpose is Required.");
				found = true;
			}*/	
			//Commented By Nivedita as instructed by Subhabrata da
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getLicense_purpose(),"License Purpose","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.license_purpose",chkFldErrMsg);
				found = true;
			}*/
			
			/***** Date field Mandatory validation starts *****/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getValid_from(),"Valid From","MD$GECD", null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.valid_from_s",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getValid_till(),"Valid Till","MD$GEUD", bean.getValid_from(), "Valid From"); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.valid_till_s",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getApplication_date(),"Application Date","MD$LECD", null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.application_date_s",chkFldErrMsg);
				found = true;
			}
			/***** Date field Mandatory validation ends *****/
			/*if (bean.getValid_from()== null || bean.getValid_from_s()== null || bean.getValid_from_s().trim().length() <= 0) {
				addFieldError("bean.valid_from_s","Valid From is Required.");
				found = true;
			}
			if (bean.getValid_till()== null || bean.getValid_till_s()== null || bean.getValid_till_s().trim().length() <= 0) {
				addFieldError("bean.valid_till_s","Valid Till is Required.");
				found = true;
			}
			if (bean.getApplication_date()== null || bean.getApplication_date_s()== null || bean.getApplication_date_s().trim().length() <= 0) {
				addFieldError("bean.application_date_s","Application Date is Required.");
				found = true;
			}*/
			/* Date field Mandatory validation ends */
			
			/* 'Valid From & Valid Till' field validation starts */
			
			//String s= ModelUtil.dateYYYYToString(new Date());			
						
			
			/*if (bean.getValid_from()!= null && bean.getValid_till()!= null ){
				if(bean.getValid_from().after(bean.getValid_till()))
				{
				addFieldError("bean.valid_from_s","Valid From should be before Valid Till");
				found = true;
				}
				if( bean.getValid_from_s().equals(s)){
				System.out.println(bean.getValid_from());
				}
				else if (bean.getValid_from().before(new Date()) ) {
				addFieldError("bean.valid_from_s","Valid From should not be before the Current Date");
				found = true;
				}
			}*/
			
			/*if (bean.getApplication_date()!= null && bean.getApplication_date_s()!= null && bean.getApplication_date_s().trim().length() > 0 ){
				
				if( bean.getApplication_date_s().equals(s)){
					System.out.println(bean.getValid_from());
					}
				else if (bean.getApplication_date().after(new Date()) ) {
					addFieldError("bean.application_date_s","Application Date should not be Future Date");
					found = true;
					}			
			}*/
			
//			if (bean.getExpected_departure_date()!= null && bean.getExpected_departure_date_s().trim().length() <= 0 ){
//				if( bean.getExpected_arrival_date_s().equals(s)){
//					System.out.println(bean.getExpected_arrival_date_s());
//					}
//				else if (bean.getExpected_arrival_date().before(new Date()) ) {
//				addFieldError("bean.expected_departure_date_s","Expected Date & Time of Departure should not be before the System Date.");
//				found = true;
//				}
//				
//			}
			
			/* 'Expected Date & Time of Departure' field validation ends */
							
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			/* 'Concession Percentage' Conditional Mandatory Field validation Starts */	  
	        if(bean.getConcession_flag().equalsIgnoreCase("Y")){
	        	if(bean.getConcession_pct() == null || bean.getConcession_pct().isEmpty()==true ){
	        		addFieldError("bean.concession_pct","Concession Percentage is required while Concession is \'Yes\'.");
					found = true;
					bean.setConcession_flag("S");
	        	}
	        }
	        
	        /* 'Concession Percentage' Conditional Mandatory Field validation ends */	  
			/* 'Concession Percentage' DECIMAL Field validation Starts */	
			chkFldErrMsg = ValidateUtil.chkFld(bean.getConcession_pct(),"Concession Percentage","PF#10,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.concession_pct",chkFldErrMsg);
				found = true;
				bean.setConcession_flag("S");
			}
			/*if( bean.getConcession_pct() != null && bean.getConcession_pct().trim().length() > 0  ) 
			{
	        	try {
					Long var = Long.parseLong(bean.getConcession_pct());
					if(var < 0 || var > 100)
					{
						addFieldError("bean.concession_pct", "Please Enter value between 0 to 100 for Concession Percentage");
						found = true;
					}
//					else if(bean.getConcession_pct().length() > 3)
//					{
//						addFieldError("bean.concession_pct", "Please Enter maximum 8 digits for Numeric value");
//						found = true;
//					}
	        	}
				catch(Exception e){
			        try {
						Double expDouble = Double.parseDouble(bean.getConcession_pct());
						if(expDouble < 0.0 || expDouble > 100.0)
						{
							addFieldError("bean.concession_pct", "Please Enter value between 0 to 100 for Concession Percentage");
							found = true;
						}
						else
						{
							String rgString = "^[0-9]{1,3}+(\\.[0-9]{1,2})?$";
							CharSequence inputStr = bean.getConcession_pct().toString();
					        //CharSequence inputStr = "write your input string that need to be validated";
					        Pattern pattern = Pattern.compile(rgString);
					        Matcher matcher = null;
					        matcher = pattern.matcher(inputStr);
				        
				        if (matcher.matches()) {
				            System.out.println("Matched");
				        } else {
				            System.out.println("Not Matched");
				            addFieldError("bean.concession_pct","Please enter 2 digit after Decimal point");
				            //addFieldError("bean.concession_pct","Please enter in \"xxxxxxxx.xx\" Format for Decimal value");
							found = true;				
				        		}
							}
						
			        }
					catch(NumberFormatException ex)
					{
						addFieldError("bean.concession_pct", "Please Enter a Numeric value for Concession Percentage");
						found = true;
					}
		        	
				}
			}*/
			/*if( bean.getConcession_pct() != null && bean.getConcession_pct().trim().length() > 0  ) 
			{
	        	try {
					Long var = Long.parseLong(bean.getConcession_pct());
					if(var < 0)
					{
						addFieldError("bean.concession_pct", "Please Enter positive value for Concession Percentage");
						found = true;
					}
					else if(bean.getConcession_pct().length() > 8)
					{
						addFieldError("bean.concession_pct", "Please Enter maximum 8 digits for Numeric value");
						found = true;
					}
	        	}
				catch(Exception e){
		        try {
					Double expDouble = Double.parseDouble(bean.getConcession_pct());
					if(expDouble < 0.0)
					{
						addFieldError("bean.concession_pct", "Please Enter positive value for Concession Percentage");
						found = true;
					}
					else
					{
						String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
						CharSequence inputStr = bean.getConcession_pct().toString();
				        //CharSequence inputStr = "write your input string that need to be validated";
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
			        if (matcher.matches()) {
			            System.out.println("Matched");
			        } else {
			            System.out.println("Not Matched");
			            //addFieldError("bean.expected_draft","Please enter maximum 2 digit after Decimal point");
			            addFieldError("bean.concession_pct","Please enter in \"xxxxxxxx.xx\" Format for Decimal value");
						found = true;				
			        		}
						}
					}
					catch(NumberFormatException ex)
					{
						addFieldError("bean.concession_pct", "Please Enter a Numeric value for Concession Percentage");
						found = true;
					}
				}	
			}*/
	        /* 'Concession Percentage' Decimal Field validation ends */	  
	        
	        
	        
			
		
		}
	       			
		if (found)
		{		
//			String[] gridId={"CalinfDetail_grid_id"};
//			String[] ebeanClassName={CALINFDetailEBean.class.getName()};
			
			try {
				//ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
				//System.out.println(found);
				showForAdd(request, response);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			
			else if(pageName.equals("edit"))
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
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LicenseShowViewEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	/*********************************************************************
	*
	* Method Name:			openReport
	* Date of Creation:		15-December-2012
	* Author Name:			Soumita Chanda 
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/	
	public String openReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
				
		request.getSession().setAttribute("PARAM", strPKs.split(",")[0]);
		return "report";
	}
}