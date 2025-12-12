/*********************************************************************
*
* File Name:				BanningOfVehicleAction.java 
* Date of Creation:		    25-FEB-2013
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


package controller.cargoOperation.transaction.banningOfVehicle;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.transaction.banningOfVehicle.BanningOfVehicleEBean;
import model.cargoOperation.transaction.banningOfVehicle.IBanningOfVehicleSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import controller.cargoOperation.common.checkForBannedVehicles.CheckForBannedVehiclesAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class BanningOfVehicleAction extends CommonActionHandler{
	
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Vehicle Banning.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Vehicle Banning.Edit";	
	private static final String VIEW_PAGE_NAME ="Cargo Operation.Transaction.Vehicle Banning.View";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Vehicle Banning.Show";
	private static final long serialVersionUID = 1L;
	
	IBanningOfVehicleSBeanGeneric objLocalRemote = null;
	
	private BanningOfVehicleEBean bean;
	
	private ArrayList<CntCombo> bandTypeDesc;
	
	
	
	public BanningOfVehicleEBean getBean() {
		return bean;
	}



	public void setBean(BanningOfVehicleEBean bean) {
		this.bean = bean;
	}
	
	
	public ArrayList<CntCombo> getBandTypeDesc() {
		return bandTypeDesc;
	}



	public void setBandTypeDesc(ArrayList<CntCombo> bandTypeDesc) {
		this.bandTypeDesc = bandTypeDesc;
	}
	
	// Default Constructor
			public BanningOfVehicleAction() {
			super();
			populateDropDown();
				objLocalRemote = getSBean();
			}
		
		/*********************************************************************
		*
		* Method Name:			populateDropDown
		* Date of Creation:		09-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		N/A
		* Outputs:				java.lang.String
		* Purpose:				Populates the drop down list
		*
		********************************************************************/
		
		public String populateDropDown() {
			bandTypeDesc = new ArrayList<CntCombo>();
			
			bandTypeDesc.add(new CntCombo("B", "Banned Only"));	
			bandTypeDesc.add(new CntCombo("F", "Fine Only"));
			bandTypeDesc.add(new CntCombo("A", "Banned and Fine"));
			
			return null;
		}
			
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IBanningOfVehicleSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BanningOfVehicleSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBanningOfVehicleSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
        public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String userID = sesInfo.getUserInfo().getUser_id();					  
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(userID);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BanningOfVehicleEBean.class.getName());
		}*/
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
		return "show"; // Forward name
	    }
        
        
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	/* Modification done by Prosenjit, on 15.05.2013,as instructed by Suman da. */
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		if(actn!=null)
	    {
	    	bean = ((BanningOfVehicleAction) actn).getBean();
	    }
	    if(bean==null)
	    {
	    	BanningOfVehicleEBean ban = new BanningOfVehicleEBean();
	    	ban.setBanded_from_on_s(ModelUtil.dateYYYYToString(new Date()));
	    	ban.setEntry_date_s(ModelUtil.dateTimeYYYYToString(new Date()));
	    	((BanningOfVehicleAction) actn).setBean(ban);
	    }else{
	    	BanningOfVehicleEBean ban = new BanningOfVehicleEBean();
	    	ban.setBanded_from_on_s(ModelUtil.dateYYYYToString(new Date()));
	    	ban.setEntry_date_s(ModelUtil.dateTimeYYYYToString(new Date()));
	    	((BanningOfVehicleAction) actn).setBean(ban);
	    }
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((BanningOfVehicleAction) actn).getBean();			
		}

		ControllerUtil.setAuditInfo(request, bean);

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Vehicle Banning Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret)[1]);			
		}
		
		((BanningOfVehicleAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		//return "add"; // Forward name
		return add(request,response,actn);//added on 15.05.2013, by Prosenjit.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		BanningOfVehicleEBean ret = (BanningOfVehicleEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((BanningOfVehicleAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		
		return "edit";
	}

	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-FEB-2013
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
			bean = ((BanningOfVehicleAction) actn).getBean();
			
		}
		BanningOfVehicleEBean oldBean = (BanningOfVehicleEBean) objLocalRemote.getByPK(bean.getDocno());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vehicle Banning Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-FEB-2013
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
	* Method Name:			reportGenerate
	* Date of Creation:		08-DECEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Endorsement report bill page.
	*
	********************************************************************/
	
	public String reportGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String fromDt = request.getParameter("banded_from_on_s").toString();
		
		request.getSession().setAttribute("PARAM", fromDt);
		return "report";
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			noTimes
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	 * @param noOfTimes 
	*
	********************************************************************/	
	
   /*     public String noTimes(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if(actn!= null){
		bean = ((BanningOfVehicleAction) actn).getBean();
		}
		
//		String noOfTimes = " ";
		
		@SuppressWarnings("unused")
		Object ret = objLocalRemote.noTimes(bean);
		
		return show(request,response,actn);
		
		
	} */
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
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
			ControllerUtil.setShowPageGridData(request,null,ret,BanningOfVehicleEBean.class.getName());
		
		return "add"; // Forward name
	}
         
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		14-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/		
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vehicle_no =  ControllerUtil.getFieldValueFrmFilteredSearch("vehicle_no",request);
		String band_type =  ControllerUtil.getFieldValueFrmFilteredSearch("bandTypeDesc",request);
		String banded_from_on =  ControllerUtil.getFieldValueFrmFilteredSearch("banded_from_on_s",request);
		String band_remark =  ControllerUtil.getFieldValueFrmFilteredSearch("band_remark",request);	
		//String agent_code =  ControllerUtil.getFieldValueFrmFilteredSearch("agentNm",request);
		//String no_of_times =  ControllerUtil.getFieldValueFrmFilteredSearch("no_of_times",request);
		
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				vehicle_no,
				band_type,
				banded_from_on,
				band_remark,
				//agent_code,
				//no_of_times,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BanningOfVehicleEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
		
	}
	
	

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		21-FEB-2013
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
			return validateAdd(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	/* Modification done by Prosenjit, on 15.05.2013,as instructed by Suman da. */
	@SuppressWarnings("unchecked")
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((BanningOfVehicleAction) actn).getBean();
		}
		
		/*//entry_date
		chkFldErrMsg = ValidateUtil.chkFld(bean.getEntry_date(),"Entry Date","MDT",null,null);
		if (chkFldErrMsg != null) 
		{
			addFieldError("bean.entry_date_s",chkFldErrMsg);
				found = true;
		}
		
		//cfs_no
		chkFldErrMsg = ValidateUtil.chkFld(bean.getCfs_no(),"CFS No","M"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.cfs_no",chkFldErrMsg);
				found = true;
				}*/
		
		//vehicle_no
		chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle No","M"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.vehicle_no",chkFldErrMsg);
				found = true;
			}
		
	    //band_type
 		chkFldErrMsg = ValidateUtil.chkFld(bean.getBand_type(),"Band Type","M"); 
		if (chkFldErrMsg != null)
		{ 
			addFieldError("bean.band_type",chkFldErrMsg);
			found = true;
		}
		
		//banded_from_on
		chkFldErrMsg = ValidateUtil.chkFld(bean.getBanded_from_on(),"Banned From On","MD",null,null);
		if (chkFldErrMsg != null) 
		{
			addFieldError("bean.banded_from_on_s",chkFldErrMsg);
				found = true;
		}
				
		/* Banned Vehicle Validation starts */
		if(!bean.getVehicle_no().isEmpty()){
			String entryDate = bean.getEntry_date_s().substring(0,10);
			
			String count=CheckForBannedVehiclesAction.bannedVehicleCount(entryDate,bean.getVehicle_no());
			int c=Integer.parseInt(count);
			if(c>0)
			{
				found = true;
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Vehicle is already Banned");
				try {
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}		
				
				
				
		Boolean result =  objLocalRemote.checkForDuplicatePK(bean); 
		if(result == true)
		{
			try {
				addFieldError("bean.getDocno","Duplicate Vehicle Banning");
				found = true;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		/*if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);*/
	        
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
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	public String bannedVehicleCheck(String entry_date_s, String vehicle_no) {
		// TODO Auto-generated method stub
//		String entry_date_s = ModelUtil.dateYYYYToString(entry_date);
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql=" select count(*) from PO_T_BANDED_VEHICLES "+
				   " where TO_DATE('"+entry_date_s+"','DD-MM-RRRR') between TO_DATE(banded_from_on,'DD-MM-RRRR') and nvl(TO_DATE(band_to_revoke_on,'DD-MM-RRRR'),TO_DATE(add_months(sysdate,12),'DD-MM-RRRR'))"+
				   " and upper(vehicle_no) = upper('"+vehicle_no+"')";
		//String sql=" "
		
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
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((BanningOfVehicleAction) actn).getBean();
		}
		
		/*//entry_date
		chkFldErrMsg = ValidateUtil.chkFld(bean.getEntry_date(),"Entry Date","MDT",null,null);
		if (chkFldErrMsg != null) 
		{
			addFieldError("bean.entry_date_s",chkFldErrMsg);
				found = true;
		}
		
		//cfs_no
		chkFldErrMsg = ValidateUtil.chkFld(bean.getCfs_no(),"CFS No","M"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.cfs_no",chkFldErrMsg);
				found = true;
				}*/
		
		//vehicle_no
				chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle_no","M"); 
				if (chkFldErrMsg != null)
					{ 
						addFieldError("bean.vehicle_no",chkFldErrMsg);
						found = true;
						}
		
	    //band_type
 		chkFldErrMsg = ValidateUtil.chkFld(bean.getBand_type(),"Band type","M"); 
		if (chkFldErrMsg != null)
		{ 
			addFieldError("bean.band_type",chkFldErrMsg);
			found = true;
		}
		
		//banded_from_on
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBanded_from_on(),"Banded from on","MDT",null,null);
				if (chkFldErrMsg != null) 
				{
					addFieldError("bean.banded_from_on_s",chkFldErrMsg);
						found = true;
				}
		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	        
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
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}


	/*********************************************************************
	 * 
	 * Method Name: 			lookUpAgent
	 * Date of Creation:        14-FEB-2013
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookUpAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		//@SuppressWarnings("rawtypes")
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	
	public String ajaxCall (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception
	{
		String vehicle = request.getParameter("vehicle");
		String result= (String) objLocalRemote.noOfTimes(vehicle);
		request.setAttribute("AjaxData",result);
		
		return "ajaxReturn";
	}	
	
	public String ajaxCall2 (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception
	{
		String vehicle = request.getParameter("vehicle");
		
		@SuppressWarnings("rawtypes")
		ArrayList result= (ArrayList) objLocalRemote.previousBandedFrom(vehicle);
		Gson gson = new GsonBuilder().serializeNulls().create();
		request.setAttribute("AjaxData",gson.toJson(result) );
		
		return "ajaxReturn";
	}	
	
	

}
