package controller.railwayOperation.master.sidingCharge;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.shippingBill.ShippingBillDetailEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.railwayOperation.master.owingRailway.IOwingRailwaySBeanGeneric;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.sidingCharge.ISidingChargeSBeanGeneric;
import model.railwayOperation.master.sidingCharge.SidingChargeEBean;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;

import controller.common.pageControl.CntCombo;
import controller.portOperation.application.shippingBill.ShippingBillAction;
import controller.portOperation.master.containerLoad.ContainerLoadAction;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SidingChargeAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	ISidingChargeSBeanGeneric objLocalRemote = null;
	public ISidingChargeSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ISidingChargeSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
	private SidingChargeEBean bean;
	
	private ArrayList<CntCombo> cargoContFlagDesc;
	private ArrayList<CntCombo> contSizeFlagDesc;
	private ArrayList<CntCombo> loadEmptyFlagDesc;
	private ArrayList<CntCombo> privateFlagDesc;
	private ArrayList<CntCombo> locoFlagDesc;
	private ArrayList<CntCombo> delFlagDesc;
	
	
	public SidingChargeAction() {
		super();	
		populateDropDown();
		objLocalRemote = getSBean();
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
		cargoContFlagDesc = new ArrayList<CntCombo>();
		contSizeFlagDesc = new ArrayList<CntCombo>();
		loadEmptyFlagDesc = new ArrayList<CntCombo>();
		privateFlagDesc = new ArrayList<CntCombo>();
		locoFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc = new ArrayList<CntCombo>();
		
		cargoContFlagDesc.add(new CntCombo("Z", "-Please Select-"));
		cargoContFlagDesc.add(new CntCombo("T", "Container"));
		cargoContFlagDesc.add(new CntCombo("C", "Cargo"));
		
		contSizeFlagDesc.add(new CntCombo("T", "20"));
		contSizeFlagDesc.add(new CntCombo("F", "Greater than 20"));
		
		loadEmptyFlagDesc.add(new CntCombo("L", "Loaded"));
		loadEmptyFlagDesc.add(new CntCombo("E", "Empty"));
		
		privateFlagDesc.add(new CntCombo("N", "Port"));
		privateFlagDesc.add(new CntCombo("Y", "Private"));
		
		
		locoFlagDesc.add(new CntCombo("Y", "With Loco"));
		locoFlagDesc.add(new CntCombo("N", "Without Loco"));
		
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IOwingRailwaySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISidingChargeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SidingChargeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISidingChargeSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String rate_cd = request.getParameter("rate_cd_rs");
		String cargo_cd = request.getParameter("cargo_cd_rs");
		String rate_amt = request.getParameter("rate_amt_rs");
		String eff_from_dt_s = request.getParameter("eff_from_dt_s_rs");
		String eff_to_dt_s = request.getParameter("eff_to_dt_s_rs");
		
		if(rate_cd == null)
		{
			rate_cd = "";
		}
		if(cargo_cd == null)
		{
			cargo_cd = "";
		}
		if(rate_amt == null)
		{
			rate_amt = "";
		}
		if(eff_from_dt_s == null)
		{
			eff_from_dt_s = "";
		}
		if(eff_to_dt_s == null)
		{
			eff_to_dt_s = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				rate_cd,
				cargo_cd,
				rate_amt,
				eff_from_dt_s,
				eff_to_dt_s,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,SidingChargeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Master.Railway Siding.Show");
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, "Railway Operation.Master.Siding Charge.Show");
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Railway Operation.Master.Siding Charge.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		//String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id()};
		//Object[] user ={param,sesInfo.getUserInfo().getLastLoginDate()};

		Object[] user = { //sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,SidingChargeEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		System.out.println("addSave In ");
		if (actn != null) {
			bean = ((SidingChargeAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		String cargoContFlag = bean.getCargo_cont_flag(); 
		if(cargoContFlag.equals("C"))
		 {
			bean.setCont_size_flag(null);
			bean.setLoad_empty_flag(null);
		 }
		
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
		
		if (ret == null)
		{
			((SidingChargeAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Added Successfully ");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error ");
		}
		
		((SidingChargeAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Railway Operation.Master.Siding Charge.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		SidingChargeEBean ret = (SidingChargeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((SidingChargeAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Railway Operation.Master.Siding Charge.Edit");
		if(ret.getDel_flag() != null){
			if(ret.getDel_flag().equals("Y"))
			{
				ControllerUtil.setPageName(request, "Railway Operation.Master.Siding Charge.View");
				ControllerUtil.enableViewMode(request);				
			}
		}
		return "edit";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		26-APR-2012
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
			bean = ((SidingChargeAction) actn).getBean();
		}
		SidingChargeEBean oldBean = (SidingChargeEBean) objLocalRemote.getByPK(bean.getRate_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		
		String cargoContFlag = bean.getCargo_cont_flag(); 
		if(cargoContFlag.equals("C"))
		 {
			bean.setCont_size_flag(null);
			bean.setLoad_empty_flag(null);
		 }
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Siding Charge Modified Successfully");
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
	* Method Name:			lookUpCargoType
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(null);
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
	* Method Name:			lookUpUOM
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOM(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOM(null);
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
	* Method Name:			lookUpAgent
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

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
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Shipping Bill.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((SidingChargeAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Cargo/Container' Field validation Starts */			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_cont_flag(),"Cargo/Container","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.cargo_cont_flag",chkFldErrMsg);
//				found = true;
//			}		
			
			//Edited By Nivedita on 13.11.2013
			System.out.println(" ** "+ bean.getPrivate_flag());
			if(bean.getPrivate_flag() != null && bean.getPrivate_flag().equals("N")){
				System.out.println("Operation Type selected is Port");
			if (bean.getCargo_cont_flag() == null || bean.getCargo_cont_flag().equals("Z")){
				addFieldError("bean.cargo_cont_flag","Cargo/Container is required.");
				found=true;
			}
			}
			/* 'Cargo/Container validation Ends */
			//Edited By Nivedita on 13.11.2013
			
			/* 'Quantity' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_unit(),"Quantity","MPI#10");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cargo_unit",chkFldErrMsg);
				found = true;
			}		
			/* 'Quantity' Field validation Ends */	
			
			/* 'Unit Of Measurement' Field validation Starts */	
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUom(),"Unit Of Measurement","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.uom",chkFldErrMsg);
			found = true;
			}
			/* 'Unit Of Measurement' Field validation Ends */	
			
			
			/* 'Rate Amount' Field validation Starts */	
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate_amt(),"Rate Amount","MPF#10,3");
			if (chkFldErrMsg != null) {
			addFieldError("bean.rate_amt",chkFldErrMsg);
			found = true;
			}
			/* 'Rate Amount' Field validation Ends */
			
			/* 'Effective From Date' Field validation Starts */	
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEff_from_dt_s(),"Effective From Date","MDT");
			if (chkFldErrMsg != null) {
			addFieldError("bean.eff_from_dt_s",chkFldErrMsg);
			found = true;
			}
			/* 'Effective From Date' Field validation Ends */
			
//			/* 'Effective To Date' Field validation Starts */	
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getEff_to_dt_s(),"Effective To Date","MDT");
//			if (chkFldErrMsg != null) {
//			addFieldError("bean.eff_to_dt_s",chkFldErrMsg);
//			found = true;
//			}
//			/* 'Effective To Date' Field validation Ends */
			
		/*	chkFldErrMsg = ValidateUtil.chkFld(bean.getEff_from_dt(),"Effective From Date","MD$GEUD",bean.getEff_to_dt(),"Effective To Date"); 
			if (chkFldErrMsg != null) { 
			addFieldError("bean.eff_from_dt_s",chkFldErrMsg);
			found = true;
			}*/

			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		}
		if (found)
		{				
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, "Railway Operation.Master.Siding Charge.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Railway Operation.Master.Siding Charge.Edit");		
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	
	public SidingChargeEBean getBean() {
		return bean;
	}

	public void setBean(SidingChargeEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getCargoContFlagDesc() {
		return cargoContFlagDesc;
	}

	public void setCargoContFlagDesc(ArrayList<CntCombo> cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}

	public ArrayList<CntCombo> getContSizeFlagDesc() {
		return contSizeFlagDesc;
	}

	public void setContSizeFlagDesc(ArrayList<CntCombo> contSizeFlagDesc) {
		this.contSizeFlagDesc = contSizeFlagDesc;
	}

	public ArrayList<CntCombo> getLoadEmptyFlagDesc() {
		return loadEmptyFlagDesc;
	}

	public void setLoadEmptyFlagDesc(ArrayList<CntCombo> loadEmptyFlagDesc) {
		this.loadEmptyFlagDesc = loadEmptyFlagDesc;
	}

	public ArrayList<CntCombo> getPrivateFlagDesc() {
		return privateFlagDesc;
	}

	public void setPrivateFlagDesc(ArrayList<CntCombo> privateFlagDesc) {
		this.privateFlagDesc = privateFlagDesc;
	}

	public ArrayList<CntCombo> getLocoFlagDesc() {
		return locoFlagDesc;
	}

	public void setLocoFlagDesc(ArrayList<CntCombo> locoFlagDesc) {
		this.locoFlagDesc = locoFlagDesc;
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

}
