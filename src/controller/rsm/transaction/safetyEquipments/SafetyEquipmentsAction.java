package controller.rsm.transaction.safetyEquipments;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.application.equipmentAllocation.EquipmentAllocationXMLToMLOVEBean;
import model.equipment.application.equipmentAllocation.IResourceEquipmentAllocationSBeanGeneric;
import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.portOperation.application.vesselAssesmentOfCharge.CalinvVCNViewEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.rsm.master.dgDescription.DGDescriptionEBean;
import model.rsm.master.equipmentRequired.EquipmentRequiredEBean;
import model.rsm.transaction.agentDGDeclaration.AgentDGDeclarationEBean;
import model.rsm.transaction.agentDGDeclaration.IAgentDGDeclarationSBeanGeneric;
import model.rsm.transaction.safetyEquipments.ISafetyEquipmentsSBeanGeneric;
import model.rsm.transaction.safetyEquipments.SafetyEquipmentsEBean;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SafetyEquipmentsAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	ISafetyEquipmentsSBeanGeneric objLocalRemote = null;
	IResourceEquipmentAllocationSBeanGeneric objLocalRemoteEquipmentAllocation = null; // Added by Ayan
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> pollutantFlagsList;
	private ArrayList<CntCombo> packingList;
	
	private ArrayList<CntCombo> equipmentsAvailabilityStatusList;
	
	private boolean flag = false;
			
	private SafetyEquipmentsEBean bean;
	
	public ArrayList<CntCombo> getPackingList() {
		return packingList;
	}
	public void setPackingList(ArrayList<CntCombo> packingList) {
		this.packingList = packingList;
	}
	
	public ArrayList<CntCombo> getEquipmentsAvailabilityStatusList() {
		return equipmentsAvailabilityStatusList;
	}
	public void setEquipmentsAvailabilityStatusList(
			ArrayList<CntCombo> equipmentsAvailabilityStatusList) {
		this.equipmentsAvailabilityStatusList = equipmentsAvailabilityStatusList;
	}


	public ArrayList<CntCombo> getPollutantFlagsList() {
		return pollutantFlagsList;
	}
	public void setPollutantFlagsList(ArrayList<CntCombo> pollutantFlagsList) {
		this.pollutantFlagsList = pollutantFlagsList;
	}

	
	
	
	
	public SafetyEquipmentsAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
		objLocalRemoteEquipmentAllocation = getEquipmentAllocationSBean(); // Added by Ayan
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISafetyEquipmentsSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SafetyEquipmentsSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISafetyEquipmentsSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			getEquipmentAllocationSBean
	* Date of Creation:		12-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd. // Added by Ayan
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipmentAllocation.IResourceEquipmentAllocationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IResourceEquipmentAllocationSBeanGeneric getEquipmentAllocationSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ResourceEquipmentAllocationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IResourceEquipmentAllocationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		04-May-2012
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
//		String[] obArry = {	sesInfo.getUserInfo().getUser_id()};
//		
//		
//		if(obArry.length == 0){
//			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.show("SM");
//			if (ret != null) {
//				ControllerUtil.setShowPageGridData(request,null,ret,DGShiftingEBean.class.getName());
//			}
//		}
//		else{
//			
//			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.show("");
//			if (ret != null) {
//				ControllerUtil.setShowPageGridData(request,null,ret,DGShiftingEBean.class.getName());
//			}
//		}
		
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Equipments Availability.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
 		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Equipments Availability.Add");		

		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public SafetyEquipmentsEBean getBean() {
		return bean;
	}
	public void setBean(SafetyEquipmentsEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((SafetyEquipmentsAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		
		
		ControllerUtil.setAuditInfo(request, bean);
		
		// Ayan : Start
		String avail=getAvailibility(request,response,actn);
		bean.setAvailable(avail);
		// Ayan : End
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"<b> Safety Equipments Availability Added Successfully.");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((SafetyEquipmentsAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Equipments Availability.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
        
		String pk = (String) request.getParameter("pk");
		String[] pks = pk.split(",");
		
		
		SafetyEquipmentsEBean safetyEquipmentsEBean = new SafetyEquipmentsEBean();
		safetyEquipmentsEBean.setVcn(pks[0]);
		safetyEquipmentsEBean.setImdg_un_no(pks[1]);
		safetyEquipmentsEBean.setEquipment_type_cd(pks[2]); // Added by Ayan
//		safetyEquipmentsEBean.setEquipment_id(pks[2]); // Commented By Ayan
			
		safetyEquipmentsEBean = (SafetyEquipmentsEBean) objLocalRemote.getByValues(safetyEquipmentsEBean);

		if (actn != null)
		{
			((SafetyEquipmentsAction) actn).setBean(safetyEquipmentsEBean);			
		}
		
// Ayan : Start
		String avail=getAvailibility(request,response,actn);
		safetyEquipmentsEBean.setAvailable(avail);

		
		if (actn != null)
		{
			((SafetyEquipmentsAction) actn).setBean(safetyEquipmentsEBean);			
		}
// Ayan : End
		
		
		//Equipment as per IMO
		try{
			ArrayList<Object> resultList = objLocalRemote.getEquipmentRequiredByValues(safetyEquipmentsEBean);
			String desc = "<br>";
			for(int i = 0; i < resultList.size(); i++){
				EquipmentRequiredEBean euipments = (EquipmentRequiredEBean)resultList.get(i);
				desc = desc + (i+1)+ ". " + euipments.getDescription() + " (id - " + euipments.getEquipment_id() + "), Availability - " + euipments.getAvailable() +"<br>";
			}
						
			request.getSession().setAttribute("equipmentsAsPerIMO", desc);
		}catch(Exception ex){
			ex.printStackTrace();
			String msg = "No Equipments available for  UN No - " + safetyEquipmentsEBean.getImdg_un_no();
			request.getSession().setAttribute("equipmentsAsPerIMO", msg);
		}
		
		//Equipment as per Agent
		try{
//			String[] pkValue = {safetyEquipmentsEBean.getVcn(), safetyEquipmentsEBean.getImdg_un_no(), safetyEquipmentsEBean.getEquipment_id()}; // Commented By Ayan
			String[] pkValue = {safetyEquipmentsEBean.getVcn(), safetyEquipmentsEBean.getImdg_un_no(), safetyEquipmentsEBean.getEquipment_type_cd()};
			
			IAgentDGDeclarationSBeanGeneric insBean = (IAgentDGDeclarationSBeanGeneric)ControllerUtil.getGenericSessionBean("AgentDGDeclarationSBean");
			AgentDGDeclarationEBean rs = (AgentDGDeclarationEBean) insBean.getByPK(pkValue);
			request.getSession().setAttribute("equipmentsAsPerAgent", rs.getEquipments_names());
			if(rs.getEquipments_names() == null)
				request.getSession().setAttribute("equipmentsAsPerAgent", "No Agent's equipment list for VCN - " + safetyEquipmentsEBean.getVcn()+  " , UN No - " + safetyEquipmentsEBean.getImdg_un_no());
			
		}catch(Exception ex){
			ex.printStackTrace();
		}
		
		
		
				
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Equipments Availability.Edit");
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		04-May-2012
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
			bean = ((SafetyEquipmentsAction) actn).getBean();
		}
		
		SafetyEquipmentsEBean oldBean = (SafetyEquipmentsEBean) objLocalRemote.getByValues(bean);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Safety Equipments Availability Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		04-May-2012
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
	* Date of Creation:		20-APR-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		04-May-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,SafetyEquipmentsEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
			bean = ((SafetyEquipmentsAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */ 	
			
			String chkFldErrMsg=ValidateUtil.chkFld(bean.getVcn(), "VCN", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.vcn",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getImdg_un_no(), "UN No.", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.imdg_un_no",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getEquipment_name(), "Equipment Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.equipment_type_cd",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getEquipments_required(), "Number of equipments", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.equipments_required",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getFrom_date_s(), "From Date", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.from_date_s",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getTo_date_s(), "To Date", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.to_date_s",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getLocation_name(), "Location", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.location_name",chkFldErrMsg);
				found = true;
			}
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Equipments Availability.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Equipments Availability.Add");		

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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
	* Method Name:			delete
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String pk = (String) request.getParameter("pk");
		Object ret = objLocalRemote.delete(pk);

		if (((String[]) ret)[0].equals("success")) {

			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {

			ArrayList al = new ArrayList();
			al.add("EMS Load");
			al.add("Error:" + ((String[]) ret)[1]);
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);

		}

		return show(request, response, actn);
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
		
		pollutantFlagsList = new ArrayList<CntCombo>();
		pollutantFlagsList.add(new CntCombo("-", "-"));
		pollutantFlagsList.add(new CntCombo("Y", "Yes"));
		pollutantFlagsList.add(new CntCombo("N", "No"));
		
		packingList = new ArrayList<CntCombo>();
		packingList.add(new CntCombo("-", "-"));
		packingList.add(new CntCombo("I", "I"));
		packingList.add(new CntCombo("II", "II"));
		packingList.add(new CntCombo("III", "III"));
		
		equipmentsAvailabilityStatusList = new ArrayList<CntCombo>();
		equipmentsAvailabilityStatusList.add(new CntCombo("Yes", "Yes"));
		equipmentsAvailabilityStatusList.add(new CntCombo("No", "No"));
							
		return null;
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
		//
		String columns = "vcn,imdg_un_no,ca_code_pcs,ca_code_agent,active_notification,equipments_availability_status";
		
		String[] columnsName = columns.split(",");
		String[] columnsValue = new String[columnsName.length];
		
		int size = columnsValue.length;
		for(int i = 0; i < size; i++){
			columnsValue[i] = request.getParameter(columnsName[i]+ "_rs");
			if(columnsValue[i] == null){
				columnsValue[i] = "";
			}
		}
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(columnsName, columnsValue);

		if (ret != null) {
			 //
			ControllerUtil.setShowPageGridData(request,null,ret,SafetyEquipmentsEBean.class.getName());
		}
		
		//
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Equipments Availability.Show");
		
		return "show"; 

	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			multiLookupEquipmentType
	* Date of Creation:		24-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the XML data in Multi-lookup table.
	*
	********************************************************************/
	
	public String getAvailibility(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String equipType = null;
		String startDateTime = null ;
		String endDateTime = null;
		String locationCd = null;
		
		if (actn != null)
		{
			bean = ((SafetyEquipmentsAction) actn).getBean();
		}
			
		
//			String paramLists = (String) request.getParameter("paramLists");
			
//			String paramArray[] = paramLists.split(",");
			
			/* Necessary Field for Web Services as per Subhajit Da. - Start */
			equipType = bean.getEquipment_type_cd();
			System.out.println("equipType :"+equipType);
			startDateTime =  bean.getFrom_date_s();
			endDateTime =   bean.getTo_date_s();
			locationCd = bean.getLocation_cd();
			System.out.println("locationCd :"+locationCd);
			String locationDesc=bean.getLocation_name();
			System.out.println("locationDesc :"+locationDesc);
			
			
			

		/// for Start Date-----------------------------------------------------------------	
			System.out.println("startTime :"+ startDateTime);
			Date startdate=bean.getFrom_date();
			// DateFormat formatterYYYYMMDD = new SimpleDateFormat("yyyyMMdd HHmmss");
			
			 SimpleDateFormat sdfdestination = new SimpleDateFormat("yyyyMMdd HHmmss");
		
			
			System.out.println("123456");
			 String date=sdfdestination.format(startdate);
			 System.out.println("equipType :"+ date);
		//---------------------------end-------------------------------	  
			 
			/// for End Date-----------------------------------------------------------------	
				System.out.println("startTime :"+ startDateTime);
				Date enddate=bean.getTo_date();
				// DateFormat formatterYYYYMMDD = new SimpleDateFormat("yyyyMMdd HHmmss");
				
				 SimpleDateFormat sdfdestination1 = new SimpleDateFormat("yyyyMMdd HHmmss");
				
				
				System.out.println("123456");
				 String date1=sdfdestination1.format(enddate);
				 System.out.println("equipType :"+ date1);
			//---------------------------end-------------------------------	  
				 
			 
			System.out.println("equipType :"+ equipType);
			System.out.println("startTime :"+ startDateTime);
			System.out.println("endTime :"+ endDateTime);
			System.out.println("locationCd :"+ locationCd);
			String startDate= date.substring(0, 8); System.out.println("startDate :"+ startDate);
			String endDate=date1.substring(0, 8);System.out.println("endDate :"+ endDate);
			String startTime=date.substring(9); System.out.println("startTime :"+ startTime);
			String endTime=date1.substring(9); System.out.println("endTime :"+ endTime);
			Object[] param={equipType,startDate,endDate,locationCd,startTime,endTime};
			
			/* Necessary Field for Web Services as per Subhajit Da. - End */
			
			/* *************************************************************************** */
			
			
//			@SuppressWarnings("rawtypes")
//			ArrayList equipmentList = ControllerUtil.multiEntryCollectAll("equipmentAllocation_grid_id",request);// found no use of this arraylist in sbean
			@SuppressWarnings("rawtypes")
			ArrayList equipmentList = new ArrayList();
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemoteEquipmentAllocation.populateEquipmentTypeMultiLookup(equipmentList,param);
			
			if(ret != null && ret.size() > 0)
				return "Yes";
			else
				return "No";
			
//			for(int ctr = 0; ret!=null && ctr < ret.size(); ctr++)// repair by Subhajit for 404 error//null checking
//			{
//				EquipmentAllocationXMLToMLOVEBean equipmentAllocationXMLToMLOVEBean = (EquipmentAllocationXMLToMLOVEBean)ret.get(ctr);
//				
//				equipmentAllocationXMLToMLOVEBean.setStartTime_s(startDateTimeForDisp);
//				equipmentAllocationXMLToMLOVEBean.setEndTime_s(endDateTimeForDisp);
//				equipmentAllocationXMLToMLOVEBean.setLocationdesc(locationDesc);
//				equipmentAllocationXMLToMLOVEBean.setLocationCd(locationCd);
//				
//			}
			
//			ControllerUtil.setLookupResult(request, response, ret, EquipmentAllocationXMLToMLOVEBean.class.getName());
//			return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocation
	* Date of Creation:		12-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLocation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		12-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVcn(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CalinvVCNViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		12-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpUnNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUnNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, DGDescriptionEBean.class.getName());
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
	
	public String lookUpEquipmentType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpEquipmentType(params);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsHeaderEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}

