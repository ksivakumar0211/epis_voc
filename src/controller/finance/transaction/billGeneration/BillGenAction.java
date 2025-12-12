package controller.finance.transaction.billGeneration;

import java.text.DecimalFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.agent.master.registration.AgentRegistrationEBean;
import model.finance.transaction.IEdiGenSBeanGeneric;
import model.finance.transaction.billGeneration.BillGenEBean;
import model.finance.transaction.billGeneration.BillRetrieveSTEBean;
import model.finance.transaction.billGeneration.IBillGenSBeanGeneric;
import model.portOperation.transaction.trafficIncentiveGeneration.TrafficIncentiveGenerationStEBean;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoEndorsementViewEBean;
import model.vessel.common.VesselInfoViewEBean;

import controller.common.pageControl.CntCombo;
import controller.finance.transaction.EdiGenAction;
import controller.portOperation.transaction.trafficIncentiveGeneration.TrafficIncentiveGenerationAction;
import controller.railwayOperation.transaction.assesment.AssesmentAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BillGenAction extends CommonActionHandler {
    
	private static final long serialVersionUID = 1L;
	
    IBillGenSBeanGeneric objLocalRemote = null;
	
	private BillGenEBean bean;
	
	private ArrayList<CntCombo> refAssessDdCashChqFlgDesc;
	private ArrayList<CntCombo> refActualDdCashChqFlgDesc;
	private ArrayList<CntCombo> refRefundDdCashChqFlgDesc;
	private ArrayList<CntCombo> referenceDdCashChqFlgDesc;
	private ArrayList<CntCombo> serviceListDesc;
	
	
	public BillGenAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {

		refAssessDdCashChqFlgDesc = new ArrayList<CntCombo>();
		refActualDdCashChqFlgDesc = new ArrayList<CntCombo>();
		refRefundDdCashChqFlgDesc = new ArrayList<CntCombo>();
		referenceDdCashChqFlgDesc = new ArrayList<CntCombo>();
		serviceListDesc			  = new ArrayList<CntCombo>();
		
		refAssessDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		refActualDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refActualDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refActualDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		refRefundDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		referenceDdCashChqFlgDesc.add(new CntCombo("P", "--Please Select--"));
		referenceDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		referenceDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		serviceListDesc.add(new CntCombo("P", "----------Please Select----------"));
		/*serviceListDesc.add(new CntCombo("ANE", "Anchorage Charges -- [ANE]"));
		serviceListDesc.add(new CntCombo("BHE", "Berth Hire Charges -- [BHE]"));*/
		serviceListDesc.add(new CntCombo("EQE", "Equipment Hire Charges -- [EQE]"));
		serviceListDesc.add(new CntCombo("ADE", "Ground Rent Advance -- [ADE]"));
		/*serviceListDesc.add(new CntCombo("LGE", "Lightening Charges -- [LGE]"));
		serviceListDesc.add(new CntCombo("POE", "Misc. Pilotage Charges -- [POE]"));*/
		serviceListDesc.add(new CntCombo("MSE", "Miscellaneous Charges -- [MSE]"));
		/*serviceListDesc.add(new CntCombo("PLE", "Pilotage Charges -- [PLE]"));
		serviceListDesc.add(new CntCombo("PDE", "Port Dues Charges -- [PDE]"));*/
		serviceListDesc.add(new CntCombo("RLE", "Railway Siding Charges -- [RLE]"));
		serviceListDesc.add(new CntCombo("TDE", "Transit Fee Charges -- [TDE]"));
		/*serviceListDesc.add(new CntCombo("TGE", "Tug Hire Charges -- [TGE]"));
		serviceListDesc.add(new CntCombo("WTE", "Water Supply Charges -- [WTE]"));*/
		serviceListDesc.add(new CntCombo("WME", "Weighment Charges -- [WME]"));
		serviceListDesc.add(new CntCombo("WRE", "Wharfage Charges -- [WRE]"));
		
		

		return null;
	}
	
	
	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.railwayOperation.transaction.counterPayment.ICounterPaymentSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IBillGenSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BillGenSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBillGenSBeanGeneric) obj;
	}
	
	 
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		return "show";
		
	}
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Edit
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		/*String strPK = (String) request.getParameter("pk");
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		CounterPaymentEBean counter = (CounterPaymentEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((BillGenAction) actn).setBean(counter);
		}*/
	
		return "edit";// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		23-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Edit
	*
	********************************************************************/
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		Object returnResultFromEDI = null;
		Object endWithGL = null;
		String paidOrNot = "";
		String finalParamString="";
		ArrayList rtnList = new ArrayList();
		
		if (actn != null)
			bean = ((BillGenAction)actn).getBean();
		
		String selectedEndorsementNumbers = bean.getSelected_endorsement_no();
		System.out.println("SELECTED ENDORSEMENT NUMBER :"+selectedEndorsementNumbers);
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		String zoneId = ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID();
		System.out.println("USER :"+user);
		
	   /*
	    * Code Part added for WRE Bill Generation
	    * ---    Start----
	    */
		
		
		
		if(bean.getCharges_type().equals("WRE"))
		{
			// paidOrNot = objLocalRemote.getPaymentStatusWRE(bean.getVessel_no(),bean.getAgent_code());
			 paidOrNot = "PAYMENT DONE";
		}
		else{
			 paidOrNot = objLocalRemote.getPaymentStatus(bean.getSelected_endorsement_no());
		}
		
		/*
		 *  ----- End ----------
		 */
		
		
//		String paidOrNot = objLocalRemote.getPaymentStatus(bean.getSelected_endorsement_no());
		if(paidOrNot.equals("Payment Pending"))
		{
			ControllerUtil.setPageErrorMessage(request, "Payment is Pending for this Endorsement. Bill Generation is not permitted");
			return "edit";
		}
		
		
		if(bean.getCharges_type().equals("WRE"))
		{
			finalParamString = objLocalRemote.getEndorsementWithGLForWRE(bean.getVessel_no(),bean.getAgent_code());
		}
		else{
			endWithGL = objLocalRemote.getEndorsementWithGL(bean.getAgent_code(),bean.getVessel_no(),bean.getCharges_type(),bean.getSelected_endorsement_no());
			rtnList = ((ArrayList)endWithGL) ;
			StringBuffer strBuf = new StringBuffer();
			
			for(int i=0;i<rtnList.size();i++)
			{
				strBuf.append(((Object[])rtnList.get(i))[1]);
				strBuf.append("|");
				strBuf.append(((Object[])rtnList.get(i))[4]);
				strBuf.append("|");
				strBuf.append(((Object[])rtnList.get(i))[15]);
				strBuf.append("|");
				strBuf.append(((Object[])rtnList.get(i))[2]);
				strBuf.append(",");
				
			}
			
			finalParamString = strBuf.toString();
			if(finalParamString.length()>0) finalParamString = finalParamString.substring(0,finalParamString.length()-1);
		}
		
		
	//	Object endWithGL = objLocalRemote.getEndorsementWithGL(bean.getAgent_code(),bean.getVessel_no(),bean.getCharges_type(),bean.getSelected_endorsement_no());
		
	//	ArrayList rtnList = new ArrayList();
		
		
	//	String finalParamString = strBuf.toString();
		
		
		
		System.out.println("Final String is "+finalParamString);
		
		
	//	Object param = new String[]{selectedEndorsementNumbers,user};
	//	Object ret =objLocalRemote.processAllBill(param);
		
			Object param = new String[]{finalParamString,user,zoneId};
			Object ret =objLocalRemote.processAllBill(param);
    
		
	  if (((Object[])ret)[0].equals("success"))
		{   
		   bean.setAgent_code("");
		   bean.setAgent_category("");
		   bean.setAgent_customer_name("");
		   bean.setVessel_no("");
		   bean.setVessel_name("");
		   
		    String returnmsg = "";
		    if((((Object[]) ret)[1] ==null || ((Object[]) ret)[1].equals(""))) {
		    	returnmsg = "Bill Generation Process Done Successfully.";
		    }
		    else{
		    	returnmsg = "Bill Generation Process Done Successfully .Informations are :<br>"+((Object[]) ret)[1];
		    }
			ControllerUtil.setPageSuccessMessage(request,returnmsg);
				//	"Bill Generation Process Done Successfully.EDI file names :"+((Object[]) ret)[1]);
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
			
		
		
	
		return "edit";// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String billToPartyDesc       = request.getParameter("bill_to_party_desc_rs");
		String cfsNo		         = request.getParameter("ref_cfs_no_rs");
		String refEndorsementNo		 = request.getParameter("ref_endorsement_no_rs");
		String refRefundNo			 = request.getParameter("ref_refund_no_rs");
		String refAssessTotAmt		 = request.getParameter("ref_assess_tot_amt_rs");
		String refActualTotAmt		 = request.getParameter("ref_actual_tot_amt_rs");
		String refRefundTotAmt		 = request.getParameter("ref_refund_tot_amt_rs");
		
		
		if(billToPartyDesc == null)
		{
			billToPartyDesc = "";
		}
		if(cfsNo == null)
		{
			cfsNo = "";
		}
		if(refEndorsementNo == null)
		{
			refEndorsementNo = "";
		}
		if(refRefundNo == null)
		{
			refRefundNo = "";
		}
		if(refAssessTotAmt == null)
		{
			refAssessTotAmt = "";
		}
		if(refActualTotAmt == null)
		{
			refActualTotAmt = "";
		}
		if(refRefundTotAmt == null)
		{
			refRefundTotAmt = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				billToPartyDesc,
				cfsNo,
				refEndorsementNo,
				refRefundNo,
				refAssessTotAmt,
				refActualTotAmt,
				refRefundTotAmt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BillGenEBean.class.getName());
		}
	//	ControllerUtil.setPageName(request, "Railway Operation.Transaction.Counter Payment.Show");
		return "show"; // Forward name

	}

	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
	
		return null;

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
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent();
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
	 * Method Name:			lookupVessel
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
		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVessel();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoEndorsementViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String lookUPAgent(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	 {
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPAgent(new String[]{"agent","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	
	 }
	
	
	/********************************************************************/
	public String lookUPVessel(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
			{
				SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				String zone_id= sesInfo.getUserInfo().getSelectedZoneID();
				ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPVessel(new String[]{"vessel_no","%"+request.getParameter("term")+"%","zoneid",zone_id}));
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

		String agentId=request.getParameter("agent_code");
		String vesselNo=request.getParameter("vessel_no");
		String charges_type=request.getParameter("charges_type");
	
		if(agentId == null)
			agentId = "";
		if(vesselNo == null || vesselNo.equals(""))
			vesselNo = "";
	
		DecimalFormat df = new DecimalFormat("#0.00");

	
		ArrayList result= (ArrayList) objLocalRemote.createTableWithEndorseData(agentId,vesselNo,charges_type);
		Gson gson = new GsonBuilder().serializeNulls().create();
		request.setAttribute("AjaxData",gson.toJson(result) );
		
		
		return "ajaxReturn";
		
		
	
	}
	
	
	
	public Object ajaxCall2(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		
		String endorsementNo=request.getParameter("endorsement_no");
		String glCode=request.getParameter("gl_code");
		
		if(endorsementNo == null)	endorsementNo = "";
		if(glCode == null)			glCode = "";
		
		DecimalFormat df = new DecimalFormat("#0.00");
		
		System.out.println("Endorsement :"+endorsementNo.substring(11) );
		
		ArrayList result= (ArrayList) objLocalRemote.getEndorseData(endorsementNo,glCode);
		Gson gson = new GsonBuilder().serializeNulls().create();
		request.setAttribute("AjaxData",gson.toJson(result) );
		
       
		return "ajaxReturn";
       
      
	}
	

	/*********************************************************************
	*
	* Method Name:			editNew
	* Date of Creation:		23-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Edit
	*
	********************************************************************/
	
	public String editNew(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		return "editNew";// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			generateIncentive
	* Date of Creation:		05-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String generateEndorsements(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		if (actn != null) 
		{
			bean = ((BillGenAction) actn).getBean();
			String zoneId = ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID();
			bean.setZone_id(zoneId);
			Object ret=(Object) objLocalRemote.generateEndorsements(bean);
			
			if (ret != null) 
			{
				ArrayList endorsementList = (ArrayList) ret;
				
				if (endorsementList != null)
					ControllerUtil.setShowPageGridData(request,"ENDORSEMENT_GRID", endorsementList,	BillRetrieveSTEBean.class.getName());
				
				ControllerUtil.multiEntryArrangeAll("ENDORSEMENT_GRID", request,endorsementList, actn);
				
				
			}
			
		}
		
		return "editNew"; 
	}	
	
	/*********************************************************************
	*
	* Method Name:			confirm
	* Date of Creation:		05-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String confirm(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		if (actn != null) 
		{
			bean = ((BillGenAction) actn).getBean();
			String rights = request.getParameter("rights");
			ArrayList endorsementList = ControllerUtil.multiEntryCollectAll("ENDORSEMENT_GRID", request);
			Object ret = objLocalRemote.confirm(new Object[]{rights,bean});
			
			if (((String[]) ret)[0].equals("success")) 
			{
				Object retList=(Object) objLocalRemote.generateEndorsements(bean);
				endorsementList = (ArrayList) retList;
				
				if (endorsementList != null)
					ControllerUtil.setShowPageGridData(request,"ENDORSEMENT_GRID", endorsementList,	BillRetrieveSTEBean.class.getName());
				
//				ArrayList newList = new ArrayList();
//				ControllerUtil.setShowPageGridData(request, "ENDORSEMENT_GRID",newList,BillRetrieveSTEBean.class.getName());
				ControllerUtil.multiEntryArrangeAll("ENDORSEMENT_GRID", request,endorsementList, actn);
				if(((Object[]) ret)[1].equals(""))
					ControllerUtil.setPageSuccessMessage(request,"Bill Generation Process Done Successfully");
				else{
				//	ControllerUtil.setPageSuccessMessage(request,"Bill Generation Process Done Successfully .Informations are :<br>"+((Object[]) ret)[1]);
					ArrayList al = new ArrayList();
					al.add(((Object[]) ret)[1]);
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO_LEFT_ALIGN);
				}
			}
			else 
			{
				ControllerUtil.setPageErrorMessage(request, "Error:Problem in Bill Generation Process");
			}
		}
		
		return "editNew"; 
	}	
	
	
	public BillGenEBean getBean() {
		return bean;
	}

	public void setBean(BillGenEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getRefAssessDdCashChqFlgDesc() {
		return refAssessDdCashChqFlgDesc;
	}


	public void setRefAssessDdCashChqFlgDesc(
			ArrayList<CntCombo> refAssessDdCashChqFlgDesc) {
		this.refAssessDdCashChqFlgDesc = refAssessDdCashChqFlgDesc;
	}


	public ArrayList<CntCombo> getRefActualDdCashChqFlgDesc() {
		return refActualDdCashChqFlgDesc;
	}


	public void setRefActualDdCashChqFlgDesc(
			ArrayList<CntCombo> refActualDdCashChqFlgDesc) {
		this.refActualDdCashChqFlgDesc = refActualDdCashChqFlgDesc;
	}


	public ArrayList<CntCombo> getRefRefundDdCashChqFlgDesc() {
		return refRefundDdCashChqFlgDesc;
	}


	public void setRefRefundDdCashChqFlgDesc(
			ArrayList<CntCombo> refRefundDdCashChqFlgDesc) {
		this.refRefundDdCashChqFlgDesc = refRefundDdCashChqFlgDesc;
	}


	public ArrayList<CntCombo> getReferenceDdCashChqFlgDesc() {
		return referenceDdCashChqFlgDesc;
	}


	public void setReferenceDdCashChqFlgDesc(
			ArrayList<CntCombo> referenceDdCashChqFlgDesc) {
		this.referenceDdCashChqFlgDesc = referenceDdCashChqFlgDesc;
	}

	public ArrayList<CntCombo> getServiceListDesc() {
		return serviceListDesc;
	}

	public void setServiceListDesc(ArrayList<CntCombo> serviceListDesc) {
		this.serviceListDesc = serviceListDesc;
	}
	
}
