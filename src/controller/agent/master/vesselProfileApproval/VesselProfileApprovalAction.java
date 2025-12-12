package controller.agent.master.vesselProfileApproval;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.vesselProfile.GearEBean;
import model.agent.master.vesselProfile.InsurenceEBean;
import model.agent.master.vesselProfileApproval.IVesselProfileApprovalSBeanGeneric;
import model.agent.master.vesselProfile.VesselProfileEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselProfileApprovalAction extends CommonActionHandler 
{
	private static final long serialVersionUID = 1L;
	IVesselProfileApprovalSBeanGeneric objLocalRemote = null;
	
	private VesselProfileEBean bean;
	private InsurenceEBean insBean;
	private GearEBean gearBean;
		
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Vessel Profile Approval.Edit";
	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Vessel Profile Approval.View";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Profile Approval.Show";	
	private static final String APPROVAL_PAGE_NAME="Vessel.Transaction.Vessel Profile Approval.Approval";
	
	public VesselProfileEBean getBean() {
		return bean;
	}
	public void setBean(VesselProfileEBean bean) {
		this.bean = bean;
	}	
	public InsurenceEBean getInsBean() {
		return insBean;
	}
	public void setInsBean(InsurenceEBean insBean) {
		this.insBean = insBean;
	}
	public GearEBean getGearBean() {
		return gearBean;
	}
	public void setGearBean(GearEBean gearBean) {
		this.gearBean = gearBean;
	}
	
	private ArrayList<CntCombo> mt_mv_desc;
	private ArrayList<CntCombo> permanent_validity_desc;
	private ArrayList<CntCombo> isps_compliance_desc;
	private ArrayList<CntCombo> cap_ii_certificate_desc;
	private ArrayList<CntCombo> hatch_cover_type_desc;
	private ArrayList<CntCombo> bow_thruster_desc;
	private ArrayList<CntCombo> bulbous_bow_desc;
	private ArrayList<CntCombo> status_flag_desc;
	private ArrayList<CntCombo> sbt_desc;
	
	public VesselProfileApprovalAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*	
	* Method Name:			populateDropDown
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		mt_mv_desc = new ArrayList<CntCombo>();
		permanent_validity_desc = new ArrayList<CntCombo>();
		isps_compliance_desc = new ArrayList<CntCombo>();
		cap_ii_certificate_desc = new ArrayList<CntCombo>();
		hatch_cover_type_desc = new ArrayList<CntCombo>();
		bow_thruster_desc = new ArrayList<CntCombo>();
		bulbous_bow_desc = new ArrayList<CntCombo>();
		status_flag_desc = new ArrayList<CntCombo>();
		sbt_desc = new ArrayList<CntCombo>();
		
		mt_mv_desc.add(new CntCombo("MT", "MT"));
		mt_mv_desc.add(new CntCombo("MV", "MV")); 
		mt_mv_desc.add(new CntCombo("FT", "FT")); 
		
		permanent_validity_desc.add(new CntCombo("Y", "Yes"));
		permanent_validity_desc.add(new CntCombo("N", "No")); 
		
		isps_compliance_desc.add(new CntCombo("Y", "Yes"));
		isps_compliance_desc.add(new CntCombo("N", "No")); 
		
		cap_ii_certificate_desc.add(new CntCombo("Y", "Yes"));
		cap_ii_certificate_desc.add(new CntCombo("N", "No")); 
		
		hatch_cover_type_desc.add(new CntCombo("P", "Pontoon"));
		hatch_cover_type_desc.add(new CntCombo("H", "Hydraulic")); 
		
		bow_thruster_desc.add(new CntCombo("Y", "Yes"));
		bow_thruster_desc.add(new CntCombo("N", "No")); 
		
		bulbous_bow_desc.add(new CntCombo("Y", "Yes"));
		bulbous_bow_desc.add(new CntCombo("N", "No"));  
				
//		status_flag_desc.add(new CntCombo("S", "Submit"));  
		status_flag_desc.add(new CntCombo("A", "Approved"));
		status_flag_desc.add(new CntCombo("N", "Rejected"));
		status_flag_desc.add(new CntCombo("T", "Return"));
		
		sbt_desc.add(new CntCombo("N", "No")); 
		sbt_desc.add(new CntCombo("Y", "Yes"));
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselProfileApprovalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselProfileApprovalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselProfileApprovalSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		VesselProfileEBean ret = (VesselProfileEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((VesselProfileApprovalAction) actn).setBean(ret);
		
		////////////////////////////////////////
		// File Operation  : Start
		////////////////////////////////////////
		String key = pkValArry[0]+pkValArry[1];
		
		if(ret.getRegistry_tonnage()!=null){
			ControllerUtil.setFileToDownload(ret.getRegistry_tonnage(),
											ret.getCert_of_registry_tonnage(),
											key,request);
		}
		else
		{
			ret.setRegistry_tonnage_msg("No File Found");
		}
		
		if(ret.getDocCompliance() != null){
			ControllerUtil.setFileToDownload(ret.getDocCompliance(),
					ret.getDocument_of_compliance(),
					key,request);
		}
		else
		{
			ret.setDocCompliance_msg("No File Found");
		}
		if(ret.getIoppDoc() != null){
			ControllerUtil.setFileToDownload(ret.getIoppDoc(),
					ret.getIopp(),
					key,request);
		}
		else
		{
			ret.setIoppDoc_msg("No File Found");
		}
		if(ret.getLoadLine() != null){
			ControllerUtil.setFileToDownload(ret.getLoadLine(),
					ret.getLoad_line_certificate(),
					key,request);
		}
		else
		{
			ret.setLoadLine_msg("No File Found");
		}
		if(ret.getPiCert() !=null){
			ControllerUtil.setFileToDownload(ret.getPiCert(),
					ret.getPi_certificate_of_entry(),
					key,request);
		}
		else
		{
			ret.setPiCert_msg("No File Found");
		}
		if(ret.getPscFsi() !=null){
			ControllerUtil.setFileToDownload(ret.getPscFsi(),
					ret.getPsc_fsi(),
					key,request);
		}
		else
		{
			ret.setPscFsi_msg("No File Found");
		}
		if(ret.getShipSanit() !=null){
			ControllerUtil.setFileToDownload(ret.getShipSanit(),
					ret.getShip_sanit_ctrl_exemptn_cert(),
					key,request);
		}
		else
		{
			ret.setShipSanit_msg("No File Found");
		}
		if(ret.getSafetyConstruction() !=null){
			ControllerUtil.setFileToDownload(ret.getSafetyConstruction(),
					ret.getSafety_construction_cert(),
					key,request);
		}
		else
		{
			ret.setSafetyConstruction_msg("No File Found");
		}
		if(ret.getSafetyEquipment() !=null){
			ControllerUtil.setFileToDownload(ret.getSafetyEquipment(),
					ret.getSafety_equipment_certificate(),
					key,request);
		}
		else
		{
			ret.setSafetyEquipment_msg("No File Found");
		}
		if(ret.getSafetyManagement() !=null){
			ControllerUtil.setFileToDownload(ret.getSafetyManagement(),
					ret.getSafety_management_certificate(),
					key,request);
		}
		else
		{
			ret.setSafetyManagement_msg("No File Found");
		}
		if(ret.getSafetyRadio() !=null){
			ControllerUtil.setFileToDownload(ret.getSafetyRadio(),
					ret.getSafety_radio_certificate(),
					key,request);
		}
		else
		{
			ret.setSafetyRadio_msg("No File Found");
		}
		if(ret.getTonnageCert() !=null){
			ControllerUtil.setFileToDownload(ret.getTonnageCert(),
					ret.getTonnage_certificate(),
					key,request);
		}
		else
		{
			ret.setTonnageCert_msg("No File Found");
		}
		if(ret.getVslImage() !=null){
			ControllerUtil.setFileToDownload(ret.getVslImage(),
					ret.getVessel_image(),
					key,request);
		}
		else
		{
			ret.setVslImage_msg("No File Found");
		}
		////////////////////////////////////////
		// File Operation  : End
		////////////////////////////////////////
		
		ControllerUtil.multiEntryClean(request);
		
		// Insurance Tab
		@SuppressWarnings("rawtypes")
		ArrayList insurance = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getInsurance().toArray(), InsurenceEBean.class.getName());
		ret.setInsurance(null);

		// Gear Tab
		@SuppressWarnings("rawtypes")
		ArrayList gear = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getGear().toArray(), GearEBean.class.getName());
		ret.setGear(null);
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "INSURANCE_GRID",insurance,InsurenceEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "GEAR_GRID",gear,GearEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("INSURANCE_GRID", request, insurance,actn);
		ControllerUtil.multiEntryArrangeAll("GEAR_GRID", request, gear,actn);
		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
//		if(ret.getStatus_flag().equals("D"))
//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//		else 
		
		if(ret.getStatus_flag().equalsIgnoreCase("S"))// || ret.getStatus_flag().equalsIgnoreCase("N"))
		{
			this.enableApprovalMode(request);
			ControllerUtil.setPageName(request, APPROVAL_PAGE_NAME);
		}
		else
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");
		
	}
	
	private void enableApprovalMode(HttpServletRequest request) {
		request.setAttribute("_PAGE_APPROVAL_MODE_ENABLED", "true");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
				
		if (actn != null) {
			bean = ((VesselProfileApprovalAction) actn).getBean();
		}
		String[] pk = {bean.getVespro_document_number(),bean.getVespro_amendment_number()};
		VesselProfileEBean oldBean = (VesselProfileEBean) objLocalRemote.getByPK(pk);		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
										
		///Added for ZONE-Id
			ControllerUtil.setAuditInfo(request, bean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String agentCd = sesInfo.getUserInfo().getAgent_cd();
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			bean.setZone_id(zoneID);		
		///End
		
		@SuppressWarnings("rawtypes")
		ArrayList insurance =ControllerUtil.multiEntryCollectAll("INSURANCE_GRID",request);
		@SuppressWarnings("rawtypes")
		ArrayList gear =ControllerUtil.multiEntryCollectAll("GEAR_GRID",request);		
		
		bean.setInsurance(insurance);
		bean.setGear(gear);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Vessel Profile Approval Updated Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the Header input forms while Submit button is clicked.
	*
	********************************************************************/
		private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {

		boolean found = false;
		if (actn != null)
			bean = ((VesselProfileApprovalAction) actn).getBean();
		
		Date sysDate=new Date();
		if(bean != null)
		{
			if(pageName.equals("edit")){
				if(bean.getStatus_flag() != null || bean.getStatus_flag().isEmpty() == false){
					if(bean.getStatus_flag().equalsIgnoreCase("N")){
						if(bean.getRejection_reason()==null || bean.getRejection_reason().isEmpty()==true){
							addFieldError("bean.rejection_reason","Rejection Reason is required");
							found = true;
						}
					}
					else
						System.out.println("Status= "+bean.getStatus_flag());
				}
				
			}
						
			
		}
		
		
		if (found)
		{	
			try {
				
				String gridIds[]={"INSURANCE_GRID","GEAR_GRID"};
				String ebeanClassName[]={InsurenceEBean.class.getName(),GearEBean.class.getName()};				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
								
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("edit"))
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);			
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
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,VesselProfileEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String docNumber=(String) request.getParameter("vespro_document_number_rs");
		String imo=(String) request.getParameter("imo_number_rs");
		String vesselType=(String) request.getParameter("vessel_type_name_rs");
		String vesselName=(String) request.getParameter("vessel_name_rs");
		String status=(String) request.getParameter("status_flag_desc_rs");
		String modeOfCreation=(String) request.getParameter("mode_of_creation_rs");
		
		if(docNumber==null)
			docNumber="";
		if(imo==null)
			imo="";
		if(vesselType==null)
			vesselType="";
		if(vesselName==null)
			vesselName="";
		if(status==null)
			status="";
		if(modeOfCreation==null)
			modeOfCreation="";
		
		String[] param={docNumber,imo,vesselType,vesselName,status,modeOfCreation};
		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselProfileEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

//	@SuppressWarnings("unchecked")
//	public String delete(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception 
//	{
//		String strPKs = (String) request.getParameter("pk");
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		Object ret =null;
//		if(pkValArry.length>0)
//		{
//			int i = 0;
//			while (stPkValues.hasMoreTokens())
//				pkValArry[i++] = stPkValues.nextToken();
//			
//			if(pkValArry[2].equals("D"))
//				ret = objLocalRemote.delete(pkValArry);
//			else
//			{
//				@SuppressWarnings("rawtypes")
//				ArrayList al = new ArrayList();
//				al.add("Only Draft Records can be deleted");
//				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//				return show(request,response,actn);
//			}
//		}
//		
//		if(ret==null){
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//		}
//		else if (((String[])ret)[0].equals("success")) {
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} else {
//
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Cannot Deleted Record");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			
//		}
//		
//		return show(request,response,actn);
//	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//INSURANCE DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	
	
	/*********************************************************************
	*
	* Method Name:			okClickForInsurance
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForInsurance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		insBean = ((VesselProfileApprovalAction) actn).getInsBean();
		bean= ((VesselProfileApprovalAction) actn).getBean();
		String otherGrid[]={"GEAR_GRID"};
		String otherEbean[]={GearEBean.class.getName()};

		
		ControllerUtil.multiEntryAddEdit(actn,insBean,"INSURANCE_GRID",request,
				InsurenceEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((VesselProfileApprovalAction) actn).setInsBean(null);
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			okClickEditInsurance
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditInsurance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForInsurance(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickInsurance
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickInsurance(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((VesselProfileApprovalAction)actn).getInsBean(), "INSURANCE_GRID", "bean", "insBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]={"GEAR_GRID"};
		String otherEbean[]={GearEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
//		if(bean.getStatus_flag().equals("D"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//		else
//		{
//			ControllerUtil.enableViewMode(request);
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//		}
			
			if(bean.getStatus_flag() != null)// || ret.getStatus_flag().equalsIgnoreCase("N"))
			{
				this.enableApprovalMode(request);
				ControllerUtil.setPageName(request, APPROVAL_PAGE_NAME);
			}
			else
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteInsurance
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

//	@SuppressWarnings("unchecked")
//	public String onGridDeleteInsurance(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception 
//	{
//		ControllerUtil.multiEntryDelete(actn, InsurenceEBean.class, "INSURANCE_GRID", "bean", request);//M.E.
//		String strPKs = (String) request.getParameter("pk");
//		
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		Object ret =null;
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		
//		
//		ret = objLocalRemote.deleteInsurance(pkValArry);
//		}
//		if(ret==null)
//		{
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
//		else 
//		{
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Cannot Deleted Record");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//		}
//		
//		ControllerUtil.setActiveTag(request, "1");
//		
//		String gridIds[]={"INSURANCE_GRID","GEAR_GRID"};
//		String ebeanClassName[]={InsurenceEBean.class.getName(),GearEBean.class.getName()};
//		
//		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
//		
//		return ControllerUtil.multiEntryGetForward(request);
//
//	}

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//INSURANCE DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//GEAR DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////


	/*********************************************************************
	*
	* Method Name:			okClickForGear
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForGear(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		gearBean = ((VesselProfileApprovalAction) actn).getGearBean();
		
		String otherGrid[]={"INSURANCE_GRID"};
		String otherEbean[]={InsurenceEBean.class.getName()};

		
		ControllerUtil.multiEntryAddEdit(actn,gearBean,"GEAR_GRID",request,
				GearEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((VesselProfileApprovalAction) actn).setGearBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			okClickEditGear
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditGear(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForGear(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickGear
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickGear(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((VesselProfileApprovalAction)actn).getGearBean(), "GEAR_GRID", "bean", "gearBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGrid[]={"INSURANCE_GRID"};
		String otherEbean[]={InsurenceEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
//		if(bean.getStatus_flag().equals("D"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//		else
//		{
//			ControllerUtil.enableViewMode(request);
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//		}
			
		if(bean.getStatus_flag() != null)// || ret.getStatus_flag().equalsIgnoreCase("N"))
		{
			this.enableApprovalMode(request);
			ControllerUtil.setPageName(request, APPROVAL_PAGE_NAME);
		}
		else
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteGear
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

//	@SuppressWarnings("unchecked")
//	public String onGridDeleteGear(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception 
//	{
//		ControllerUtil.multiEntryDelete(actn, GearEBean.class, "GEAR_GRID", "bean", request);//M.E.
//		String strPKs = (String) request.getParameter("pk");
//		
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		Object ret =null;
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		
//		
//		ret = objLocalRemote.deleteGear(pkValArry);
//		}
//		if(ret==null)
//		{
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
//		else 
//		{
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Cannot Deleted Record");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//		}
//		
//		ControllerUtil.setActiveTag(request, "2");
//		
//		String gridIds[]={"INSURANCE_GRID","GEAR_GRID"};
//		String ebeanClassName[]={InsurenceEBean.class.getName(),GearEBean.class.getName()};
//		
//		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
//		
//		return ControllerUtil.multiEntryGetForward(request);
//
//	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//GEAR DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	/*********************************************************************
	*
	* Method Name:			lookUpPort
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPort(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCountry
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCountry(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCountry(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CountryEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpParty(params);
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
	* Method Name:			lookUpVesselType
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	public IVesselProfileApprovalSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IVesselProfileApprovalSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
	public ArrayList<CntCombo> getMt_mv_desc() {
		return mt_mv_desc;
	}
	public void setMt_mv_desc(ArrayList<CntCombo> mt_mv_desc) {
		this.mt_mv_desc = mt_mv_desc;
	}
	public ArrayList<CntCombo> getPermanent_validity_desc() {
		return permanent_validity_desc;
	}
	public void setPermanent_validity_desc(
			ArrayList<CntCombo> permanent_validity_desc) {
		this.permanent_validity_desc = permanent_validity_desc;
	}
	public ArrayList<CntCombo> getIsps_compliance_desc() {
		return isps_compliance_desc;
	}
	public void setIsps_compliance_desc(ArrayList<CntCombo> isps_compliance_desc) {
		this.isps_compliance_desc = isps_compliance_desc;
	}
	public ArrayList<CntCombo> getCap_ii_certificate_desc() {
		return cap_ii_certificate_desc;
	}
	public void setCap_ii_certificate_desc(
			ArrayList<CntCombo> cap_ii_certificate_desc) {
		this.cap_ii_certificate_desc = cap_ii_certificate_desc;
	}
	public ArrayList<CntCombo> getHatch_cover_type_desc() {
		return hatch_cover_type_desc;
	}
	public void setHatch_cover_type_desc(ArrayList<CntCombo> hatch_cover_type_desc) {
		this.hatch_cover_type_desc = hatch_cover_type_desc;
	}
	public ArrayList<CntCombo> getBow_thruster_desc() {
		return bow_thruster_desc;
	}
	public void setBow_thruster_desc(ArrayList<CntCombo> bow_thruster_desc) {
		this.bow_thruster_desc = bow_thruster_desc;
	}
	public ArrayList<CntCombo> getBulbous_bow_desc() {
		return bulbous_bow_desc;
	}
	public void setBulbous_bow_desc(ArrayList<CntCombo> bulbous_bow_desc) {
		this.bulbous_bow_desc = bulbous_bow_desc;
	}
	public ArrayList<CntCombo> getStatus_flag_desc() {
		return status_flag_desc;
	}
	public void setStatus_flag_desc(ArrayList<CntCombo> status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}
	public ArrayList<CntCombo> getSbt_desc() {
		return sbt_desc;
	}
	public void setSbt_desc(ArrayList<CntCombo> sbt_desc) {
		this.sbt_desc = sbt_desc;
	}
	
	
	
		
}
