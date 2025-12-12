package controller.railwayOperation.transaction.pcsPdAccount;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.railwayOperation.transaction.pcsPdAccount.IPcsPdAccountSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

/*********************************************************************
*
* File  Name:				PcsPdAccountAction.java
* Date of Creation:		    28-NOV-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Counter Payment Page's request
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
**/


public class PcsPdAccountAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	IPcsPdAccountSBeanGeneric objLocalRemote = null;
	
	private CounterPaymentEBean bean;
	
	private ArrayList<CntCombo> refAssessDdCashChqFlgDesc;
	private ArrayList<CntCombo> refActualDdCashChqFlgDesc;
	private ArrayList<CntCombo> refRefundDdCashChqFlgDesc;
	private ArrayList<CntCombo> referenceDdCashChqFlgDesc;
	private ArrayList<CntCombo> modeDesc;
	
	public PcsPdAccountAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-NOV-2012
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
		modeDesc = new ArrayList<CntCombo>();
		
		refAssessDdCashChqFlgDesc.add(new CntCombo("", "--Please Select--"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refAssessDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		refActualDdCashChqFlgDesc.add(new CntCombo("", "--Please Select--"));
		refActualDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refActualDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refActualDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		refRefundDdCashChqFlgDesc.add(new CntCombo("", "--Please Select--"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		refRefundDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		referenceDdCashChqFlgDesc.add(new CntCombo("", "--Please Select--"));
		referenceDdCashChqFlgDesc.add(new CntCombo("D", "DD"));
		referenceDdCashChqFlgDesc.add(new CntCombo("C", "Cash"));
		referenceDdCashChqFlgDesc.add(new CntCombo("Q", "Cheque"));
		
		modeDesc.add(new CntCombo("P", "PCS"));
		modeDesc.add(new CntCombo("D", "PD"));
		
		return null;
	}
	
	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.railwayOperation.transaction.counterPayment.ICounterPaymentSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPcsPdAccountSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PcsPdAccountSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPcsPdAccountSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.PCS/PD Account.Show");
		return "show";
		
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		CounterPaymentEBean counter = (CounterPaymentEBean) objLocalRemote.getByPK(strPK);
		
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.PCS/PD Account.Edit");
		
		if (actn != null)
		{
			((PcsPdAccountAction) actn).setBean(counter);
		}
		if(counter.getReference_inst_no()!= null || counter.getMsg_file_name() != null)
		{
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.PCS/PD Account.View");
			ControllerUtil.enableViewMode(request);				
		}
		

		return "edit";// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-NOV-2012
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
			bean = ((PcsPdAccountAction) actn).getBean();
		}		
		
		CounterPaymentEBean oldBean = (CounterPaymentEBean) objLocalRemote.getByPK(bean.getTransaction_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		if(bean.getType_of_transaction()!=null)
		{
			if(bean.getType_of_transaction().equals("Assessment"))
			{
				bean.setType_of_transaction("A");
			}
			if(bean.getType_of_transaction().equals("Endorsement"))
			{
				bean.setType_of_transaction("E");
			}
			if(bean.getType_of_transaction().equals("Refund"))
			{
				bean.setType_of_transaction("R");
			}
			if(bean.getType_of_transaction().equals("Others"))
			{
				bean.setType_of_transaction("O");
			}
		}
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"PCS/PD Account Modified Successfully");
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
	* Method Name:			formValidate
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Counter Payment.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((PcsPdAccountAction) actn).getBean();
		}

		if (bean != null) {
			/***************************************************
			 * Mandatory Field Validation For Assessment Starts 
			 * **************************************************/
			
//			if (bean.getRef_assess_dd_cash_chq_flg().equals("D") || bean.getRef_assess_dd_cash_chq_flg().equals("Q")) {
//			
//					//'Assessment DD/Cheque No.' Field validation Starts 
//					
//					chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_no(),"Assessment DD/Cheque No.","M");
//					if (chkFldErrMsg != null) {				
//						addFieldError("bean.ref_assess_inst_no",chkFldErrMsg);
//						found = true;
//					}
//					//'Assessment DD/Cheque No.' Field validation End 
//					
//					//'Assessment DD/Cheque Date' Field validation Starts 
//					
//					chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_date(),"Assessment DD/Cheque Date","MD",null,null); 
//					if (chkFldErrMsg != null) 
//						{ 
//							addFieldError("bean.ref_assess_inst_date_s",chkFldErrMsg);
//							found = true;
//							}
//					 //'Assessment DD/Cheque Date' Field validation End
//					ControllerUtil.setActiveTag(request, "0");	
//			}
			//*******Mandatory Field Validation For Assessment Ends *****//
			
			 /**********************************************
			 * Mandatory Field Validation For Endorsement Starts 
			 * *********************************************/
			
//			if (bean.getRef_actual_dd_cash_chq_flg().equals("D") || bean.getRef_actual_dd_cash_chq_flg().equals("Q")) {
//					//'Endorsement DD/Cheque No.' Field validation Starts 
//						
//						chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_actual_inst_no(),"Endorsement DD/Cheque No.","M");
//						if (chkFldErrMsg != null) {				
//							addFieldError("bean.ref_actual_inst_no",chkFldErrMsg);
//							found = true;
//						}
//						//'Endorsement DD/Cheque No.' Field validation End 
//						
//						//'Endorsement DD/Cheque Date' Field validation Starts 
//						
//						chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_actual_inst_date(),"Endorsement DD/Cheque Date","MD",null,null); 
//						if (chkFldErrMsg != null) 
//							{ 
//								addFieldError("bean.ref_actual_inst_date_s",chkFldErrMsg);
//								found = true;
//								}
//						 //'Endorsement DD/Cheque Date' Field validation End
//						ControllerUtil.setActiveTag(request, "1");	
//			}
			//*******Mandatory Field Validation For Endorsement Ends *****//
			
			/**********************************************
			 * Mandatory Field Validation For Refund Starts 
			 * *********************************************/
//			if (bean.getRef_refund_dd_cash_chq_flg().equals("D")||bean.getRef_refund_dd_cash_chq_flg().equals("Q")) {
//				
//					//'Refund DD/Cheque No.' Field validation Starts 
//					
//					chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_refund_inst_no(),"Refund DD/Cheque No.","M");
//					if (chkFldErrMsg != null) {				
//						addFieldError("bean.ref_refund_inst_no",chkFldErrMsg);
//						found = true;
//					}
//					//'Refund DD/Cheque No.' Field validation End 
//					
//					//'Refund DD/Cheque Date' Field validation Starts 
//					
//					chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_refund_inst_date(),"Refund DD/Cheque Date","MD",null,null); 
//					if (chkFldErrMsg != null) 
//						{ 
//							addFieldError("bean.ref_refund_inst_date_s",chkFldErrMsg);
//							found = true;
//							}
//					 //'Refund DD/Cheque Date' Field validation End
//					ControllerUtil.setActiveTag(request, "2");		
//			}
			//*******Mandatory Field Validation For Refund Ends *****//
			
			/**********************************************
			 * Mandatory Field Validation For Others Starts 
			 * *********************************************/
			if(bean.getMode_of_payment().equals("D"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_inst_no(),"Ref/PD Account No.","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.reference_inst_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_inst_date_s(),"Ref/PD Account Date","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.reference_inst_date_s",chkFldErrMsg);
					found = true;
				}
				ControllerUtil.setActiveTag(request, "3");
			}
				
//			if (bean.getReference_dd_cash_chq_flg().equals("D")||bean.getReference_dd_cash_chq_flg().equals("Q")) {
//				
//					//'Others DD/Cheque No.' Field validation Starts 
//					
//					chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_inst_no(),"Others DD/Cheque No.","M");
//					if (chkFldErrMsg != null) {				
//						addFieldError("bean.reference_inst_no",chkFldErrMsg);
//						found = true;
//					}
//					//'Others DD/Cheque No.' Field validation End 
//					
//					//'Others DD/Cheque Date' Field validation Starts 
//					
//					chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_inst_date(),"Others DD/Cheque Date","MD",null,null); 
//					if (chkFldErrMsg != null) 
//						{ 
//							addFieldError("bean.reference_inst_date_s",chkFldErrMsg);
//							found = true;
//							}
//					 //'Others DD/Cheque Date' Field validation End
//					ControllerUtil.setActiveTag(request, "3");
//				}
			//*******Mandatory Field Validation For Others Ends *****//
			
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.PCS/PD Account.Edit");
	        }
	
		if (found)
		{	
			try {
				ControllerUtil.multiEntryRefreshData(request, null, null);// M.E.
			} catch (Exception e) {
				e.printStackTrace();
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
	* Method Name:			execute
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) {
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-NOV-20122
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
				
		String cfsNo= request.getParameter("ref_cfs_no_rs");
		String billToPartyDesc= request.getParameter("bill_to_party_desc_rs");
		String refEndorsementNo= request.getParameter("ref_endorsement_no_rs");
		String refRefundNo= request.getParameter("ref_refund_no_rs");
		String refAssessTotAmt= request.getParameter("ref_assess_tot_amt_rs");
		String refActualTotAmt= request.getParameter("ref_actual_tot_amt_rs");
		String refRefundTotAmt= request.getParameter("ref_refund_tot_amt_rs");
		
		if(cfsNo == null)
		{
			cfsNo = "";
		}
		if(billToPartyDesc == null)
		{
			billToPartyDesc = "";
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
				cfsNo,
				billToPartyDesc,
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
			ControllerUtil.setShowPageGridData(request,null,ret,CounterPaymentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.PCS/PD Account.Show");
		return "show"; // Forward name

	}
	
	//Getter/setters

	public CounterPaymentEBean getBean() {
		return bean;
	}

	public void setBean(CounterPaymentEBean bean) {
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

	public ArrayList<CntCombo> getModeDesc() {
		return modeDesc;
	}

	public void setModeDesc(ArrayList<CntCombo> modeDesc) {
		this.modeDesc = modeDesc;
	}
}
