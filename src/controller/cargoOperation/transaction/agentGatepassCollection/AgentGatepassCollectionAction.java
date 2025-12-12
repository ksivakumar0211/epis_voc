package controller.cargoOperation.transaction.agentGatepassCollection;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.agentGatepassCollection.AgentGatepassLicenseEBean;
import model.cargoOperation.transaction.agentGatepassCollection.IAgentGatepassLicenseSBeanGeneric;
import model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean;
import model.cargoOperation.transaction.gatepassLicense.IGatepassLicenseSBeanGeneric;
import model.containerOperations.transaction.cfsGeneration.AssessedDemandNoteEBean;
import model.util.SessionInfo;

import controller.cargoOperation.transaction.gatepassLicense.GatepassLicenseAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AgentGatepassCollectionAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Agent.Transaction.Agent Gatepass Collection.Add";
	private static final String EDIT_PAGE_NAME ="Agent.Transaction.Agent Gatepass Collection.Edit";
	private static final String VIEW_PAGE_NAME ="Agent.Transaction.Agent Gatepass Collection.View";
	private static final String SHOW_PAGE_NAME ="Agent.Transaction.Agent Gatepass Collection.Show";
	
	IAgentGatepassLicenseSBeanGeneric objLocalRemote = null;
	private AgentGatepassLicenseEBean bean;
	
	private ArrayList<CntCombo> locationDesc;
	//private ArrayList<CntCombo> cancelDesc;
	private ArrayList<CntCombo> chargableDesc;
	private ArrayList<CntCombo> zoneIdDesc;
	private ArrayList<CntCombo> categoryDesc;
	//private ArrayList<CntCombo> shiftCodeDesc;
	private ArrayList<CntCombo> inOutDesc;		
	private ArrayList<CntCombo> periodDesc;		
	private ArrayList<CntCombo> modeOfPaymentDesc;
	
	public ArrayList<CntCombo> getLocationDesc() {
		return locationDesc;
	}

	public void setLocationDesc(ArrayList<CntCombo> locationDesc) {
		this.locationDesc = locationDesc;
	}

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

	public ArrayList<CntCombo> getCategoryDesc() {
		return categoryDesc;
	}

	public void setCategoryDesc(ArrayList<CntCombo> categoryDesc) {
		this.categoryDesc = categoryDesc;
	}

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

	public AgentGatepassLicenseEBean getBean() {
		return bean;
	}

	public void setBean(AgentGatepassLicenseEBean bean) {
		this.bean = bean;
	}

	// Default Constructor
	public AgentGatepassCollectionAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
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
	private IAgentGatepassLicenseSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AgentGatepassLicenseSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAgentGatepassLicenseSBeanGeneric) obj;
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

		return null;
	}
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		/*Added By Soumita on 04-12-2014 as per mail sent*/
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userID = sesInfo.getUserInfo().getUser_id();	
		float ret = objLocalRemote.getDepositBalanceAmount(userID);
		bean = new AgentGatepassLicenseEBean();
		bean.setAgent_cd(userID);
		bean.setBal_deposit_amt(String.valueOf(ret));
		/* Adding Ends : Soumita */
		return "add";
	}
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		AgentGatepassLicenseEBean ret = (AgentGatepassLicenseEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((AgentGatepassCollectionAction) actn).setBean(ret);	
			request.setAttribute("GatePass", ret);
		}
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		ControllerUtil.enableViewMode(request);	
		
		return "edit";
	}
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);

		return "show"; // Forward name
	}
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//System.out.println("****"+this.getLoc_name());
		//String loc_cd = (request.getSession().getAttribute("locParam")).toString();
		//System.out.println("****"+loc_cd);

		String passNo =  ControllerUtil.getFieldValueFrmFilteredSearch("gatepass_no",request);
		String cfsDate =  ControllerUtil.getFieldValueFrmFilteredSearch("cfs_date_s",request);
		//String passrate =  ControllerUtil.getFieldValueFrmFilteredSearch("passrateDesc",request); 	
		String passrate =  ControllerUtil.getFieldValueFrmFilteredSearch("passrate_code",request);
		String rate =  ControllerUtil.getFieldValueFrmFilteredSearch("rate",request);
		String noOfperson =  ControllerUtil.getFieldValueFrmFilteredSearch("no_of_person",request);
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
				//loc_cd,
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
			
			ControllerUtil.setShowPageGridData(request,null,ret,AgentGatepassLicenseEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
		//String[] pk = strPKs.split(",");
		
		request.getSession().setAttribute("PARAM1", strPK);
		//request.getSession().setAttribute("PARAM2", pk[2]);
		
		return "report";
	}
}
