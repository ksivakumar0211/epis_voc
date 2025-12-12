package controller.equipment.transaction.pvtEquipmentGateOut;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean;
import model.equipment.transaction.pvtEquipmentGateIn.IPvtEquipmentInOutSBeanGeneric;
import model.equipment.transaction.pvtEquipmentGateIn.PvtEquipmentInOutEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PvtEquipmentGateOutAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;

	IPvtEquipmentInOutSBeanGeneric objLocalRemote = null;
	private PvtEquipmentInOutEBean bean;
	private PvtEqLicenseAssessmentEBean beanAss;
	private ArrayList<CntCombo> insideSecurWallDesc;  
	private ArrayList<CntCombo> periodDesc; 
	private ArrayList<CntCombo> equipVehicleFlagDesc;  
	private ArrayList<CntCombo> licenChargDesc;
	
	/* Achintya Start - 25102012; for EDI */
	private ArrayList<CntCombo> paymentModeDesc;
	/* Achintya End - 25102012; */
	
	private String sysDate = ModelUtil.dateTimeToString(new Date()); 
	private final String ADD_PAGE = "Equipment.Transaction.Pvt. Equipment License Assessment.Add";
	private final String EDIT_PAGE = "Equipment.Transaction.Pvt. Equipment Gate Out.Edit";
	private final String EDIT_PAGE_BACK_DATED = "Equipment.Transaction.Back Dated Entry of Equipment Gate Out.Edit";
	private boolean compareFlag = false;

	public PvtEquipmentGateOutAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	//	compareFlag = compareDate();
	}
	

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {

		equipVehicleFlagDesc = new ArrayList<CntCombo>();
		equipVehicleFlagDesc.add(new CntCombo("E", "Equipment"));
		equipVehicleFlagDesc.add(new CntCombo("V", "Vehicle"));
		
		insideSecurWallDesc = new ArrayList<CntCombo>();
		insideSecurWallDesc.add(new CntCombo("Y", "Yes"));
		insideSecurWallDesc.add(new CntCombo("N", "No"));
		
		periodDesc = new ArrayList<CntCombo>();
		periodDesc.add(new CntCombo("D", "Daily"));
		periodDesc.add(new CntCombo("M", "Monthly"));
		periodDesc.add(new CntCombo("H", "Half Yearly"));
		periodDesc.add(new CntCombo("Y", "Yearly"));
		
		licenChargDesc = new ArrayList<CntCombo>();
		licenChargDesc.add(new CntCombo("Y", "Yes"));
		licenChargDesc.add(new CntCombo("N", "No"));
		
		/* Achintya Start - 25102012; for EDI */
		
		paymentModeDesc = new ArrayList<CntCombo>();
	//	paymentModeDesc.add(new CntCombo("P", "PCS"));
		paymentModeDesc.add(new CntCombo("S", "Cash/DD/Cheque"));
		paymentModeDesc.add(new CntCombo("E", "EDI"));
				
		/* Achintya End - 25102012 */
		return null;
	}		
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.pvtEquipmentGateIn.PvtEquipmentInOutSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IPvtEquipmentInOutSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PvtEquipmentInOutSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPvtEquipmentInOutSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Gate Out.Show");
		return "show"; // Forward name

	}	
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		10-JUNE-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String showBackDated(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Gate Out.Show");
		return "showBackDated"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			showExpiredLicense
	* Date of Creation:		22-MARCH-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String showExpiredLicense(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equipment License Expired.Show");
		return "showExpiredLicense"; // Forward name

	}	

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
//		showForAdd(request, response);
//		ControllerUtil.setPageName(request, ADD_PAGE);
		return "add";
	}
	
	/*********************************************************************
	* @author user:	        Rittwika 
	* Method Name:			extraAssCharge
	* Date of Creation:		26-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String extraAssCharge(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		//String licenseId = request.getParameter("bean.license_id");		
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
	//	PvtEqLicenseAssessmentEBean ret = (PvtEqLicenseAssessmentEBean) objLocalRemote.getByID(licenseId);	
		PvtEqLicenseAssessmentEBean ret = (PvtEqLicenseAssessmentEBean) objLocalRemote.getByID(pkValArry[0]);
			
		if (actn != null)
		{
			((PvtEquipmentGateOutAction) actn).setBeanAss(ret);			
		}
		
		
		ControllerUtil.setPageName(request, ADD_PAGE);
				
		return "extraAssCharge";
	}
	
	/*********************************************************************
	* @author user:	        Rittwika
	* Method Name:			showForAdd
	* Date of Creation:		26-SEPTEMBER-2012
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
			ControllerUtil.setShowPageGridData(request, null, ret,PvtEqLicenseAssessmentEBean.class.getName());

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-JUNE-2012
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
				
		PvtEquipmentInOutEBean ret = (PvtEquipmentInOutEBean) objLocalRemote.getByPK(pkValArry[0]);	
		
//		long numberOfPeriod = objLocalRemote.getNoOfPeriod(ret.getLicense_id());
//		
//		long licenseVlidToDate = ret.getLicenseValidToDate().getTime();
//		long revisedDt = 0;
//		if(numberOfPeriod >= 0){
//			revisedDt = licenseVlidToDate + (numberOfPeriod*24*60*60*1000);
//		}else{
//			revisedDt = licenseVlidToDate;
//		}
//		Date revisedDate = new Date(revisedDt);
//		
//		if(ret.getOut_date() == null)
//		{
//		//  compareFlag = compareDate(ret.getLicenseValidToDate());
//			
//			compareFlag = compareDate(revisedDate);
//		}
		
		
		if(ret.getOut_date() != null)
		{
		  ControllerUtil.enableViewMode(request);
		}
		
		
		if (actn != null)
		{
			((PvtEquipmentGateOutAction) actn).setBean(ret);			
		}
		 ControllerUtil.setPageName(request, EDIT_PAGE);
		 
		return "edit";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addBackDated
	* Date of Creation:		10-JUNE-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String addBackDated(HttpServletRequest request, HttpServletResponse response,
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
				
		PvtEquipmentInOutEBean ret = (PvtEquipmentInOutEBean) objLocalRemote.getByPK(pkValArry[0]);		
		
//		if(ret.getOut_date() != null)
//		{
//		  ControllerUtil.enableViewMode(request);
//		}
		
		
		if (actn != null)
		{
			((PvtEquipmentGateOutAction) actn).setBean(ret);			
		}
		 ControllerUtil.setPageName(request, EDIT_PAGE_BACK_DATED);
		 
		return "addBackDated";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		27-JUNE-2012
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
			bean = ((PvtEquipmentGateOutAction) actn).getBean();
		}		
		
		PvtEquipmentInOutEBean oldBean = (PvtEquipmentInOutEBean) objLocalRemote.getByPK(bean.getPriv_equip_in_out_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equipment Gate Out Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			editSaveBackDated
	* Date of Creation:		11-JUNE-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSaveBackDated(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((PvtEquipmentGateOutAction) actn).getBean();
		}		
		
		PvtEquipmentInOutEBean oldBean = (PvtEquipmentInOutEBean) objLocalRemote.getByPK(bean.getPriv_equip_in_out_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Pvt. Equipment Gate Out Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		return showBackDated(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-JUNE-2012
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
	* Date of Creation:		27-JUNE-2012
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
		
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSaveBackDated")) 
		{
			return validateAddEdit(request, response, actn, "addBackDated");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Pvt. Equipment Gate Out.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan,emptyDateField = false ,inValidDate = false;
		
		if (actn != null)
		{
			bean = ((PvtEquipmentGateOutAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			

			/* 'Out Date' Field validation Starts */
			if (bean.getOut_date_s() == null || bean.getOut_date_s().length() <= 0) {
				addFieldError("bean.out_date_s","Out Date is required.");
				found = true;
			}				
			/* 'Out Date' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
          /* Date Field validation Starts */
			
			if ((bean.getIn_date() != null ) && (bean.getOut_date() != null )) {
				if (bean.getOut_date().before(bean.getIn_date()) ){
					addFieldError("bean.out_date_s","Out Date should not be before In Date.");
					found = true;
			    }
			}
			/* Rittwika Start : 19-10-2012 as per instruction given by Subhojitda */
			bean.setLicenseValidToDate(ModelUtil.stringToDateTime(bean.getLicense_valid_to_s()));
			compareFlag = compareDate(bean.getLicenseValidToDate());
			String licenseId = bean.getLicense_id(); 
			long numberOfPeriod = objLocalRemote.getNoOfPeriod(licenseId);
			Date licenseValidToDt = bean.getLicenseValidToDate();
			long licenseVlidToDate = bean.getLicenseValidToDate().getTime();
			long revisedDt = 0;
			if(numberOfPeriod >= 0){
				revisedDt = licenseVlidToDate + (numberOfPeriod*24*60*60*1000);
			}else{
				revisedDt = licenseVlidToDate;
			}
			Date revisedDate = new Date(revisedDt);
			
			if(bean.getOut_date() != null){
				if (!bean.getOut_date().before(new Date()) ){
					addFieldError("bean.out_date_s","Out Date can not be future date.");
					found = true;
			    }else if((bean.getOut_date().compareTo(revisedDate)) >0 ){
					addFieldError("bean.out_date_s","Out Date should not be after License Valid To Date.");
					found = true;
				}
			}
			
			/* Date Field validation End */
	}	
		
		if (found)
		{	
			try {
			//	showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			 if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else{
			return null;
		}
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String license_id= request.getParameter("license_id_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String in_date_s= request.getParameter("in_date_s_rs");
		String out_date_s= request.getParameter("out_date_s_rs");
		String priv_equip_in_out_id= request.getParameter("priv_equip_in_out_id_rs");
				
		if(license_id == null)
		{
			license_id="";
		}
		
		if(equip_id_no == null)
		{
			equip_id_no="";
		}
		
		if(equipTypeDesc == null)
		{
			equipTypeDesc="";
		}
		
		if(agentName == null)
		{
			agentName="";
		}
		
		if(in_date_s == null)
		{
			in_date_s="";
		}
		
		if(out_date_s == null)
		{
			out_date_s="";
		}
		
		if(priv_equip_in_out_id == null)
		{
			priv_equip_in_out_id="";
		}
		
		String[] obArry = {
				license_id,				
				equip_id_no,
				equipTypeDesc,
				agentName,
				in_date_s,
				out_date_s,
				priv_equip_in_out_id
				  };
	
	//	@SuppressWarnings("rawtypes")  OFF for pagination
	//	ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(obArry,request) );
		ControllerUtil.setPagination(ret, request);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEquipmentInOutEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equipment Gate Out.Show");
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShowBackDated
	* Date of Creation:		10-JUNE-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShowBackDated(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String license_id= request.getParameter("license_id_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String in_date_s= request.getParameter("in_date_s_rs");
		String out_date_s= request.getParameter("out_date_s_rs");
		String priv_equip_in_out_id= request.getParameter("priv_equip_in_out_id_rs");
				
		if(license_id == null)
		{
			license_id="";
		}
		
		if(equip_id_no == null)
		{
			equip_id_no="";
		}
		
		if(equipTypeDesc == null)
		{
			equipTypeDesc="";
		}
		
		if(agentName == null)
		{
			agentName="";
		}
		
		if(in_date_s == null)
		{
			in_date_s="";
		}
		
		if(out_date_s == null)
		{
			out_date_s="";
		}
		
		if(priv_equip_in_out_id == null)
		{
			priv_equip_in_out_id="";
		}
		
		String[] obArry = {
				license_id,				
				equip_id_no,
				equipTypeDesc,
				agentName,
				in_date_s,
				out_date_s,
				priv_equip_in_out_id
				  };
	
	//	@SuppressWarnings("rawtypes")  OFF for pagination
	//	ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(obArry,request) );
		ControllerUtil.setPagination(ret, request);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEquipmentInOutEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equipment Gate Out.Show");
		
		return "showBackDated"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			compareDate
	* Date of Creation:		18-October-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To compare license valid to date with sysdate.
	*
	********************************************************************/
	
	public boolean compareDate(Date licenseValidDate)
	{
		Date currentDate = new Date();
//		Date licenseValidDate = bean.getLicenseValidToDate();
			
		if(licenseValidDate.compareTo(currentDate) >= 0)		
			return false;
		else 
			return true;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShowLicenseExpiry
	* Date of Creation:		22-MARCH-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShowLicenseExpiry(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String license_id= request.getParameter("license_id_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String in_date_s= request.getParameter("in_date_s_rs");
		String out_date_s= request.getParameter("out_date_s_rs");
				
		if(license_id == null)
		{
			license_id="";
		}
		
		if(equip_id_no == null)
		{
			equip_id_no="";
		}
		
		if(equipTypeDesc == null)
		{
			equipTypeDesc="";
		}
		
		if(agentName == null)
		{
			agentName="";
		}
		
		if(in_date_s == null)
		{
			in_date_s="";
		}
		
		if(out_date_s == null)
		{
			out_date_s="";
		}
		
		String[] obArry = {
				license_id,				
				equip_id_no,
				equipTypeDesc,
				agentName,
				in_date_s,
				out_date_s
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShowLicenseExpiry(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEquipmentInOutEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt. Equipment License Expired.Show");
		
		return "showExpiredLicense"; // Forward name

	}

	public ArrayList<CntCombo> getInsideSecurWallDesc() {
		return insideSecurWallDesc;
	}

	public void setInsideSecurWallDesc(ArrayList<CntCombo> insideSecurWallDesc) {
		this.insideSecurWallDesc = insideSecurWallDesc;
	}

	public ArrayList<CntCombo> getPeriodDesc() {
		return periodDesc;
	}

	public void setPeriodDesc(ArrayList<CntCombo> periodDesc) {
		this.periodDesc = periodDesc;
	}	

	public PvtEquipmentInOutEBean getBean() {
		return bean;
	}

	public void setBean(PvtEquipmentInOutEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getEquipVehicleFlagDesc() {
		return equipVehicleFlagDesc;
	}

	public void setEquipVehicleFlagDesc(ArrayList<CntCombo> equipVehicleFlagDesc) {
		this.equipVehicleFlagDesc = equipVehicleFlagDesc;
	}

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}


	public PvtEqLicenseAssessmentEBean getBeanAss() {
		return beanAss;
	}


	public void setBeanAss(PvtEqLicenseAssessmentEBean beanAss) {
		this.beanAss = beanAss;
	}

	public ArrayList<CntCombo> getLicenChargDesc() {
		return licenChargDesc;
	}

	public void setLicenChargDesc(ArrayList<CntCombo> licenChargDesc) {
		this.licenChargDesc = licenChargDesc;
	}

	public boolean isCompareFlag() {
		return compareFlag;
	}

	public void setCompareFlag(boolean compareFlag) {
		this.compareFlag = compareFlag;
	}


	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}


	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
}
