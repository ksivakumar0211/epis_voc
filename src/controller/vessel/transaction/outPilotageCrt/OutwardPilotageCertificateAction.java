package controller.vessel.transaction.outPilotageCrt;
/*********************************************************************
*
* File  Name:				OutwardPilotageCertificateAction.java
* Date of Creation:		    23-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Levy Page's request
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
**/


import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.convtmst.ConvtmstEBean;
import model.vessel.master.harbourmst.HarbourmstEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.pilot.PilotEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingDtlEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsDtlEBean;
import model.vessel.transaction.outPilotageCrt.IOutPilotageCertificateSBeanGeneric;
import model.vessel.transaction.outPilotageCrt.IwPilotageCertifDetailEBean;
import model.vessel.transaction.outPilotageCrt.IwPilotageCertifEBean;
import model.vessel.transaction.servicePlan.TugEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class OutwardPilotageCertificateAction  extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;

	IOutPilotageCertificateSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;     // Generate Combo for Active Flag
	private ArrayList<CntCombo> mtMvList;   	// Generate Combo for MT/MV Combo
	private ArrayList<CntCombo> departureCmb;	// Generate Combo for Department
	private ArrayList<CntCombo> certificateCmb; // Generate Combo for Certificate
	private ArrayList<CntCombo> certificateTypeList;
	private ArrayList<CntCombo> directBerthFlag;
	private ArrayList<CntCombo> movementTypeDesc;
	
	private IwPilotageCertifEBean bean;
	private String sysDate = ModelUtil.dateTimeHHMMSSYYYYToString(new Date());
	
	public OutwardPilotageCertificateAction () {
		super();
		objLocalRemote = getSBean();
		populateDropDown();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	

	public String populateDropDown() {
		
		mtMvList = new ArrayList<CntCombo>();
		mtMvList.add(new CntCombo("T", "MT"));
		mtMvList.add(new CntCombo("V", "MV"));
		
		
		
		
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
		
		
		departureCmb=new ArrayList<CntCombo>();
		departureCmb.add(new CntCombo("F", "Forward"));
		departureCmb.add(new CntCombo("A", "After"));
		
		
		
		certificateCmb=new ArrayList<CntCombo>();
		certificateCmb.add(new CntCombo("Y", "Yes"));
		certificateCmb.add(new CntCombo("N", "No"));
		
		certificateTypeList=new ArrayList<CntCombo>();
		certificateTypeList.add(new CntCombo("N", "Normal"));
		certificateTypeList.add(new CntCombo("D", "Detention"));
		certificateTypeList.add(new CntCombo("C", "Cancellation"));
		
		directBerthFlag = new ArrayList<CntCombo>();
		directBerthFlag.add(new CntCombo("N", "No"));
		directBerthFlag.add(new CntCombo("Y", "Yes"));
		
		
		movementTypeDesc = new ArrayList<CntCombo>();
		movementTypeDesc.add(new CntCombo("", "--Select--"));
		movementTypeDesc.add(new CntCombo("H", "Normal"));
		movementTypeDesc.add(new CntCombo("C", "Cold Move"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.levy.ILevySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IOutPilotageCertificateSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("OutPilotageCertificateSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IOutPilotageCertificateSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		@SuppressWarnings("unused")
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,IwPilotageCertifEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
//		showForAdd(request, response);
//		ArrayList<TugEBean> retList = (ArrayList<TugEBean>) objLocalRemote.populateTugDtl(null);
//		request.getSession().setAttribute("tugList",retList );
		// Priyanka Added for resolving bug :starts//
		bean=new IwPilotageCertifEBean();
		bean.setIw_pilotage_certf_dt(new Date());
		// Priyanka Added for resolving bug :starts//
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Add");		

		return ControllerUtil.multiEntrySetForward(request, "add");
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null) {
			bean = ((OutwardPilotageCertificateAction ) actn).getBean();
			
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		
		// Priyanka Added for cold move flag :starts
		
		if(bean.getCold_move_flag().equalsIgnoreCase("True"))
		{
			bean.setCold_move_flag("Y");
		}
		else if (bean.getCold_move_flag().equalsIgnoreCase("False"))
		{
			bean.setCold_move_flag("N");
		}
		
		// Priyanka Added for cold move flag :ends
		
//		ArrayList<TugEBean> retList=(ArrayList<TugEBean>) request.getSession().getAttribute("tugList");
//		ArrayList inwordPilotageDtlList = new ArrayList();
//        for(int i=0;i<retList.size();i++)
//        {
//        	TugEBean t=(TugEBean) retList.get(i);
//            String tugCd=t.getTug_cd();
//            String p=("OutwardPilotageCertificateAction_"+tugCd);
//            String s=(String) request.getParameter(p);
//            System.out.println(s);
//            
//            if(s!=null&&s.equalsIgnoreCase("true")){
//            	IwPilotageCertifDetailEBean in=new IwPilotageCertifDetailEBean();
//	            in.setTug_cd(t.getTug_cd());
//	            in.setChecked(s);
//	            inwordPilotageDtlList.add(in);
//				}
//        }
//		
		@SuppressWarnings("rawtypes")
		ArrayList inwordPilotageDtlList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		
    	bean.setInwordPilotageDtl(inwordPilotageDtlList);

		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("duplicate"))
		{
			ControllerUtil.setPageErrorMessage(request,
					"This record already exists!");
			return "add"; // Forward name
		} else if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Inward Pilotage Certificate Added Successfully with Certificate No : <b>"+((String[])ret)[1]+"</b>" );
		} else {
			String erMsg=((String[])ret)[1];
			if(erMsg.contains("ORA-20000"))
				ControllerUtil.setPageErrorMessage(request, "Error:Planning not found for this service ..do the plan before this entry");			
			else
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);	
		}
		
		((OutwardPilotageCertificateAction ) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Add");
		
//		showForAdd(request, response);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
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
				
		IwPilotageCertifEBean ret = (IwPilotageCertifEBean) objLocalRemote.getByPK(pkValArry[0].toString());

		if(ret.getMv_mt_flag().equalsIgnoreCase("V"))
			ret.setMv_mt_flag("MV");
		else
			ret.setMv_mt_flag("MT");
		
		// Priyanka Added for cold move flag :starts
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
		// Priyanka Added for cold move flag :starts
		
		ArrayList dtlList=(ArrayList) ModelUtil.getArrayListFromPersistanceBag(ret.getInwordPilotageDtl().toArray(),IwPilotageCertifDetailEBean.class.getName());
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "DETAIL_GRID",dtlList,IwPilotageCertifDetailEBean.class.getName());
			
		}
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, dtlList,actn);
		
		
		//request.getSession().setAttribute("tugListForEdit",dtlList);
		
		((OutwardPilotageCertificateAction) actn).setBean(ret);		
		
		
		if (actn != null)
		{
			((OutwardPilotageCertificateAction ) actn).setBean(ret);			
		}
		
	///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////

//			int count=Integer.parseInt(objLocalRemote.readOnlyDtl(pkValArry[1]).toString());
//			if(count>0)
//				{
//				ControllerUtil.enableViewMode(request);
//				ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.View");
//				ControllerUtil.setPageErrorMessage(request,"Vessel is Already Endorsed");
//				}
//			else
				ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Edit");
		
	///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
			
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		23-MAY-2012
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
			bean = ((OutwardPilotageCertificateAction ) actn).getBean();
		}
		
		// Priyanka Added for cold move flag :starts
		
			if(bean.getCold_move_flag().equalsIgnoreCase("True"))
			{
				bean.setCold_move_flag("Y");
			}
			else if (bean.getCold_move_flag().equalsIgnoreCase("False"))
			{
				bean.setCold_move_flag("N");
			}
				
		// Priyanka Added for cold move flag :ends
		
//		ArrayList<TugEBean> retList=(ArrayList<TugEBean>) request.getSession().getAttribute("tugList");
//		ArrayList inwirdPilotageDtlList = new ArrayList();
//        for(int i=0;i<retList.size();i++)
//        {
//            TugEBean t=(TugEBean) retList.get(i);
//            String tugCd=t.getTug_cd();
//            String p=("OutwardPilotageCertificateAction_"+tugCd);
//            String s=(String) request.getParameter(p);
//            System.out.println(s);
//            
//            if(s!=null&&s.equalsIgnoreCase("true")){
//	            IwPilotageCertifDetailEBean in=new IwPilotageCertifDetailEBean();
//	            in.setTug_cd(t.getTug_cd());
//	            in.setChecked(s);
//	            inwirdPilotageDtlList.add(in);
//				}
//            if(s!=null&&s.equalsIgnoreCase("false")){
//            	IwPilotageCertifDetailEBean in=new IwPilotageCertifDetailEBean();
//	            in.setTug_cd(t.getTug_cd());
//	            in.setChecked(s);
//	            inwirdPilotageDtlList.add(in);
//				}
//        }
//       
//		bean.setInwordPilotageDtl(inwirdPilotageDtlList);
//		
			@SuppressWarnings("rawtypes")
			ArrayList inwordPilotageDtlList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
			
	    	bean.setInwordPilotageDtl(inwordPilotageDtlList);
		
		IwPilotageCertifEBean oldBean = (IwPilotageCertifEBean) objLocalRemote.getByPK(bean.getIw_pilotage_certf_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
//			Object retDel = objLocalRemote.editDelete(bean);
//			if (((String[])retDel)[0].equals("success"))
//			{
			ControllerUtil.setPageSuccessMessage(request,
					"Inward Pilotage Certificate Modified Successfully");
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
	* Date of Creation:		23-MAY-2012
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
	* Date of Creation:		23-MAY-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		23-MAY-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,IwPilotageCertifEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupVesselNumber
	 * Date of Creation:        23-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Vessel Number.
	 * 
	 ********************************************************************/

	public String lookupVesselNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.getAllVesselNumber();//Priyanka commented as per instruction of suvashish da @ 03.04.2013//
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:starts//
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.getAllVesselNumber(new Object[]{params,zoneId});
		//Priyanka commented as per instruction of suvashish da @ 03.04.2013:ends//
		if (ret != null)
			try {
				// ControllerUtil.setLookupResult(request, response, ret);
				ControllerUtil.setLookupResult(request, response, ret,
						IwPilotageCertifEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupLocation
	 * Date of Creation:        23-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Location.
	 * 
	 ********************************************************************/
	public String lookupLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllLocation();
		System.out.println("Loc Size===="+ret.size());
		if (ret != null)
			try {
				// ControllerUtil.setLookupResult(request, response, ret);
				ControllerUtil.setLookupResult(request, response, ret,
						LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupToLocation
	 * Date of Creation:        21-JULY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Location.
	 * 
	 ********************************************************************/
	public String lookupToLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings(value = "rawtypes")
		String params=(String) request.getParameter("paramLists");
		String []pArr=params.split(",");
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllToLocation(pArr[0]);
		if (ret != null)
			try {
				// ControllerUtil.setLookupResult(request, response, ret);
				ControllerUtil.setLookupResult(request, response, ret,
						LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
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
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Levy.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null; //Priyanka Added
		if (actn != null)
		{
			bean = ((OutwardPilotageCertificateAction ) actn).getBean();
		}

		if (bean != null) {
			
			 /***************************************
			 * Mandatory Field Validation Starts 
			 * ***************************************/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCold_move_flag(),"Movement Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cold_move_flag",chkFldErrMsg);
				found = true;
			}
			
			if(bean.getCertf_type_flag()!=null)
			{
//				if(bean.getCertf_type_flag().equalsIgnoreCase("C") || bean.getCertf_type_flag().equalsIgnoreCase("D"))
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
						addFieldError("bean.deten_from_dt_s()",chkFldErrMsg);
						found = true;
					}
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getDeten_upto_dt(),"Detention Hours To","MD",null,null);
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.deten_upto_dt()",chkFldErrMsg);
						found = true;
					}
				}
				if(bean.getCertf_type_flag().equalsIgnoreCase("N"))
				{
					chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_along_berth_dt_s(),"Vessel Alongside Berth Date Time","MD",null,null);
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.vessel_along_berth_dt_s",chkFldErrMsg);
						found = true;
					}
							
				}
			}
			
			 //'Certificate Issue Date' Field validation Starts 
			if (bean.getIw_pilotage_certf_dt_s() == null || bean.getIw_pilotage_certf_dt_s().length() <= 0) {
				addFieldError("bean.iw_pilotage_certf_dt_s","Certificate Issue Date & Time is required.");
				found = true;
			}
			 //'Certificate Issue Date' Field validation End
			
			
			 //'Vessel Number' Field validation Starts 
			if (bean.getVessel_no() == null || bean.getVessel_no().length() <= 0) {
				addFieldError("bean.vessel_no","Vessel number is required.");
				found = true;
			}
			 //'Vessel Number' Field validation End 
			
			 //'Agent Code' Field validation Starts 
			/*if (bean.getParty_cd() == null || bean.getParty_cd().length() <= 0) {
				addFieldError("bean.party_cd","Agent Name is required.");
				found = true;
			}*/
			 //'Agent Code' Field validation End 
			
			

			
			//'Length O.A' Field validation Starts 
			
			if(bean.getLength_out_anch()!= null &&!bean.getLength_out_anch().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
			{
				addFieldError("bean.length_out_anch","Length O.A should be numeric.");
				found = true;
				
			}
				//'Length O.A' Field validation End
			
			 //'Beam' Field validation Starts 
		
				/*if(bean.getBeam()!= null &&!bean.getBeam().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
				{
					addFieldError("bean.beam","Beam should be numeric.");
					found = true;
					
				}*/
			if(bean.getBeam()!=null && bean.getBeam().length()>0)
			{
				String str=bean.getBeam().trim();
				if((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))&&(!str.startsWith("e"))&&(!str.startsWith("0")))
				{
					if(str.length()<=11 &&(!str.startsWith("-")))
					{
						if(str.contains("."))
						{
							int dotLoc=str.indexOf('.');
							if(dotLoc<=0)
							{
								addFieldError("bean.beam","Beam should be numeric and must be between 1 to 9999999.999");
								found = true;
							}
							else
								if(dotLoc<=7)
								{
									String dot[]=str.split("\\.");
									
									if(dot[1].length()<=3)
									{
										//System.out.println("valid number");
									}
									else
									{
										addFieldError("bean.beam","Beam should be numeric and must be between 1 to 9999999.999");
										found = true;
									}
								}
								else
								{
									addFieldError("bean.beam","Beam should be numeric and must be between 1 to 9999999.999");
									found = true;
								}
						}
						else
						if(str.length()<=7)
						{
							
						}
						else{
							addFieldError("bean.beam","Beam should be numeric and must be between 1 to 9999999.999");
							found = true;
						}
					}
					else
					{
						addFieldError("bean.beam","Beam should be numeric and must be between 1 to 9999999.999");
						found = true;
					}
					
				}
				else{
					addFieldError("bean.beam","Beam should be numeric and must be between 1 to 9999999.999");
					found = true;
					
				}
				
				
			}
			 //'Beam' Field validation End
			
			
			
			 //'GRT' Field validation Starts 
		
				if(bean.getGrt()!=null&&!bean.getGrt().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
				{
					addFieldError("bean.grt","GRT should be numeric.");
					found = true;
					
				}
			 //'GRT' Field validation End
			
			 //'NRT' Field validation Starts 
		
				if(bean.getNrt()!=null&&!bean.getNrt().matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
				{
					addFieldError("bean.nrt","NRT should be numeric.");
					found = true;
					
				}
				if((bean.getFrom_location_name() != null && bean.getFrom_location_name().length() > 0)&&(bean.getTo_location_name() != null && bean.getTo_location_name().length() > 0))
				{
					if(bean.getFrom_location_name().equals(bean.getTo_location_name()))
					{
					addFieldError("bean.to_location_name","Berth To cannot be same with From Location");
					found = true;
					}
					
				}
				
			 //'NRT' Field validation End 
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getPilot_board_dt_s(),"Pilot boarded at","M");
//				if (chkFldErrMsg != null) 
//				{
//					addFieldError("bean.pilot_board_dt_s",chkFldErrMsg);
//					found = true;
//				}
				
				
				if(bean.getPilot_board_dt() != null && bean.getVessel_along_berth_dt() != null)
				{
					if (bean.getVessel_along_berth_dt().compareTo(bean.getPilot_board_dt())<=0) 
					{
						addFieldError("bean.vessel_along_berth_dt_s","Vessel Alongside Berth Date & Time should be greater than Pilot boarded at.");
						found = true;
					}
				}
				
				if(bean.getVessel_along_berth_dt() != null && bean.getPilot_work_compl_dt() != null)
				{
					if (bean.getPilot_work_compl_dt().compareTo(bean.getVessel_along_berth_dt())<=0) 
					{
						addFieldError("bean.pilot_work_compl_dt_s","Pilot Completed work Date & Time should be greater than Vessel Alongside Berth Date & Time.");
						found = true;
					}
				}
				
				if(bean.getDeten_from_dt() != null && bean.getDeten_upto_dt() != null)
				{
					if (bean.getDeten_upto_dt().compareTo(bean.getDeten_from_dt())<=0) 
					{
						addFieldError("bean.deten_upto_dt_s","Detention Hours  To should be greater than Detention Hours  From");
						found = true;
					}
				}
				
				
				
				
				
		// Priyanka Starts //Pilot Field Validation
				
		chkFldErrMsg = ValidateUtil.chkFld(bean.getPilot_cd(),"Pilot","M");
		if (chkFldErrMsg != null) 
		{
			addFieldError("bean.pilotNm",chkFldErrMsg);
			found = true;
		}
	// Priyanka Ends //Pilot Field Validation
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getDraught_fwd(),"Draught Forward (Mtr)","MPF#5,2");
		if (chkFldErrMsg != null) 
		{
			addFieldError("bean.draught_fwd",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getDraught_aft(),"Draught After (Mtr)","MPF#5,2");
		if (chkFldErrMsg != null) 
		{
			addFieldError("bean.draught_aft",chkFldErrMsg);
			found = true;
		}
		
		
			 
		}
		if (found)
		{	
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Add");	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Edit");	
			}
			
			
			try {
				
				String gridIds[]={"DETAIL_GRID"};
				String ebeanClassName[]={IwPilotageCertifDetailEBean.class.getName()};
				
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
		
		
		
		

}
	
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
			detailBean = ((OutwardPilotageCertificateAction) actn).getDetailBean();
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
				ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Add");
			else
				ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Edit");
		}
		
		ControllerUtil.setActiveTag(request, "0");
		
		if (found)
		{		
			String[] gridIds={"DETAIL_GRID"};
			String[] ebeanClassName={ActualBerthingDtlEBean.class.getName()};
			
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
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	


	public IwPilotageCertifEBean getBean() {
		return bean;
	}

	public void setBean(IwPilotageCertifEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getMtMvList() {
		return mtMvList;
	}

	public void setMtMvList(ArrayList<CntCombo> mtMvList) {
		this.mtMvList = mtMvList;
	}

	public ArrayList<CntCombo> getDepartureCmb() {
		return departureCmb;
	}

	public void setDepartureCmb(ArrayList<CntCombo> departureCmb) {
		this.departureCmb = departureCmb;
	}

	public ArrayList<CntCombo> getCertificateCmb() {
		return certificateCmb;
	}

	public void setCertificateCmb(ArrayList<CntCombo> certificateCmb) {
		this.certificateCmb = certificateCmb;
	}

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}

	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselName= request.getParameter("vessel_name_rs");
		String CertfNo = request.getParameter("iw_pilotage_certf_no_rs");
		String CertfDt_s= request.getParameter("iw_pilotage_certf_dt_s_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselName,
				CertfNo,
				CertfDt_s,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,IwPilotageCertifEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Show");
		return "show"; // Forward name

	}
	//Priyanka Starts//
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
	
	//Priyanka Ends//
	
	
	// Detail Start
	private IwPilotageCertifDetailEBean detailBean;

	
	/*********************************************************************
	*
	* Method Name:			okClickForConventional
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

		detailBean = ((OutwardPilotageCertificateAction) actn).getDetailBean();
		
		String otherGrid[]={null};
		String otherEbean[]={null};
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"DETAIL_GRID",request,
				IwPilotageCertifDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
		((OutwardPilotageCertificateAction) actn).setDetailBean(null);
		
		//======================================== modified : Subhajit ====================================================		
		 IwPilotageCertifDetailEBean dtlBean = new IwPilotageCertifDetailEBean();
		 String startDt = request.getParameter("detailBean.start_dt_s").toString();
		 String endDt = request.getParameter("detailBean.end_dt_s").toString();
		 dtlBean.setStart_dt_s(startDt);
		 dtlBean.setEnd_dt_s(endDt);
		((OutwardPilotageCertificateAction) actn).setDetailBean(dtlBean);
		//=================================================================================================================
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddConventional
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
		ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Add");
		String ret = okClickForDetail(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditConventional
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
		ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Edit");
		
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickConventional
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

		ControllerUtil.multiEntryGet(actn, ((OutwardPilotageCertificateAction)actn).getDetailBean(), "DETAIL_GRID", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
	///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////
		if(ControllerUtil.multiEntryGetForward(request).equals("edit"))
		{
			int count=Integer.parseInt(objLocalRemote.readOnlyDtl(bean.getVessel_no()).toString());
			if(count>0)
				{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.View");
				}
			else
				ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Edit");
		}
			
  ///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
		
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Add");
		}
		else
		{
			ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Edit");
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteConventional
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
		String ebeanClassName[]={IwPilotageCertifDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Add");
		}
		else
		{
			ControllerUtil.setPageName(request, "Vessel.Transaction.Inward Pilotage Certificate.Edit");
		}
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	
	
	
	
	// Detail End	
	
	
	

	public IwPilotageCertifDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(IwPilotageCertifDetailEBean detailBean) {
		this.detailBean = detailBean;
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
		@SuppressWarnings("unchecked")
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
		@SuppressWarnings("unchecked")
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
	* Method Name:			lookupHarbour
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
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupConvent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ConvtmstEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	public ArrayList<CntCombo> getCertificateTypeList() {
		return certificateTypeList;
	}

	public void setCertificateTypeList(ArrayList<CntCombo> certificateTypeList) {
		this.certificateTypeList = certificateTypeList;
	}

	public ArrayList<CntCombo> getDirectBerthFlag() {
		return directBerthFlag;
	}

	public void setDirectBerthFlag(ArrayList<CntCombo> directBerthFlag) {
		this.directBerthFlag = directBerthFlag;
	}

	public ArrayList<CntCombo> getMovementTypeDesc() {
		return movementTypeDesc;
	}

	public void setMovementTypeDesc(ArrayList<CntCombo> movementTypeDesc) {
		this.movementTypeDesc = movementTypeDesc;
	}
	
	
}
