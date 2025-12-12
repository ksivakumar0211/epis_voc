package controller.vessel.transaction.pilotageCertificateForShifting;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.common.VesselOutwardCertificateViewEBean;
import model.vessel.master.convtmst.ConvtmstEBean;
import model.vessel.master.harbourmst.HarbourmstEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.pilot.PilotEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingDtlEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsDtlEBean;
import model.vessel.transaction.outPilotageCrt.IwPilotageCertifDetailEBean;
import model.vessel.transaction.pilotageCertificateForShifting.IPilotageCertificateForShiftingSBeanGeneric;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingDtlEBean;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingEBean;
import model.vessel.transaction.servicePlan.TugEBean;
import model.vessel.transaction.vesselEntryCertificate.VesselEntryCertificateEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;



public class PilotageCertificateForShiftingAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;

	IPilotageCertificateForShiftingSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Shifting Pilotage Certificate.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Shifting Pilotage Certificate.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Shifting Pilotage Certificate.Show";
	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Shifting Pilotage Certificate.View";
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> mvMtFlagDesc;
	private ArrayList<CntCombo> draughtOnShiftFlagDesc;
	private ArrayList<CntCombo> certfTypeFlag;
	private ArrayList<CntCombo> movementTypeDesc;
	
	private PilotageCertificateForShiftingEBean bean;
	
	public PilotageCertificateForShiftingAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-MAY-2012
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
		
		mvMtFlagDesc = new ArrayList<CntCombo>();
		
		mvMtFlagDesc.add(new CntCombo("T", "MT"));
		mvMtFlagDesc.add(new CntCombo("V", "MV"));
		mvMtFlagDesc.add(new CntCombo("S", "SS"));
		
		draughtOnShiftFlagDesc = new ArrayList<CntCombo>();
		
		draughtOnShiftFlagDesc.add(new CntCombo("F", "Forward"));
		draughtOnShiftFlagDesc.add(new CntCombo("A", "After"));
		
		certfTypeFlag = new ArrayList<CntCombo>();
		certfTypeFlag.add(new CntCombo("N", "Normal"));
		certfTypeFlag.add(new CntCombo("D", "Detention"));
		certfTypeFlag.add(new CntCombo("C", "Cancellation"));
		
		
		movementTypeDesc = new ArrayList<CntCombo>();
		movementTypeDesc.add(new CntCombo("", "--Select--"));
		movementTypeDesc.add(new CntCombo("H", "Normal"));
		movementTypeDesc.add(new CntCombo("C", "Cold Move"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPilotageCertificateForShiftingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PilotageCertificateForShiftingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPilotageCertificateForShiftingSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-MAY-2012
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
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
//		showForAdd(request, response);
		bean=new PilotageCertificateForShiftingEBean();
		bean.setShift_pilotage_certf_dt(new Date());
//		
//		ArrayList<TugEBean> retList = (ArrayList<TugEBean>) objLocalRemote.populateTugDtl(null);
//		request.getSession().setAttribute("tugList",retList );
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return ControllerUtil.multiEntrySetForward(request, "add");
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public ArrayList<CntCombo> getDraughtOnShiftFlagDesc() {
		return draughtOnShiftFlagDesc;
	}
	public void setDraughtOnShiftFlagDesc(ArrayList<CntCombo> draughtOnShiftFlagDesc) {
		this.draughtOnShiftFlagDesc = draughtOnShiftFlagDesc;
	}
	
	public ArrayList<CntCombo> getMvMtFlagDesc() {
		return mvMtFlagDesc;
	}
	public void setMvMtFlagDesc(ArrayList<CntCombo> mvMtFlagDesc) {
		this.mvMtFlagDesc = mvMtFlagDesc;
	}
	public PilotageCertificateForShiftingEBean getBean() {
		return bean;
	}
	public void setBean(PilotageCertificateForShiftingEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((PilotageCertificateForShiftingAction) actn).getBean();
			
		}
		
		
		if(bean.getCold_move_flag().equalsIgnoreCase("True"))
		{
			bean.setCold_move_flag("Y");
		}
		else if (bean.getCold_move_flag().equalsIgnoreCase("False"))
		{
			bean.setCold_move_flag("N");
		}
			
//		ArrayList<TugEBean> retList=(ArrayList<TugEBean>) request.getSession().getAttribute("tugList");
//		ArrayList pilotageCertDtlList = new ArrayList();
//        for(int i=0;i<retList.size();i++)
//        {
//        	TugEBean t=(TugEBean) retList.get(i);
//            String tugCd=t.getTug_cd();
//            String p=("PilotageCertificateForShiftingAction_"+tugCd);
//            String s=(String) request.getParameter(p);
//            System.out.println(s);
//            
//            if(s!=null&&s.equalsIgnoreCase("true")){
//            	PilotageCertificateForShiftingDtlEBean pilotCert=new PilotageCertificateForShiftingDtlEBean();
//            	pilotCert.setTug_cd(t.getTug_cd());
//            	pilotCert.setChecked(s);
//	            pilotageCertDtlList.add(pilotCert);
//				}
//        }
        
		@SuppressWarnings("rawtypes")
		ArrayList pilotageCertDtlList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
        bean.setPilotageCert(pilotageCertDtlList);

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Pilotage Certificate For Shifting Added Successfully with Certificate No : <b>"+((String[])ret)[1]+"</b>" );
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((PilotageCertificateForShiftingAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
//		showForAdd(request, response);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ArrayList<TugEBean> retList = (ArrayList<TugEBean>) objLocalRemote.populateTugDtl(null);
		request.getSession().setAttribute("tugList",retList );
		
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
				
		PilotageCertificateForShiftingEBean ret = (PilotageCertificateForShiftingEBean) objLocalRemote.getByPK(pkValArry[0].toString());
		
		if (ret.getCold_move_flag()!=null)
		{
			if(ret.getCold_move_flag().equalsIgnoreCase("Y"))
			{
				ret.setCold_move_flag("True");
			}
			else if (ret.getCold_move_flag().equalsIgnoreCase("N"))
			{
				ret.setCold_move_flag("False");
			}
		}
		
		ArrayList dtlList=(ArrayList) ModelUtil.getArrayListFromPersistanceBag(ret.getPilotageCertDtl().toArray(),PilotageCertificateForShiftingDtlEBean.class.getName());
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "DETAIL_GRID",dtlList,PilotageCertificateForShiftingDtlEBean.class.getName());
			
		}
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, dtlList,actn);
		
		if (actn != null)
		{
			((PilotageCertificateForShiftingAction) actn).setBean(ret);			
		}
	///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////

//			int count=Integer.parseInt(objLocalRemote.readOnlyDtl(pkValArry[1]).toString());
//			if(count>0)
//				{
//				ControllerUtil.enableViewMode(request);
//				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//				ControllerUtil.setPageErrorMessage(request,"Vessel is Already Endorsed");
//				}
//			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
  ///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-MAY-2012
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
			bean = ((PilotageCertificateForShiftingAction) actn).getBean();
		}
		
		if(bean.getCold_move_flag().equalsIgnoreCase("True"))
		{
			bean.setCold_move_flag("Y");
		}
		else if (bean.getCold_move_flag().equalsIgnoreCase("False"))
		{
			bean.setCold_move_flag("N");
		}
		
//		ArrayList<TugEBean> retList=(ArrayList<TugEBean>) request.getSession().getAttribute("tugList");
//		ArrayList pilotageCertDtlList = new ArrayList();
//        for(int i=0;i<retList.size();i++)
//        {
//            TugEBean t=(TugEBean) retList.get(i);
//            String tugCd=t.getTug_cd();
//            String p=("PilotageCertificateForShiftingAction_"+tugCd);
//            String s=(String) request.getParameter(p);
//            System.out.println(s);
//            
//            if(s!=null&&s.equalsIgnoreCase("true")){
//            	PilotageCertificateForShiftingDtlEBean pilotCert=new PilotageCertificateForShiftingDtlEBean();
//            	pilotCert.setTug_cd(t.getTug_cd());
//            	pilotCert.setChecked(s);
//            	pilotageCertDtlList.add(pilotCert);
//				}
//            if(s!=null&&s.equalsIgnoreCase("false")){
//            	PilotageCertificateForShiftingDtlEBean pilotCert=new PilotageCertificateForShiftingDtlEBean();
//            	pilotCert.setTug_cd(t.getTug_cd());
//            	pilotCert.setChecked(s);
//            	pilotageCertDtlList.add(pilotCert);
//				}
//        }
       
		@SuppressWarnings("rawtypes")
		ArrayList pilotageCertDtlList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		bean.setPilotageCert(pilotageCertDtlList);
		
		PilotageCertificateForShiftingEBean oldBean = (PilotageCertificateForShiftingEBean) objLocalRemote.getByPK(bean.getShift_pilotage_certf_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		if (((String[])ret)[0].equals("success"))
		{
//			Object retDel = objLocalRemote.editDelete(bean);
//			if (((String[])retDel)[0].equals("success"))
//			{
			ControllerUtil.setPageSuccessMessage(request,
					"Pilotage Certificate For Shifting Modified Successfully");
//			}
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
	* Date of Creation:		28-MAY-2012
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
	* Date of Creation:		28-MAY-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,PilotageCertificateForShiftingEBean.class.getName());
		
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		28-MAY-2012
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
		if (vTask != null && vTask.equals("okClickAddDetail"))
		{
		return validateDtlForAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.equals("okClickEditDetail"))
		{
		return validateDtlForAddEdit(request, response, actn, "edit");
		}
		return null;
	}

	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((PilotageCertificateForShiftingAction) actn).getBean();
		}

		if (bean != null)
		{
			
			/* 'Pilotage Certificate For Shifting' Mandatory Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getShift_pilotage_certf_dt_s(),"Certificate Issue Date & Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.shift_pilotage_certf_dt_s",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent(),"Agent","M");
//			if (chkFldErrMsg != null) 
//			{
//				addFieldError("bean.agent",chkFldErrMsg);
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCalinv_vcn(),"VCN","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.calinv_vcn",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_name(),"Vessel Name","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.vessel_name",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCaptain_name(),"Captain Name","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.captain_name",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPilotNm(),"Pilot","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.pilotNm",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDraught_fwd(),"Draught Forward (Mtr)","MPF#5,2");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.draught_fwd",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDraught_aft(),"Draught Aft (Mtr)","MPF#5,2");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.draught_aft",chkFldErrMsg);
				found = true;
			}
			
			/* 'Pilotage Certificate For Shifting' Mandatory Field validation Ends */	
			
			/* 'Pilotage Certificate For Shifting' Date Field validation Starts */	
			
//			if(bean.getPilot_work_compl_dt() != null && bean.getPilot_board_dt() != null)
//			{
//				if (bean.getPilot_work_compl_dt().compareTo(bean.getPilot_board_dt())<=0) 
//				{
//					addFieldError("bean.pilot_work_compl_dt_s","Pilot completed work Date Time should be greater than Pilot Boarded Date & Time.");
//					found = true;
//				}
//			}
//			
//			if(bean.getVessel_secured_dt() != null && bean.getPilot_board_dt() != null)
//			{
//				if (bean.getVessel_secured_dt().compareTo(bean.getPilot_board_dt())<=0) 
//				{
//					addFieldError("bean.vessel_secured_dt_s","Secured Date & Time should be greater than Pilot Boarded date.");
//					found = true;
//				}
//			}

//commented as per instruction of suvashis da as per mail @ 21.06.2013 by Priyanka //
//			if(bean.getVessel_vacate_dt() != null && bean.getPilot_board_dt() != null)
//			{
//				if (bean.getVessel_vacate_dt().compareTo(bean.getPilot_board_dt())<=0) 
//				{
//					addFieldError("bean.vessel_vacate_dt_s","Vessel Vacated Date & Time should be greater than Pilot Boarded Date & Time.");
//					found = true;
//				}
//			
//added as per instruction of suvashis da as per mail @ 21.06.2013 by Priyanka //
//			if(bean.getVessel_vacate_dt() != null && bean.getPilot_board_dt() != null)
//			{
//				if (bean.getPilot_board_dt().compareTo(bean.getVessel_vacate_dt())<=0) 
//				{
//					addFieldError("bean.pilot_board_dt_s","Pilot Boarded Date & Time should be greater than Vessel Vacated Date & Time.");
//					found = true;
//				}
//			}
//commented as per instruction of suvashis da as per mail @ 21.06.2013 by Priyanka //			
//			if(bean.getPilot_work_compl_dt() != null && bean.getVessel_secured_dt() != null)
//			{
//				if (bean.getPilot_work_compl_dt().compareTo(bean.getVessel_secured_dt())<=0) 
//				{
//					addFieldError("bean.pilot_work_compl_dt_s","Pilot completed work Date Time should be greater than Secured Date & Time.");
//					found = true;
//				}
//			}
			
//added as per instruction of suvashis da as per mail @ 21.06.2013 by Priyanka //			
//			if(bean.getVessel_secured_dt() != null && bean.getPilot_work_compl_dt() != null)
//			{
//				if (bean.getVessel_secured_dt().compareTo(bean.getPilot_work_compl_dt())<=0)
//				{
//					addFieldError("bean.vessel_secured_dt_s","Secured Date & Time should be greater than Pilot completed work Date Time.");
//					found = true;
//				}
//			}			
			
//			if(bean.getPilot_work_compl_dt() != null && bean.getVessel_vacate_dt() != null)
//			{
//				if (bean.getPilot_work_compl_dt().compareTo(bean.getVessel_vacate_dt())<=0) 
//				{
//					addFieldError("bean.pilot_work_compl_dt_s","Pilot completed work Date Time should be greater than Vessel Vacated Date & Time.");
//					found = true;
//				}
//			}
			
			if(bean.getDeten_upto_dt() != null && bean.getDeten_from_dt() != null)
			{
				if (bean.getDeten_upto_dt().compareTo(bean.getDeten_from_dt())<=0) 
				{
					addFieldError("bean.deten_upto_dt_s","Detention Hours From should be greater than Detention Hours To.");
					found = true;
				}
			}
			
			if(bean.getCertf_type_flag()!=null)
			{
//				if(bean.getCertf_type_flag().equalsIgnoreCase("N") || bean.getCertf_type_flag().equalsIgnoreCase("C") || bean.getCertf_type_flag().equalsIgnoreCase("D"))
				if(bean.getCertf_type_flag().equalsIgnoreCase("N"))
				{
					chkFldErrMsg = ValidateUtil.chkFld(bean.getPilot_work_compl_dt(),"Pilot Completed work Date & Time","MD",null,null);
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.pilot_work_compl_dt_s",chkFldErrMsg);
						found = true;
					}
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPilot_board_dt(),"Pilot boarded Date & Time","MD",null,null);
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.pilot_board_dt_s",chkFldErrMsg);
				found = true;
			}
			
			if(bean.getCertf_type_flag()!=null)
			{
				if(bean.getCertf_type_flag().equalsIgnoreCase("D"))
				{
					chkFldErrMsg = ValidateUtil.chkFld(bean.getDeten_from_dt(),"Detention Hours From","MD",null,null);
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.deten_from_dt_s",chkFldErrMsg);
						found = true;
					}
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getDeten_upto_dt_s(),"Detention Hours To","MD",null,null);
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.deten_upto_dt_s",chkFldErrMsg);
						found = true;
					}
				}
				if(bean.getCertf_type_flag().equalsIgnoreCase("N"))
				{
					chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_secured_dt_s(),"Vessel Secured Date Time","MD",null,null);
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.vessel_secured_dt_s",chkFldErrMsg);
						found = true;
					}
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_vacate_dt_s(),"Vessel Vacated Date Time","MD",null,null);
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.vessel_vacate_dt_s",chkFldErrMsg);
						found = true;
					}
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCold_move_flag(),"Movement Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cold_move_flag",chkFldErrMsg);
				found = true;
			}
			
			/** Solman no is :8000001502. **/

			if(bean.getVessel_vacate_dt_s()!="" && bean.getVessel_no()!="")
			{
			Object[] value=(Object[]) objLocalRemote.checkBerthVacate(new Object[]{bean.getVessel_no(),bean.getVessel_vacate_dt_s()});
			String val = (String)value[0];
			
			if (val.equals("N")) {
				
				addFieldError("bean.vessel_vacate_dt_s",
						"Vessel Vacated Date must not be less than the Berthing date");
			
				found = true;
			}
			}

			
		/** Solman no is :8000001502. **/
			
			
			/* 'Pilotage Certificate For Shifting' Date Field validation Ends */
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
			
		
		if (found)
		{	
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			
			
			try {
				
				String gridIds[]={"DETAIL_GRID"};
				String ebeanClassName[]={PilotageCertificateForShiftingDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				//  Auto-generated catch block
				e.printStackTrace();
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
}// End of Class.
	
	/*********************************************************************
	*
	* Method Name:			validateDtlForAddEdit
	* Date of Creation:		09-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateDtlForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			detailBean = ((PilotageCertificateForShiftingAction) actn).getDetailBean();
		}

		if (detailBean != null)
		{
			
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getTug_name(),"Tug","M");
			if (chkFldErrMsg != null) {				
				addFieldError("detailBean.tug_name",chkFldErrMsg);
				found = true;
			}
			
			
			
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getStart_dt(),"Tugs Starting Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("detailBean.start_dt_s",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getEnd_dt(),"Tugs Ending Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("detailBean.end_dt_s",chkFldErrMsg);
				found = true;
			}
			
			if(detailBean.getEnd_dt() != null && detailBean.getStart_dt() != null)
			{
				if (detailBean.getEnd_dt().compareTo(detailBean.getStart_dt())<=0) 
				{
					addFieldError("detailBean.end_dt_s","Tugs Ending Time should be greater than Tugs Starting Time.");
					found = true;
				}
			}
			
		if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		ControllerUtil.setActiveTag(request, "0");
		
		if (found)
		{		
			String[] gridIds={"DETAIL_GRID"};
			String[] ebeanClassName={PilotageCertificateForShiftingDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
//		String strPKs = (String) request.getParameter("pk");
//		Object ret =null;
//		ret = objLocalRemote.delete(strPKs);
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
			return null;
	}
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(new Object[]{params,zoneId});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			fromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String fromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.fromLocation(params);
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
	* Method Name:			toLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String toLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.toLocation(params);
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
	* Method Name:			lookupCaptNm
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupCaptNm(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupCaptNm(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselEntryCertificateEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPilot
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPilot(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupPilot(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PilotEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAddlPilot
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupAddlPilot(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAddlPilot(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PilotEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupHarbour
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupHarbour(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupHarbour(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, HarbourmstEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupConvent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupConvent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupConvent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ConvtmstEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupDetentionTime
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupDetentionTime(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupDetentionTime(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, DetentionDetailsDtlEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo= request.getParameter("vessel_no_rs");
//		String calinvVcn= request.getParameter("calinv_vcn_rs");
		String vesselName= request.getParameter("vessel_name_rs");
//		String agent= request.getParameter("agent_rs");
		String CertfNo = request.getParameter("shift_pilotage_certf_no_rs");
		String CertfDt_s= request.getParameter("shift_pilotage_certf_dt_s_rs");
//		String delFlagDesc= request.getParameter("delFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
//				calinvVcn,
				vesselName,
//				agent,
				CertfNo,
				CertfDt_s,
//				delFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PilotageCertificateForShiftingEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	/*********************************************************************
	*
	* Method Name:			populateDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	public String populateDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((PilotageCertificateForShiftingAction) actn).getBean();
		}
		String [] params={bean.getVessel_no(),bean.getCertf_type_flag()};
		
		Object[] dtllob=(Object[]) objLocalRemote.populateDtl(params);
		
		ArrayList<Object> dtlList= new ArrayList<Object>(); 
		ArrayList<Object> dtlList1= new ArrayList<Object>(); 
		
		if (dtllob.length == 2) 
		{
			dtlList=(ArrayList<Object>) dtllob[0];
			
			if (dtlList.size() > 0) 
			{
				VesselOutwardCertificateViewEBean ob=(VesselOutwardCertificateViewEBean) dtlList.get(0);
						
				bean.setCaptain_name(ob.getCaptain_name());
			}	
				dtlList1=(ArrayList<Object>) dtllob[1];
				
			if (dtlList1.size() > 0) 
			{
				ActualBerthingDtlEBean actualBerth =(ActualBerthingDtlEBean)dtlList1.get(0);
				
				bean.setVessel_secured_dt_s(actualBerth.getActual_time_in_s());
				bean.setVessel_vacate_dt_s(actualBerth.getActual_time_out_s());
				
				bean.setFrom_location_cd(actualBerth.getLoc_cd_from());
				bean.setTo_location_cd(actualBerth.getLoc_cd_to());
				bean.setFromLocationName(actualBerth.getFromLocationName());
				bean.setToLocationName(actualBerth.getToLocationName());
				
				bean.setShifting_sl_no(actualBerth.getShifting_sl_no());
			}			
		}
			if (dtllob.length == 1) 
				{
					dtlList=(ArrayList<Object>) dtllob[0];
					
					if (dtlList.size() > 0) 
					{
						VesselOutwardCertificateViewEBean ob=(VesselOutwardCertificateViewEBean) dtlList.get(0);
								
						bean.setCaptain_name(ob.getCaptain_name());
						bean.setFrom_location_cd(ob.getLoc_cd_from());
						bean.setFromLocationName(ob.getLoc_from_name());
						bean.setTo_location_cd(ob.getLoc_cd_to());
						bean.setToLocationName(ob.getLoc_to_name());
						bean.setShifting_sl_no(ob.getShifting_sl_no());
					}
			}
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return "add";
	}
	
	// Detail Start
	private PilotageCertificateForShiftingDtlEBean detailBean;

	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		detailBean = ((PilotageCertificateForShiftingAction) actn).getDetailBean();
		
		String otherGrid[]={null};
		String otherEbean[]={null};
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"DETAIL_GRID",request,
				IwPilotageCertifDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
		((PilotageCertificateForShiftingAction) actn).setDetailBean(null);
		
		//======================================== modified : Subhajit ====================================================		
		  PilotageCertificateForShiftingDtlEBean dtlBean = new PilotageCertificateForShiftingDtlEBean();
		  String startDt = request.getParameter("detailBean.start_dt_s").toString();
		  String endDt = request.getParameter("detailBean.end_dt_s").toString();
		  dtlBean.setStart_dt_s(startDt);
		  dtlBean.setEnd_dt_s(endDt);
		 ((PilotageCertificateForShiftingAction) actn).setDetailBean(dtlBean);
		 //=================================================================================================================
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForDetail(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((PilotageCertificateForShiftingAction)actn).getDetailBean(), "DETAIL_GRID", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
	///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////
			if(ControllerUtil.multiEntryGetForward(request).equals("edit"))
			{
				int count=Integer.parseInt(objLocalRemote.readOnlyDtl(bean.getVessel_no()).toString());
				if(count>0)
					{
					ControllerUtil.enableViewMode(request);
					ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
					}
				else
					ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
				
	  ///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
		
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, IwPilotageCertifDetailEBean.class, "DETAIL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteTug(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"DETAIL_GRID"};
		String ebeanClassName[]={TugEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupTug
	 * Date of Creation:        23-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Location.
	 * 
	 ********************************************************************/
	public String lookupTug(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupTug(null);
	
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,TugEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	
	// Detail End
	/*********************************************************************
	*
	* Method Name:			openReport
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the licesnse Generation1 page.
	*
	********************************************************************/
	
	public String openReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		request.getSession().setAttribute("PARAM", strPKs);
		return "report";
	}

		public ArrayList<CntCombo> getCertfTypeFlag() {
		return certfTypeFlag;
	}

	public void setCertfTypeFlag(ArrayList<CntCombo> certfTypeFlag) {
		this.certfTypeFlag = certfTypeFlag;
	}

	public void setDetailBean(PilotageCertificateForShiftingDtlEBean detailBean) {
		this.detailBean = detailBean;
	}

	public PilotageCertificateForShiftingDtlEBean getDetailBean() {
		return detailBean;
	}

	public ArrayList<CntCombo> getMovementTypeDesc() {
		return movementTypeDesc;
	}

	public void setMovementTypeDesc(ArrayList<CntCombo> movementTypeDesc) {
		this.movementTypeDesc = movementTypeDesc;
	}
}

