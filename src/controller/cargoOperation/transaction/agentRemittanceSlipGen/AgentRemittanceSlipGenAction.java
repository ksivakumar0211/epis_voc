package controller.cargoOperation.transaction.agentRemittanceSlipGen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.agentRemittanceSlipGen.AgentRemittanceSlipGenEBean;
import model.cargoOperation.transaction.agentRemittanceSlipGen.IAgentRemittanceSlipGenSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AgentRemittanceSlipGenAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Agent Remittance Slip Generation.Add";
	//private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Agent Remittance Slip Generation.Edit";
	//private static final String VIEW_PAGE_NAME ="Cargo Operation.Transaction.Agent Remittance Slip Generation.View";
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Agent Remittance Slip Generation.Show";
	
	
	IAgentRemittanceSlipGenSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> locationDesc;
	
	
	private AgentRemittanceSlipGenEBean bean;
	
	public ArrayList<CntCombo> getLocationDesc() {
		return locationDesc;
	}
	public void setLocationDesc(ArrayList<CntCombo> locationDesc) {
		this.locationDesc = locationDesc;
	}
	public AgentRemittanceSlipGenEBean getBean() {
		return bean;
	}
	public void setBean(AgentRemittanceSlipGenEBean bean) {
		this.bean = bean;
	}
	
	// Default Constructor
	public AgentRemittanceSlipGenAction() {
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
		locationDesc = new ArrayList<CntCombo>();
		
		locationDesc.add(new CntCombo("S", "--Please Select--"));
		locationDesc.add(new CntCombo("GG", "Green Gatepass Section"));
		locationDesc.add(new CntCombo("CP", "Checkpost Pass Section"));
		locationDesc.add(new CntCombo("CT", "Container Pass Section"));
		locationDesc.add(new CntCombo("VP", "Visitor Pass Section"));
		locationDesc.add(new CntCombo("ZB", "Zone B Pass Section"));
		
		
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
	
	private IAgentRemittanceSlipGenSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AgentRemittanceSlipGenSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAgentRemittanceSlipGenSBeanGeneric) obj;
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
		
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),
							ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
							ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,AgentRemittanceSlipGenEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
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
		
//		GatepassLicenseEBean gateBean = new GatepassLicenseEBean();
//		
//		Date currentDate = new Date();
//		
//		String cfs_date_s = ModelUtil.dateTimeYYYYToString(currentDate);
//		gateBean.setCfs_date_s(cfs_date_s);
//		gateBean.setCfs_date(ModelUtil.stringToDateTimeYYYY(cfs_date_s));
		
//		showForAdd(request, response);
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return ControllerUtil.multiEntrySetForward(request, "add");
		//return "add";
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

		/*if (actn != null) {
			bean = ((AgentRemittanceSlipGenAction) actn).getBean();			
		}

		ControllerUtil.setAuditInfo(request, bean);

		///Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 //bean.setZone_id(zoneID);
		 ///End
        
		 //closeDayRemittance
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Agent Remittance Slip Generation Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);			
		}
		
		((AgentRemittanceSlipGenAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
//		showForAdd(request, response);		
		return "add";*/ // Forward name
		
		
		return null;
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
       
		/*String strPK = (String) request.getParameter("pk");
				
		GatepassLicenseEBean ret = (GatepassLicenseEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((GatepassLicenseAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		ControllerUtil.enableViewMode(request);	
		
		return "edit";*/
		return null;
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
		
		/*if (actn != null)
		{
			bean = ((RemittanceSlipGenAction) actn).getBean();
		}
		GatepassLicenseEBean oldBean = (GatepassLicenseEBean) objLocalRemote.getByPK(bean.getGatepass_license_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Gatepass & License Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);*/
		return null;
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

		//String strPK = (String) request.getParameter("pk");
		/*StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}*/

		/*Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Gatepass & License Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		//return editEmployee(request, response, actn, pkValArry[0]);
		return show(request,response,actn);*/
		return null;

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
	/*private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { 
				sesInfo.getUserInfo().getUser_id(),				
				sesInfo.getUserInfo().getLastLoginDate() 
				};
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,RemittanceSlipGenEBean.class.getName());
		
		return "add"; // Forward name
	}*/
	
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
			bean = ((AgentRemittanceSlipGenAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getGatepass_no(),"Gate Pass Number","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.gatepass_no",chkFldErrMsg);
//				found = true;
//			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPassrate_code(),"Pass Rate Code","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.passrate_code",chkFldErrMsg);
//				found = true;
//			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPeriod(),"Period","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.period",chkFldErrMsg);
//				found = true;
//			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.rate",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getValid_to(),"Valid Upto","D$GEUD",bean.getValid_from(), "Valid From"); 
//			if (chkFldErrMsg != null) { 
//				addFieldError("bean.valid_to_s",chkFldErrMsg);
//				found = true;
//			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_person(),"No. of Person","MPI#6");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.no_of_person",chkFldErrMsg);
//				found = true;
//			}
			/*if(bean.getNo_of_person())
			if(Integer.parseInt(bean.getNo_of_person()) <= 0){
				addFieldError("bean.no_of_person","Please enter positive number greater then \'0\'");
				found = true;
			}*/
			
						
		}
		if (found)
		{	
			try {
				//showForAdd(request, response);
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
			  ControllerUtil.setPageName(request, "no page");	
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
		
		/*String loc =  ControllerUtil.getFieldValueFrmFilteredSearch("locationDesc",request);
		String cfsDate =  ControllerUtil.getFieldValueFrmFilteredSearch("cfs_date_s",request);
		String passrate =  ControllerUtil.getFieldValueFrmFilteredSearch("passrateDesc",request);
		String cat =  ControllerUtil.getFieldValueFrmFilteredSearch("categoryDesc",request);
		String frmDt =  ControllerUtil.getFieldValueFrmFilteredSearch("valid_from_s",request);
		String toDt =  ControllerUtil.getFieldValueFrmFilteredSearch("valid_to_s",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				loc,
				cfsDate,
				passrate,
				cat,
				frmDt,
				toDt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GatepassLicenseEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name*/
		return null;
	}
	
	public String closeDayRemittance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		AgentRemittanceSlipGenEBean remBean = new AgentRemittanceSlipGenEBean();
		
		if (actn != null) {
			bean = ((AgentRemittanceSlipGenAction) actn).getBean();			
		}
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		/*String close =request.getParameter("close_day");
		String locParam =request.getParameter("location");*/	
		
		String close_day = ModelUtil.dateYYYYToString(bean.getRemittance_for_date());
		String loc = bean.getLocation();
		Object ret = null;
		String preRecord = existingCheck(bean);
		
		if(preRecord=="" || preRecord==null || preRecord.isEmpty()){
			ret = (String[]) objLocalRemote.closeDayRemittance(close_day,loc,bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request, "Agent Remittance Slip Generated Successfully");
				
				//request.getSession().setAttribute("PARAM1", "Button_Print_Enable");
				////request.getSession().setAttribute("PARAM2", ((String[])ret)[0]);
				
			} else {
				ControllerUtil.setPageErrorMessage(request, ""+((Object[]) ret)[1]);		
				//request.getSession().setAttribute("PARAM1", "Button_Print_Enable");
				////request.getSession().setAttribute("PARAM2", "");
				
				/** added on 04.09.2013 **/ 
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				return "add";
			}
			
		}else {
			ControllerUtil.setPageErrorMessage(request, "Agent Remittance Slip Already Generated.");	
			//request.getSession().setAttribute("PARAM1", "Button_Print_Enable");
		}
		
//		Object ret = objLocalRemote.add(bean);
		
		//request.setAttribute("RemittanceSlip",bean);	//by KB,not required as said by Suman da on 26.03.2013.  
		
		//new block of code has been added on 26.03.2013.		
		request.getSession().setAttribute("PARAM_CLOSE_DAY", close_day);
		request.getSession().setAttribute("PARAM_REMITTANCE_LOCATION", loc);
		//end of addition on 26.03.2013.
		
		((AgentRemittanceSlipGenAction) actn).setBean(null);
		
		//ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		//this return has been closed on 26.03.2013 as instructed by Suman da, because page is redirecting to Report directly.
		//return "addCloseDay"; // Forward name	
		
				
		return "report";
				
	}
	
	private String existingCheck(Object ob) {
		// TODO Auto-generated method stub
		AgentRemittanceSlipGenEBean remBean = (AgentRemittanceSlipGenEBean)ob;
		
		String remittance_for_date_s = ModelUtil.dateYYYYToString(remBean.getRemittance_for_date());
		

		int MILLIS_IN_DAY = 1000 * 60 * 60 * 24;
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		String nextDate = dateFormat.format(remBean.getRemittance_for_date().getTime() + MILLIS_IN_DAY);
		
		String location = remBean.getLocation();
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		//query modified on 25.03.2013.
		/*String sql="SELECT G.REM_CLOSE_DAY_FLG FLAG FROM PO_T_GATEPASS_LICENSE_CR G, PO_T_REMITTANCE_CR R "+
					" WHERE TO_CHAR(G.CFS_DATE, 'DD-MM-YYYY') = '"+remittance_for_date_s+"' "+
					" AND G.LOCATION = '"+location+"' AND G.REM_CLOSE_DAY_FLG IS NOT NULL "+
					" AND TO_CHAR(G.CFS_DATE, 'DD-MM-YYYY')  = TO_CHAR(R.REMITTANCE_FOR_DATE, 'DD-MM-YYYY') "+
					" AND G.LOCATION = R.LOCATION ";*/
		
		/** QUERY MODIFIED ON 01.04.2013. View added for 'Equipment Remitance Slip' generation.. **/
		/*String sql="SELECT G.REM_CLOSE_DAY_FLG FLAG FROM PO_T_GATEPASS_LICENSE_CR G, PO_T_REMITTANCE_CR R "+
				" WHERE TO_CHAR(G.CFS_DATE, 'DD-MM-YYYY') BETWEEN '"+remittance_for_date_s+" 06:00' " +
				" AND '"+nextDate+" 05:59' "+
				" AND G.LOCATION = '"+location+"' AND G.REM_CLOSE_DAY_FLG IS NOT NULL "+
				" AND TO_CHAR(G.CFS_DATE, 'DD-MM-YYYY')  = TO_CHAR(R.REMITTANCE_FOR_DATE, 'DD-MM-YYYY') "+
				" AND G.LOCATION = R.LOCATION ";*/
		String sql="SELECT G.REM_CLOSE_DAY_FLG FLAG FROM PO_T_AGENT_GATEPASS_LIC_VW G, PO_T_AGENT_REMITTANCE_CR R "+
				" WHERE to_date(TO_char(CFS_DATE, 'DD-MM-RRRR HH:MI:SS AM'),'DD-MM-RRRR HH:MI:SS AM')" +
				" BETWEEN to_date('"+remittance_for_date_s+" 06:00:00 AM','DD-MM-RRRR HH:MI:ss AM') "+
				" AND to_date('"+nextDate+" 05:59:00 AM','DD-MM-RRRR HH:MI:ss AM') "+
				" AND G.LOCATION = '"+location+"' AND G.REM_CLOSE_DAY_FLG IS NOT NULL "+
				" AND TO_CHAR(G.CFS_DATE, 'DD-MM-YYYY')  = TO_CHAR(R.REMITTANCE_FOR_DATE, 'DD-MM-YYYY') "+
				" AND G.LOCATION = R.LOCATION ";
		System.out.println("Existing Check:\n"+sql);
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
	}
	public Object reportGenerate (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		System.out.println("In Action Report Generate");
		String remittanceDate =request.getParameter("remittance_for_date");
		String loc =request.getParameter("location");
		
		if(remittanceDate == null)
			remittanceDate = "";
		if(loc == null)
			loc = "";

		request.getSession().setAttribute("PARAM_CLOSE_DAY", remittanceDate);
		request.getSession().setAttribute("PARAM_REMITTANCE_LOCATION", loc);
		
		return "report";
	}
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String[] pk = strPKs.split(",");
		
		request.getSession().setAttribute("PARAM_CLOSE_DAY", pk[1]);
		request.getSession().setAttribute("PARAM_REMITTANCE_LOCATION", pk[2]);
		
		return "report";
	}
	
	public String ajaxCall (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception
	{
		String remDate = request.getParameter("remittance_date");
		String loc = request.getParameter("location");
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT REMITTANCE_RUN_ID FROM PO_T_AGENT_REMITTANCE_CR "+
				   " WHERE TO_CHAR(REMITTANCE_FOR_DATE, 'DD-MM-YYYY')='"+remDate+"' AND LOCATION='"+loc+"'";
		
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
		
		System.out.println(query);
		request.setAttribute("AjaxData",query);
		
		return "ajaxReturn";
	}

}
