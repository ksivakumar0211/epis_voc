package controller.chlp.transaction.billGeneration;

import java.text.DecimalFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.transaction.chdBillGeneration.IBillGenerationSBeanGeneric;
import model.finance.transaction.billGeneration.BillGenEBean;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoEndorsementViewEBean;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BillGenerationAction extends CommonActionHandler {

	private static final String  EDIT_PAGE_NAME="CHD-Call Point Operation.Transaction.Bill Generation.Process Bill";
	private static final long serialVersionUID = 1L;
	
	IBillGenerationSBeanGeneric objLocalRemote = null;
	
	private BillGenEBean bean;
	
	private ArrayList<CntCombo> refAssessDdCashChqFlgDesc;
	private ArrayList<CntCombo> refActualDdCashChqFlgDesc;
	private ArrayList<CntCombo> refRefundDdCashChqFlgDesc;
	private ArrayList<CntCombo> referenceDdCashChqFlgDesc;
	private ArrayList<CntCombo> serviceListDesc;
	
	public BillGenerationAction() {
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
		serviceListDesc.add(new CntCombo("ANE", "Anchorage Charges -- [ANE]"));
		serviceListDesc.add(new CntCombo("BHE", "Berth Hire Charges -- [BHE]"));
		serviceListDesc.add(new CntCombo("EQE", "Equipment Hire Charges -- [EQE]"));
		serviceListDesc.add(new CntCombo("ADE", "Ground Rent Advance -- [ADE]"));
		serviceListDesc.add(new CntCombo("LGE", "Lightening Charges -- [LGE]"));
		serviceListDesc.add(new CntCombo("POE", "Misc. Pilotage Charges -- [POE]"));
		serviceListDesc.add(new CntCombo("MSE", "Miscellaneous Charges -- [MSE]"));
		serviceListDesc.add(new CntCombo("PLE", "Pilotage Charges -- [PLE]"));
		serviceListDesc.add(new CntCombo("PDE", "Port Dues Charges -- [PDE]"));
		serviceListDesc.add(new CntCombo("RLE", "Railway Siding Charges -- [RLE]"));
		serviceListDesc.add(new CntCombo("TRE", "Transit Fee Charges -- [TRE]"));
		serviceListDesc.add(new CntCombo("TGE", "Tug Hire Charges -- [TGE]"));
		serviceListDesc.add(new CntCombo("WTE", "Water Supply Charges -- [WTE]"));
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
	
	private IBillGenerationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BillGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBillGenerationSBeanGeneric) obj;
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
			((BillGenerationAction) actn).setBean(counter);
		}*/
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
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
		
		Object retC = null;
		Object retD = null;
		Object retX = null;
		String returnmsg1 = "";
		String returnmsg2 = "";
		String returnMessage="";		
		Object returnResultFromEDI = null;
		if (actn != null)
			bean = ((BillGenerationAction)actn).getBean();
		
		String selectedEndorsementNumbers = bean.getSelected_endorsement_no();
		System.out.println("SELECTED ENDORSEMENT NUMBER :"+selectedEndorsementNumbers);
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		System.out.println("USER :"+user);
		
//		String paidOrNot = objLocalRemote.getPaymentStatus(bean.getSelected_endorsement_no());
//		if(paidOrNot.equals("Payment Pending"))
//		{
//			ControllerUtil.setPageErrorMessage(request, "Payment is Pending for this Endorsement. Bill Generation is not permitted");
//			return "edit";
//		}		
		
		Object param = new String[]{selectedEndorsementNumbers,user};
//		Object ret =objLocalRemote.processAllBill(param);		
		Object ret =objLocalRemote.seperateEndorsementsWithStatus(selectedEndorsementNumbers);
		System.out.println("In Action ");
		System.out.println("D ----> "+((Object[])ret)[0]);
		System.out.println("C-----> "+((Object[])ret)[1]);
		System.out.println("X-----> "+((Object[])ret)[2]);
		
		ArrayList dEndList = (ArrayList)((Object[])ret)[0];
		ArrayList cEndList = (ArrayList)((Object[])ret)[1];
		ArrayList xEndList = (ArrayList)((Object[])ret)[2];

		if(dEndList != null && dEndList.size()>0)
		{
			retD =objLocalRemote.processAllBillForDCases(dEndList,user);
			
			if (((Object[])retD)[0].equals("success"))
			{
				
				returnmsg1 = "Bill Generation Process Done Successfully .Informations are :<br>"+(String)((Object[]) retD)[1];
				ControllerUtil.setPageSuccessMessage(request,returnmsg1);
			}else{
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) retD)[1]);
			}
		}
		
		
		if(cEndList != null && cEndList.size()>0)
		{
			retC =objLocalRemote.processAllBillForCCases(cEndList,user);
			
			if (((Object[])retC)[0].equals("success"))
			{
				
				returnmsg2 = "Bill Generation Process Done Successfully .Informations are :<br>"+(String)((Object[]) retC)[1];
				ControllerUtil.setPageSuccessMessage(request,returnmsg2);
			}else{
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) retC)[1]);
			}
		}
		
		// Added by Sumoy on 10.05.2016 for non-refund case
		
		if(xEndList != null && xEndList.size()>0)
		{
			retX =objLocalRemote.processAllBillForXCases(xEndList,user);
			
			if (((Object[])retX)[0].equals("success"))
			{
				
				returnmsg2 = "Bill Generation Process Done Successfully .Informations are :<br>"+(String)((Object[]) retX)[1];
				ControllerUtil.setPageSuccessMessage(request,returnmsg2);
			}else{
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) retX)[1]);
			}
		}
//		StringBuffer stb = new StringBuffer();
//
//		stb.append(returnmsg1);
//		stb.append(returnmsg2);
	//	ControllerUtil.setPageSuccessMessage(request,stb.toString());
		
//		returnMessage = objLocalRemote.getMessage(bean.getVessel_no()) ;
//		ControllerUtil.setPageSuccessMessage(request,returnMessage);
		
		
//	   if (((Object[])ret)[0].equals("success"))
//		{
//		    String returnmsg = "";
//		    if((((Object[]) ret)[1] ==null || ((Object[]) ret)[1].equals(""))) {
//		    	returnmsg = "Bill Generation Process Done Successfully.";
//		    }
//		    else{
//		    	returnmsg = "Bill Generation Process Done Successfully .Informations are :<br>"+((Object[]) ret)[1];
//		    }
//			ControllerUtil.setPageSuccessMessage(request,returnmsg);
//				//	"Bill Generation Process Done Successfully.EDI file names :"+((Object[]) ret)[1]);
//		}
//		else
//		{		
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
//		}
			
		
		
	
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
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		boolean found = false;
		if(vTask.equals("editSave"))
		{
			if (actn != null)
				bean = ((BillGenerationAction)actn).getBean();
			
			String selectedEndorsementNumbers = bean.getSelected_endorsement_no();
			if(selectedEndorsementNumbers.equals(""))
			{
				try {
					ControllerUtil.setPageErrorMessage(request, "No Endorsement Numbers to Process.");
					found=true;
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					found=true;
				}
			}
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found)
		{	
			return (Object) new Object[] { "edit", getFieldErrors() };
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
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVessel();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoEndorsementViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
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
		
		ArrayList result= (ArrayList) objLocalRemote.getEndorseData(endorsementNo,glCode);
		Gson gson = new GsonBuilder().serializeNulls().create();
		request.setAttribute("AjaxData",gson.toJson(result) );
		
       
		return "ajaxReturn";
       
      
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
