package controller.cargoOperation.transaction.gatepassLicense;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean;
import model.cargoOperation.transaction.gatepassLicense.GatepassRateViewEBean;
import model.cargoOperation.transaction.gatepassLicense.IGatepassLicenseSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.cargoOperation.common.checkForBannedVehicles.CheckForBannedVehiclesAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class GatepassLicenseAction  extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Gatepass.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Gatepass.Edit";
	private static final String VIEW_PAGE_NAME ="Cargo Operation.Transaction.Gatepass.View";
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Gatepass.Show";
	
	IGatepassLicenseSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> locationDesc;
	//private ArrayList<CntCombo> cancelDesc;
	private ArrayList<CntCombo> chargableDesc;
	private ArrayList<CntCombo> zoneIdDesc;
	private ArrayList<CntCombo> categoryDesc;
	//private ArrayList<CntCombo> shiftCodeDesc;//drop down box has been commented on 13.03.2013,as instructed by Suman da.
	private ArrayList<CntCombo> inOutDesc;		//new drop down
	private ArrayList<CntCombo> periodDesc;		//new drop down added on 28.03.2013,as instructed by Suman da..
	private ArrayList<CntCombo> modeOfPaymentDesc;//new d-d added on 17.06.2013,as instructed by Suman da.
	
	private GatepassLicenseEBean bean;
	
	
	public ArrayList<CntCombo> getLocationDesc() {
		return locationDesc;
	}
	public void setLocationDesc(ArrayList<CntCombo> locationDesc) {
		this.locationDesc = locationDesc;
	}
	public GatepassLicenseEBean getBean() {
		return bean;
	}
	public void setBean(GatepassLicenseEBean bean) {
		this.bean = bean;
	}
	/*public ArrayList<CntCombo> getCancelDesc() {
		return cancelDesc;
	}
	public void setCancelDesc(ArrayList<CntCombo> cancelDesc) {
		this.cancelDesc = cancelDesc;
	}*/
	public ArrayList<CntCombo> getChargableDesc() {
		return chargableDesc;
	}
	public void setChargableDesc(ArrayList<CntCombo> chargableDesc) {
		this.chargableDesc = chargableDesc;
	}
	public ArrayList<CntCombo> getZoneIdDesc() {
		return zoneIdDesc;
	}
	public void setZoneIdDesc(ArrayList<CntCombo> zoneIdDesc) {
		this.zoneIdDesc = zoneIdDesc;
	}
	/*public ArrayList<CntCombo> getPeriodDesc() {
		return periodDesc;
	}
	public void setPeriodDesc(ArrayList<CntCombo> periodDesc) {
		this.periodDesc = periodDesc;
	}*/
	public ArrayList<CntCombo> getCategoryDesc() {
		return categoryDesc;
	}
	public void setCategoryDesc(ArrayList<CntCombo> categoryDesc) {
		this.categoryDesc = categoryDesc;
	}
	/*public ArrayList<CntCombo> getShiftCodeDesc() {
		return shiftCodeDesc;
	}
	public void setShiftCodeDesc(ArrayList<CntCombo> shiftCodeDesc) {
		this.shiftCodeDesc = shiftCodeDesc;
	}*/
	
	
	public ArrayList<CntCombo> getInOutDesc() {
		return inOutDesc;
	}
	public void setInOutDesc(ArrayList<CntCombo> inOutDesc) {
		this.inOutDesc = inOutDesc;
	}
	public ArrayList<CntCombo> getPeriodDesc() {
		return periodDesc;
	}
	public void setPeriodDesc(ArrayList<CntCombo> periodDesc) {
		this.periodDesc = periodDesc;
	}
	
	public ArrayList<CntCombo> getModeOfPaymentDesc() {
		return modeOfPaymentDesc;
	}
	public void setModeOfPaymentDesc(ArrayList<CntCombo> modeOfPaymentDesc) {
		this.modeOfPaymentDesc = modeOfPaymentDesc;
	}
	// Default Constructor
	public GatepassLicenseAction() {
		super();
		
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		locationDesc = new ArrayList<CntCombo>();
		
		locationDesc.add(new CntCombo("GG", "Green Gatepass Section"));
		locationDesc.add(new CntCombo("CP", "Checkpost Pass Section"));
		locationDesc.add(new CntCombo("CT", "Container Pass Section"));
		locationDesc.add(new CntCombo("VP", "Visitor Pass Section"));
		locationDesc.add(new CntCombo("ZB", "Zone B Pass Section"));
		
		
		/*cancelDesc = new ArrayList<CntCombo>();
		cancelDesc.add(new CntCombo("Y", "Yes"));
		cancelDesc.add(new CntCombo("N", "No"));*/
		
		chargableDesc = new ArrayList<CntCombo>();
		chargableDesc.add(new CntCombo("Y", "Yes"));
		chargableDesc.add(new CntCombo("N", "No"));
		
		zoneIdDesc = new ArrayList<CntCombo>();
		zoneIdDesc.add(new CntCombo("ZONE/1", "A"));
		zoneIdDesc.add(new CntCombo("ZONE/2", "B"));
		
		periodDesc = new ArrayList<CntCombo>();
		periodDesc.add(new CntCombo("D", "Daily"));
		periodDesc.add(new CntCombo("A", "Annual"));
		periodDesc.add(new CntCombo("E", "Others"));
		
		categoryDesc = new ArrayList<CntCombo>();
		categoryDesc.add(new CntCombo("I", "Individual"));
		categoryDesc.add(new CntCombo("V", "Vehicle"));
		categoryDesc.add(new CntCombo("E", "Equipment"));
		
		/*shiftCodeDesc = new ArrayList<CntCombo>();
		shiftCodeDesc.add(new CntCombo("1", "I"));
		shiftCodeDesc.add(new CntCombo("2", "II"));
		shiftCodeDesc.add(new CntCombo("3", "III"));*/
		
		inOutDesc = new ArrayList<CntCombo>();
		inOutDesc.add(new CntCombo("I", "Inside"));
		inOutDesc.add(new CntCombo("O", "Outside"));
		inOutDesc.add(new CntCombo("MI", "Manual In"));
		inOutDesc.add(new CntCombo("MO", "Manual Out"));
		inOutDesc.add(new CntCombo("OT", "Others"));
		
		modeOfPaymentDesc = new ArrayList<CntCombo>();
		modeOfPaymentDesc.add(new CntCombo("C", "Cash"));
		modeOfPaymentDesc.add(new CntCombo("P", "PCS"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IGatepassLicenseSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GatepassLicenseSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGatepassLicenseSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,VesselCargoCompletionEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		//09.04.2013.
		//String param=(String)request.getParameter("param");
		//request.getSession().setAttribute("locParam", param);
		
		if(actn!=null)
	    {
	    	bean = ((GatepassLicenseAction) actn).getBean();
	    }
	    if(bean==null)
	    {
			String param=(String)request.getParameter("param");
			String loc_cd_n = null;
			//new added on 21.11.2013 by prosenjit.
			if(param==null)
				loc_cd_n = (request.getSession().getAttribute("locParam")).toString();
			GatepassLicenseEBean gateBean = new GatepassLicenseEBean();
			//gateBean.setLocation(param);
			gateBean.setLocation(param==null?loc_cd_n:param);
			((GatepassLicenseAction) actn).setBean(gateBean);
			//request.getSession().setAttribute("locParam", param);
			request.getSession().setAttribute("locParam", param==null?loc_cd_n:param);
	    }
	    else
	    {
	    	String loc_cd = (request.getSession().getAttribute("locParam")).toString();
	    	((GatepassLicenseAction) actn).setBean(null);
	    	GatepassLicenseEBean gateBean = new GatepassLicenseEBean();
	    	gateBean.setLocation(loc_cd);
			((GatepassLicenseAction) actn).setBean(gateBean);
			request.getSession().setAttribute("locParam", loc_cd);
	    }
	    
	    
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		String pk = (String) request.getParameter("pk");
		
//Added: Subhajit Basak to make it 4 link location: instructed by client :starts	
	    if(actn!=null)
	    {
	    	bean = ((GatepassLicenseAction) actn).getBean();
	    }
	    if(bean==null)
	    {
			String param=(String)request.getParameter("param");
			if(param==null)param=pk;
			GatepassLicenseEBean gateBean = new GatepassLicenseEBean();
	    	gateBean.setLocation(param);
			((GatepassLicenseAction) actn).setBean(gateBean);
			request.getSession().setAttribute("locParam", param);
	    }
	    else
	    {
	    	//String param=(String)request.getParameter("bean.location");
	    	String loc_cd = (request.getSession().getAttribute("locParam")).toString();
	    	((GatepassLicenseAction) actn).setBean(null);
	    	GatepassLicenseEBean gateBean = new GatepassLicenseEBean();
	    	gateBean.setLocation(loc_cd);
			((GatepassLicenseAction) actn).setBean(gateBean);
			request.getSession().setAttribute("locParam", loc_cd);
	    }
//Added: Subhajit Basak to make it 4 link location: instructed by client :ends	
		
	    bean.setValid_from_s(ModelUtil.dateTimeYYYYToString(new Date()));			//added on 13.04.2013, by prosenjit.
	    bean.setCfs_date_s(ModelUtil.dateTimeYYYYToString(new Date()));			//added on 13.04.2013, by prosenjit.
	    
	    bean.setMode_of_payment("P");
		
	    showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
		
		//Set the parameter for Location drop-down,added on 02.04.2013,as instructed by Suman da.
	//	request.getSession().setAttribute("PARAM1", "GG");
		//end of addition on 02.04.2013.
		return "add";
		//return add(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		25-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((GatepassLicenseAction) actn).getBean();			
		}

		ControllerUtil.setAuditInfo(request, bean);

		///Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 //bean.setZone_id(zoneID);
		 ///End
        
		 String Category =bean.getCategory();
		 System.out.println(Category);
		 
		 if(Category.equals("I"))
		 {
			 String noOfPerson =bean.getNo_of_person();
			if(noOfPerson.trim().equals(" ") || noOfPerson.trim().equals("")) 
			{
			   bean.setNo_of_person("1"); 
			}
		 }
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Gatepass Added Successfully. " +
					"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +
					"Gatepass Number - <b><font color='navy'>"+((String[])ret)[1]+"</font></b>");
			bean.setGatepass_no(((String[])ret)[1]);
			request.setAttribute("GatePass", bean);
			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);			
		}
		
		//Set the parameter for Location drop-down,added on 02.04.2013,as instructed by Suman da.
		//String loc_dd = bean.getLocation();
		//request.getSession().setAttribute("PARAM1", loc_dd);
		//end of addition on 02.04.2013.
		
		/* added on 10.04.2013. **/
		
		GatepassLicenseEBean nbean = new GatepassLicenseEBean();
		nbean.setLocation(bean.getLocation());nbean.setLocationDesc(bean.getLocationDesc());
		nbean.setValid_from_s(ModelUtil.dateTimeYYYYToString(new Date()));			//added on 13.04.2013, by prosenjit.
	    nbean.setCfs_date_s(ModelUtil.dateTimeYYYYToString(new Date()));			//added on 13.04.2013, by prosenjit.
	    nbean.setMode_of_payment("P");
	    
	    ((GatepassLicenseAction) actn).setBean(nbean);
		
		
		////((GatepassLicenseAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		showForAdd(request, response);
		
		return "add"; // Forward name
		//return add(request,response,actn);//added on 08.04.2013, by Prosenjit.
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		GatepassLicenseEBean ret = (GatepassLicenseEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((GatepassLicenseAction) actn).setBean(ret);	
			request.setAttribute("GatePass", ret);
		}
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		ControllerUtil.enableViewMode(request);	
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((GatepassLicenseAction) actn).getBean();
		}
		GatepassLicenseEBean oldBean = (GatepassLicenseEBean) objLocalRemote.getByPK(bean.getGatepass_license_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Gatepass Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				delete specified exemption 
	*
	********************************************************************/
	  public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		/*StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}*/

		Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Gatepass Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		//return editEmployee(request, response, actn, pkValArry[0]);
		return show(request,response,actn);

	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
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
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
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
				(String)request.getSession().getAttribute("locParam")
				};

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,GatepassLicenseEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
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
	* Method Name:			validateAddEdit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		
		if (actn != null)
		{
			bean = ((GatepassLicenseAction) actn).getBean();
		}
		
		/*String gateId = null;
		if(bean.getGatepass_license_id().equals("")||bean.getGatepass_license_id()==null){
			gateId = bean.getGatepass_license_id();
		}else{
			gateId = null;
		}*/
		
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getGatepass_no(),"Gate Pass Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gatepass_no",chkFldErrMsg);
				found = true;
			}*/
			
			if(bean.getPassrate_code().isEmpty()){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getPassrate_code(),"Pass Rate Code","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.passrate_code",chkFldErrMsg);
					found = true;
				}
				//this validation not required.
				/*chkFldErrMsg = ValidateUtil.chkFld(bean.getPeriod(),"Period","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.period",chkFldErrMsg);
					found = true;
				}*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.rate",chkFldErrMsg);
					found = true;
				}
			}else{
				if(bean.getAmount().isEmpty() && bean.getSt_amount().isEmpty() && bean.getTot_amount().isEmpty()){
					try{
						found = true;
						ControllerUtil.setPageErrorMessage(request, "Error: "+ "Total Amount is required.");
					}catch(Exception e){
						e.printStackTrace();
					}
				}
			}
			// CATEGORY-Wise validation added on 23.03.2013.	--commented 17.06.2013
			/*if(bean.getCategory().equalsIgnoreCase("V")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_pvt_equip(),"Vehicle No.","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.vehicle_pvt_equip",chkFldErrMsg);
					found = true;
				}
			}else if(bean.getCategory().equalsIgnoreCase("E")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_pvt_equip(),"Vehicle No.","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.vehicle_pvt_equip",chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getAgentNameDesc(),"Agent","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.agent_cd",chkFldErrMsg);
					found = true;
				}
			}*/
			// end of CATEGORY-Wise validation.
			
			// Mode-of_payment wise Agent-validation added on 17.06.2013.
			if(bean.getMode_of_payment().equalsIgnoreCase("C")){
				if(bean.getCategory().equalsIgnoreCase("V")){
					chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_pvt_equip(),"Vehicle No.","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.vehicle_pvt_equip",chkFldErrMsg);
						found = true;
					}
				}else if(bean.getCategory().equalsIgnoreCase("E")){
					chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_pvt_equip(),"Vehicle No.","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.vehicle_pvt_equip",chkFldErrMsg);
						found = true;
					}
					chkFldErrMsg = ValidateUtil.chkFld(bean.getAgentNameDesc(),"Agent","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.agent_cd",chkFldErrMsg);
						found = true;
					}
				}
			}
			else if(bean.getMode_of_payment().equalsIgnoreCase("P")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getAgentNameDesc(),"Agent","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.agent_cd",chkFldErrMsg);
					found = true;
				}
				
				if(bean.getCategory().equalsIgnoreCase("V")){
					chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_pvt_equip(),"Vehicle No.","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.vehicle_pvt_equip",chkFldErrMsg);
						found = true;
					}
				}else if(bean.getCategory().equalsIgnoreCase("E")){
					chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_pvt_equip(),"Vehicle No.","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.vehicle_pvt_equip",chkFldErrMsg);
						found = true;
					}
				}
			}
			// end of Mode-of_payment wise Agent-validation.
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getValid_to(),"Valid Upto","DT$GEUDT",bean.getValid_from(), "Valid From"); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.valid_to_s",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getValid_from(),"Valid From","MDT",null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.valid_from_s",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getValid_to(),"Valid Upto","MDT",null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.valid_to_s",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_person(),"No. of Person","PI#6");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_person",chkFldErrMsg);
				found = true;
			}
			// Added By Ayan:Start
			else
			{
				try {
					int noPerson=Integer.parseInt(bean.getNo_of_person());
					if(noPerson > 99)
					{
						addFieldError("bean.no_of_person","No of Persons should be less than 100");
						found = true;
					}
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			// Added By Ayan:End
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_days(),"Number of Days","PI#6");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_days",chkFldErrMsg);
				found = true;
			}
			
			/* 'Vehicle Number' Field Validation Starts */
			if(bean.getVehicle_pvt_equip()!="" && !bean.getVehicle_pvt_equip().isEmpty()){
				String result= objLocalRemote.vehicleNoCheck(bean);
				int vehicle = Integer.parseInt(result);
				if(vehicle == 0)
				{
					addFieldError("bean.vehicle_pvt_equip","Vehicle No. should be alpha-numeric.");
					found = true;
				}
			}
			/* 'Vehicle Number' Field Validation Ends */
			
			/* Banned Vehicle Validation starts 15.05.2013 */
			if(bean.getVehicle_pvt_equip()!="" && !bean.getVehicle_pvt_equip().isEmpty()){
				
				String entryDate = bean.getCfs_date_s().substring(0,10);
				
				if(!bean.getPassrate_code().equalsIgnoreCase("VBF")){
					String count=CheckForBannedVehiclesAction.bannedVehicleCount(entryDate,bean.getVehicle_pvt_equip());
					int c=Integer.parseInt(count);
					if(c>0)
					{
						found = true;
						@SuppressWarnings("rawtypes")
						ArrayList al = new ArrayList();
						
						al.add("Vehicle is Banned");
						try {
							ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
			    }
				/* below code has been called from SBEAN add() */
				/*else if(bean.getPassrate_code().equalsIgnoreCase("VBF")){
			    	String count=CheckForBannedVehiclesAction.bannedVehicleCount(entryDate,bean.getVehicle_pvt_equip());
					int c=Integer.parseInt(count);
					if(c>0)
					{
						//found = true;
						//BanningOfVehicleEBean ban = new BanningOfVehicleEBean();
						String ban_docNo = docNumberOfBannedVehicle(entryDate,bean.getVehicle_pvt_equip());
						objLocalRemote.updateBannedVehicleForRevoke(ban_docNo,bean.getGatepass_no(),bean.getCfs_date(),agentCd);
						
					}//*else{
					//	found = false;
					//}
			    }*/
				
			 }
			/* Banned Vehicle Validation ends */
			
			
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			  //request.getSession().setAttribute("saveEnable", "save_btn");
			}
			
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*public String docNumberOfBannedVehicle(String banned_date_s, String vehicle_no){
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql=" select max(DOCNO) from PO_T_BANDED_VEHICLES "+
				   //" where TO_DATE('"+banned_date_s+"','DD-MM-RRRR') between TO_DATE(banded_from_on,'DD-MM-RRRR') and nvl(TO_DATE(band_to_revoke_on,'DD-MM-RRRR'),TO_DATE(add_months(sysdate,12),'DD-MM-RRRR'))"+
				   " where upper(vehicle_no) = upper('"+vehicle_no+"')";
		
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return query;
	}*/
	
	/*public String updateBannedVehicleForRevoke(String doc,String cfs, Date cfs_date, String created_by){
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		int i=0;
				
		String sql=" update PO_T_BANDED_VEHICLES "+
				   " set CFS_NO = '"+cfs+"', REVOKE_REMARK = '"+cfs+"', " +
				   " BAND_TO_REVOKE_ON = '"+cfs_date+"', BAND_REVOKE_BY = '"+created_by+"' "+
				   " where DOCNO = '"+doc+"' ";
		
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			i = pstmt.executeUpdate(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return query;
	}*/
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//System.out.println("****"+this.getLoc_name());
		String loc_cd = (request.getSession().getAttribute("locParam")).toString();
		System.out.println("****"+loc_cd);

		String passNo =  ControllerUtil.getFieldValueFrmFilteredSearch("gatepass_no",request);
		String cfsDate =  ControllerUtil.getFieldValueFrmFilteredSearch("cfs_date_s",request);
		//String passrate =  ControllerUtil.getFieldValueFrmFilteredSearch("passrateDesc",request); 	
		String passrate =  ControllerUtil.getFieldValueFrmFilteredSearch("passrate_code",request);
		String rate =  ControllerUtil.getFieldValueFrmFilteredSearch("rate",request);
		String noOfperson =  ControllerUtil.getFieldValueFrmFilteredSearch("categoryDesc",request);
		String vechile =  ControllerUtil.getFieldValueFrmFilteredSearch("vehicle_pvt_equip",request);
		String frmDt =  ControllerUtil.getFieldValueFrmFilteredSearch("valid_from_s",request);
		String toDt =  ControllerUtil.getFieldValueFrmFilteredSearch("valid_to_s",request);		
		String loc =  ControllerUtil.getFieldValueFrmFilteredSearch("locationDesc",request);
		String amount =  ControllerUtil.getFieldValueFrmFilteredSearch("tot_amount",request);
		
		System.out.println(passNo);
//		String passNofilter =passNo.substring(11);
//		System.out.println(passNofilter);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				passNo,
				cfsDate,
				passrate,
				noOfperson,
				frmDt,
				toDt,
				loc,
				loc_cd,
				rate,
				vechile,
				amount,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(ControllerUtil.getShowPageRangeParam(obArry,request));
		ControllerUtil.setPagination(ret, request);

		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,null,ret,GatepassLicenseEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		09-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	/*@SuppressWarnings("unchecked")
	public String lookUpAgentCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgentCd(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}*/
	/** previous code blocked on 01.04.2013,as instructed by Suman da. **/
   	
   	/** New code has been added on 01.04.2013,similar to the query of Vessel Miscellaneous assessment LOV **/  	
	@SuppressWarnings("unchecked")
	public String lookUpAgentCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgentCd(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GatepassLicenseEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String rtn = objLocalRemote.lookupAgent(new String[]{
				//"in_out",request.getParameter("bean.in_out"),
				//"category",request.getParameter("bean.category"),
				//"period",request.getParameter("bean.period"),
				"desc",request.getParameter("term")+"%"});
		ControllerUtil.setAjaxReturnData(request,response,  rtn);
		return "ajaxReturn";

	}
	
	@SuppressWarnings("unchecked")
	public String lookUpRateCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{

		//String params=request.getParameter("paramLists");		08.04.2013.
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRateCd(null);

		//String params=request.getParameter("paramLists");
		/*Object obr = objLocalRemote.lookUpRateCd(null);
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>)obr; */

		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GatepassRateViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}


	/*public String lookupRate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		System.out.println("lookupRate: " + request.getParameter("bean.in_out") + ","+ request.getParameter("term"));
		String rtn = objLocalRemote.lookupRate(new String[]{"in_out",request.getParameter("bean.in_out"),"desc",request.getParameter("term")+"%"});
		System.out.println("Return:" + rtn);
		ControllerUtil.setAjaxReturnData(request,response,  rtn);
		return "ajaxReturn";

	}*/


	public String lookupRate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String rtn = objLocalRemote.lookupRate(new String[]{
				//"in_out",request.getParameter("bean.in_out"),		//in_out param has been commented on 08.04.2013.
				//"category",request.getParameter("bean.category"),
				//"period",request.getParameter("bean.period"),
				"desc",request.getParameter("term")+"%"});
		ControllerUtil.setAjaxReturnData(request,response,  rtn);
		return "ajaxReturn";

	}

	
	
	public String ajaxCall (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception
	{
		//CALINFHeaderEBean obj = (CALINFHeaderEBean)ob;
		String amount = request.getParameter("amount");
		//@SuppressWarnings("rawtypes")
		//ArrayList result= (ArrayList) objLocalRemote.serviceTaxAmount(amount);
		String result= (String) objLocalRemote.serviceTaxAmount(amount);
		request.setAttribute("AjaxData",result);
		
		return "ajaxReturn";
	}

	public String addMod(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		//added for Location handling on 20.11.2013 by prosenjit
		String pk = (String) request.getParameter("pk");
		if(actn!=null)
	    {
	    	bean = ((GatepassLicenseAction) actn).getBean();
	    }
	    if(bean==null)
	    {
			String param=(String)request.getParameter("param");
			if(param==null)param=pk;
			GatepassLicenseEBean gateBean = new GatepassLicenseEBean();
	    	gateBean.setLocation(param);
			((GatepassLicenseAction) actn).setBean(gateBean);
			request.getSession().setAttribute("locParam", param);
	    }
	    else
	    {
	    	//String param=(String)request.getParameter("bean.location");
	    	String loc_cd = (request.getSession().getAttribute("locParam")).toString();
	    	((GatepassLicenseAction) actn).setBean(null);
	    	GatepassLicenseEBean gateBean = new GatepassLicenseEBean();
	    	//gateBean.setLocation(loc_cd);
			((GatepassLicenseAction) actn).setBean(gateBean);
			request.getSession().setAttribute("locParam", loc_cd);
	    }
	    //end of addition on 20.11.2013 by prosenjit
	    
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
		return "addMod";
	}

}
