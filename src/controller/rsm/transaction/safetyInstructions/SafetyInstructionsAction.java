package controller.rsm.transaction.safetyInstructions;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.rsm.master.dgDescription.DGDescriptionEBean;
import model.rsm.master.dgDescription.IDGDescriptionSBeanGeneric;
import model.rsm.master.dgEms.DGEmsEBean;
import model.rsm.master.dgEms.IDGEmsSBeanGeneric;
import model.rsm.master.dgInstructions.DGInstructionsEBean;
import model.rsm.master.dgInstructions.IDGInstructionsSBeanGeneric;
import model.rsm.master.dgMfag.DGMfagEBean;
import model.rsm.master.dgMfag.IDGMfagSBeanGeneric;
import model.rsm.transaction.safetyInstructions.ISafetyInstructionsSBeanGeneric;
import model.rsm.transaction.agentDGDeclaration.AgentDGDeclarationEBean;
import model.rsm.transaction.agentDGDeclaration.IAgentDGDeclarationSBeanGeneric;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class SafetyInstructionsAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	ISafetyInstructionsSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> pollutantFlagsList;
	private ArrayList<CntCombo> packingList;
	
	private ArrayList<CntCombo> safetyInstructionStatusList;
	private ArrayList<CntCombo> emsAvailabilityStatusList;
	private ArrayList<CntCombo> mfagAvailabilityStatusList;
	private ArrayList<CntCombo> equipmentsAvailabilityStatusList;
	
	private boolean flag = false;
			
	private DGShiftingEBean bean;
	
	public ArrayList<CntCombo> getPackingList() {
		return packingList;
	}
	public void setPackingList(ArrayList<CntCombo> packingList) {
		this.packingList = packingList;
	}
	
	public ArrayList<CntCombo> getSafetyInstructionStatusList() {
		return safetyInstructionStatusList;
	}
	public void setSafetyInstructionStatusList(
			ArrayList<CntCombo> safetyInstructionStatusList) {
		this.safetyInstructionStatusList = safetyInstructionStatusList;
	}
	public ArrayList<CntCombo> getEmsAvailabilityStatusList() {
		return emsAvailabilityStatusList;
	}
	public void setEmsAvailabilityStatusList(
			ArrayList<CntCombo> emsAvailabilityStatusList) {
		this.emsAvailabilityStatusList = emsAvailabilityStatusList;
	}
	public ArrayList<CntCombo> getMfagAvailabilityStatusList() {
		return mfagAvailabilityStatusList;
	}
	public void setMfagAvailabilityStatusList(
			ArrayList<CntCombo> mfagAvailabilityStatusList) {
		this.mfagAvailabilityStatusList = mfagAvailabilityStatusList;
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

	
	
	
	
	public SafetyInstructionsAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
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
	
	private ISafetyInstructionsSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SafetyInstructionsSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISafetyInstructionsSBeanGeneric) obj;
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
		
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Instructions.Show");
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
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Instructions.Add");		

		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public DGShiftingEBean getBean() {
		return bean;
	}
	public void setBean(DGShiftingEBean bean) {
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
			bean = ((SafetyInstructionsAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		
		
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"<b> Safety Instructions added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((SafetyInstructionsAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Instructions.Add");
		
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
		
		
		DGShiftingEBean dgShiftingEBean = new DGShiftingEBean();
		dgShiftingEBean.setVcn(pks[0]);
		dgShiftingEBean.setImdg_un_no(pks[1]);
		dgShiftingEBean.setCa_code_pcs(pks[2]);
		if(pks.length == 3)
			dgShiftingEBean.setCa_code_agent("");
		else 
			dgShiftingEBean.setCa_code_agent(pks[3]);
		
		dgShiftingEBean = (DGShiftingEBean) objLocalRemote.getByValues(dgShiftingEBean);
		
		if (actn != null)
		{
			((SafetyInstructionsAction) actn).setBean(dgShiftingEBean);			
		}
		
		//instructions as per IMO
		try{
			IDGInstructionsSBeanGeneric insBean = (IDGInstructionsSBeanGeneric)ControllerUtil.getGenericSessionBean("DGInstructionsSBean");
			DGInstructionsEBean rs = (DGInstructionsEBean) insBean.getByPK(dgShiftingEBean.getImdg_un_no());
			request.getSession().setAttribute("instructionsAsPerIMO", rs.getInstructions());
		}catch(Exception ex){
			String msg = "No Instructions available for UN No - " + dgShiftingEBean.getImdg_un_no();
			request.getSession().setAttribute("instructionsAsPerIMO", msg);
		}
		
		//ems, medical & instructions as per Agent
		try{
			String[] pkValue = {dgShiftingEBean.getVcn(), dgShiftingEBean.getImdg_un_no()};
			IAgentDGDeclarationSBeanGeneric insBean = (IAgentDGDeclarationSBeanGeneric)ControllerUtil.getGenericSessionBean("AgentDGDeclarationSBean");
			AgentDGDeclarationEBean rs = (AgentDGDeclarationEBean) insBean.getByPK(pkValue);
			
			if(rs != null){
				if(rs.getEmergency_responses() == null)
					request.getSession().setAttribute("emsAsPerAgent", "No EMS (Emergency Response) available for UN No - " + dgShiftingEBean.getImdg_un_no() );
				else
					request.getSession().setAttribute("emsAsPerAgent", rs.getEmergency_responses());
	
				if(rs.getMedical_responses()== null)
					request.getSession().setAttribute("mfagAsPerAgent", "No MFAG (Medical Response) available for UN No - " + dgShiftingEBean.getImdg_un_no());
				else
					request.getSession().setAttribute("mfagAsPerAgent", rs.getMedical_responses());
						
				
				if(rs.getSafety_instructions() == null)
					request.getSession().setAttribute("instructionsAsPerAgent", "No Special Instructionas available for UN No - " + dgShiftingEBean.getImdg_un_no());
				else
					request.getSession().setAttribute("instructionsAsPerAgent", rs.getSafety_instructions());
			}
			
		}catch(Exception ex){
			ex.printStackTrace();
		}
		
		//EMS as per IMO
		DGEmsEBean dgEmsEBean = new DGEmsEBean();
		try{
			//EMS?
			IDGDescriptionSBeanGeneric dgDescriptionSBean = (IDGDescriptionSBeanGeneric)ControllerUtil.getGenericSessionBean("DGDescriptionSBean");
			DGDescriptionEBean dgDescriptionEBean = (DGDescriptionEBean) dgDescriptionSBean.getByUnNo(dgShiftingEBean.getImdg_un_no());
			
			//EMS description
			IDGEmsSBeanGeneric dgEmsSBean = (IDGEmsSBeanGeneric)ControllerUtil.getGenericSessionBean("DGEmsSBean");
			dgEmsEBean = (DGEmsEBean) dgEmsSBean.getByPK(dgDescriptionEBean.getEms_no());
			request.getSession().setAttribute("emsAsPerIMO", dgEmsEBean.getEms_no() + " - " + dgEmsEBean.getEmergency_responses());
			
		}catch(Exception ex){
			ex.printStackTrace();
			String msg = "No EMS available for UN No - " + dgShiftingEBean.getImdg_un_no();
			request.getSession().setAttribute("emsAsPerIMO", msg);
		}
		
		//MFAG as per IMO
		DGMfagEBean dgMfagEBean = new DGMfagEBean();
		try{
			//MFAG?
			IDGDescriptionSBeanGeneric dgDescriptionSBean = (IDGDescriptionSBeanGeneric)ControllerUtil.getGenericSessionBean("DGDescriptionSBean");
			DGDescriptionEBean dgDescriptionEBean = (DGDescriptionEBean) dgDescriptionSBean.getByUnNo(dgShiftingEBean.getImdg_un_no());
			
			//MFAG description
			IDGMfagSBeanGeneric dgMfagSBean = (IDGMfagSBeanGeneric)ControllerUtil.getGenericSessionBean("DGMfagSBean");
			dgMfagEBean = (DGMfagEBean) dgMfagSBean.getByPK(dgDescriptionEBean.getMfag_table_no());
			request.getSession().setAttribute("mfagAsPerIMO", dgMfagEBean.getMfag_table_no_id() + " - " + dgMfagEBean.getMedical_responses());
			
		}catch(Exception ex){
			ex.printStackTrace();
			String msg = "No medical response for MFAG (" + dgMfagEBean.getMfag_table_no_id()+ ") available UN No - " + dgShiftingEBean.getImdg_un_no();
			request.getSession().setAttribute("mfagAsPerIMO", msg);
		}
		
		
				
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Instructions.Edit");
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
			bean = ((SafetyInstructionsAction) actn).getBean();
		}
		
		DGShiftingEBean oldBean = (DGShiftingEBean) objLocalRemote.getByValues(bean);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Safety Instructions Modified Successfully");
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
			ControllerUtil.setShowPageGridData(request,null,ret,DGShiftingEBean.class.getName());
		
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
			bean = ((SafetyInstructionsAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			if(this.flag == false){
				if (bean.getApproval_marine_dept()!= null && bean.getApproval_marine_dept().trim().length() > 0) {
					addFieldError("bean.vcn","Already approval status updated!");
					found = true;
			   }
			}
			
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Instructions.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Instructions.Add");		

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
		
		safetyInstructionStatusList = new ArrayList<CntCombo>();
		safetyInstructionStatusList.add(new CntCombo("Yes", "Yes"));
		safetyInstructionStatusList.add(new CntCombo("No", "No"));
		
		emsAvailabilityStatusList = new ArrayList<CntCombo>();
		emsAvailabilityStatusList.add(new CntCombo("Yes", "Yes"));
		emsAvailabilityStatusList.add(new CntCombo("No", "No"));
		
		mfagAvailabilityStatusList = new ArrayList<CntCombo>();
		mfagAvailabilityStatusList.add(new CntCombo("Yes", "Yes"));
		mfagAvailabilityStatusList.add(new CntCombo("No", "No"));
		
		equipmentsAvailabilityStatusList = new ArrayList<CntCombo>();
		equipmentsAvailabilityStatusList.add(new CntCombo("Yes", "Yes"));
		equipmentsAvailabilityStatusList.add(new CntCombo("No", "No"));
							
		return null;
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
		//
		String columns = "vcn,imdg_code_or_page_no,imdg_un_no,ca_code_pcs,ca_code_agent,active_notification,safety_instruction_status,ems_availability_status,mfag_availability_status";
		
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
			ControllerUtil.setShowPageGridData(request,null,ret,DGShiftingEBean.class.getName());
		}
		
		//
		ControllerUtil.setPageName(request, "Rsm.Transaction.Safety Instructions.Show");
		
		return "show"; 

	}
}

