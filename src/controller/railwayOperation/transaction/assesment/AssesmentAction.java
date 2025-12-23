package controller.railwayOperation.transaction.assesment;


import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.vesselProfile.VesselProfileEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.railwayOperation.transaction.assesment.AssesmentHdrEBean;
import model.railwayOperation.transaction.assesment.IAssesmentSBeanGeneric;
import model.railwayOperation.transaction.counterPayment.ICounterPaymentSBeanGeneric;
import model.railwayOperation.transaction.locoRequisition.LocoRequisitionEBean;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakeEBean;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakeHdrEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import controller.agent.master.vesselProfile.VesselProfileAction;
import controller.common.pageControl.CntCombo;
import controller.railwayOperation.transaction.gatePassRequisition.GatePassRequisitionAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AssesmentAction extends CommonActionHandler{


	private static final long serialVersionUID = 1L;

	@PersistenceContext(unitName = "epis_per2")
	EntityManager em;

	IAssesmentSBeanGeneric objLocalRemote = null;
	ICounterPaymentSBeanGeneric objLocalRemote1 = null;
	private AssesmentHdrEBean bean;

	private ArrayList<CntCombo> privateFlagDesc;     
	private ArrayList<CntCombo> locoFlagDesc;  
	private ArrayList<CntCombo> cargoContFlagDesc;  
	private ArrayList<CntCombo> paymentModeDesc;

	

	private final String SHOW_PAGE = "Railway Operation.Transaction.Assessment.Show";
	private final String ADD_PAGE = "Railway Operation.Transaction.Assessment.Add";
	private final String EDIT_PAGE = "Railway Operation.Transaction.Assessment.Approve";
	private final String VIEW_PAGE = "Railway Operation.Transaction.Assessment.View";
//	private String sysdate = ModelUtil.dateTimeYYYYToString(new Date());
	private String sysdate = ModelUtil.dateYYYYToString(new Date());

	private String cleanCfsNo;

	public AssesmentAction() {
		super();
		objLocalRemote = getSBean();
		populateDropDown();
	}

	/*********************************************************************
	 *
	 * Method Name:			populateDropDown
	 * Date of Creation:		27-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		N/A
	 * Outputs:				java.lang.String
	 * Purpose:				Populates the drop down list
	 *
	 ********************************************************************/

	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		privateFlagDesc = new ArrayList<CntCombo>();
		//	    privateFlagDesc.add(new CntCombo("", "--Select--"));
		privateFlagDesc.add(new CntCombo("N", "Port"));
		privateFlagDesc.add(new CntCombo("Y", "Private"));


		locoFlagDesc = new ArrayList<CntCombo>();
		locoFlagDesc.add(new CntCombo("Y", "With Loco"));
		locoFlagDesc.add(new CntCombo("N", "Without Loco"));

		cargoContFlagDesc = new ArrayList<CntCombo>();
		//		cargoContFlagDesc.add(new CntCombo("", "--Select--"));
		cargoContFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoContFlagDesc.add(new CntCombo("T", "Container"));
		
		paymentModeDesc = new ArrayList<CntCombo>();
		paymentModeDesc.add(new CntCombo("E", "EDI"));
		paymentModeDesc.add(new CntCombo("P", "PCS"));
		paymentModeDesc.add(new CntCombo("S", "DD/Cheque"));
		
		return null;
	}

	/*********************************************************************
	 * Method Name:			getSBean
	 * Date of Creation:		04-MAY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		N/A
	 * Outputs:				model.railwayOperation.transaction.assesment.IAssesmentSBeanGeneric
	 * Purpose:				To get the instance of the session bean
	 *
	 ********************************************************************/

	private IAssesmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AssesmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAssesmentSBeanGeneric)obj;
	}
	private ICounterPaymentSBeanGeneric getS1Bean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CounterPaymentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICounterPaymentSBeanGeneric)obj;
	}
	/*********************************************************************
	 *
	 * Method Name:			show
	 * Date of Creation:		24-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				Show records in show page
	 *
	 ********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Assesment.Show");
		return "show";
	}

	/*********************************************************************
	 *
	 * Method Name:			filteredShow
	 * Date of Creation:		24-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				Filtered Show records in show page
	 *
	 ********************************************************************/

	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String asst_bill_no = request.getParameter("asst_bill_no_rs");
		String cfs_no = request.getParameter("cfs_no_rs");
		String cfs_date_s = request.getParameter("cfs_date_s_rs");
		String agent_cd = request.getParameter("agent_cd_rs");
		String grand_amt = request.getParameter("grand_amt_rs");
        String vessel_no =  request.getParameter("vessel_no_rs");
        String vessel_name =  request.getParameter("vessel_name_rs");
        String agent =  request.getParameter("agent_rs");
		if(asst_bill_no == null)
		{
			asst_bill_no = "";
		}
		if(cfs_no == null)
		{
			cfs_no = "";
		}
		if(cfs_date_s == null)
		{
			cfs_date_s = "";
		}
		if(agent_cd == null)
		{
			agent_cd = "";
		}
		if(grand_amt == null)
		{
			grand_amt = "";
		}
		if(vessel_no == null)
		{
			vessel_no = "";
		}
		if(vessel_name == null)
		{
			vessel_name = "";
		}
		if(agent == null)
		{
			agent = "";
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				asst_bill_no,
				cfs_no,
				cfs_date_s,
				agent_cd,
				grand_amt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),
				vessel_no,
				vessel_name,
				agent
		};

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AssesmentHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Assesment.Show");
		return "show"; // Forward name
	}

	/*********************************************************************
	 *
	 * Method Name:			add
	 * Date of Creation:		20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the add page.
	 *
	 ********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
	    ControllerUtil.setPageName(request, ADD_PAGE);
		return ControllerUtil.multiEntrySetForward(request,"add"); // M.E. ************************
	}


	/*********************************************************************
	 *
	 * Method Name:			addSave
	 * Date of Creation:		14-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				Object
	 * Purpose:				To add a record in DataBase.
	 *
	 ********************************************************************/
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((AssesmentAction)actn).getBean();
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone_id= sesInfo.getUserInfo().getSelectedZoneID();	
		
		bean.setZone_id(zone_id);
		
        String cfs_no = bean.getCfs_no();
		Object ret = null;
		ret = objLocalRemote.add(bean);
	
		//if(retnString.equals("S:"))
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Assessment is done Successfully. Generated CFS Number is <br> <table><tr><td><b><font size=\"2\" color=\"blue\">"+((Object[]) ret)[1]+"</td></tr></table></font></b>");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		((AssesmentAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE);
		return show(request,response,actn);
	//	return "add";
		
	}

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	 *
	 * Method Name:			formValidate
	 * Date of Creation:		08-MAY-2012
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
		System.out.println("Testing-2-vTask-"+vTask);
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, ADD_PAGE);
			return validateAddEdit(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userName= sesInfo.getUserInfo().getUser_id();
		String strPK = (String) request.getParameter("pk");
		
		if (actn != null)
		{
			bean = ((AssesmentAction) actn).getBean();
		}	
		AssesmentHdrEBean ret = (AssesmentHdrEBean) objLocalRemote.getByPK(strPK);

		if (actn != null)
		{
			((AssesmentAction) actn).setBean(ret);			
		}	
		
		AssesmentHdrEBean oldBean = (AssesmentHdrEBean) objLocalRemote.getByPK(bean.getAsst_bill_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		// Cargo Details
		bean.setModified_by(userName);
		bean.setModified_on(new Date());
		
		Object ret1 = objLocalRemote.edit(bean);
		
		if (((String[])ret1)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Approved Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret1)[1]);
		}
		
		return show(request, response, actn);
	}
	
//	@SuppressWarnings("unchecked")
//	public String editSave1(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
//	{
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String userName= sesInfo.getUserInfo().getUser_name();
//		System.out.println("Testing-2-editSave-action");
//		if (actn != null) {
//			bean = ((AssesmentAction) actn).getBean();
//		}
//		
//		String[] pk = {bean.getAsst_bill_no()};
//		AssesmentHdrEBean oldBean = (AssesmentHdrEBean) objLocalRemote.getByPK(pk);
//		
//		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
//		
//		bean.setModified_by(userName);
//		bean.setModified_on(new Date());
//		
//		Object ret = objLocalRemote.edit(bean);
//		
//		if (((String[])ret)[0].equals("success")) {
//			ControllerUtil.setPageSuccessMessage(request,"Aproved Successfully ");
//		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
//		}
//		
//		ControllerUtil.setPageName(request, SHOW_PAGE);
//		
//		return show(request,response,actn);
//	}

	/*********************************************************************
	 *
	 * Method Name:			validateAddEdit
	 * Date of Creation:		26-JUL-2011
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				Object
	 * Purpose:				To validate the input forms 
	 *
	 ********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean = ((AssesmentAction) actn).getBean();

		}
	// Vessel Number validation is commented  on 11-June-2013	
	/*	 if(bean.getVessel_no()==null || bean.getVessel_no().length()<=0)
		 {
			 addFieldError("bean.vessel_no", "Vessel is required");
				found = true; 
		 }*/
   
		 if(bean.getAgent_cd()==null || bean.getAgent_cd().length()<=0)
		 {
			 addFieldError("bean.agent_cd", "Agent is required");
				found = true; 
		 }

		if(bean.getCfs_date_s()==null || bean.getCfs_date_s().length()<=0)
		{
			addFieldError("bean.cfs_date_s", "CFS Date is required");
			found = true;
		}
		
		if(bean.getCargo_cont_flag() == null || bean.getCargo_cont_flag().equalsIgnoreCase("C"))
		{
			if(bean.getCargo_cd() == null || bean.getCargo_cd().length()<=0)
			{
				addFieldError("bean.cargo_cd", "Cargo is required");
				found = true;
			}
			if(bean.getCargo_qty()==null || bean.getCargo_qty().length()<=0)
			{
				addFieldError("bean.cargo_qty", "Cargo Quantity is required");
				found = true;
			}
		}
		if(bean.getCargo_cont_flag() ==null || bean.getCargo_cont_flag().equalsIgnoreCase("T"))
		{
			if(bean.getNo_empty_20()==null )
			{
				addFieldError("no_empty_20", "Container is required");
				found = true;
			}
		}
		
		
		if (found)
		{
			System.out.println("Testing-1-pageName-"+pageName);
			if(pageName.equals("add")) {
				ControllerUtil.setPageName(request, ADD_PAGE);
			} else if(pageName.equals("edit")) {
				ControllerUtil.setPageName(request, EDIT_PAGE);
				try {
					this.editSave(request, response, actn);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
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
	 * Method Name:			lookupAgent
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	public String lookUpAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId = sesInfo.getUserInfo().getLogin_id();
		String userType = sesInfo.getUserInfo().getAgent_cd() != null ? "Y" : "N";
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent(userId,userType);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookUPAgent(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	 {
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId = sesInfo.getUserInfo().getLogin_id();
		String userType = sesInfo.getUserInfo().getAgent_cd() != null ? "Y" : "N";
		String[] params = new String[4];
	    params[0] = "agent";
	    params[1] = request.getParameter("term") + "%";
	    if(userType == "Y") {
	    	params[2] = "userId";
		    params[3] = userId;	
	    }
//		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPAgent(new String[]{"agent",request.getParameter("term")+"%"}));
		ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUPAgent(params, userType));
		return "ajaxReturn";
	
	}

	/*********************************************************************
	 *
	 * Method Name:			LocoRequisitionEBean
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	public String lookUpIndNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("unused")
		String paramLists = (String) request.getParameter("paramLists");

		ArrayList ret = (ArrayList) objLocalRemote.lookUpIndNo(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocoRequisitionEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 *
	 * Method Name:			lookUpVessel
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	public String lookUpVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone_id= sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVessel(zone_id);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookUPVessel(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
			{
				SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				String zone_id= sesInfo.getUserInfo().getSelectedZoneID();
				ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPVessel(new String[]{"vessel_name",request.getParameter("term")+"%","zoneid",zone_id}));
				return "ajaxReturn";
			}

	/*********************************************************************
	 *
	 * Method Name:			lookUpCargo
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	public String lookUpCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ArrayList ret = (ArrayList) objLocalRemote.lookUpCargo();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	public String lookUPCargo(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	{

		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPCargo(new String[]{"cargo",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}

  

	/*********************************************************************
	 *
	 * Method Name:			ajaxCall
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				Get records through ajax call
	 *
	 ********************************************************************/

	public Object ajaxCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		String private_flag=request.getParameter("private_flag");
		String loco_flag=request.getParameter("loco_flag");
		String cargo_cont_flag=request.getParameter("cargo_cont_flag");
		String cargo_cd=request.getParameter("cargo_cd");
		String cargo_qty=request.getParameter("cargo_qty");
		String no_loaded_20=request.getParameter("no_loaded_20");
		String no_loaded_above_20=request.getParameter("no_loaded_above_20");
		String no_empty_20=request.getParameter("no_empty_20");
		String no_empty_above_20=request.getParameter("no_empty_above_20");
		String agent_cd=request.getParameter("agent_cd");
	//	String penalty_per=request.getParameter("per_penalty");
		String penalty_amt=request.getParameter("penalty_amt");
		String service_date_s=request.getParameter("service_date_s");
		String cfs_date_s=request.getParameter("cfs_date_s");
		
				
		

		if(private_flag == null)
			private_flag = "";
		if(loco_flag == null)
			loco_flag = "";
		if(cargo_cont_flag == null)
			cargo_cont_flag = "";
	//	if(cargo_cd == null)
	//		cargo_cd = "";
		if(cargo_qty == null)
			cargo_qty = "";
		if(no_loaded_20 == null)
			no_loaded_20 = "";
		if(no_loaded_above_20 == null)
			no_loaded_above_20 = "";
		if(no_empty_20 == null)
			no_empty_20 = "";
		if(no_empty_above_20 == null)
			no_empty_above_20 = "";
		if(agent_cd == null)
			agent_cd = "";
		if(service_date_s == null)
			service_date_s = "";
		if(cfs_date_s == null)
			cfs_date_s = "";

		//DecimalFormat df = new DecimalFormat("#########.##");
		
		DecimalFormat df = new DecimalFormat("#0.00");

		/*	float total_value = (float) 0.0;
		float service_tax = (float) 0.0;
		float TDS = (float) 0.0;
		float penalty = (float) 0.0;
		float grand_Value = (float) 0.0;*/

		//if(private_flag.equals("Y"))cargo_cont_flag="C";

		System.out.println("objLocalRemote.populateTotalValue"
				+"private_flag"+private_flag+", "
				+"loco_flag"+loco_flag+", "
				+"cargo_cont_flag"+cargo_cont_flag+", "
				+"cargo_cd"+cargo_cd+", "
				+"cargo_qty"+cargo_qty+", "
				+"no_loaded_20"+no_loaded_20+", "
				+"no_loaded_above_20"+no_loaded_above_20+", "
				+"no_empty_above_20"+no_empty_above_20+", "
				+"agent_cd"+agent_cd+", "
				+"CFS_DATE"+cfs_date_s+",-----"
				+"SERVICE_DATE"+service_date_s+",-----"
				);

		if(private_flag.equalsIgnoreCase("Y")){cargo_cont_flag = "C";}
		ArrayList result= (ArrayList) objLocalRemote.populateTotalValue(private_flag,loco_flag,cargo_cont_flag,cargo_cd,cargo_qty,no_loaded_20,no_loaded_above_20,no_empty_20,no_empty_above_20,agent_cd,service_date_s,cfs_date_s);
		Object[] ob=(Object[])result.get(0);
		String sorvalue = (String)result.get(1);
		
		System.out.println("The SOR value is --->"+sorvalue);

		//String returnData= "111|||222|||333";
		String returnData="";
		String totalValue = null;
		String serviceTax = null;
		String tds = null;
		String penaltyAmount = null;
		String grandValue = null;
		String grandAmtWithPenaltyAmt = null;
		if(ob[0]!=null)
		{
			totalValue = ob[0].toString();
			serviceTax = ob[1].toString();
			tds = ob[2].toString();
			penaltyAmount = ob[3].toString();
			grandValue = ob[4].toString();
			
			float total_value = Float.parseFloat(totalValue);
			float service_tax = Float.parseFloat(serviceTax);
			float TDS = Float.parseFloat(tds);
			float penalty = Float.parseFloat(penaltyAmount);
			float grand_Value = Float.parseFloat(grandValue);
			float grandAmtWithPenaltyAmt_Value = penalty + grand_Value ;


			if(totalValue.length() == 0 || totalValue == null)
				total_value = (float) 0.00;

		//	if(penalty_per.length() == 0 || penalty_per == null)
		//		penalty_per = "0.0";

		//	penalty = (total_value * Float.parseFloat(penalty_per))/100;
		//	grand_Value = grand_Value + penalty;
			returnData= df.format(total_value) + "|||" + df.format(service_tax) + "|||" + df.format(TDS) + "|||" + df.format(penalty) + "|||" + df.format(grand_Value)+ "|||" +df.format(grandAmtWithPenaltyAmt_Value)+ "|||" +sorvalue;
		}

		ControllerUtil.setAjaxReturnData(request,response,returnData);
		return "ajaxReturn";
	}

	/*********************************************************************
	 *
	 * Method Name:			edit
	 * Date of Creation:		25-JUN-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the edit page.
	 *
	 ********************************************************************/

	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		String strPK = (String) request.getParameter("pk");
		AssesmentHdrEBean ret = (AssesmentHdrEBean) objLocalRemote.getByPK(strPK);

		if (actn != null)
		{
			((AssesmentAction) actn).setBean(ret);			
		}	
		String key = ret.getAsst_bill_no();
		if(key != null) {
			key = key.replace("-", "").replace("/", "");
		} else {
			key = "";
		}
		setCleanCfsNo(key);
		if(ret.getUploadDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getUploadDoc(),
											ret.getUpload(),
											key,request);
		}
		else
		{
			ret.setUploadDoc_msg("No File Found");
		}

		ControllerUtil.setPageName(request, EDIT_PAGE);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}

	//Getter & Setter Methods (starts)
	public IAssesmentSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IAssesmentSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public AssesmentHdrEBean getBean() {
		return bean;
	}

	public void setBean(AssesmentHdrEBean bean) {
		this.bean = bean;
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

	public ArrayList<CntCombo> getCargoContFlagDesc() {
		return cargoContFlagDesc;
	}

	public void setCargoContFlagDesc(ArrayList<CntCombo> cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}
	
	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	//Getter & Setter Methods (ends)
	
	public String getSysdate() {
		return sysdate;
	}

	public void setSysdate(String sysdate) {
		this.sysdate = sysdate;
	}
	
	public String getCleanCfsNo() {
	    return cleanCfsNo;
	}

	public void setCleanCfsNo(String cleanCfsNo) {
	    this.cleanCfsNo = cleanCfsNo;
	}
}
