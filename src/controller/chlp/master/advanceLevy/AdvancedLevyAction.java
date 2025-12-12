package controller.chlp.master.advanceLevy;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.advanceLevy.AdvanceLevyEBean;
import model.chlp.master.advanceLevy.IAdvancedLevySBeanGeneric;
import model.chlp.master.cargooperation.CHLPCargoOperationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class AdvancedLevyAction  extends CommonActionHandler {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	IAdvancedLevySBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> activityDesc;
	private ArrayList<CntCombo> otherCargoDesc;
	private AdvanceLevyEBean bean;
	
	private static final String  ADD_PAGE_NAME="CHD-Call Point Operation.Master.Advanced Levy.Add";
	private static final String EDIT_PAGE_NAME="CHD-Call Point Operation.Master.Advanced Levy.Edit";
	private static final String SHOW_PAGE_NAME="CHD-Call Point Operation.Master.Advanced Levy.Show";	
	
	public AdvancedLevyAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		activityDesc = new ArrayList<CntCombo>();
		otherCargoDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
		
		activityDesc.add(new CntCombo("", "NA"));
		activityDesc.add(new CntCombo("A", "Activity"));
		activityDesc.add(new CntCombo("Z", "Zone")); 
		
		otherCargoDesc.add(new CntCombo("N", "Normal Operation")); 
		otherCargoDesc.add(new CntCombo("Y", "Special Operation"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.master.cargo.ICargoSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAdvancedLevySBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AdvancedLevySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAdvancedLevySBeanGeneric) obj;
	}

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found=false;
		if (actn != null)
		{
			bean = ((AdvancedLevyAction) actn).getBean();
		}
		
		String chkFldErrMsg;
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getEff_from_dt(),"Effective From", "MD$LUD",bean.getEff_to_dt(),"Effective To");
		if (chkFldErrMsg != null) {
			addFieldError("bean.eff_from_dt_s", chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getPension_amt_stv(),"Pension Amount for Stevadore", "MPF#8,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.pension_amt_stv", chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getRate_amt_stv(),"Levy Amount for Stevadore", "MPF#8,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.rate_amt_stv", chkFldErrMsg);
			found = true;
		}
		
		if (bean.getOp_flag().equals("N")) 
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_unit(),
					"Cargo Unit", "MPI#10");
			if (chkFldErrMsg != null) {
				addFieldError("bean.cargo_unit", chkFldErrMsg);
				found = true;
			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getUom_name(), "UOM", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.uom_name", chkFldErrMsg);
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_name(), "Cargo", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.cargo_name", chkFldErrMsg);
				found = true;
			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getNeture_of_cargo(), "Type of Cargo Operation", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.neture_of_cargo", chkFldErrMsg);
//				found = true;
//			}
			
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTime_rate_stv(),"Time Rate Amount for Stevadore", "MPF#8,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.time_rate_stv", chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPension_amt_shr(),"Pension Amount for Shore", "MPF#8,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.pension_amt_shr", chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate_amt_shr(),"Levy Amount for Shore", "MPF#8,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.rate_amt_shr", chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTime_rate_shr(),"Time Rate Amount for Shore", "MPF#8,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.time_rate_shr", chkFldErrMsg);
				found = true;
			}
		}
		if (bean.getOp_flag().equals("Y")) 
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getActivity_zone_desc(),"Description", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.activity_zone_desc", chkFldErrMsg);
				found = true;
			}
		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
		
		if (found)
		{	
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((AdvancedLevyAction) actn).getBean();
			
		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Advance Levy Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);			
		}
		
		((AdvancedLevyAction) actn).setBean(null);
		
		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		Object[] user = { sesInfo.getUserInfo().getUser_id(),sesInfo.getUserInfo().getLastLoginDate()};

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,AdvanceLevyEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AdvanceLevyEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		AdvanceLevyEBean ret = (AdvanceLevyEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((AdvancedLevyAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		31-AUG-2012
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
			bean = ((AdvancedLevyAction) actn).getBean();
		}
		AdvanceLevyEBean oldBean = (AdvanceLevyEBean) objLocalRemote.getByPK(bean.getRate_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Advance Levy Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUom
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpUom(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUom(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupCargoOperationType
	 * Date of Creation:        26-SEP-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Cargo Operation Description.
	 * 
	 ********************************************************************/
	@SuppressWarnings("unchecked")
	public String lookupCargoOperationType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupCargoOperationType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPCargoOperationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
		
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public AdvanceLevyEBean getBean() {
		return bean;
	}

	public void setBean(AdvanceLevyEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getActivityDesc() {
		return activityDesc;
	}

	public void setActivityDesc(ArrayList<CntCombo> activityDesc) {
		this.activityDesc = activityDesc;
	}

	public ArrayList<CntCombo> getOtherCargoDesc() {
		return otherCargoDesc;
	}

	public void setOtherCargoDesc(ArrayList<CntCombo> otherCargoDesc) {
		this.otherCargoDesc = otherCargoDesc;
	}
}
