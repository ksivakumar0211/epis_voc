package controller.portOperation.transaction.licenseSurrender;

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

import model.portOperation.transaction.licenseApplication.LicenseApplicationEBean;
import model.portOperation.transaction.licenseSurrender.ILicenseSurrenderSBeanGeneric;
import model.portOperation.transaction.licenseSurrender.LicenseSurrenderShowViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
//import controller.portOperation.transaction.licenseApplication.LicenseApplicationAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class LicenseSurrenderAction extends CommonActionHandler {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//private static final String ADD_PAGE_NAME ="Port Operation.Transaction.License Surrender.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Gate pass surrender.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Gate pass surrender.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Gate pass surrender.View";
	//private static final String UPLOAD_PAGE_NAME="Port Operation.Transaction.License Application.Upload";
	
	ILicenseSurrenderSBeanGeneric objLocalRemote = null;
	
	//private ArrayList<CntCombo> statusDesc;
	private ArrayList<CntCombo> concessionDesc;
	//private ArrayList<CntCombo> surrenderDesc;
	private ArrayList<CntCombo> surndrTermDesc;
	
	
	//private ArrayList<CntCombo> terminationDesc;
	
	private LicenseApplicationEBean bean;
		
			
	public ArrayList<CntCombo> getConcessionDesc() {
		return concessionDesc;
	}
	public void setConcessionDesc(ArrayList<CntCombo> concessionDesc) {
		this.concessionDesc = concessionDesc;
	}
//	public ArrayList<CntCombo> getStatusDesc() {
//		return statusDesc;
//	}
//	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
//		this.statusDesc = statusDesc;
//	}
	
	public LicenseApplicationEBean getBean() {
		return bean;
	}
	public void setBean(LicenseApplicationEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getSurndrTermDesc() {
		return surndrTermDesc;
	}
	public void setSurndrTermDesc(ArrayList<CntCombo> surndrTermDesc) {
		this.surndrTermDesc = surndrTermDesc;
	}
//	public ArrayList<CntCombo> getSurrenderDesc() {
//		return surrenderDesc;
//	}
//	public void setSurrenderDesc(ArrayList<CntCombo> surrenderDesc) {
//		this.surrenderDesc = surrenderDesc;
//	}
//	public ArrayList<CntCombo> getTerminationDesc() {
//		return terminationDesc;
//	}
//	public void setTerminationDesc(ArrayList<CntCombo> terminationDesc) {
//		this.terminationDesc = terminationDesc;
//	}
	
		
	
	
	// Default Constructor
	public LicenseSurrenderAction() {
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
		//statusDesc = new ArrayList<CntCombo>();
		surndrTermDesc = new ArrayList<CntCombo>();
		concessionDesc = new ArrayList<CntCombo>();
		/*licenseFeeDesc = new ArrayList<CntCombo>();
		appRejectDesc = new ArrayList<CntCombo>(); */
		//surrenderDesc = new ArrayList<CntCombo>();
		//terminationDesc = new ArrayList<CntCombo>();
		
		
//		statusDesc.add(new CntCombo("D", "Draft"));
//		statusDesc.add(new CntCombo("S", "Submit"));		
		
		
		concessionDesc.add(new CntCombo("N", "No"));
		concessionDesc.add(new CntCombo("Y", "Yes"));
		
		/*licenseFeeDesc.add(new CntCombo("N", "No"));
		licenseFeeDesc.add(new CntCombo("Y", "Yes"));
		
		appRejectDesc.add(new CntCombo("N", "No"));
		appRejectDesc.add(new CntCombo("Y", "Yes"));*/
		
//		surrenderDesc.add(new CntCombo("T", "--Select--"));
//		surrenderDesc.add(new CntCombo("Y", "Surrender"));
//		surrenderDesc.add(new CntCombo("N", "Termination"));
		
		//terminationDesc.add(new CntCombo("N", "No"));
		//terminationDesc.add(new CntCombo("Y", "Yes"));
		
		surndrTermDesc.add(new CntCombo("", "--Select--"));
		surndrTermDesc.add(new CntCombo("S", "Surrender"));
		surndrTermDesc.add(new CntCombo("T", "Termination"));
		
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
	
	private ILicenseSurrenderSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LicenseSurrenderSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILicenseSurrenderSBeanGeneric) obj;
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
			((LicenseSurrenderAction) actn).setBean(ret);
		}
		
		if(ret.getSurrender_flag()!=null){
			if(ret.getSurrender_flag().equalsIgnoreCase("Y")){
				ret.setTrans_surndr_flag("S");
				ret.setTrans_surndr_date(ret.getSurrender_dt());
				ret.setTrans_surndr_resn(ret.getSurrender_reason());
			}
			else if(ret.getTermination_flag().equalsIgnoreCase("Y")){
				ret.setTrans_surndr_flag("T");
				ret.setTrans_surndr_date(ret.getTermination_dt());
				ret.setTrans_surndr_resn(ret.getTermination_reason());
			}
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * CALINF Approval Status will be either any of the following
		 * S ->Submit
		 * D ->Draft
		 * */
		
//		if( ret.getStatus_flag().equals("S") )
//		{
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//			ControllerUtil.enableViewMode(request);				
//		}
		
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
			bean = ((LicenseSurrenderAction) actn).getBean();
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
			ControllerUtil.setPageSuccessMessage(request,"License Surrender Modified Successfully");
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
			al.add("Can't Delete License Application...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
			
			
		return show(request,response,actn);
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
			bean = ((LicenseSurrenderAction) actn).getBean();
		}
		
		if (bean != null) {
						
			
	       /*'Concession Percentage' Decimal Field validation ends */	  
	        
	        /* 'Concession Percentage' Decimal Field validation Starts */	  
//	        if(bean.getConcession_flag().equalsIgnoreCase("Y")){
//	        	if(bean.getConcession_pct() == null || bean.getConcession_pct().isEmpty()==true ){
//	        		addFieldError("bean.concession_pct","Concession Percentage is required while Concession is \'Yes\'");
//					found = true;
//	        	}
//	        }
	        
	        /* 'Concession Percentage' Decimal Field validation ends */	  
	       
			if(bean.getTrans_surndr_flag() != null && bean.getTrans_surndr_flag().trim().length() > 0){
				if(bean.getTrans_surndr_flag().equalsIgnoreCase("S")){
					if(bean.getTrans_surndr_date_s() == null || bean.getTrans_surndr_date() == null ){
						addFieldError("bean.trans_surndr_date_s","Surrender Date is required while select \'Surrender\'.");
						found = true;
					}	
					if(bean.getTrans_surndr_resn() == null || bean.getTrans_surndr_resn().isEmpty() == true || bean.getTrans_surndr_resn().trim().length()<=0){
						addFieldError("bean.trans_surndr_resn","Surrender Reason is required.");
						found = true;
					}
				}
				else if(bean.getTrans_surndr_flag().equalsIgnoreCase("T")){
					if(bean.getTrans_surndr_date() == null || bean.getTrans_surndr_date_s() == null ){
						addFieldError("bean.trans_surndr_date_s","Termination Date is required while select \'Termination\'.");
						found = true;
					}	
					if(bean.getTrans_surndr_resn() == null || bean.getTrans_surndr_resn().isEmpty() == true || bean.getTrans_surndr_resn().trim().length()<=0){
						addFieldError("bean.trans_surndr_resn","Termination Reason is required.");
						found = true;
					}
				}
			}
			if(bean.getTrans_surndr_flag().equals("")){
				if(bean.getTrans_surndr_date_s() != null && bean.getTrans_surndr_date() != null || bean.getTrans_surndr_resn() != null && bean.getTrans_surndr_resn().isEmpty() == false && bean.getTrans_surndr_resn().trim().length()>0){
					addFieldError("bean.trans_surndr_flag","Please select Surrender/Termination.");
					found = true;
				}
			}
								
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
			
		String applicationNO =  ControllerUtil.getFieldValueFrmFilteredSearch("application_number",request);
		String applicationDate =  ControllerUtil.getFieldValueFrmFilteredSearch("application_date_s",request);
		String applicantName =  ControllerUtil.getFieldValueFrmFilteredSearch("applicant_name",request);
		String licenseCat =  ControllerUtil.getFieldValueFrmFilteredSearch("license_category",request);
		String licenseType =  ControllerUtil.getFieldValueFrmFilteredSearch("license_type_id",request);		
		String party =  ControllerUtil.getFieldValueFrmFilteredSearch("party",request);
		String permitArea =  ControllerUtil.getFieldValueFrmFilteredSearch("license_area_id",request);		
		String operation =  ControllerUtil.getFieldValueFrmFilteredSearch("operation",request);		
		String validFrom =  ControllerUtil.getFieldValueFrmFilteredSearch("valid_from_s",request);
		String validTo =  ControllerUtil.getFieldValueFrmFilteredSearch("valid_till_s",request);		
		String surrenderResn =  ControllerUtil.getFieldValueFrmFilteredSearch("surrender_desc",request);
		String terminationResn =  ControllerUtil.getFieldValueFrmFilteredSearch("termination_desc",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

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
				surrenderResn,
				terminationResn,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LicenseSurrenderShowViewEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; 
	}
	
	/*******************************************************************
	*
	* Method Name:			generateLicenseCardNo
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Function Call To Check duplicate data from Main table.
	*
	********************************************************************/
	private String generateLicenseCardNo (Object ob)
	{
		LicenseApplicationEBean obj = (LicenseApplicationEBean)ob;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		//String sql="SELECT PO_COMMON_UTILITY_PKG.DUP_CHK_IN_TAB_FN('PO_TH_CALINF_PCS','"+obj.getVoyage_number()+obj.getImo_number()+obj.getCall_sign()+"') FROM DUAL";
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_TH_LICENSE_TR','LC') FROM DUAL";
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
		
		return query;
	}// End of Method.
	//XML Upload ends	

}
