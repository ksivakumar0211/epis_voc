package controller.finance.transaction.vesselBeanGeneration;

import java.text.DecimalFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.opensymphony.xwork2.ActionContext;

import model.agent.master.registration.AgentRegistrationEBean;
import model.finance.transaction.billGeneration.BillGenEBean;
import model.finance.transaction.vesselBillGeneration.IVesselBillGenSBeanGeneric;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoEndorsementViewEBean;

import controller.common.pageControl.CntCombo;
import controller.finance.transaction.billGeneration.BillGenAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselBillGenerationAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	IVesselBillGenSBeanGeneric objLocalRemote = null;
	private BillGenEBean bean;
	
	private ArrayList<CntCombo> refAssessDdCashChqFlgDesc;
	private ArrayList<CntCombo> refActualDdCashChqFlgDesc;
	private ArrayList<CntCombo> refRefundDdCashChqFlgDesc;
	private ArrayList<CntCombo> referenceDdCashChqFlgDesc;
	
	private final String EDIT_PAGE = "Finance.Transaction.Vessel Bill Generation.Add";
	
	public VesselBillGenerationAction() {
		super();
		objLocalRemote = getSBean();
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
	
	private IVesselBillGenSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselBillGenSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselBillGenSBeanGeneric) obj;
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
		String endorsementsWithCStatus = "";
		String endorsementsWithDStatus = "";
		String endorsementsWithNormalStatus = "";
		Object ret = null ;
		Object retC = null;
		Object retD = null;
		String returnmsg = "";
		String returnmsg1 = "";
		String returnmsg2 = "";
		String returnMessage="";
		
		Object returnResultFromEDI = null;
		if (actn != null)
			bean = ((VesselBillGenerationAction)actn).getBean();
		
		String selectedEndorsementNumbers = bean.getSelected_endorsement_no();
		System.out.println("SELECTED ENDORSEMENT NUMBER :"+selectedEndorsementNumbers);
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		System.out.println("USER :"+user);
		
//		String wornglyOrNot = objLocalRemote.getBillCheckStatus(bean.getSelected_endorsement_no());
//		if(wornglyOrNot.equals("OK"))
//		{
//			System.out.println("OK :"+selectedEndorsementNumbers);
//		}else{
//			ControllerUtil.setPageErrorMessage(request, "Endorsement is wrongly made and endorsement number is "+selectedEndorsementNumbers);
//			return "edit";
//		}
		
		String paidOrNot = objLocalRemote.getPaymentStatus(bean.getSelected_endorsement_no());
		if(paidOrNot.equals("Payment Pending"))
		{
			ControllerUtil.setPageErrorMessage(request, "Payment is Pending for this Endorsement. Bill Generation is not permitted");
			return "edit";
		}
		
		Object endWithGL = objLocalRemote.getEndorsementWithGL(bean.getAgent_code(),bean.getVessel_no(),bean.getCharges_type(),bean.getSelected_endorsement_no());
		
		ArrayList rtnList = new ArrayList();
		rtnList = ((ArrayList)endWithGL) ;
		StringBuffer strBuf = new StringBuffer();
		
		for(int i=0;i<rtnList.size();i++)
		{
			strBuf.append(((Object[])rtnList.get(i))[1]);
			strBuf.append("|");
			strBuf.append(((Object[])rtnList.get(i))[4]);
			strBuf.append("|");
			strBuf.append(((Object[])rtnList.get(i))[15]);
			strBuf.append(",");
			
		}
		
		String finalParamString = strBuf.toString();
		
		if(finalParamString.length()>0) finalParamString = finalParamString.substring(0,finalParamString.length()-1);
		
		Object param = new String[]{finalParamString,user,selectedEndorsementNumbers};
		
		if(!finalParamString.equals(null) && !finalParamString.equals(""))
		{
			ret =objLocalRemote.processAllBill(param);
			
			 if (((Object[])ret)[0].equals("success"))
				{
				   
				    if((((Object[]) ret)[1] ==null || ((Object[]) ret)[1].equals(""))) {
				    	returnmsg = "Bill Generation Process Done Successfully.";
				    }
				    else{
				    	returnmsg = "Bill Generation Process Done Successfully .Informations are :<br>"+((Object[]) ret)[1];
				    }
					//ControllerUtil.setPageSuccessMessage(request,returnmsg);
				}
				else
				{		
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);
				}
		}
		
		
		
		
		
		
		Object ret1 = objLocalRemote.seperateEndorsementsWithStatus(selectedEndorsementNumbers);
		
		System.out.println("In Action ");
		System.out.println("E ----> "+((Object[])ret1)[0]);
		System.out.println("C-----> "+((Object[])ret1)[1]);
		System.out.println("N-----> "+((Object[])ret1)[2].toString());
		
		ArrayList dEndList = (ArrayList)((Object[])ret1)[0];
		ArrayList cEndList = (ArrayList)((Object[])ret1)[1];
		ArrayList nEndList = (ArrayList)((Object[])ret1)[2];
		
		if(dEndList != null && dEndList.size()>0)
		{
			retD =objLocalRemote.processAllBillForDCases(dEndList,user);
			
			if (((Object[])retD)[0].equals("success"))
			{
				
				returnmsg1 = (String)((Object[]) retD)[1];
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
				
				returnmsg2 = (String)((Object[]) retC)[1];
			//	ControllerUtil.setPageSuccessMessage(request,returnmsg);
			}else{
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) retC)[1]);
			}
		}
		StringBuffer stb = new StringBuffer();
		stb.append(returnmsg);
		stb.append(returnmsg1);
		stb.append(returnmsg2);
	//	ControllerUtil.setPageSuccessMessage(request,stb.toString());
		
		returnMessage = objLocalRemote.getMessage(bean.getVessel_no()) ;
		ControllerUtil.setPageSuccessMessage(request,returnMessage);
		
		return "edit";// M.E. ************************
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
		// TODO Auto-generated method stub
	/*	
		String vTask = (String) request.getParameter("task");
		if (vTask != null && vTask.length() > 0 && vTask.equals("ajaxCall")) {
			ControllerUtil.setPageName(request, EDIT_PAGE);
			return validateAjaxCall(request, response, atn,"edit");
		}*/
		
		return null;
	}
	
	/*********************************************************************
	 *
	 * Method Name:		    validateAjaxCall
	 * Date of Creation:	09-May-2013
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				Object
	 * Purpose:				To validate the input forms 
	 *
	 ********************************************************************/

	private Object validateAjaxCall(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean = ((VesselBillGenerationAction) actn).getBean();

		}
	//=========================================================================================	
		if(bean==null)
		{
		  String vessel_no=request.getParameter("vessel_no").toString();
		  if(vessel_no==null || vessel_no.length()<=0)
			 {
				 addFieldError("bean.vessel_no", "Vessel is required");
				 found = true; 
			 }
		}
	//=====================================================================================	
//		 if(bean.getVessel_no()==null || bean.getVessel_no().length()<=0)
//		 {
//			 addFieldError("bean.vessel_no", "Vessel is required");
//				found = true; 
//		 }
		
		if (found)
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}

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
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVessel(zoneID);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselInfoEndorsementViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*****************************************************************/
	
	/********************************************************************/
	public String lookUPVessel(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
			{
				SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				String zone_id= sesInfo.getUserInfo().getSelectedZoneID();
				ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPVessel(new String[]{"vessel_no",request.getParameter("term")+"%","zoneid",zone_id}));
				return "ajaxReturn";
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

	

}
