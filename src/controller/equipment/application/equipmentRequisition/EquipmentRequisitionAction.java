package controller.equipment.application.equipmentRequisition;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentBankDetailsEBean;
import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.equipment.application.equipmentRequisition.IResourceRequisitionSBeanGeneric;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.transaction.rentalOrderGeneration.RentOrderHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class EquipmentRequisitionAction extends CommonActionHandler {


	private static final long serialVersionUID = 1L;
	IResourceRequisitionSBeanGeneric objLocalRemote = null;
	private ResourceIndentHeaderEBean bean;
	private ResourceIndentEquipmentDetailEBean resIndEquipDetailEBean;
	private ArrayList<CntCombo> statusFlagDesc;     // Generate Combo for Status Flag
	private ArrayList<CntCombo> importExportFlag;     // Generate Combo for Import Export Flag	
	private ArrayList<CntCombo> basisOfRequmDescFlag;     // Generate Combo for Import Export Flag	
	private final String ADD_PAGE = "Equipment.Application.Equipment Requisition.Add";
	private final String EDIT_PAGE = "Equipment.Application.Equipment Requisition.Edit";
	

	public EquipmentRequisitionAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		statusFlagDesc = new ArrayList<CntCombo>();
		statusFlagDesc.add(new CntCombo("S", "SUBMIT"));
		statusFlagDesc.add(new CntCombo("D", "DRAFT"));		
		
		importExportFlag = new ArrayList<CntCombo>();
		importExportFlag.add(new CntCombo("I", "IMPORT"));
		importExportFlag.add(new CntCombo("E", "EXPORT"));
		
		basisOfRequmDescFlag = new ArrayList<CntCombo>();
		basisOfRequmDescFlag.add(new CntCombo("U/31", "Shift"));
		basisOfRequmDescFlag.add(new CntCombo("U/6", "Hours"));
		basisOfRequmDescFlag.add(new CntCombo("U/100", "Tonnes Per Hoist"));
				
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		16-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipmentRequisition.IResourceRequisitionSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IResourceRequisitionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ResourceIndentEquipmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IResourceRequisitionSBeanGeneric) obj;
	}
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentRequisitionOnAddPage")) 
		{
			return validateEquipmentRequisitionDetailForAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}		
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentRequisitionOnEditPage"))
		{
			return validateEquipmentRequisitionDetailForAddEdit(request, response, atn, "edit");
		}		
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Requisition.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		String chkFldErrMsg = null;	
		
		if (actn != null)
		{
			bean = ((EquipmentRequisitionAction) actn).getBean();
			resIndEquipDetailEBean = ((EquipmentRequisitionAction) actn).getResIndEquipDetailEBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'VCN ' Field validation Starts */
			if (bean.getVcn() == null || bean.getVcn().length() <= 0) {
				addFieldError("bean.vessel_no","Vessel Number is required.");
				found = true;
			}			
            /* 'VCN ' Field validation Ends */	
			
			/* 'Stevedor Agent' Field validation Starts */
			if (bean.getStevedor_agent_name() == null || bean.getStevedor_agent_name().length() <= 0) {
				addFieldError("bean.stevedor_agent_name","Applying Agent is required.");
				found = true;
			}			
            /* 'Stevedor Agent' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		  }
		
		if (resIndEquipDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'Equipment Type' Field validation Starts */
			if (resIndEquipDetailEBean.getEquipTypeDesc() == null || resIndEquipDetailEBean.getEquipTypeDesc().length() <= 0) {
				addFieldError("resIndEquipDetailEBean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */	
			
			/* 'Equipment Sub Type' Field validation Starts */
			if (resIndEquipDetailEBean.getSub_type_cd() == null || resIndEquipDetailEBean.getSub_type_cd().length() <= 0) {
				addFieldError("resIndEquipDetailEBean.sub_type_desc","Equipment Sub Type is required.");
				found = true;
			}
            /* 'Equipment Sub Type' Field validation Ends */
			
			/* 'No of Shift' Field validation Starts */
			if (resIndEquipDetailEBean.getNo_of_equip_req() == null || resIndEquipDetailEBean.getNo_of_equip_req().length() <= 0) {
				addFieldError("resIndEquipDetailEBean.no_of_equip_req","No of Shift/Hours/No.of Hoist is required.");
				found = true;
			}
            /* 'No of Shift' Field validation Ends */	
			
			/* 'Start Time' Field validation Starts */
//			if (resIndEquipDetailEBean.getStart_time() == null ) {
//				addFieldError("resIndEquipDetailEBean.start_time_s","Start Time is required.");
//				found = true;
//			}
            /* 'Start Time ' Field validation Ends */	
			
			/* 'End Time' Field validation Starts */
//			if (resIndEquipDetailEBean.getEnd_time() == null ) {
//				addFieldError("resIndEquipDetailEBean.end_time_s","End Time is required.");
//				found = true;
//			}
            /* 'End Time ' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
			nan = false; // Re-initialized flag variables to false.
			
			/* 'No of Shift' Field validation Starts */
			if( resIndEquipDetailEBean.getNo_of_equip_req().isEmpty() == false || resIndEquipDetailEBean.getNo_of_equip_req().length() > 0)
			{
				/* If 'No of Shift' is not an empty Field... */
//				try
//				{					
//					int noOfEq = Integer.parseInt(resIndEquipDetailEBean.getNo_of_equip_req());
//					if(noOfEq <= 0)
//					{
//						addFieldError("resIndEquipDetailEBean.no_of_equip_req", "Please Enter a positive 'No of Shift'");
//						found = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(nan)
//				{
//					addFieldError("resIndEquipDetailEBean.no_of_equip_req","No of Shift should be numeric.");
//					found = true;			
//				}
				
				chkFldErrMsg = ValidateUtil.chkFld(resIndEquipDetailEBean.getNo_of_equip_req(),"No of Shift/Hours/No.of Hoist","PF#5,1");
				if (chkFldErrMsg != null) {
				addFieldError("resIndEquipDetailEBean.no_of_equip_req",chkFldErrMsg);
				found = true;
				}
			}// End Of If Block.
			/* 'No of Shift' Field validation Ends */				
			
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
			
			/* Date Field validation Starts */
			
//			if ((resIndEquipDetailEBean.getStart_time() != null ) && (resIndEquipDetailEBean.getEnd_time() != null )) {
//				if (resIndEquipDetailEBean.getEnd_time().before(resIndEquipDetailEBean.getStart_time()) ){
//					addFieldError("resIndEquipDetailEBean.end_time_s","End Time should not be before Start Time.");
//					found = true;
//			    }
//			}
//			
//			if (resIndEquipDetailEBean.getStart_time() != null) {
//				if (resIndEquipDetailEBean.getStart_time().before(new Date())){
//					addFieldError("resIndEquipDetailEBean.start_time_s","Start Time must be future date.");
//					found = true;
//			    }
//			}
//			
//			if (resIndEquipDetailEBean.getEnd_time() != null) {
//				if (resIndEquipDetailEBean.getEnd_time().before(new Date()) ){
//					addFieldError("resIndEquipDetailEBean.end_time_s","End Time must be future date.");
//					found = true;
//			    }
//			}
			
			/* Date Field validation End */
			
			/********************* License/BG Date Validation : Soumita ******************************/
			if (bean.getStevedor_agent() != null && bean.getStevedor_agent().length() > 0) {				
				String isPresent = objLocalRemote.isLicenseOrBGDateAvailable(bean.getStevedor_agent(),bean.getAgent_category());
				if (isPresent != null || isPresent.length()>0 ) {
					if(!isPresent.equals("Y")){
						if(isPresent.equals("N")){
							addFieldError("bean.stevedor_agent_name",
								"Licence Date or BG Date or both are expired");
							found = true;
						}
						else{
							addFieldError("bean.stevedor_agent_name",isPresent);
							found = true;
						}
					}	
				}
			}
			/********************* License/BG Date Validation : Soumita ******************************/
				
		  }
			
		if (found)
		{		
			String[] gridIds={"equipmentRequisition_grid_id"};
			String[] ebeanClassName={ResourceIndentEquipmentDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			validateEquipmentRequisitionDetailForAddEdit
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateEquipmentRequisitionDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		String chkFldErrMsg = null;	
		
		if (actn != null)
		{
			resIndEquipDetailEBean = ((EquipmentRequisitionAction) actn).getResIndEquipDetailEBean();
		}

		if (resIndEquipDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'Equipment Type' Field validation Starts */
			if (resIndEquipDetailEBean.getEquipTypeDesc() == null || resIndEquipDetailEBean.getEquipTypeDesc().length() <= 0) {
				addFieldError("resIndEquipDetailEBean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */	
			
			/* 'Equipment Sub Type' Field validation Starts */
			if (resIndEquipDetailEBean.getSub_type_cd() == null || resIndEquipDetailEBean.getSub_type_cd().length() <= 0) {
				addFieldError("resIndEquipDetailEBean.sub_type_cd","Equipment Sub Type is required.");
				found = true;
			}
            /* 'Equipment Sub Type' Field validation Ends */
			
			/* 'No of Shift' Field validation Starts */
			if (resIndEquipDetailEBean.getNo_of_equip_req() == null || resIndEquipDetailEBean.getNo_of_equip_req().length() <= 0) {
				addFieldError("resIndEquipDetailEBean.no_of_equip_req","No of Shift is required.");
				found = true;
			}
            /* 'No of Shift' Field validation Ends */	
			
			/* 'Start Time' Field validation Starts */
			if (resIndEquipDetailEBean.getStart_time() == null ) {
				addFieldError("resIndEquipDetailEBean.start_time_s","Start Time is required.");
				found = true;
			}
            /* 'Start Time ' Field validation Ends */	
			
			/* 'End Time' Field validation Starts */
			if (resIndEquipDetailEBean.getEnd_time() == null ) {
				addFieldError("resIndEquipDetailEBean.end_time_s","End Time is required.");
				found = true;
			}
            /* 'End Time ' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
			nan = false; // Re-initialized flag variables to false.
			
			/* 'No of Shift' Field validation Starts */
			if( resIndEquipDetailEBean.getNo_of_equip_req().isEmpty() == false || resIndEquipDetailEBean.getNo_of_equip_req().length() > 0)
			{
				/* If 'No of Shift' is not an empty Field... */
//				try
//				{					
//					int noOfEq = Integer.parseInt(resIndEquipDetailEBean.getNo_of_equip_req());
//					if(noOfEq <= 0)
//					{
//						addFieldError("resIndEquipDetailEBean.no_of_equip_req", "Please Enter a positive 'No of Shift'");
//						found = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(nan)
//				{
//					addFieldError("resIndEquipDetailEBean.no_of_equip_req","No of Shift should be numeric.");
//					found = true;			
//				}
				
				chkFldErrMsg = ValidateUtil.chkFld(resIndEquipDetailEBean.getNo_of_equip_req(),"No of Shift/Hours/No.of Hoist","PF#5,1");
				if (chkFldErrMsg != null) {
				addFieldError("resIndEquipDetailEBean.no_of_equip_req",chkFldErrMsg);
				found = true;
				}
				
			}// End Of If Block.
			/* 'No of Shift' Field validation Ends */				
			
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
			
			/* Date Field validation Starts */
			
			if ((resIndEquipDetailEBean.getStart_time() != null ) && (resIndEquipDetailEBean.getEnd_time() != null )) {
				if (resIndEquipDetailEBean.getEnd_time().before(resIndEquipDetailEBean.getStart_time()) ){
					addFieldError("resIndEquipDetailEBean.end_time_s","End Time should not be before Start Time.");
					found = true;
			    }
			}
			
			if (resIndEquipDetailEBean.getStart_time() != null) {
				if (resIndEquipDetailEBean.getStart_time().before(new Date())){
					addFieldError("resIndEquipDetailEBean.start_time_s","Start Time must be future date.");
					found = true;
			    }
			}
			
			if (resIndEquipDetailEBean.getEnd_time() != null) {
				if (resIndEquipDetailEBean.getEnd_time().before(new Date()) ){
					addFieldError("resIndEquipDetailEBean.end_time_s","End Time must be future date.");
					found = true;
			    }
			}
			
			/* Date Field validation End */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"equipmentRequisition_grid_id"};
			String[] ebeanClassName={ResourceIndentEquipmentDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			show
	* Date of Creation:		12-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentHeaderEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Equipment.Application.Equipment Requisition.Show");
		return "show"; // Forward name

	}	
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		16-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((EquipmentRequisitionAction) actn).getBean();
			
			// Added Due To remove detail grid from requisition on 01/03/2013
			resIndEquipDetailEBean = ((EquipmentRequisitionAction) actn).getResIndEquipDetailEBean();
		}
		
		// Equipment Detail Detail
		// Added Due To remove detail grid from requisition on 01/03/2013
		ArrayList equipmentRequisitionDetailList = new ArrayList();
		equipmentRequisitionDetailList.add(resIndEquipDetailEBean);
		
		// Off Due To remove detail grid from requisition on 01/03/2013
	//	ArrayList equipmentRequisitionDetailList = ControllerUtil.multiEntryCollectAll("equipmentRequisition_grid_id",request);// M.E. ************************
		bean.setResourceIndentDeatil(equipmentRequisitionDetailList);
		
//		if(equipmentRequisitionDetailList.size()< 1)
//		{		
//			ControllerUtil.setPageErrorMessage(request, "Atleast One Equipment Details Require");
//			return "add";
//		}
		
		//String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setResource_indent_date(new Date());
		bean.setZone_id(zoneID);	
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Equipment Requisition (<font color=blue><b> Application Id : "+((String[])ret)[1]+"</b></font>)Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((EquipmentRequisitionAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return show( request,
				 response, actn); // Forward name
	}	
	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		16-May-2012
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
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ResourceIndentHeaderEBean ret = (ResourceIndentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		ArrayList equipmentRequisitionDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getResourceIndentDeatil().toArray(), ResourceIndentEquipmentDetailEBean.class.getName());
		
		ret.setResourceIndentDeatil(null);
		
		if (ret != null) {
			
		//	ControllerUtil.setShowPageGridData(request,"equipmentRequisition_grid_id",equipmentRequisitionDetailList,ResourceIndentEquipmentDetailEBean.class.getName());
			((EquipmentRequisitionAction) actn).setBean(ret);
			((EquipmentRequisitionAction) actn).setResIndEquipDetailEBean((ResourceIndentEquipmentDetailEBean)equipmentRequisitionDetailList.get(0));
		}
		
	//	ControllerUtil.multiEntryArrangeAll("equipmentRequisition_grid_id", request, equipmentRequisitionDetailList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		if(!pkValArry[1].equals("D"))
		{
		 statusFlagDesc.add(new CntCombo("A", "APPROVE"));
		 statusFlagDesc.add(new CntCombo("R", "REJECT"));
		 statusFlagDesc.add(new CntCombo("T", "WANT TO BE CANCELLED"));
		 statusFlagDesc.add(new CntCombo("C", "CANCELLED"));
		 statusFlagDesc.add(new CntCombo("N", "CANCELLE REJECTION"));
		 ControllerUtil.enableViewMode(request);
		}
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		16-May-2012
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
			bean = ((EquipmentRequisitionAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getResource_indent_id();
		
		ResourceIndentHeaderEBean oldBean = (ResourceIndentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Indent Detail
		// Added Due To remove detail grid from requisition on 01/03/2013
				ArrayList equipmentRequisitionDetailList = new ArrayList();
				equipmentRequisitionDetailList.add(resIndEquipDetailEBean);
				
				// Off Due To remove detail grid from requisition on 01/03/2013
		
	//	ArrayList equipmentRequisitionDetailList = ControllerUtil.multiEntryCollectAll("equipmentRequisition_grid_id",request);// M.E. ************************
		bean.setResourceIndentDeatil(equipmentRequisitionDetailList);
		
//		if(equipmentRequisitionDetailList.size()< 1)
//		{		
//			ControllerUtil.setPageErrorMessage(request, "Atleast One Equipment Details Require");
//			return "edit";
//		}

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Requisition Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupVCN
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the VCN lookup table.
	*
	********************************************************************/
	
	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateVCNLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentVcnIndentVWEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		16-MAY-2012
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
	* Method Name:			lookupAgentDetail
	* Date of Creation:		04-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent Detail lookup table.
	*
	********************************************************************/
	
	public String lookupAgentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];		
		
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		ArrayList ret = (ArrayList) objLocalRemote.populateAgentDetailLookup(pkValArry[0]);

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
	* Method Name:			lookupAgentCategory
	* Date of Creation:		04-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent Category lookup table.
	*
	********************************************************************/
	
	public String lookupAgentCategory(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String agentCategory = "";
		ArrayList ret = (ArrayList) objLocalRemote.populateAgentCategoryLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentBankDetailsEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentType
	* Date of Creation:		16-MAY-2012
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
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentSubType
	* Date of Creation:		17-DECEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Sub Type lookup table.
	*
	********************************************************************/
	
	public String lookupEquipmentSubType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}

		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentSubTypeLookup(pkValArry[0]);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentRequisitionOnAddPage
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentRequisitionOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onOkClickForEquipmentRequisition(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentRequisitionOnEditPage
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentRequisitionOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForEquipmentRequisition(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentRequisition
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForEquipmentRequisitionOnAddPage() and onOkClickForEquipmentRequisitionOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForEquipmentRequisition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		resIndEquipDetailEBean = ((EquipmentRequisitionAction) actn).getResIndEquipDetailEBean();
		ControllerUtil.multiEntryAddEdit(actn,resIndEquipDetailEBean,"equipmentRequisition_grid_id",request,
				ResourceIndentEquipmentDetailEBean.class.getName(),null,null,null);// M.E.
		
		((EquipmentRequisitionAction) actn).setResIndEquipDetailEBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentRequisitionOnAddPage
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Add Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentRequisitionOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onGridClickForEquipmentRequisition(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentDetailsOnEditPage
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentDetailsOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForEquipmentRequisition(request,response,actn);
		if(bean.getStatus()==null || !bean.getStatus().equals("D"))
		{
			ControllerUtil.enableViewMode(request);
		}
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentRequisition
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForEquipmentRequisitionOnAddPage() and onGridClickForEquipmentDetailsOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	
	public String onGridClickForEquipmentRequisition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((EquipmentRequisitionAction)actn).getResIndEquipDetailEBean(), "equipmentRequisition_grid_id", "bean", "resIndEquipDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String resourceIndentId = ((EquipmentRequisitionAction)actn).getResIndEquipDetailEBean().getResource_indent_id();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = resourceIndentId;	
		
		if((resourceIndentId != null && resourceIndentId.length() > 0))
		 {
			ResourceIndentHeaderEBean ret = (ResourceIndentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"equipmentRequisition_grid_id"};
		String[] ebeanClassName={ResourceIndentEquipmentDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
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
		
	//	String[] pk = {pkValArry[0],pkValArry[1]};
		String[] pk = {pkValArry[0]};
		
		if(pkValArry[1].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Equipment Requisition Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Equipment Requisition");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Equipment Requisition Application...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForEquipmentRequisition
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Equipment Requisition Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForEquipmentRequisition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ResourceIndentEquipmentDetailEBean.class, "equipmentRequisition_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "ResourceIndentEquipmentDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Equipment Requisition Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Equipment Requisition Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		07-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String resource_indent_id= request.getParameter("resource_indent_id_rs");
		String resource_indent_date_s= request.getParameter("resource_indent_date_s_rs");
		String vesselName= request.getParameter("vessel_name_rs");		
		String sa_agent_name= request.getParameter("sa_agent_name_rs");
		String stevedor_agent_name= request.getParameter("stevedor_agent_name_rs");		
		String statusDesc= request.getParameter("statusDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId = sesInfo.getUserInfo().getUser_id();
				
		if(resource_indent_id == null)
		{
			resource_indent_id="";
		}
		if(resource_indent_date_s == null)
		{
			resource_indent_date_s="";
		}
		
		if(vesselName == null)
		{
			vesselName="";
		}
		
		if(sa_agent_name == null)
		{
			sa_agent_name="";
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
				resource_indent_id,
				resource_indent_date_s,
				vesselName,
				sa_agent_name,
				stevedor_agent_name,
				statusDesc,
				userId
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Application.Equipment Requisition.Show");
		
		return "show"; // Forward name

	}
	

	public IResourceRequisitionSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IResourceRequisitionSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ResourceIndentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(ResourceIndentHeaderEBean bean) {
		this.bean = bean;
	}

	public ResourceIndentEquipmentDetailEBean getResIndEquipDetailEBean() {
		return resIndEquipDetailEBean;
	}

	public void setResIndEquipDetailEBean(
			ResourceIndentEquipmentDetailEBean resIndEquipDetailEBean) {
		this.resIndEquipDetailEBean = resIndEquipDetailEBean;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	public ArrayList<CntCombo> getImportExportFlag() {
		return importExportFlag;
	}

	public void setImportExportFlag(ArrayList<CntCombo> importExportFlag) {
		this.importExportFlag = importExportFlag;
	}

	public ArrayList<CntCombo> getBasisOfRequmDescFlag() {
		return basisOfRequmDescFlag;
	}

	public void setBasisOfRequmDescFlag(ArrayList<CntCombo> basisOfRequmDescFlag) {
		this.basisOfRequmDescFlag = basisOfRequmDescFlag;
	}
	
	

}
