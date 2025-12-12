package controller.railwayOperation.transaction.counterPayment;

/*********************************************************************
*
* File  Name:				CounterPaymentAction.java
* Date of Creation:		    28-AUG-2012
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

import java.sql.Date;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.railwayOperation.transaction.counterPayment.ICounterPaymentSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.finance.transaction.EdiGenAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CounterPaymentAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	
	ICounterPaymentSBeanGeneric objLocalRemote = null;
	
	private CounterPaymentEBean bean;
	
	private ArrayList<CntCombo> refAssessDdCashChqFlgDesc;
	private ArrayList<CntCombo> refActualDdCashChqFlgDesc;
	private ArrayList<CntCombo> refRefundDdCashChqFlgDesc;
	private ArrayList<CntCombo> referenceDdCashChqFlgDesc;

	
	public CounterPaymentAction() {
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
	
	private ICounterPaymentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CounterPaymentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICounterPaymentSBeanGeneric) obj;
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
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Counter Payment.Show");
		return "show";
		
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		ArrayList cpeList = new ArrayList();
		ArrayList cpeListCopy = new ArrayList();
		CounterPaymentEBean counter = new CounterPaymentEBean();
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		cpeList = (ArrayList) objLocalRemote.getByCFSNo(strPK);
		counter.setCpeList(cpeList);
		
		if (cpeList != null) {
			
			ControllerUtil.setShowPageGridData(request,"edi_grid_id",cpeList,CounterPaymentEBean.class.getName());
			((CounterPaymentAction) actn).setBean(counter);
		}
		
		
		/*CounterPaymentEBean counter = (CounterPaymentEBean) objLocalRemote.getByPK(strPK);
	
		counter.setRef_assess_amt(ControllerUtil.AddDecimalAtTheEnd(counter.getRef_assess_amt()));
		counter.setRef_assess_st(ControllerUtil.AddDecimalAtTheEnd(counter.getRef_assess_st()));
		counter.setRef_assess_edu_cess(ControllerUtil.AddDecimalAtTheEnd(counter.getRef_assess_edu_cess()));
		counter.setRef_assess_h_edu_cess(ControllerUtil.AddDecimalAtTheEnd(counter.getRef_assess_h_edu_cess()));
		counter.setRef_assess_tds(ControllerUtil.AddDecimalAtTheEnd(counter.getRef_assess_tds()));
		counter.setRef_assess_tot_amt(ControllerUtil.AddDecimalAtTheEnd(counter.getRef_assess_tot_amt()));
	
		if (actn != null)
		{
			((CounterPaymentAction) actn).setBean(counter);
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Counter Payment.Edit");
*/
		
		for(int i=0;i<cpeList.size();i++){
			CounterPaymentEBean c = (CounterPaymentEBean)cpeList.get(i);
			c.setRef_assess_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_amt()));
			c.setRef_assess_st(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_st()));
			c.setRef_assess_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_edu_cess()));
			c.setRef_assess_h_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_h_edu_cess()));
			c.setRef_assess_tds(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_tds()));
			c.setRef_assess_tot_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_tot_amt()));
			cpeListCopy.add(c);
		}
		
		ControllerUtil.multiEntryArrangeAll("edi_grid_id", request, cpeListCopy,actn);
		
		return "edit";// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-AUG-2012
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
			bean = ((CounterPaymentAction) actn).getBean();
		}	
		
		ArrayList rList = ControllerUtil.multiEntryCollectAll("edi_grid_id",request);// M.E. ************************
		bean.setCpeList(rList);
		ArrayList cpeList = new ArrayList();
		cpeList = bean.getCpeList();
		
        String cfsNo =((CounterPaymentEBean)cpeList.get(0)).getRef_cfs_no() ;
        String flag = bean.getRef_assess_dd_cash_chq_flg();
        String insNumber =bean.getRef_assess_inst_no();
        String dates =bean.getRef_assess_inst_date_s();
        
        
        ((CounterPaymentEBean)cpeList.get(0)).setRef_assess_dd_cash_chq_flg(flag);
        ((CounterPaymentEBean)cpeList.get(0)).setRef_assess_inst_no(insNumber);
        ((CounterPaymentEBean)cpeList.get(0)).setRef_assess_inst_date_s(dates);
	
	     Object ret = objLocalRemote.edit((CounterPaymentEBean)cpeList.get(0));
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Counter Payment is Done Successfully");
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
	* Date of Creation:		28-AUG-2012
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
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Counter Payment.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((CounterPaymentAction) actn).getBean();
		}

		if (bean != null) {
			/***************************************************
			 * Mandatory Field Validation For Assessment Starts 
			 * **************************************************/
			
			if (bean.getRef_assess_dd_cash_chq_flg().equals("D") || bean.getRef_assess_dd_cash_chq_flg().equals("Q")) {
			
					//'Assessment DD/Cheque No.' Field validation Starts 
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_no(),"Assessment DD/Cheque No.","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.ref_assess_inst_no",chkFldErrMsg);
						found = true;
					}
					//'Assessment DD/Cheque No.' Field validation End 
					
					//'Assessment DD/Cheque Date' Field validation Starts 
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_date(),"Assessment DD/Cheque Date","MD",null,null); 
					if (chkFldErrMsg != null) 
						{ 
							addFieldError("bean.ref_assess_inst_date_s",chkFldErrMsg);
							found = true;
							}
					 //'Assessment DD/Cheque Date' Field validation End
					}
			//*******Mandatory Field Validation For Assessment Ends *****//
			
			 /**********************************************
			 * Mandatory Field Validation For Endorsement Starts 
			 * *********************************************/
			
	/*		if (bean.getRef_actual_dd_cash_chq_flg().equals("D") || bean.getRef_actual_dd_cash_chq_flg().equals("Q")) {
					//'Endorsement DD/Cheque No.' Field validation Starts 
						
						chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_actual_inst_no(),"Endorsement DD/Cheque No.","M");
						if (chkFldErrMsg != null) {				
							addFieldError("bean.ref_actual_inst_no",chkFldErrMsg);
							found = true;
						}
						//'Endorsement DD/Cheque No.' Field validation End 
						
						//'Endorsement DD/Cheque Date' Field validation Starts 
						
						chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_actual_inst_date(),"Endorsement DD/Cheque Date","MD",null,null); 
						if (chkFldErrMsg != null) 
							{ 
								addFieldError("bean.ref_actual_inst_date_s",chkFldErrMsg);
								found = true;
								}
						 //'Endorsement DD/Cheque Date' Field validation End
						}
*/			//*******Mandatory Field Validation For Endorsement Ends *****//
			
			/**********************************************
			 * Mandatory Field Validation For Refund Starts 
			 * *********************************************/
	/*		if (bean.getRef_refund_dd_cash_chq_flg().equals("D")||bean.getRef_refund_dd_cash_chq_flg().equals("Q")) {
				
					//'Refund DD/Cheque No.' Field validation Starts 
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_refund_inst_no(),"Refund DD/Cheque No.","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.ref_refund_inst_no",chkFldErrMsg);
						found = true;
					}
					//'Refund DD/Cheque No.' Field validation End 
					
					//'Refund DD/Cheque Date' Field validation Starts 
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_refund_inst_date(),"Refund DD/Cheque Date","MD",null,null); 
					if (chkFldErrMsg != null) 
						{ 
							addFieldError("bean.ref_refund_inst_date_s",chkFldErrMsg);
							found = true;
							}
					 //'Refund DD/Cheque Date' Field validation End
					} */	
			//*******Mandatory Field Validation For Refund Ends *****//
		
			/**********************************************
			 * Mandatory Field Validation For Others Starts 
			 * *********************************************/
		/*	if (bean.getReference_dd_cash_chq_flg().equals("D")||bean.getReference_dd_cash_chq_flg().equals("Q")) {
				
					//'Others DD/Cheque No.' Field validation Starts 
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_inst_no(),"Others DD/Cheque No.","M");
					if (chkFldErrMsg != null) {				
						addFieldError("bean.reference_inst_no",chkFldErrMsg);
						found = true;
					}
					//'Others DD/Cheque No.' Field validation End 
					
					//'Others DD/Cheque Date' Field validation Starts 
					
					chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_inst_date(),"Others DD/Cheque Date","MD",null,null); 
					if (chkFldErrMsg != null) 
						{ 
							addFieldError("bean.reference_inst_date_s",chkFldErrMsg);
							found = true;
							}
					 //'Others DD/Cheque Date' Field validation End
					}*/
			//*******Mandatory Field Validation For Others Ends *****//
			
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.Counter Payment.Edit");
	        }
	
		if (found)
		{	
			try {
				ControllerUtil.multiEntryRefreshData(request, null, null);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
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
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) {
		// TODO Auto-generated method stub
		return null;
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
		
		String ref_tran_no= request.getParameter("ref_tran_no_rs");
		String vessel_no= request.getParameter("vessel_no_rs");
		String vessel_name= request.getParameter("vessel_name_rs");
		String agent_category= request.getParameter("agent_category_rs");
		String agent_customer_id= request.getParameter("agent_customer_id_rs");
		String agent_customer_name= request.getParameter("agent_customer_name_rs");
		String edi_amt= request.getParameter("edi_amt_rs");
		
		
		if(ref_tran_no == null)
		{
			ref_tran_no = "";
		}
		if(vessel_no == null)
		{
			vessel_no = "";
		}
		if(vessel_name == null)
		{
			vessel_name = "";
		}
		if(agent_category == null)
		{
			agent_category = "";
		}
		if(agent_customer_id == null)
		{
			agent_customer_id = "";
		}
		if(agent_customer_name == null)
		{
			agent_customer_name = "";
		}
		if(edi_amt == null)
		{
			edi_amt = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				ref_tran_no,
				vessel_no,
				vessel_name,
				agent_category,
				agent_customer_id,
				agent_customer_name,
				edi_amt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CounterPaymentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Counter Payment.Show");
		return "show"; // Forward name

	}
	
	
	public String onGridClickForDDChequeEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
	//	ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForDDCheque(request,response,actn);
		
		return ret;
		
	}
	
	public String onGridClickForDDCheque(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((CounterPaymentAction)actn).getBean(), "edi_grid_id", "bean", "bean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "0");
		
		String transactionId = ((CounterPaymentAction)actn).getBean().getTransaction_no();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = transactionId;	
		
		if((transactionId != null && transactionId.length() > 0))
		 {
			CounterPaymentEBean ret = (CounterPaymentEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"edi_grid_id"};
		String[] ebeanClassName={CounterPaymentEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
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
	
	
}
