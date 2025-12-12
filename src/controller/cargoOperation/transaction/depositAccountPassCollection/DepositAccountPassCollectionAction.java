package controller.cargoOperation.transaction.depositAccountPassCollection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.depositAccountPassCollection.DepositAccountPassCollectionEBean;
import model.cargoOperation.transaction.depositAccountPassCollection.IDepositAccountPassCollectionSBeanGeneric;
import model.cargoOperation.transaction.depositAccount.IDepositAccountSBeanGeneric;
import model.portOperation.transaction.rentRequisition.Party2VwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class DepositAccountPassCollectionAction extends CommonActionHandler{
	
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Pass Collection Deposit Account.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Pass Collection Deposit Account.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Pass Collection Deposit Account.Show";
	private static final long serialVersionUID = 1L;
	
	
	IDepositAccountPassCollectionSBeanGeneric objLocalRemote = null;
	
	private DepositAccountPassCollectionEBean bean;
	
	private ArrayList<CntCombo> instrTypeDesc;

	
	
	public DepositAccountPassCollectionEBean getBean() {
		return bean;
	}

	public void setBean(DepositAccountPassCollectionEBean bean) {
		this.bean = bean;
	}
	
	public ArrayList<CntCombo> getInstrTypeDesc() {
		return instrTypeDesc;
	}

	public void setInstrTypeDesc(ArrayList<CntCombo> instrTypeDesc) {
		this.instrTypeDesc = instrTypeDesc;
	}
	
	
	// Default Constructor
	public DepositAccountPassCollectionAction() {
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
		instrTypeDesc = new ArrayList<CntCombo>();
		
		instrTypeDesc.add(new CntCombo("P", "PCS"));
		instrTypeDesc.add(new CntCombo("C", "Cheque"));	
		instrTypeDesc.add(new CntCombo("D", "Demand Draft"));
		instrTypeDesc.add(new CntCombo("A", "Cash"));
		instrTypeDesc.add(new CntCombo("E", "EDI"));
		
		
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
	private IDepositAccountPassCollectionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DepositAccountPassCollectionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDepositAccountPassCollectionSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		11-MARCH-2013
	* Author Name:			Data Core India Pvt. Ltd.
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
    	* Method Name:			add
    	* Date of Creation:		11-MARCH-2013
    	* Author Name:			Data Core India Pvt. Ltd.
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
    	* Date of Creation:		11-MARCH-2013
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
    	* Outputs:				Object
    	* Purpose:				To add a record in DataBase.
    	*
    	********************************************************************/
    	public String addSave(HttpServletRequest request,
    			HttpServletResponse response, Object actn) throws Exception {

    		if (actn != null) {
    			bean = ((DepositAccountPassCollectionAction) actn).getBean();			
    		}
    		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
	   		String agentCd = sesInfo.getUserInfo().getAgent_cd();
	   		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
	   		bean.setZone_id(zoneID);
	   		
    		ControllerUtil.setAuditInfo(request, bean);

    		Object ret = objLocalRemote.add(bean);
    		
    		if (((String[])ret)[0].equals("success"))
    		{	
    			ControllerUtil.setPageSuccessMessage(request,
    					"Pass Collection Deposit Account Added Successfully");
    		} else {
    			ControllerUtil.setPageErrorMessage(request, "Error: "
    					+ ((Object[]) ret)[1]);			
    		}
    		
    		((DepositAccountPassCollectionAction) actn).setBean(null);
    		
    		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
    		
    		showForAdd(request, response);		
    		return "add"; // Forward name
    	}
    	
    	/*********************************************************************
    	*
    	* Method Name:			edit
    	* Date of Creation:		11-MARCH-2013
    	* Author Name:			Data Core India Pvt. Ltd.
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
    				
    		DepositAccountPassCollectionEBean ret = (DepositAccountPassCollectionEBean) objLocalRemote.getByPK(strPK);
    		
    		if (actn != null)
    		{
    			((DepositAccountPassCollectionAction) actn).setBean(ret);			
    		}

    		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
    		
    		return "edit";
    	}
    	/*********************************************************************
    	*
    	* Method Name:			editSave
    	* Date of Creation:		11-MARCH-2013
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
    			bean = ((DepositAccountPassCollectionAction) actn).getBean();
    			
    		}
    		DepositAccountPassCollectionEBean oldBean = (DepositAccountPassCollectionEBean) objLocalRemote.getByPK(bean.getTrans_no());
    		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
    		
    		Object ret = objLocalRemote.edit(bean);
    		
    		if (((String[])ret)[0].equals("success"))
    		{
    			ControllerUtil.setPageSuccessMessage(request,
    					"Pass Collection Deposit Account Modified Successfully");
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
    	* Date of Creation:		11-MARCH-2013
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
    	* Date of Creation:		11-MARCH-2013
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
    	* Outputs:				java.lang.String
    	* Purpose:				Show records in add page in this session by this User
    	*
    	********************************************************************/
    	private String showForAdd(HttpServletRequest request,
    			HttpServletResponse response) throws Exception {

    		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
    		Object[] user = { sesInfo.getUserInfo().getUser_id(),
    				 		  sesInfo.getUserInfo().getLastLoginDate(),
    				 		  sesInfo.getUserInfo().getSelectedZoneID()
    				 		  };
    		

    		@SuppressWarnings("rawtypes")
    		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
    		
    		if (ret != null)
    			ControllerUtil.setShowPageGridData(request,null,ret,DepositAccountPassCollectionEBean.class.getName());
    		
    		return "add"; // Forward name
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
    	* Method Name:			filteredShow
    	* Date of Creation:		11-MARCH-2013
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
    	* Outputs:				Object
    	* Purpose:				To display the records based on Show Page Filtered Parameters.  
    	*
    	********************************************************************/
    	
    	public String filteredShow(HttpServletRequest request,
    			HttpServletResponse response, Object actn) throws Exception {
    		
    		String trans_no =  ControllerUtil.getFieldValueFrmFilteredSearch("trans_no",request);
    		String trans_date =  ControllerUtil.getFieldValueFrmFilteredSearch("trans_date_s",request);
    		String agent_code =  ControllerUtil.getFieldValueFrmFilteredSearch("agentNm",request);
    		String vessel_no =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);	
    		String agentCategory =  ControllerUtil.getFieldValueFrmFilteredSearch("agentCategory",request); 		
    		
    		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

    		String[] obArry = {
    				trans_no,
    				trans_date,
    				agent_code,
    				vessel_no,
    				agentCategory,
    				sesInfo.getUserInfo().getUser_id(),
    				sesInfo.getUserInfo().getSelectedZoneID()
    				  };
    	
    		@SuppressWarnings("rawtypes")
    		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

    		if (ret != null) {
    			ControllerUtil.setShowPageGridData(request,null,ret,DepositAccountPassCollectionEBean.class.getName());
    		}
    		
    		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
    		
    		return "show"; // Forward name
    	}
    	/*********************************************************************
    	*
    	* Method Name:			formValidate
    	* Date of Creation:		11-MARCH-2013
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
    	* Date of Creation:		11-MARCH-2013
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
    	* Outputs:				Object
    	* Purpose:				Validate the Add/Edit Page of Country.  
    	*
    	********************************************************************/
    	
    
    	private Object validateAdd(HttpServletRequest request,
    			HttpServletResponse response, Object actn, String pageName) {
    		// TODO Auto-generated method stub
    		
    		    		
    		boolean found = false;
    		String chkFldErrMsg = null;
    		
    		if (actn != null)
    		{
    			bean = ((DepositAccountPassCollectionAction) actn).getBean();
    		}
    		
    		if (bean != null) {
    		
    		//Commented by Soumita on 20-11-2014 as per mail sent
    		/*//Transaction Date
    		chkFldErrMsg = ValidateUtil.chkFld(bean.getTrans_date(),"Transaction Date","MDT",null,null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.trans_date_s",chkFldErrMsg);
				found = true;
			}*/
			//Commenting Ends : Soumita
    		
			 //Agent_code
	 		chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_code(),"Agent","M"); 
			if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.agent_code",chkFldErrMsg);
				found = true;
			}
			
			//Commented by Soumita on 20-11-2014 as per mail sent
			/*//Vessel No
	 		chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel","M"); 
			if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
			Commenting Ends : Soumita
			*/
			
			//Amount
	 		chkFldErrMsg = ValidateUtil.chkFld(bean.getAmount(),"Amount","MPF#10,2"); //modified by Prosenjit
			if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.amount",chkFldErrMsg);
				found = true;
			}
			
			/* Commented by Soumita on 21-11-2014 as per mail sent
			 * //INST TYpe
	 		chkFldErrMsg = ValidateUtil.chkFld(bean.getInstr_type(),"Instr Type","M"); 
			if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.instr_type",chkFldErrMsg);
				found = true;
			}*/
			
			/*//pass_rate
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no(),"IGM No","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.igm_no",chkFldErrMsg);
					found = true;
					}
			Commenting Ends : Soumita
			*/
			
    		Boolean result =  objLocalRemote.checkForDuplicatePK(bean); 
    		if(result == true)
    		{
    			try {
    				addFieldError("bean.getTrans_no","Duplicate Deposit Account");
    				found = true;
    			} catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    		}
    		if(pageName.equals("add"))
    			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
    		else
    			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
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
    			
    			return (Object) new Object[] { pageName, getFieldErrors() };
    		} 
    		else
    		{
    			return null;
    		}
    	}

    	/*********************************************************************
    	*
    	* Method Name:			validateEdit
    	* Date of Creation:		11-MARCH-2013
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
    			bean = ((DepositAccountPassCollectionAction) actn).getBean();
    		}
    		
    		
    		/*//Transaction Date
    		chkFldErrMsg = ValidateUtil.chkFld(bean.getTrans_date_s(),"Entry Date","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.trans_date_s",chkFldErrMsg);
				found = true;
			}*/
			
    		
			 //Agent_code
	 		chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_code(),"Agent Code","M"); 
			if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.agent_code",chkFldErrMsg);
				found = true;
			}
			
			/*//Vessel No
	 		chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M"); 
			if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}*/
			
			//Amount
	 		chkFldErrMsg = ValidateUtil.chkFld(bean.getAmount(),"Amount","MPF#10,2"); //modified by Prosenjit
			if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.amount",chkFldErrMsg);
				found = true;
			}
			/*//INST TYpe
	 		chkFldErrMsg = ValidateUtil.chkFld(bean.getInstr_type(),"Instr Type","M"); 
			if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.instr_type",chkFldErrMsg);
				found = true;
			}*/
			
			/*//pass_rate
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no(),"IGM","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.igm_no",chkFldErrMsg);
					found = true;
					}*/
			
			
    		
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
    	 * Date of Creation:        11-MARCH-2013
    	 * Author Name: 			Data Core India Pvt. Ltd. 
    	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
    	 * Outputs: 				java.lang.String  
    	 * Purpose:				 	Generate LOV for Railway Zone.
    	 * 
    	 ********************************************************************/
    	//LOV modified on 07.05.2013, as instructed by Subhabrata da.
    	@SuppressWarnings("unchecked")
		public String lookUpAgent(HttpServletRequest request,
    			HttpServletResponse response, Object actn) throws Exception {

    		//String paramLists = (String) request.getParameter("paramLists");
    		
    		/*@SuppressWarnings("unchecked")
    		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(paramLists);*/
    		ArrayList<Party2VwEBean> ret = (ArrayList<Party2VwEBean>) objLocalRemote.lookUpAgent(null);
    		
    		if (ret != null)
    			try {
    				//ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
    				ControllerUtil.setLookupResult(request, response, ret, Party2VwEBean.class.getName());
    			} catch (Exception e) {
    				e.printStackTrace();
    			}
    		return "lookup"; // Forward name NOTE : you must return that string
    	}
    	/*********************************************************************
    	 * 
    	 * Method Name: 			lookUpVesselName
    	 * Date of Creation:       11-MARCH-2013
    	 * Author Name: 			Data Core India Pvt. Ltd. 
    	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
    	 * Outputs: 				java.lang.String  
    	 * Purpose:				 	Generate LOV for Railway Zone.
    	 * 
    	 ********************************************************************/
    	//LOV modified on 07.05.2013, as instructed by Subhabrata da.
    	public String lookUpVesselName(HttpServletRequest request,
    			HttpServletResponse response, Object actn) throws Exception {
    		/** added on 05.06.2013 **/
    		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
    		String zone =sesInfo.getUserInfo().getSelectedZoneID();
    		
    		String paramLists = (String) request.getParameter("paramLists");
    		//
    		@SuppressWarnings("unchecked")
    		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselName(new Object[]{paramLists,zone});
    		if (ret != null)
    			try {
    				//ControllerUtil.setLookupResult(request, response, ret, DepositAccountViewEBean.class.getName());
    				ControllerUtil.setLookupResult(request, response, ret, DepositAccountPassCollectionEBean.class.getName());
    			} catch (Exception e) {
    				e.printStackTrace();
    			}
    		return "lookup"; 
    	}

    	public String lookUpAutoVesselName(HttpServletRequest request,
    			HttpServletResponse response, Object actn) throws Exception {
    		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
			
    		ControllerUtil.setAjaxReturnData(request,response, 
    				objLocalRemote.lookUpAutoVesselName(new String[]{"vessel_name","%"+request.getParameter("term")+"%","zone",zoneId
    																											}));
    		return "ajaxReturn";

    	}
    	
    	public String lookupAutoAgent(HttpServletRequest request,
    			HttpServletResponse response, Object actn) throws Exception {
    		
    		ControllerUtil.setAjaxReturnData(request,response,  
    				objLocalRemote.lookupAutoAgent(new String[]{"agent_nm","%"+request.getParameter("term")+"%"
    																											}));
    		return "ajaxReturn";

    	}



}
