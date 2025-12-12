package controller.portOperation.transaction.licenseRenewal;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.licenseApplication.LicenseApplicationEBean;
import model.portOperation.transaction.licenseRenewal.ILicenseRenewalSBeanGeneric;
import model.portOperation.transaction.licenseRenewal.LicenseRenewalDetailEBean;
import model.portOperation.transaction.licenseRenewal.LicenseRenewalShowViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class LicenseRenewalAction extends CommonActionHandler {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Transaction.Port Entry Permit renewal.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Port Entry Permit renewal.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Port Entry Permit renewal.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Port Entry Permit renewal.View";
	//private static final String UPLOAD_PAGE_NAME="Port Operation.Transaction.License Application Approval.Upload";
	
	ILicenseRenewalSBeanGeneric objLocalRemote = null;
	private LicenseApplicationEBean bean;
	private LicenseRenewalDetailEBean detailBean;
		
	private ArrayList<CntCombo> statusDesc;
	private ArrayList<CntCombo> appRejDesc;
	private ArrayList<CntCombo> concessionDesc;
	
			
	public LicenseRenewalDetailEBean getDetailBean() {
		return detailBean;
	}
	public void setDetailBean(LicenseRenewalDetailEBean detailBean) {
		this.detailBean = detailBean;
	}
	public ArrayList<CntCombo> getAppRejDesc() {
		return appRejDesc;
	}
	public void setAppRejDesc(ArrayList<CntCombo> approvalDesc) {
		this.appRejDesc = approvalDesc;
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
	public LicenseRenewalAction() {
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
		appRejDesc = new ArrayList<CntCombo>();
		/*licenseFeeDesc = new ArrayList<CntCombo>();
		appRejectDesc = new ArrayList<CntCombo>(); 
		surrenderDesc = new ArrayList<CntCombo>();
		terminationDesc = new ArrayList<CntCombo>();*/
		
		
		statusDesc.add(new CntCombo("D", "Draft"));
		statusDesc.add(new CntCombo("S", "Submit"));		
		
		appRejDesc.add(new CntCombo("N", "Pending"));
		appRejDesc.add(new CntCombo("A", "Approved"));
		appRejDesc.add(new CntCombo("R", "Rejected"));
		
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
	
	private ILicenseRenewalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LicenseRenewalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILicenseRenewalSBeanGeneric) obj;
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
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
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
			((LicenseRenewalAction) actn).setBean(ret);
		}
		ControllerUtil.multiEntryClean(request);		 // M.E. ***********
		
		@SuppressWarnings("rawtypes")
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getLicenseRenewalDetailEBean().toArray(), LicenseRenewalDetailEBean.class.getName());
				
		ret.setLicenseRenewalDetailEBean(null);
				
		if (ret != null) {
						
			ControllerUtil.setShowPageGridData(request,"licenseRenewalGridId",detailList,LicenseRenewalDetailEBean.class.getName());			
		}		
		ControllerUtil.multiEntryArrangeAll("licenseRenewalGridId", request, detailList,actn); // M.E. *******
		
				
		/* Open Edit Page in View Mode Only when
		 * CALINF Approval Status will be either any of the following
		 * S ->Submit
		 * D ->Draft
		 * */
		/*detailBean = ((LicenseRenewalAction) actn).getDetailBean();
		//LicenseRenewalDetailEBean dtlEBean = (LicenseRenewalDetailEBean)ret.getLicenseRenewalDetailEBean();
		if( detailBean.getApproval_rejection_flag().equalsIgnoreCase("A") || detailBean.getApproval_rejection_flag().equalsIgnoreCase("R") )
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		else*/
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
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
			bean = ((LicenseRenewalAction) actn).getBean();
		}
		LicenseApplicationEBean oldBean = (LicenseApplicationEBean) objLocalRemote.getByPK(new String[]{bean.getLicense_document_number(),bean.getLicense_amendment_number()});
		
		///Added for ZONE-Id
		ControllerUtil.setAuditInfo(request, bean);
	
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 
		 bean.setZone_id(zoneID);	
		
		///End
		 
		///License Renewal Detail added. 
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("licenseRenewalGridId",request); // M.E. ******
		bean.setLicenseRenewalDetailEBean(detailList);
			
		Object ret = objLocalRemote.edit(bean);
				
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"License Renewal Modified Successfully");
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
	* Method Name:			okClickForEditCalinf
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Cfs Application Detail  Tab of Edit Page.
	*
	********************************************************************/	
	public String okClickForEditLicenseRenewal(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		
		String ret = onOkClickForLicenseRenewalDetail(request,response,actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ret;
		
	}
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
	private String onOkClickForLicenseRenewalDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((LicenseRenewalAction) actn).getDetailBean();
		
		String[] otherGridIds = null;
		String[] otherEBeans = null;
			
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"licenseRenewalGridId",request,
				LicenseRenewalDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
		
		((LicenseRenewalAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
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
	public String onGridClickForLicenseRenewalDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((LicenseRenewalAction)actn).getDetailBean(), "licenseRenewalGridId", "bean", "detailBean", request);//AB:ME
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]= null;
		String otherEbean[]= null;
		
		// for view 
		String strPKs = (String) request.getParameter("pk");
		if(strPKs.equals(","))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
		else{
			StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
			String[] pkValArry = new String[stPkValues.countTokens()];
			if(pkValArry.length > 0)
			{
				int i = 0;
				while (stPkValues.hasMoreTokens())
					pkValArry[i++] = stPkValues.nextToken();
			}
			
			//CALINFHeaderEBean ret = (CALINFHeaderEBean)objLocalRemote.getByPK(pkValArry[0]);
			//CALINFHeaderEBean ret = (CALINFHeaderEBean)objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		// Added for View-mode 
			LicenseApplicationEBean ret = (LicenseApplicationEBean)((LicenseRenewalAction)actn).getBean();
			if(ret.getStatus_flag().equals("S") )
				{
//					ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//					ControllerUtil.enableViewMode(request);			
//					ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
//					return ControllerUtil.multiEntrySetForward(request, "edit");
				}// Added for View-mode 
			else{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				}
			ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		}
			return ControllerUtil.multiEntryGetForward(request);	//M.E.
			
	}
	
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
	@SuppressWarnings("unchecked")
	public String onGridDeleteClickForLicenseRenewalDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, LicenseRenewalDetailEBean.class, "licenseRenewalGridId", "bean", request);	//M.E.
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "LicenseRenewalDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{						
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("License Renewal Detail Deleted Successfully");
			System.out.println(al);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			ControllerUtil.setPageSuccessMessage(request,
//					"CALINF Application Detail Deleted Successfully");
		} 
		else
		{			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can not Delete License Renewal Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);	
		}
		
		ControllerUtil.setActiveTag(request, "1");				
		
		//Added
//		String gridIds[]={"CalinfDetail_grid_id"};
//		String ebeanClassName[]={CALINFDetailEBean.class.getName()};				
//		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		//Added
		return ControllerUtil.multiEntryGetForward(request);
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
		
		
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("okClickForEditLicenseRenewal")) 
		{
		return validateLicenseDetailAddEdit(request, response, actn, "edit");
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
		if (actn != null)
		{
			bean = ((LicenseRenewalAction) actn).getBean();
		}
		
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
//	        /* 'Concession Percentage' Decimal Field validation Starts */	  
//	        if(bean.getConcession_flag().equalsIgnoreCase("Y")){
//	        	if(bean.getConcession_pct() == null || bean.getConcession_pct().isEmpty()==true ){
//	        		addFieldError("bean.concession_pct","Concession Percentage is required while Concession is \'Yes\'");
//					found = true;
//	        	}
//	        }
//	        
//	        /* 'Concession Percentage' Decimal Field validation ends */	  
	        
			
		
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
	* Method Name:			validateCalinfDetailAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	private Object validateLicenseDetailAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			detailBean = ((LicenseRenewalAction) actn).getDetailBean();
		}
				
		if (detailBean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
		/*if(detailBean.getRen_application_number() == null || detailBean.getRen_application_number().isEmpty()== true){
			addFieldError("detailBean.ren_application_number","Renewal Application Number is required");
			found = true;
		}
		if(detailBean.getValid_from() == null || detailBean.getValid_from_s() == null || detailBean.getValid_from_s().trim().length() < 0){
			addFieldError("detailBean.valid_from_s","Valid From Date is required");
			found = true;
		}*/
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getRen_application_number(),"Renewal Application Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("detailBean.ren_application_number",chkFldErrMsg);
				found = true;
			}
		
		/***** Date field Mandatory validation starts *****/
			
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getRen_application_date(),"Application Date","D$LECD", null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("detailBean.ren_application_date_s",chkFldErrMsg);
				found = true;
			}
		chkFldErrMsg = ValidateUtil.chkFld(detailBean.getValid_from(),"Valid From","MD$GECD", null, null); 
		if (chkFldErrMsg != null) { 
			addFieldError("detailBean.valid_from_s",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg = ValidateUtil.chkFld(detailBean.getValid_till(),"Valid Till","MD$GEUD", bean.getValid_from(), "Valid From"); 
		if (chkFldErrMsg != null) { 
			addFieldError("detailBean.valid_till_s",chkFldErrMsg);
			found = true;
		}
		/*if(detailBean.getValid_till() == null || detailBean.getValid_till_s() == null || detailBean.getValid_till_s().trim().length() < 0){
			addFieldError("detailBean.valid_till_s","Valid Till Date is required");
			found = true;
		}*/
		/***** Date field Mandatory validation ends *****/
		
		
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
			
		
			/* 'Valid From & Valid Till' field validation starts */						
			
			/*String s= ModelUtil.dateYYYYToString(new Date());			
									
			if (detailBean.getValid_from()!= null && detailBean.getValid_till()!= null ){
				if(detailBean.getValid_from().after(detailBean.getValid_till()))
				{
				addFieldError("detailBean.valid_from_s","Valid From Date should be before Valid Till Date");
				found = true;
				}
				if( detailBean.getValid_from_s().equals(s)){
				System.out.println(detailBean.getValid_from());
				}
				else if (detailBean.getValid_from().before(new Date()) ) {
				addFieldError("detailBean.valid_from_s","Valid From Date should not be before the Current Date");
				found = true;
				}
			}*/
			/* 'Valid From & Valid Till' field validation ends */
			
			/* 'Rejection Reason' field validation starts */
			if(detailBean.getApproval_rejection_flag()!=null || detailBean.getApproval_rejection_flag().isEmpty()==false)	
				if(detailBean.getApproval_rejection_flag().equalsIgnoreCase("R")){
					if(detailBean.getRejection_reason()== null || detailBean.getRejection_reason().isEmpty()==true){
						addFieldError("detailBean.rejection_reason","Rejection Reason is required if rejected.");
						found = true;
					}
					detailBean.setApproval_rejection_flag("N");
				}
								
			/* 'Rejection Reason' field validation ends */
			
			
			
						
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridId={"licenseRenewalGridId"};
			String[] ebeanClassName={LicenseRenewalDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
//			if(pageName.equals("add"))
//			{
//			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
//			}
//			else 
			if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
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
		String LicenseCardNo = request.getParameter("license_card_number_rs");
		String statusFlag= request.getParameter("statusDesc_rs");
		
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
		if(LicenseCardNo == null)
		{
			LicenseCardNo = "";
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
				LicenseCardNo,
				statusFlag,					
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LicenseRenewalShowViewEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}

}
