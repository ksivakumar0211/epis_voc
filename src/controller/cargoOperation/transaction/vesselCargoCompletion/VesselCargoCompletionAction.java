package controller.cargoOperation.transaction.vesselCargoCompletion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.vesselCargoCompletion.IVesselCargoCompletionSBeanGeneric;
import model.cargoOperation.transaction.vesselCargoCompletion.VesselCargoCompletionEBean;
import model.cargoOperation.transaction.vesselCargoCompletion.VesselNoCompletionViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class VesselCargoCompletionAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Vessel Cargo Completion.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Vessel Cargo Completion.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Vessel Cargo Completion.Show";
	
	
	IVesselCargoCompletionSBeanGeneric objLocalRemote = null;
	//private ArrayList<CntCombo> delFlagDesc;
	private VesselCargoCompletionEBean bean;
	
//	public ArrayList<CntCombo> getDelFlagDesc() {
//		return delFlagDesc;
//	}
//	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
//		this.delFlagDesc = delFlagDesc;
//	}
	public VesselCargoCompletionEBean getBean() {
		return bean;
	}
	public void setBean(VesselCargoCompletionEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public VesselCargoCompletionAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
//		delFlagDesc = new ArrayList<CntCombo>();
//		
//		delFlagDesc.add(new CntCombo("Y", "Yes"));
//		delFlagDesc.add(new CntCombo("N", "No"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselCargoCompletionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselCargoCompletionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselCargoCompletionSBeanGeneric) obj;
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
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,VesselCargoCompletionEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		25-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((VesselCargoCompletionAction) actn).getBean();			
		}

		ControllerUtil.setAuditInfo(request, bean);

		///Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
        
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Vessel Cargo Completion Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);			
		}
		
		((VesselCargoCompletionAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
       
		this.getSession(zone);
		
		String strPK = (String) request.getParameter("pk");
				
		VesselCargoCompletionEBean ret = (VesselCargoCompletionEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((VesselCargoCompletionAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	public void getSession(String zone_id) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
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
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((VesselCargoCompletionAction) actn).getBean();
		}
		VesselCargoCompletionEBean oldBean = (VesselCargoCompletionEBean) objLocalRemote.getByPK(bean.getVcc_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Vessel Cargo Completion Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				delete specified exemption 
	*
	********************************************************************/
	  public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		/*StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}*/

		Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Cargo Completion Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		//return editEmployee(request, response, actn, pkValArry[0]);
		return show(request,response,actn);

	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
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
		Object[] user = { 
				sesInfo.getUserInfo().getUser_id(),				
				sesInfo.getUserInfo().getLastLoginDate() 
				};
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselCargoCompletionEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		27-APR-2012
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
	* Date of Creation:		27-APR-2012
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
			bean = ((VesselCargoCompletionAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			/* 'Exempt Code' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
			/* 'Description' Field validation Ends */
			
			/* 'Description' Field validation Starts */
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getImp_comp_date(),"Import Cargo Completion Date Time","DT$LECDT",null, null); 
//			if (chkFldErrMsg != null) { 
//				addFieldError("bean.imp_comp_date_s",chkFldErrMsg);
//				found = true;
//			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getExp_comp_date(),"Export Cargo Completion Date","D$LECD",null, null); 
//			if (chkFldErrMsg != null) { 
//				addFieldError("bean.exp_comp_date_s",chkFldErrMsg);
//				found = true;
//			}
			
			String s= ModelUtil.dateToString(new Date());			
			
			/** Below validation has been commented by Prosenjit on 07.03.2013, as per UATMOM. **/
			/*if ( bean.getImp_comp_date() == null || bean.getImp_comp_date_s() == null) {
				if(bean.getExp_comp_date() == null || bean.getExp_comp_date_s() == null){
				addFieldError("bean.imp_comp_date_s","Either Import Cargo Completion Date Time or Export Cargo Completion Date is required.");
				found = true;
			  }
			}*/		
			
						
		}
		if (found)
		{	
			try {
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
		
		String vessselNo = request.getParameter("vessel_no_rs");	//new field added on 31.05.2013,as instructed by Subhabrata da
		String vesNameDesc = request.getParameter("vesselNameDesc_rs");
		String impDt = request.getParameter("import_cargo_commence_date_s_rs");
		String impCompDt = request.getParameter("imp_comp_date_s_rs");
		String expDt = request.getParameter("export_cargo_commence_date_s_rs");
		String expCompDt = request.getParameter("exp_comp_date_s_rs");
//		String exempPct = request.getParameter("exemp_pct_rs");
//		String exempServ= request.getParameter("exemp_service_code_rs");
//		String delFlag = request.getParameter("delFlagDesc_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
	    String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		this.getSession(zone);
		
		
		if(vesNameDesc == null)
		{
			vesNameDesc = "";
		}
		if(impDt == null)
		{
			impDt = "";
		}
		if(impCompDt == null)
		{
			impCompDt = "";
		}
		if(expDt == null)
		{
			expDt = "";
		}
		if(expCompDt == null)
		{
			expCompDt = "";
		}
		/*if(exempPct == null)
		{
			exempPct = "";
		}
		if(exempServ == null)
		{
			exempServ = "";
		}
		if(delFlag == null)
		{
			delFlag = "";
		}	*/	
		
		String[] obArry = {
				vessselNo,
				vesNameDesc,
				impDt,
				impCompDt,
				expDt,
				expCompDt,
				/*exempPct,
				exempServ,
				delFlag,*/
				
				//delFlagDesc,
				//sesInfo.getUserInfo().getUser_id(),
				//sesInfo.getUserInfo().getSelectedZoneID(),
				zone
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselCargoCompletionEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		09-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
		/** added on 05.06.2013 **/
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone =sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNo(zone);
		if (ret != null)
		try {	
			//ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
			ControllerUtil.setLookupResult(request, response, ret, VesselNoCompletionViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	// Added By Prosenjit@05-06-2013
	public String lookUpAutoVesselNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAjaxReturnData(request,response,  
				objLocalRemote.lookUpAutoVesselNo(new String[]{"vesselName","%"+request.getParameter("term")+"%",
																	"zoneId",zoneId}));
		return "ajaxReturn";
	}



}
