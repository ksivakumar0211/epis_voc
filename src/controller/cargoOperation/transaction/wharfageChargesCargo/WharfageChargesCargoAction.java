package controller.cargoOperation.transaction.wharfageChargesCargo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.cargoOperation.transaction.depositAccount.DepositAccountEBean;
import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.cargoOperation.transaction.wharfageChargesCargo.IWharfageChargesCargoSBeanGeneric;
import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.portOperation.master.exemption.ExemptionEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortVesselInfoViewEBean;
import model.view.WharfageChargesReqcacViewEBean;
import controller.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class WharfageChargesCargoAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	IWharfageChargesCargoSBeanGeneric objLocalRemote = null;
	private WharfageChargesCargoEBean bean;
	
	private static final String  ADD_PAGE_NAME="Cargo Operation.Transaction.Wharfage Charges.Add";
//	private static final String EDIT_PAGE_NAME="Cargo Operation.Transaction.Wharfage Charges.Edit";
	private static final String VIEW_PAGE_NAME="Cargo Operation.Transaction.Wharfage Charges.View";
	private static final String SHOW_PAGE_NAME="Cargo Operation.Transaction.Wharfage Charges.Show";	
	
	private ArrayList<CntCombo> cargoContainerTypeList;
	private ArrayList<CntCombo> applicationTypeDesc;
	private ArrayList<CntCombo> hazardousCargoDesc;
	private ArrayList<CntCombo> cargoCategoryDesc;
	private ArrayList<CntCombo> shipStoreList;
	private ArrayList<CntCombo> vesselInDistressList;
	private ArrayList<CntCombo> tradeTypeDesc;
	private ArrayList<CntCombo> deliveryOrderList;
	private String cleanDocNo;
	private String boeleodValue;
	
	public WharfageChargesCargoAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		cargoContainerTypeList = new ArrayList<CntCombo>();
		applicationTypeDesc = new ArrayList<CntCombo>();
		hazardousCargoDesc = new ArrayList<CntCombo>();
		cargoCategoryDesc = new ArrayList<CntCombo>();
		shipStoreList = new ArrayList<CntCombo>();
		vesselInDistressList = new ArrayList<CntCombo>();
		tradeTypeDesc = new ArrayList<CntCombo>();
		deliveryOrderList = new ArrayList<CntCombo>();
		
		
		
		cargoContainerTypeList.add(new CntCombo("CON", "Cargo"));
		cargoContainerTypeList.add(new CntCombo("CNT", "Container")); 
		
		applicationTypeDesc.add(new CntCombo("I", "Import"));
		applicationTypeDesc.add(new CntCombo("E", "Export")); 
		applicationTypeDesc.add(new CntCombo("T", "Transhipment")); 
		
		hazardousCargoDesc.add(new CntCombo("N", "No")); 
		hazardousCargoDesc.add(new CntCombo("Y", "Yes"));
		
		cargoCategoryDesc.add(new CntCombo("D", "Dry Bulk"));
		cargoCategoryDesc.add(new CntCombo("B", "Break Bulk")); 
		cargoCategoryDesc.add(new CntCombo("L", "Liquid Bulk"));
		
		shipStoreList.add(new CntCombo("N", "No")); 
		shipStoreList.add(new CntCombo("Y", "Yes"));
		
		vesselInDistressList.add(new CntCombo("N", "No")); 
		vesselInDistressList.add(new CntCombo("Y", "Yes"));
		
		tradeTypeDesc.add(new CntCombo("F", "Foreign"));
		tradeTypeDesc.add(new CntCombo("C", "Coastal")); 
		
		deliveryOrderList.add(new CntCombo("P", "Produced"));
		deliveryOrderList.add(new CntCombo("N", "Not Produced")); 
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.cargoOperation.transaction.wharfageChargesCargo.IWharfageChargesCargoSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IWharfageChargesCargoSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WharfageChargesCargoSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWharfageChargesCargoSBeanGeneric) obj;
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
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("calculateAmount")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		return null;
	}
	
	

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String vTask = (String) request.getParameter("task");
		if (actn != null) {
			bean = ((WharfageChargesCargoAction) actn).getBean();
		}
		String chkFldErrMsg="";
		
		/******************************
		 * Cargo Type : Conventional
		 ******************************/
		
		if (bean.getCargo_cont_type().equals("CON")) 
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getReqcoc_document_number(),"REQCAC Document No", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.reqcoc_document_number", chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFob_cif(),"FOB/CIF", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.fob_cif", chkFldErrMsg);
				found = true;
			}
		}
		
		/**************************
		 * Cargo Type : Container
		 **************************/
		if (bean.getCargo_cont_type().equals("CNT")) 
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no_cont(),"Vessel No", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.vessel_no_cont", chkFldErrMsg);
				found = true;
			}
			
			if (bean.getApplication_type_cont().equals("I") || bean.getApplication_type_cont().equals("T")) {
				chkFldErrMsg = ValidateUtil.chkFld(bean.getLine_no_cont(),
						"Line No", "PI#4");
				if (chkFldErrMsg != null) {
					addFieldError("bean.line_no_cont", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getApplication_type_cont().equals("I") || bean.getApplication_type_cont().equals("T")) {
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSub_line_no_cont(),
						"Sub Line No", "PI#4");
				if (chkFldErrMsg != null) {
					addFieldError("bean.sub_line_no_cont", chkFldErrMsg);
					found = true;
				}
			}
			if (bean.getApplication_type_cont().equals("I") || bean.getApplication_type_cont().equals("T")) {
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no_cont(),
						"IGM No", "PI#7");
				if (chkFldErrMsg != null) {
					addFieldError("bean.igm_no_cont", chkFldErrMsg);
					found = true;
				}

			}
			if (bean.getApplication_type_cont().equals("I") || bean.getApplication_type_cont().equals("T")) {
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_date_cont(),
						"IGM Date", "D$LCD", null, null);
				if (chkFldErrMsg != null) {
					addFieldError("bean.igm_date_cont_s", chkFldErrMsg);
					found = true;
				}
			}
			
			if (bean.getApplication_type_cont().equals("E")) {
				chkFldErrMsg=ValidateUtil.chkFld(bean.getSb_no_cont(), "Shipping Bill No", "PI#7");
				if (chkFldErrMsg != null) {
					addFieldError("bean.sb_no_cont",chkFldErrMsg);
					found = true;
				}
			}
			
			if (bean.getApplication_type_cont().equals("E")) {
				chkFldErrMsg=ValidateUtil.chkFld(bean.getSb_date_cont(), "Shipping Date", "DT$LCD",null,null);
				if (chkFldErrMsg != null) {
					addFieldError("bean.sb_date_cont_s",chkFldErrMsg);
					found = true;
				}
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getNo_of_e20ft(), "NO. of 20ft Empty Containers", "PI#10");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_e20ft",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getNo_of_l20ft(), "NO. of 20ft Loaded Containers", "PI#10");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_l20ft",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getNo_of_l40ft(), "NO. of 40ft Loaded Containers", "PI#10");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_l40ft",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getNo_of_e40ft(), "NO. of 40ft Empty Containers", "PI#10");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_e40ft",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCha_party_cont_name(),"Cargo Handling Agent", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.cha_party_cont_name", chkFldErrMsg);
				found = true;
			}
			
		}
		
		
		/*****************
		 * Common Portion
		 *****************/

		chkFldErrMsg = ValidateUtil.chkFld(bean.getBerth_location_type_description(),"GL Code Type", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.berth_location_type_description", chkFldErrMsg);
			found = true;
		}
		
//		chkFldErrMsg = ValidateUtil.chkFld(bean.getService_date(),"Service Date", "M",null,null);
//		if (chkFldErrMsg != null) {
//			addFieldError("bean.service_date_s", chkFldErrMsg);
//			found = true;
//		}
		
		if (bean.getCargo_cont_type().equals("CON")) 
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getConsignee_exporter_name(),"Consignee/Exporter Name", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.consignee_exporter_name", chkFldErrMsg);
				found = true;
			}
		}
		
		if (bean.getDeposit_flag().equals("Y")) 
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPaying_agent_name(),"Paying Agent", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.paying_agent_name", chkFldErrMsg);
				found = true;
			}
		}
		
		if(vTask.equals("addSave"))
		{
			if (bean.getDeposit_flag().equals("Y")) 
			{
				chkFldErrMsg = ValidateUtil.chkFld(
						bean.getTotal_payable_amount(), "Total Amount", "M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.total_payable_amount", chkFldErrMsg);
					found = true;
				} else {
					double totalAmount = 0;
					try {
						totalAmount = Double.parseDouble(bean
								.getTotal_payable_amount());
					} catch (NumberFormatException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					double balanceAmount = 0;
					try {
						balanceAmount = Double.parseDouble(bean
								.getDeposit_amount())
								- Double.parseDouble(bean.getExpence_amount());
					} catch (NumberFormatException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					if ((balanceAmount - totalAmount) < 0) {
						try {
							ControllerUtil.setPageErrorMessage(request,
									"Error:Not Enough Balance In Account");
							found = true;
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}
			}
		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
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
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		String filterString="BERTH";
		bean= new WharfageChargesCargoEBean();
		
		ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.lookUpLocationType(filterString);
		if(ret.get(0) != null)
		{
			PortAssessmentLocationTypeViewEBean locType=(PortAssessmentLocationTypeViewEBean) ret.get(0);
			bean.setBerth_location_type(locType.getShort_name());
			bean.setBerth_location_type_description(locType.getDescript());
		}
		
		
		
		return "add"; 
	}	

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((WharfageChargesCargoAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		// Calculation in save:Starts
		
		DecimalFormat df = new DecimalFormat("###############");
		Object vals = (Object) objLocalRemote.calculateAmount(bean);
		if (vals != null) 
		{
			String[] rates = (String[]) vals.toString().split("<P>");

			
			try {
				bean.setAssessed_amount(df.format(Double.parseDouble(rates[5].toString().trim())));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				bean.setService_tax(df.format(Double.parseDouble(rates[6].toString().trim())));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				bean.setPayable_amount(df.format(Double.parseDouble(rates[8].toString().trim())));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			// Penalty Calculation
			
			Date serviceDate=bean.getService_date();
			double penaltyAmount = 0;
			if (serviceDate != null) 
			{
// MANUAL PENALTY CALCULATION COMMENTED AS PER INSTRUCTION OF SUMAN DA: START	
//				Date sysDate = new Date();
//				
//				long diff = (sysDate.getTime() - serviceDate.getTime())
//						/ (1000 * 24 * 3600);
//				if (diff > 0) {
//					try {
//						penaltyAmount = (Double.parseDouble(rates[8].toString()
//								.trim()) * (16.25) * diff) / (365 * 100);
//					} catch (Exception e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//				}
// MANUAL PENALTY CALCULATION COMMENTED AS PER INSTRUCTION OF SUMAN DA: END
				Object penaltyObj = (Object) objLocalRemote.calculatePenaltyAmount(bean);	
				penaltyAmount=Double.parseDouble(penaltyObj.toString());
			}
				
				bean.setPenality_amt(df.format(penaltyAmount));
				double totalAmount=0;
				try {
					totalAmount = Double.parseDouble(rates[8].toString()
							.trim()) + penaltyAmount;
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				bean.setTotal_payable_amount(df.format(totalAmount));
		}
		// Calculation in save:Ends
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) 
		{
			String[] pks=((String[])ret)[1].split(",");
			String successMessage="Wharfage Charges Added Successfully. " +
									//" Assessment No - <b>"+pks[0]+"</b>" +
									" Import/Export Application No - <b>"+pks[1]+"</b>" +
									" Cfs No - <b>"+pks[2]+"</b>" ;
			
			
			ControllerUtil.setPageSuccessMessage(request,successMessage);
		} 
		else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			
		}
		
		((WharfageChargesCargoAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpREQCAC
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpREQCAC(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpREQCAC(new Object[]{params,zoneId});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WharfageChargesReqcacViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNo
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNumber(zoneId);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortVesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoHandlingAgent
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargoHandlingAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoHandlingAgent(params);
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
	* Method Name:			lookUpLocationType
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpLocationType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLocationType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentLocationTypeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpConsignee
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpConsignee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpConsignee(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ConsigneeExporterMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			calculateAmount
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show Calculated Value
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String calculateAmount(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		String strPK = (String) request.getParameter("pk");
//		
//		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		if (actn != null) {
			bean = ((WharfageChargesCargoAction) actn).getBean();
		}
		bean.setTrade_type_conv_desc(bean.getTrade_type_conv());
		bean.setTrade_type_cont_desc(bean.getTrade_type_cont());
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		DecimalFormat df = new DecimalFormat("###############");
		Object ret = (Object) objLocalRemote.calculateAmount(bean);
		if (ret != null) 
		{
			String[] rates = (String[]) ret.toString().split("<P>");
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("<font size=\"3\" face=\"verdana\">Assessed Amount is :</font>");
//			al.add("");
//			al.add("<font size=\"2\" face=\"verdana\"><b>" + rates[1]
//					+ "</b></font>");
//			al.add("<font size=\"2\" face=\"verdana\"><b>" + rates[2]
//					+ "</b></font>");
//			al.add("<font size=\"2\" face=\"verdana\"><b>" + rates[3]
//					+ "</b></font>");
//			al.add("<font size=\"2\" face=\"verdana\"><b>" + rates[4]
//					+ "</b></font>");
//			ControllerUtil.setPopupMessage(request, response, al,
//					ControllerUtil.POPUP_MESSAGE_INFO_LEFT_ALIGN);
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			
			
			
			if(bean.getApplication_type_desc().equals("T")){
				bean.setAssessed_amount(df.format(0));
				bean.setService_tax(df.format(0));	
				bean.setPayable_amount(df.format(0));
				bean.setPenality_amt(df.format(0));
				bean.setTotal_payable_amount(df.format(0));	
			}
			else{
				bean.setAssessed_amount(df.format(Double.parseDouble(rates[5].toString().trim())));
				bean.setService_tax(df.format(Double.parseDouble(rates[6].toString().trim())));
				bean.setPayable_amount(df.format(Double.parseDouble(rates[8].toString().trim())));
				
				
				// Penalty Calculation
				Date serviceDate=bean.getService_date();
				double penaltyAmount = 0;
				if (serviceDate != null) 
				{	
				// MANUAL PENALTY CALCULATION COMMENTED AS PER INSTRUCTION OF SUMAN DA: START				
				//				Date sysDate = new Date();
				//				
				//				long diff = (sysDate.getTime() - serviceDate.getTime())
				//						/ (1000 * 24 * 3600);
				//				if (diff > 0) {
				//					penaltyAmount = (Double.parseDouble(rates[8].toString()
				//							.trim()) * (16.25) * diff) / (365 * 100);
				//				}
				// MANUAL PENALTY CALCULATION COMMENTED AS PER INSTRUCTION OF SUMAN DA: START
					
					
					Object penaltyObj = (Object) objLocalRemote.calculatePenaltyAmount(bean);	
					penaltyAmount=Double.parseDouble(penaltyObj.toString());
				}
					
					bean.setPenality_amt(df.format(penaltyAmount));
					double totalAmount = Double.parseDouble(rates[8].toString()
							.trim()) + penaltyAmount;
					bean.setTotal_payable_amount(df.format(totalAmount));
			}
			
			return "add";
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("<font size=\"3\" face=\"verdana\">Cannot Assess Amount</font>");
			ControllerUtil.setPopupMessage(request, response, al,ControllerUtil.POPUP_MESSAGE_INFO_LEFT_ALIGN);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return "add";
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String show(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; 
	}	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		Object value=ControllerUtil.getFieldValueFrmFilteredSearchMultiple("ref_cfs_no,ref_assessment_date_s,vessel_no,vessel_name,appl_no,cha_party_conv_name,consignee_exporter_name,cargo_description,quantity,total_amount,endorsement_no", request);		 
		
		
		// Inserting zone id in the parameter list
		String[] newValue=new String[((String[]) value).length+1];
		for(int i=0;i<newValue.length-1;i++)
		{
			newValue[i]=((String[]) value)[i];
		}
		newValue[newValue.length-1]=zoneId;
		System.out.println("Total Search Record---------->>>"+newValue.length);
		// For pagination purpose
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(newValue,request) );
		ControllerUtil.setPagination(ret, request);
//		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(newValue);
		System.out.println("ret---------->>>"+ret.size());
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,WharfageChargesCargoEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		String strPK = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		WharfageChargesCargoEBean ret = (WharfageChargesCargoEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((WharfageChargesCargoAction) actn).setBean(ret);
		
		//--------------------------------------------------------------------------------------------
		String key = ret.getReqcoc_document_number();
		if(key != null) {
			key = key.replace("-", "").replace("/", "");
		} else {
			key = "";
		}
		setCleanDocNo(key);
		if(ret.getIgmsbdDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getIgmsbdDoc(),
											ret.getIgmsbd(),
											key,request);
		}
		else
		{
			ret.setIgmsbdDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(ret.getBoeleodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getBoeleodDoc(),
											ret.getBoeleod(),
											key,request);
		}
		else
		{
			ret.setBoeleodDoc_msg("No File Found");
		}
		
		//--------------------------------------------------------------------------------------------		
		if(ret.getInvodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getInvodDoc(),
											ret.getInvod(),
											key,request);
		}
		else
		{
			ret.setInvodDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(ret.getPldDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getPldDoc(),
											ret.getPld(),
											key,request);
		}
		else
		{
			ret.setPldDoc_msg("No File Found");
		}
		//--------------------------------------------------------------------------------------------		
		if(ret.getAodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getAodDoc(),
											ret.getAod(),
											key,request);
		}
		else
		{
			ret.setAodDoc_msg("No File Found");
		}
		
		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPort
	* Date of Creation:		09-MAR-2013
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
	* Method Name:			lookUpPort
	* Date of Creation:		09-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpExemption(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPort(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ExemptionEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPort
	* Date of Creation:		09-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpPayingParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPayingParty(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, DepositAccountEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	
	public String getSpecificBerth(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		String cargoCode=request.getParameter("cargoCode");
		if(cargoCode==null)
			cargoCode="";
//		if (actn != null) {
//			bean = ((WharfageChargesCargoAction) actn).getBean();
//			if (bean != null) {
//				cargoCode = bean.getCargo_code();
//			}
//		}
		
		
		String oilJettyCodes="CRG/00038,CRG/00039,CRG/00040,CRG/00041,CRG/00042,CRG/00048,CRG/00049";
		String coalJettyCodes="CRG/00071";
		
		String filterString="BERTH";
	
		if(oilJettyCodes.indexOf(cargoCode) != -1)
			filterString="OIL JETTY";
		
		if(coalJettyCodes.indexOf(cargoCode) != -1)
			filterString="COAL JETTY";
		
		if(cargoCode.equals(""))
			filterString="BERTH";
		
		if (!filterString.equals("")) 
		{
			ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.lookUpLocationType(filterString);
			if (ret.get(0) != null) {
				PortAssessmentLocationTypeViewEBean locType = (PortAssessmentLocationTypeViewEBean) ret
						.get(0);

				String data = locType.getShort_name() + "|||"
						+ locType.getDescript();
				ControllerUtil.setAjaxReturnData(request, response, data);
				return "ajaxReturn";
			}
		}
		ControllerUtil.setAjaxReturnData(request, response, "|||");
		return "ajaxReturn";
	}	
	
	
	/*********************************************************************
	*
	* Method Name:			reportGenerate
	* Date of Creation:		14-DECEMBER-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String reportGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String[] pk = strPKs.split(",");
		request.getSession().setAttribute("PARAM", pk[2]);
		return "report";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupFromPort
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupAutoFromPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoPort(new String[]{"port_nm","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	public String lookupAutoREQCAC(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		String result = objLocalRemote.lookupAutoREQCAC(new String[]{"reqcoc_document_number","%"+request.getParameter("term")+"%","zoneId",zoneId});
		ControllerUtil.setAjaxReturnData(request,response, result);
		return "ajaxReturn";
	}
	
	public String lookupDocReq(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
	    try {
	        String reqcoc_document_number = request.getParameter("reqcoc_document_number");
	        System.out.println("DEBUG: lookupDocReq called for: " + reqcoc_document_number);
	        
	        if (reqcoc_document_number == null || reqcoc_document_number.trim().isEmpty()) {
	            ControllerUtil.setAjaxReturnData(request, response, "ERROR: Request number is required");
	            return "ajaxReturn";
	        }
	        
	        // Fetch data from database
	        WharfageChargesCargoEBean oldBean = (WharfageChargesCargoEBean) objLocalRemote.lookupDocReq(reqcoc_document_number);
	        
	        if (oldBean != null) {
	            System.out.println("DEBUG: Document fields from database:");
	            System.out.println("  Igmsbd: " + oldBean.getIgmsbd());
	            System.out.println("  Boeleod: " + oldBean.getBoeleod());
	            System.out.println("  Invod: " + oldBean.getInvod());
	            System.out.println("  Pld: " + oldBean.getPld());
	            System.out.println("  Aod: " + oldBean.getAod());
	            
	            // Debug document data
	            System.out.println("DEBUG: Document data check:");
	            System.out.println("  IgmsbdDoc: " + (oldBean.getIgmsbdDoc() != null ? "Present (" + oldBean.getIgmsbdDoc().length() + " bytes)" : "NULL"));
	            System.out.println("  BoeleodDoc: " + (oldBean.getBoeleodDoc() != null ? "Present (" + oldBean.getBoeleodDoc().length() + " bytes)" : "NULL"));
	            System.out.println("  InvodDoc: " + (oldBean.getInvodDoc() != null ? "Present (" + oldBean.getInvodDoc().length() + " bytes)" : "NULL"));
	            System.out.println("  PldDoc: " + (oldBean.getPldDoc() != null ? "Present (" + oldBean.getPldDoc().length() + " bytes)" : "NULL"));
	            System.out.println("  AodDoc: " + (oldBean.getAodDoc() != null ? "Present (" + oldBean.getAodDoc().length() + " bytes)" : "NULL"));
	            
	            // IMPORTANT: Always use the bean from the action context
	            // The JSP will access this bean
	            if (actn != null) {
	                // Get the bean that's already in the value stack
	                bean = ((WharfageChargesCargoAction) actn).getBean();
	                
	                // If bean is null (shouldn't happen if add() method initializes it)
	                if (bean == null) {
	                    bean = new WharfageChargesCargoEBean();
	                    ((WharfageChargesCargoAction) actn).setBean(bean);
	                    System.out.println("DEBUG: Had to create new bean in lookupDocReq");
	                }
	                
	                // Set document fields
	                bean.setIgmsbd(oldBean.getIgmsbd());
	                bean.setBoeleod(oldBean.getBoeleod());
	                bean.setInvod(oldBean.getInvod());
	                bean.setPld(oldBean.getPld());
	                bean.setAod(oldBean.getAod());
	                
	                bean.setIgmsbdDoc(oldBean.getIgmsbdDoc());
	                bean.setBoeleodDoc(oldBean.getBoeleodDoc());
	                bean.setInvodDoc(oldBean.getInvodDoc());
	                bean.setPldDoc(oldBean.getPldDoc());
	                bean.setAodDoc(oldBean.getAodDoc());
	                
	                System.out.println("DEBUG: After setting bean values:");
	                System.out.println("  bean.Igmsbd: " + bean.getIgmsbd());
	                System.out.println("  bean.Boeleod: " + bean.getBoeleod());
	                System.out.println("  bean.Invod: " + bean.getInvod());
	                System.out.println("  bean.Pld: " + bean.getPld());
	                System.out.println("  bean.Aod: " + bean.getAod());
	                
	                String cleanDocNo = reqcoc_document_number.replace("/", "").replace("-", "");
	                setCleanDocNo(cleanDocNo);
	                
	                System.out.println("DEBUG: Set cleanDocNo: " + cleanDocNo);
	                
	                // Setup file downloads
	                String key = cleanDocNo;
	                setupDocumentFiles(bean, key, request);
	                
	            } else {
	                System.out.println("DEBUG: actn is null, cannot update bean");
	            }
	            
	        } else {
	            System.out.println("DEBUG: No data found for request number");
	        }
	        
	        ControllerUtil.setAjaxReturnData(request, response, "SUCCESS");
	        return "ajaxReturn";
	        
	    } catch (Exception e) {
	        System.err.println("ERROR in lookupDocReq: " + e.getMessage());
	        e.printStackTrace();
	        ControllerUtil.setAjaxReturnData(request, response, "ERROR: " + e.getMessage());
	        return "ajaxReturn";
	    }
	}
	
	private void setupDocumentFiles(WharfageChargesCargoEBean bean, String key, HttpServletRequest request) {
	    System.out.println("DEBUG: Setting up document files with key: " + key);
	    
	    // Setup file downloads
	    if (bean.getIgmsbdDoc() != null && bean.getIgmsbd() != null) {
	        System.out.println("Setting up Igmsbd file: " + bean.getIgmsbd());
	        ControllerUtil.setFileToDownload(bean.getIgmsbdDoc(), bean.getIgmsbd(), key, request);
	    } else {
	        System.out.println("Igmsbd file not available. Doc: " + (bean.getIgmsbdDoc() != null) + 
	                          ", Name: " + bean.getIgmsbd());
	    }
	    
	    if (bean.getBoeleodDoc() != null && bean.getBoeleod() != null) {
	        System.out.println("Setting up Boeleod file: " + bean.getBoeleod());
	        ControllerUtil.setFileToDownload(bean.getBoeleodDoc(), bean.getBoeleod(), key, request);
	    } else {
	        System.out.println("Boeleod file not available. Doc: " + (bean.getBoeleodDoc() != null) + 
	                          ", Name: " + bean.getBoeleod());
	    }
	    
	    if (bean.getInvodDoc() != null && bean.getInvod() != null) {
	        System.out.println("Setting up Invod file: " + bean.getInvod());
	        ControllerUtil.setFileToDownload(bean.getInvodDoc(), bean.getInvod(), key, request);
	    } else {
	        System.out.println("Invod file not available. Doc: " + (bean.getInvodDoc() != null) + 
	                          ", Name: " + bean.getInvod());
	    }
	    
	    if (bean.getPldDoc() != null && bean.getPld() != null) {
	        System.out.println("Setting up Pld file: " + bean.getPld());
	        ControllerUtil.setFileToDownload(bean.getPldDoc(), bean.getPld(), key, request);
	    } else {
	        System.out.println("Pld file not available. Doc: " + (bean.getPldDoc() != null) + 
	                          ", Name: " + bean.getPld());
	    }
	    
	    if (bean.getAodDoc() != null && bean.getAod() != null) {
	        System.out.println("Setting up Aod file: " + bean.getAod());
	        ControllerUtil.setFileToDownload(bean.getAodDoc(), bean.getAod(), key, request);
	    } else {
	        System.out.println("Aod file not available. Doc: " + (bean.getAodDoc() != null) + 
	                          ", Name: " + bean.getAod());
	    }
	}
	
//	public String lookupDocReq(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
//	{
//	    try {
//	        String reqcoc_document_number = request.getParameter("reqcoc_document_number");
//	        System.out.println("DEBUG: lookupDocReq called for: " + reqcoc_document_number);
//	        
//	        if (reqcoc_document_number == null || reqcoc_document_number.trim().isEmpty()) {
//	            ControllerUtil.setAjaxReturnData(request, response, "ERROR: Request number is required");
//	            return "ajaxReturn";
//	        }
//	        
//	        // Fetch data from database
//	        WharfageChargesCargoEBean oldBean = (WharfageChargesCargoEBean) objLocalRemote.lookupDocReq(reqcoc_document_number);
//	        
//	        if (oldBean != null) {
//	            System.out.println("DEBUG: Document fields from database:");
//	            System.out.println("  Igmsbd: " + oldBean.getIgmsbd());
//	            System.out.println("  Boeleod: " + oldBean.getBoeleod());
//	            System.out.println("  Invod: " + oldBean.getInvod());
//	            System.out.println("  Pld: " + oldBean.getPld());
//	            System.out.println("  Aod: " + oldBean.getAod());
//	            
//	            // IMPORTANT: Always use the bean from the action context
//	            // The JSP will access this bean
//	            if (actn != null) {
//	                // Get the bean that's already in the value stack
//	                bean = ((WharfageChargesCargoAction) actn).getBean();
//	                
//	                // If bean is null (shouldn't happen if add() method initializes it)
//	                if (bean == null) {
//	                    bean = new WharfageChargesCargoEBean();
//	                    ((WharfageChargesCargoAction) actn).setBean(bean);
//	                    System.out.println("DEBUG: Had to create new bean in lookupDocReq");
//	                }
//	                
//	                // Set document fields
//	                bean.setIgmsbd(oldBean.getIgmsbd());
//	                bean.setBoeleod(oldBean.getBoeleod());
//	                bean.setInvod(oldBean.getInvod());
//	                bean.setPld(oldBean.getPld());
//	                bean.setAod(oldBean.getAod());
//	                
//	                bean.setIgmsbdDoc(oldBean.getIgmsbdDoc());
//	                bean.setBoeleodDoc(oldBean.getBoeleodDoc());
//	                bean.setInvodDoc(oldBean.getInvodDoc());
//	                bean.setPldDoc(oldBean.getPldDoc());
//	                bean.setAodDoc(oldBean.getAodDoc());
//	                String cleanDocNo = reqcoc_document_number.replace("/", "").replace("-", "");
//	                setCleanDocNo(cleanDocNo);
//	                
//	                System.out.println("DEBUG: Set cleanDocNo: " + cleanDocNo);
//	                
//	                // Setup file downloads
//	                String key = cleanDocNo;
//	                setupDocumentFiles(bean, key, request);
//	                
//	            } else {
//	                System.out.println("DEBUG: actn is null, cannot update bean");
//	            }
//	            
//	        } else {
//	            System.out.println("DEBUG: No data found for request number");
//	        }
//	        
//	        ControllerUtil.setAjaxReturnData(request, response, "SUCCESS");
//	        return "ajaxReturn";
//	        
//	    } catch (Exception e) {
//	        System.err.println("ERROR in lookupDocReq: " + e.getMessage());
//	        e.printStackTrace();
//	        ControllerUtil.setAjaxReturnData(request, response, "ERROR: " + e.getMessage());
//	        return "ajaxReturn";
//	    }
//	}

//	private void setupDocumentFiles(WharfageChargesCargoEBean oldBean, String key, HttpServletRequest request) {
//	    // Setup file downloads
//		System.out.println("Testing"+oldBean.getIgmsbdDoc() + bean.getIgmsbd());
//	    if (oldBean.getIgmsbdDoc() != null && bean.getIgmsbd() != null) {
//	    	System.out.println("Testing-1");
//	        ControllerUtil.setFileToDownload(oldBean.getIgmsbdDoc(), bean.getIgmsbd(), key, request);
//	    }
//	    System.out.println("Testing"+oldBean.getBoeleodDoc() + bean.getBoeleod());
//	    if (oldBean.getBoeleodDoc() != null && bean.getBoeleod() != null) {
//	    	System.out.println("Testing-2");
//	        ControllerUtil.setFileToDownload(oldBean.getBoeleodDoc(), bean.getBoeleod(), key, request);
//	    }
//	    System.out.println("Testing"+oldBean.getInvodDoc() + bean.getInvod());
//	    if (oldBean.getInvodDoc() != null && bean.getInvod() != null) {
//	    	System.out.println("Testing-3");
//	        ControllerUtil.setFileToDownload(oldBean.getInvodDoc(), bean.getInvod(), key, request);
//	    }
//	    System.out.println("Testing"+oldBean.getPldDoc() + bean.getPld());
//	    if (oldBean.getPldDoc() != null && bean.getPld() != null) {
//	    	System.out.println("Testing-4");
//	        ControllerUtil.setFileToDownload(oldBean.getPldDoc(), bean.getPld(), key, request);
//	    }
//	    System.out.println("Testing"+oldBean.getAodDoc() + bean.getAodDoc());
//	    if (oldBean.getAodDoc() != null && bean.getAod() != null) {
//	    	System.out.println("Testing-5");
//	        ControllerUtil.setFileToDownload(oldBean.getAodDoc(), bean.getAod(), key, request);
//	    }
//	}

//	private void clearDocumentFields() {
//	    bean.setIgmsbd(null);
//	    bean.setBoeleod(null);
//	    bean.setInvod(null);
//	    bean.setPld(null);
//	    bean.setAod(null);
//	}
	
	public String lookupAutoConsignee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoConsignee(new String[]{"port_nm","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	@SuppressWarnings("unchecked")
	public String lookUpRequestNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		request.setAttribute("AjaxData_NoPrint","Y");
		Map param=request.getParameterMap();
		Map p=new HashMap();
		p.putAll(param);
		p.put("zoneId", new String[]{zoneId});
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookUpRequestNo(p));
	}
	
	public void getSession(String zone_id) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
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
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	
	public WharfageChargesCargoEBean getBean() {
		return bean;
	}

	public void setBean(WharfageChargesCargoEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getCargoContainerTypeList() {
		return cargoContainerTypeList;
	}

	public void setCargoContainerTypeList(ArrayList<CntCombo> cargoContainerTypeList) {
		this.cargoContainerTypeList = cargoContainerTypeList;
	}

	public ArrayList<CntCombo> getApplicationTypeDesc() {
		return applicationTypeDesc;
	}

	public void setApplicationTypeDesc(ArrayList<CntCombo> applicationTypeDesc) {
		this.applicationTypeDesc = applicationTypeDesc;
	}

	public ArrayList<CntCombo> getHazardousCargoDesc() {
		return hazardousCargoDesc;
	}

	public void setHazardousCargoDesc(ArrayList<CntCombo> hazardousCargoDesc) {
		this.hazardousCargoDesc = hazardousCargoDesc;
	}

	public ArrayList<CntCombo> getCargoCategoryDesc() {
		return cargoCategoryDesc;
	}

	public void setCargoCategoryDesc(ArrayList<CntCombo> cargoCategoryDesc) {
		this.cargoCategoryDesc = cargoCategoryDesc;
	}

	public ArrayList<CntCombo> getShipStoreList() {
		return shipStoreList;
	}

	public void setShipStoreList(ArrayList<CntCombo> shipStoreList) {
		this.shipStoreList = shipStoreList;
	}

	public ArrayList<CntCombo> getVesselInDistressList() {
		return vesselInDistressList;
	}

	public void setVesselInDistressList(ArrayList<CntCombo> vesselInDistressList) {
		this.vesselInDistressList = vesselInDistressList;
	}

	public ArrayList<CntCombo> getTradeTypeDesc() {
		return tradeTypeDesc;
	}

	public void setTradeTypeDesc(ArrayList<CntCombo> tradeTypeDesc) {
		this.tradeTypeDesc = tradeTypeDesc;
	}

	public ArrayList<CntCombo> getDeliveryOrderList() {
		return deliveryOrderList;
	}

	public void setDeliveryOrderList(ArrayList<CntCombo> deliveryOrderList) {
		this.deliveryOrderList = deliveryOrderList;
	}
	
	public String lookupPortNm(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupPortNm(request.getParameterMap()));
		
//		ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupPortNm(null));
//		return "ajaxReturn";
	}

	public String getCleanDocNo() {
		return cleanDocNo;
	}

	public void setCleanDocNo(String cleanDocNo) {
		this.cleanDocNo = cleanDocNo;
	}

	public String getBoeleodValue() {
		return boeleodValue;
	}

	public void setBoeleodValue(String boeleodValue) {
		this.boeleodValue = boeleodValue;
	}

	
}
