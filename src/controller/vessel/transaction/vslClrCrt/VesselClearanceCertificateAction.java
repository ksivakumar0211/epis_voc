/*********************************************************************
*
* File  Name:				VesselClearanceCertificateAction.java
* Date of Creation:		    21-MAY-2012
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

package controller.vessel.transaction.vslClrCrt;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import model.vessel.transaction.vslClrCrt.IVesselClearanceCertificateSBeanGeneric;
import model.vessel.transaction.vslClrCrt.VesselClearanceCertificateEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselClearanceCertificateAction  extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;

	IVesselClearanceCertificateSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;     // Generate Combo for Active Flag
	private ArrayList<CntCombo> mtMvList;   // Generate Combo for MT/MV Combo
	private ArrayList<CntCombo> marineDueList;
	private ArrayList<CntCombo> cargoBallastDesc;
	private VesselClearanceCertificateEBean bean;
	private String sysDate = ModelUtil.dateTimeHHMMSSYYYYToString(new Date());	
	
	public VesselClearanceCertificateAction () {
		super();
		objLocalRemote = getSBean();
		populateDropDown();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-MAY-2012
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
		
		marineDueList = new ArrayList<CntCombo>();
		marineDueList.add(new CntCombo("N", "No"));
		marineDueList.add(new CntCombo("Y", "Yes"));
		
		
		
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
		
		cargoBallastDesc = new ArrayList<CntCombo>();
		cargoBallastDesc.add(new CntCombo("C", "Cargo"));
		cargoBallastDesc.add(new CntCombo("B", "Ballast")); 
		
		/* Achintya Start - 23092013 
		 * Type of Change: Add One more option in Cargo/Ballast Dropdown
		 * Reason for Change: As per request (refer to Issue ID: VS23SEP13_0030)*/
		cargoBallastDesc.add(new CntCombo("S", "Same Bottom Cargo"));
		/* Achintya End - 23092013 */
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.levy.ILevySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselClearanceCertificateSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselClearanceCertificateSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselClearanceCertificateSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-MAY-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,VesselClearanceCertificateEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Clearance Certificate.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		bean=new VesselClearanceCertificateEBean();
		bean.setClr_certf_dt(new Date());
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Clearance Certificate.Add");		

		return "add";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((VesselClearanceCertificateAction ) actn).getBean();
			
		}

		ControllerUtil.setAuditInfo(request, bean);
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:starts//
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:ends//
		Object ret =objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Clearance Certificate Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((VesselClearanceCertificateAction ) actn).setBean(null);
		
		String[] ob=(String[]) ret;
		bean=new VesselClearanceCertificateEBean();
		bean.setRev_no(ob[2].toString());
		bean.setValidity_dt_s(ob[3].toString());
		bean.setClr_certf_dt_s(ob[4].toString());
		
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Clearance Certificate.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		VesselClearanceCertificateEBean ret = (VesselClearanceCertificateEBean) objLocalRemote.getByPK(strPK);
		
		if(ret.getMarin_dues_flag()!=null)
		{
			if(ret.getMarin_dues_flag().equals("N"))
				ret.setMarin_dues_flagDesc("No");
			if(ret.getMarin_dues_flag().equals("Y"))
				ret.setMarin_dues_flagDesc("Yes");
			
		}
		
		
		if (actn != null)
		{
			((VesselClearanceCertificateAction ) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Clearance Certificate.Edit");
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-MAY-2012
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
			bean = ((VesselClearanceCertificateAction ) actn).getBean();
		}
		VesselClearanceCertificateEBean oldBean = (VesselClearanceCertificateEBean) objLocalRemote.getByPK(bean.getClr_certf_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Clearance Certificate Modified Successfully");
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
	* Date of Creation:		21-MAY-2012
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
	* Date of Creation:		22-MAY-2012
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
	* Date of Creation:		22-MAY-2012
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
				sesInfo.getUserInfo().getLastLoginDate(),
				sesInfo.getUserInfo().getSelectedZoneID()};
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselClearanceCertificateEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupVesselNumber
	 * Date of Creation:        21-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Vessel Number.
	 * 
	 ********************************************************************/

	public String lookupVesselNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
//Priyanka commented as per instruction of suvashish da @ 03.04.2013//
//		ArrayList ret = (ArrayList) objLocalRemote.getAllVesselNumber();
//		Priyanka added as per instruction of suvashish da @ 03.04.2013 :starts//
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.getAllVesselNumber(new Object[]{params,zoneId});
//Priyanka added as per instruction of suvashish da @ 03.04.2013:ends//
		if (ret != null)
			try {
				// ControllerUtil.setLookupResult(request, response, ret);
				ControllerUtil.setLookupResult(request, response, ret,
						VesselClearanceCertificateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		21-MAY-2012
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
		
		if (actn != null)
		{
			bean = ((VesselClearanceCertificateAction ) actn).getBean();
		}

		if (bean != null) {
			
			 /***************************************
			 * Mandatory Field Validation Starts 
			 * ***************************************/
			
			 //'Clearance Date' Field validation Starts 
//			if (bean.getClearance_dt_s() == null || bean.getClearance_dt_s().length() <= 0) {
//				addFieldError("bean.clearance_dt_s","Clearance Date is required.");
//				found = true;
//			}
//			if ((bean.getClearance_dt() != null ) &&(bean.getClr_certf_dt() != null )) {
//				if (bean.getClearance_dt().before(bean.getClr_certf_dt()) ){
//					addFieldError("bean.clearance_dt_s","Date Of Clearance should not be before than Issue Date.");
//					found = true;
//			    }
//			}
			 //'Clearance Date' Field validation End 
			
			 //'Issue  Date' Field validation Start 
			
			if (bean.getClr_certf_dt_s() == null || bean.getClr_certf_dt_s().length() <= 0) {
				addFieldError("bean.clr_certf_dt_s","Certificate Issue Date is required.");
				found = true;
			}
			 //'Issue  Date' Field validation End 
			
			
			
			 //'Vessel Number' Field validation Starts 
			if (bean.getVessel_no() == null || bean.getVessel_no().length() <= 0) {
				addFieldError("bean.vessel_no","Vessel No is required.");
				found = true;
			}
			if (bean.getClr_certf_no() == null || bean.getClr_certf_no().length() <= 0) {
				addFieldError("bean.clr_certf_no","Certificate Number is required.");
				found = true;
			}
			
			 //'Vessel Number' Field validation End 
			
			
			
			 //'Agent Code' Field validation Starts 
			if (bean.getParty_cd() == null || bean.getParty_cd().length() <= 0) {
				addFieldError("bean.party_cd","Agent is required.");
				found = true;
			}
			 //'Agent Code' Field validation End 
			
			 //'No of Crew' Field validation Starts 
		
				if(bean.getNo_of_crew() != null&&!bean.getNo_of_crew().matches("^[0-9]*$"))
				{
					addFieldError("bean.no_of_crew","No. of Crew should be numeric.");
					found = true;
					
				}
				
			 //'Captain Name' Field validation Starts 
			
			if(bean.getCaptain_name() == null || bean.getCaptain_name().length() <= 0)
			{
				addFieldError("bean.captain_name","Captain Name is required");
				found = true;
				
			}
				
				
			 //'No of Crew' Field validation End 
			
			 //'GRT' Field validation Starts 
			/*if (bean.getGrt() == null || bean.getGrt().length() <= 0) {
				addFieldError("bean.grt","GRT is required.");
				found = true;
			}else
				if(bean.getGrt().length()>5){
					addFieldError("bean.grt","GRT should be 0 to 99999.");
					found = true;
					
				}
				else
			if(!bean.getGrt().matches("^[0-9]*$"))
			{
				addFieldError("bean.grt","GRT should be numeric.");
				found = true;
				
			}
			 //'GRT' Field validation End
			
			 //'NRT' Field validation Starts 
			if (bean.getNrt() == null || bean.getNrt().length() <= 0) {
				addFieldError("bean.nrt","NRT is required.");
				found = true;
			}
			else 
				if(bean.getNrt().length()>5){
					addFieldError("bean.nrt","NRT should be 0 to 99999.");
					found = true;
					
				}
			else
				if(!bean.getNrt().matches("^[0-9]*$"))
				{
					addFieldError("bean.nrt","NRT should be numeric.");
					found = true;
					
				}*/
			 //'NRT' Field validation End 
			
			
			if(pageName.equals("add"))
			{
				String ret = (String) objLocalRemote.validateAssessment(bean
						.getVessel_no());
				if(ret==null)
					ret ="T";
				
				if (!ret.toString().equals("T")) {
					found = true;
					try {
						ControllerUtil.setPageErrorMessage(request,
								ret.toString());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();

// Commented by suvasis@28/08/2013			
//			if(zoneID.equalsIgnoreCase("ZONE/2"))
//			{
//				if(bean.getBerth_hire_dues()!=null)
//				{
//				int berthHireDues=Integer.parseInt(bean.getBerth_hire_dues());
//					if(berthHireDues>0) // if berthHireDues <=0 then it will save otherwise throw this alert message //
//					{
//						try {
//							ControllerUtil.setPageErrorMessage(request,"Berth Hire Assessment is Pending");
//						} catch (Exception e) {
//							// TODO Auto-generated catch block
//							e.printStackTrace();
//						}
//					found = true;
//					}
//				}
//			}
			 
		}
		if (found)
		{	
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request,  "Vessel.Transaction.Vessel Clearance Certificate.Add");	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request,  "Vessel.Transaction.Vessel Clearance Certificate.Edit");	
			}
			
			try {
				showForAdd(request, response);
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
	public VesselClearanceCertificateEBean getBean() {
		return bean;
	}
	public void setBean(VesselClearanceCertificateEBean bean) {
		this.bean = bean;
	}


	public ArrayList<CntCombo> getMtMvList() {
		return mtMvList;
	}

	public void setMtMvList(ArrayList<CntCombo> mtMvList) {
		this.mtMvList = mtMvList;
	}

	public ArrayList<CntCombo> getMarineDueList() {
		return marineDueList;
	}

	public void setMarineDueList(ArrayList<CntCombo> marineDueList) {
		this.marineDueList = marineDueList;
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
	* Date of Creation:		13-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/


	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String vessel_no= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
//		String calinv_vcn =ControllerUtil.getFieldValueFrmFilteredSearch("calinv_vcn",request);
		String vessel_name=ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
		String agentName= ControllerUtil.getFieldValueFrmFilteredSearch("agentName",request);
		String clr_certf_no= ControllerUtil.getFieldValueFrmFilteredSearch("clr_certf_no",request);
		String clrDate=ControllerUtil.getFieldValueFrmFilteredSearch("clr_certf_dt_s",request);
		//String delFlagDesc= ControllerUtil.getFieldValueFrmFilteredSearch("delFlagDesc",request);
		String mvMt = ControllerUtil.getFieldValueFrmFilteredSearch("mvMtFlagDesc",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vessel_no,
//				calinv_vcn,
				vessel_name,
				agentName,
				clr_certf_no,
				clrDate,
				mvMt,
				"%",
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselClearanceCertificateEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Clearance Certificate.Show");
		return "show"; // Forward name

	}
	
// Priyanka Added to report report from show page
	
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
		request.getSession().setAttribute("PARAM", strPKs.split(",")[0]);
		return "report";
	}
	
	/*********************************************************************
	*
	* Method Name:			populateBerthHireAndCargoList
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String populateBerthHireAndCargoList(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		showForAdd(request, response);
		if (actn != null)
		{
			bean = ((VesselClearanceCertificateAction) actn).getBean();
		}
		String cargoList=" ";
		Object dtllistForBerthHire=(Object) objLocalRemote.populateBerthHire(bean.getVessel_no());
	
		bean.setBerth_hire_dues(dtllistForBerthHire.toString())	;
		
		ArrayList<Object> dtllistForCargo=(ArrayList<Object>) objLocalRemote.populateCargoList(bean.getVessel_no());
		
//		if (dtllistForCargo.size() > 0) 
//		{
			for(int i=0;dtllistForCargo != null && i<dtllistForCargo.size();i++)
			{
				Object detail=(Object) dtllistForCargo.get(i);
				if(detail==null)
					detail=" ";
				
				if(cargoList.equals(" "))
					cargoList=detail.toString();
				else
					cargoList=cargoList+","+detail.toString();
			}
//		}	
		
		bean.setExp_cargo_list(cargoList);
		
		String pageNm = (String) request.getParameter("pageName");
		
		if(pageNm.equalsIgnoreCase("add"))
		{
			ControllerUtil.setPageName(request,"Vessel.Transaction.Vessel Clearance Certificate.Add");
			return "add";
		}
		else
		{
			ControllerUtil.setPageName(request, "Vessel.Transaction.Vessel Clearance Certificate.Edit");
			return "edit";
		}
		
	}
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	
	/*********************************************************************
	*
	* Method Name:			lookupNextPortOfCall
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupNextPortOfCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		String params=request.getParameter("paramLists");
		ArrayList ret = (ArrayList) objLocalRemote.lookupNextPortOfCall(params);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookupAutoNextPortOfCall(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoNextPortOfCall(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	
	public ArrayList<CntCombo> getCargoBallastDesc() {
		return cargoBallastDesc;
	}
	public void setCargoBallastDesc(ArrayList<CntCombo> cargoBallastDesc) {
		this.cargoBallastDesc = cargoBallastDesc;
	}
	
	
}
