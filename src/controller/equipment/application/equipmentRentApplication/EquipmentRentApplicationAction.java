package controller.equipment.application.equipmentRentApplication;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.equipmentRentApplication.EquipmentRentApplicationEBean;
import model.equipment.application.equipmentRentApplication.IEquipmentRentApplicationSBeanGeneric;
import model.equipment.application.privateEquipmentApplication.IPvtEqOperationApplicationSBeanGeneric;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class EquipmentRentApplicationAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IEquipmentRentApplicationSBeanGeneric objLocalRemote = null;
	private EquipmentRentApplicationEBean bean;
	private ArrayList<CntCombo> portAreaFlagDesc;
	private ArrayList<CntCombo> rentalPeriodDesc;
	private ArrayList<CntCombo> statusDesc;     // Generate Combo for Status Flag	
	private final String SHOW_PAGE = "Equipment.Application.Equipment Rent Application.Show";
	private final String ADD_PAGE = "Equipment.Application.Equipment Rent Application.Add";
	private final String EDIT_PAGE = "Equipment.Application.Equipment Rent Application.Edit";
	

	public EquipmentRentApplicationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {	
		
		statusDesc = new ArrayList<CntCombo>();
		statusDesc.add(new CntCombo("D", "DRAFT"));
		statusDesc.add(new CntCombo("S", "SUBMIT"));

		portAreaFlagDesc = new ArrayList<CntCombo>();
		portAreaFlagDesc.add(new CntCombo("I", "Inside"));
		portAreaFlagDesc.add(new CntCombo("O", "Outside"));	
		
		rentalPeriodDesc = new ArrayList<CntCombo>();
		rentalPeriodDesc.add(new CntCombo("M", "Monthly"));
		rentalPeriodDesc.add(new CntCombo("D", "Daily"));	
		
		return null;
	}		
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IEquipmentRentApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EquipmentRentApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEquipmentRentApplicationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

	/*	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		@SuppressWarnings("unused")
		String[] obArry = {sesInfo.getUserInfo().getUser_id()};

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEqOperationApplicationEBean.class.getName());
		}*/
		
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name

	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE);
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((EquipmentRentApplicationAction) actn).getBean();

		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);		

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Equipment Rent Application Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}

		((EquipmentRentApplicationAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);
		
		showForAdd(request, response);

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		28-JUNE-2012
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
				sesInfo.getUserInfo().getLastLoginDate() };		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);

		if (ret != null)
			ControllerUtil.setShowPageGridData(request, null, ret,EquipmentRentApplicationEBean.class.getName());

		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
				
		EquipmentRentApplicationEBean ret = (EquipmentRentApplicationEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
		
		if (actn != null)
		{
			((EquipmentRentApplicationAction) actn).setBean(ret);			
		}
		 ControllerUtil.setPageName(request, EDIT_PAGE);
		 
		 if(!pkValArry[1].equals("D"))
			{
			 statusDesc.add(new CntCombo("A", "APPROVE"));
			 statusDesc.add(new CntCombo("R", "REJECT"));			 
			 ControllerUtil.enableViewMode(request);
			}
		 
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-JUNE-2012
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
			bean = ((EquipmentRentApplicationAction) actn).getBean();
		}
		
		if(bean.getStatus().equals("S"))
		{
			bean.setAppl_date(new Date());
		}
		
		EquipmentRentApplicationEBean oldBean = (EquipmentRentApplicationEBean) objLocalRemote.getByPK(bean.getEquip_rent_appl_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Equipment Rent Application Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		28-JUNE-2012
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
	* Method Name:			formValidate
	* Date of Creation:		28-JUNE-2012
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
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Usage Rate.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		
		if (actn != null)
		{
			bean = ((EquipmentRentApplicationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			
			/* 'Applicant Name' Field validation Starts */
			if (bean.getApplicant_name() == null || bean.getApplicant_name().length() <= 0) {
				addFieldError("bean.applicant_name","Applicant Name is required.");
				found = true;
			}				
			/* 'Applicant Name' Field validation Starts */
			

			/* 'Equipment Type' Field validation Starts */
			if (bean.getEquipTypeDesc() == null || bean.getEquipTypeDesc().length() <= 0) {
				addFieldError("bean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}				
			/* 'Equipment Type' Field validation Ends */
			
			/* 'No of Equipment' Field validation Starts */
			if (bean.getNo_of_equip_req() == null || bean.getNo_of_equip_req().length() <= 0) {
				addFieldError("bean.no_of_equip_req","No of Equipment is required.");
				found = true;
			}				
			/* 'No of Equipment' Field validation Ends */
			
			
			/* 'Agent' Field validation Starts */
			if (bean.getStevedor_agent_name() == null || bean.getStevedor_agent_name().length() <= 0) {
				addFieldError("bean.stevedor_agent_name","Agent is required.");
				found = true;
			}				
			/* 'Agent' Field validation Ends */
			
			/* 'Rent Start Date' Field validation Starts */
			if (bean.getRent_start_date()== null ) {
				addFieldError("bean.rent_start_date_s","Rent Start Date is required.");
				found = true;
			}
            /* 'Rent Start Date' Field validation Ends */	
			
			/* 'Rent End Date' Field validation Starts */
			if (bean.getRent_end_date() == null ) {
				addFieldError("bean.rent_end_date_s","Rent End Date is required.");
				found = true;
			}
            /* 'Rent End Date' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
			nan = false; // Re-initialized flag variables to false.
			
			/* 'No of Equipment' Field validation Starts */
			if( bean.getNo_of_equip_req().isEmpty() == false || bean.getNo_of_equip_req().length() > 0)
			{
				/* If 'No of Period' is not an empty Field... */
				try
				{					
					int noOfEquipment = Integer.parseInt(bean.getNo_of_equip_req());
					if(noOfEquipment <= 0)
					{
						addFieldError("bean.no_of_equip_req", "Please Enter a Equipment 'No of Period'");
						found = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.no_of_equip_req","No of Equipment should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'No of Equipment' Field validation Ends */	
			
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
			nan = false;
			
	/* Date Field validation Starts */
			
			if ((bean.getRent_start_date() != null ) && (bean.getRent_end_date() != null )) {
				if (bean.getRent_end_date().before(bean.getRent_start_date()) ){
					addFieldError("bean.rent_end_date_s","Rent End Date should not be before Rent Start Date.");
					found = true;
			    }
			}
			
			if (bean.getRent_start_date() != null) {
				if (bean.getRent_start_date().before(new Date())){
					addFieldError("bean.rent_start_date_s","Rent Start Date must be future date.");
					found = true;
			    }
			}
			
			if (bean.getRent_end_date() != null) {
				if (bean.getRent_end_date().before(new Date()) ){
					addFieldError("bean.rent_end_date_s","Rent End Date must be future date.");
					found = true;
			    }
			}
			
			/* Date Field validation End */
			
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
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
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
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String appl_date_s= request.getParameter("appl_date_s_rs");		
		String applicant_name= request.getParameter("applicant_name_rs");
		String no_of_equip_req= request.getParameter("no_of_equip_req_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String stevedor_agent_name= request.getParameter("stevedor_agent_name_rs");
		String statusDesc= request.getParameter("statusDesc_rs");
				
		if(appl_date_s == null)
		{
			appl_date_s="";
		}
		if(applicant_name == null)
		{
			applicant_name="";
		}
		
		if(no_of_equip_req == null)
		{
			no_of_equip_req="";
		}
		
		if(equipTypeDesc == null)
		{
			equipTypeDesc="";
		}
		
		if(stevedor_agent_name == null)
		{
			stevedor_agent_name="";
		}
		
		if(statusDesc == null)
		{
			statusDesc="";
		}
		
		String[] obArry = {
				appl_date_s,
				applicant_name,
				no_of_equip_req,
				equipTypeDesc,
				stevedor_agent_name,
				statusDesc
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,EquipmentRentApplicationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while(stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}
		
		String[] pk = {pkValArry[0]};
		
	if(pkValArry[1].equals("D"))
	{
		Object ret = objLocalRemote.delete(pk);

		if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Equipment Rent Application Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else {
			ArrayList al = new ArrayList();		
			al.add("Equipment Rent Application");
			al.add("Error:" + ((String[]) ret)[1]);
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
	}else{
		ArrayList al = new ArrayList();
		al.add("Can't Delete Equipment Rent Application...");
		al.add("Application Status is not in Draft Mode");
		ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
	}

		return show(request, response, actn);
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateAgentLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentType
	* Date of Creation:		28-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupEquipmentType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentTypeLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsHeaderEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}

	public EquipmentRentApplicationEBean getBean() {
		return bean;
	}

	public void setBean(EquipmentRentApplicationEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getPortAreaFlagDesc() {
		return portAreaFlagDesc;
	}

	public void setPortAreaFlagDesc(ArrayList<CntCombo> portAreaFlagDesc) {
		this.portAreaFlagDesc = portAreaFlagDesc;
	}

	public ArrayList<CntCombo> getRentalPeriodDesc() {
		return rentalPeriodDesc;
	}

	public void setRentalPeriodDesc(ArrayList<CntCombo> rentalPeriodDesc) {
		this.rentalPeriodDesc = rentalPeriodDesc;
	}

	

}
