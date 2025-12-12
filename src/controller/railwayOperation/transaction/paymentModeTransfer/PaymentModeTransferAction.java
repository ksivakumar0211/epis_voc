package controller.railwayOperation.transaction.paymentModeTransfer;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.railwayOperation.transaction.paymentModeTransfer.IPaymentModeTransferSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.railwayOperation.transaction.counterPayment.CounterPaymentAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

/*********************************************************************
*
* File  Name:				PaymentModeTransferAction.java
* Date of Creation:		    05-DEC-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Payment Mode Transfer Page's request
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


public class PaymentModeTransferAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	IPaymentModeTransferSBeanGeneric objLocalRemote = null;
	
	private CounterPaymentEBean bean;
	private ArrayList<CntCombo> paymentModeDesc;
	private ArrayList<CntCombo> oldModeDesc;
	private ArrayList<CntCombo> newModeDesc;

	public PaymentModeTransferAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		06-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		paymentModeDesc = new ArrayList<CntCombo>();
		oldModeDesc = new ArrayList<CntCombo>();
		newModeDesc = new ArrayList<CntCombo>();
		
		paymentModeDesc.add(new CntCombo("P", "PCS"));
		paymentModeDesc.add(new CntCombo("E", "EDI"));
		
		oldModeDesc.add(new CntCombo("P", "PCS"));
		oldModeDesc.add(new CntCombo("E", "EDI"));
		
		newModeDesc.add(new CntCombo("P", "PCS"));
		newModeDesc.add(new CntCombo("E", "EDI"));
		
		return null;
	}
	
	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		06-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.railwayOperation.transaction.counterPayment.ICounterPaymentSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPaymentModeTransferSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PaymentModeTransferSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPaymentModeTransferSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		06-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Payment Mode Transfer.Show");
		return "show";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		06-DEC-2012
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
			((PaymentModeTransferAction) actn).setBean(counter);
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
			((PaymentModeTransferAction) actn).setBean(counter);
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Payment Mode Transfer.Edit");*/
		
		/*if(counter.getNew_mode() != null){
			if(counter.getNew_mode().equalsIgnoreCase("E") || counter.getNew_mode().equalsIgnoreCase("P"))
			{
				newModeDesc.add(new CntCombo("P", "PCS"));
				newModeDesc.add(new CntCombo("E", "EDI"));
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, "Railway Operation.Transaction.Payment Mode Transfer.View");
			}
		}*/
		
//		for(int i=0;i<cpeList.size();i++){
//			CounterPaymentEBean c = (CounterPaymentEBean)cpeList.get(i);
//			c.setRef_assess_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_amt()));
//			c.setRef_assess_st(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_st()));
//			c.setRef_assess_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_edu_cess()));
//			c.setRef_assess_h_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_h_edu_cess()));
//			c.setRef_assess_tds(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_tds()));
//			c.setRef_assess_tot_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_tot_amt()));
//			cpeListCopy.add(c);
//		}
		
		for(int i=0;i<cpeList.size();i++){
			CounterPaymentEBean c = (CounterPaymentEBean)cpeList.get(i);
			/*c.setRef_assess_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_amt()));
			c.setRef_assess_st(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_st()));
			c.setRef_assess_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_edu_cess()));
			c.setRef_assess_h_edu_cess(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_h_edu_cess()));
			c.setRef_assess_tds(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_tds()));
			c.setRef_assess_tot_amt(ControllerUtil.AddDecimalAtTheEnd(c.getRef_assess_tot_amt()));*/
			
			c.setRef_assess_amt(c.getRef_assess_amt()==null?"":c.getRef_assess_amt());
			c.setRef_assess_st(c.getRef_assess_st()==null?"":c.getRef_assess_st());
			c.setRef_assess_edu_cess(c.getRef_assess_edu_cess()==null?"":c.getRef_assess_edu_cess());
			c.setRef_assess_h_edu_cess(c.getRef_assess_h_edu_cess()==null?"":c.getRef_assess_h_edu_cess());
			c.setRef_assess_tds(c.getRef_assess_tds()==null?"":c.getRef_assess_tds());
			c.setRef_assess_tot_amt(c.getRef_assess_tot_amt()==null?"":c.getRef_assess_tot_amt());
			
			
			cpeListCopy.add(c);
		}
		ControllerUtil.multiEntryArrangeAll("edi_grid_id", request, cpeListCopy,actn);
		
		ControllerUtil.setPageName(request, "Payment Mode Transfer.Edit");
		
		return "edit";// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		06-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String strPK = (String) request.getParameter("pk"); 
		System.out.println("strPK "+strPK);
		
		if (actn != null)
		{
			bean = ((PaymentModeTransferAction) actn).getBean();
		}
		CounterPaymentEBean cpayment = new CounterPaymentEBean();
		ArrayList<CounterPaymentEBean> clist = new ArrayList<CounterPaymentEBean>();
		clist = (ArrayList<CounterPaymentEBean>)objLocalRemote.getByCFSNo(strPK);
		cpayment = clist.get(0);
		cpayment.setRef_cfs_no(strPK);
		
		Object ret = objLocalRemote.edit(cpayment);
		
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Payment Mode Transfer From PCS to EDI is done Successfully");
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
	* Method Name:			editSavePCStoCHDD
	* Date of Creation:		06-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSavePCStoCHDD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String strPK = (String) request.getParameter("pk"); 
		System.out.println("strPK "+strPK);
		
		if (actn != null)
		{
			bean = ((PaymentModeTransferAction) actn).getBean();
		}
		CounterPaymentEBean cpayment = new CounterPaymentEBean();
		ArrayList<CounterPaymentEBean> clist = new ArrayList<CounterPaymentEBean>();
		clist = (ArrayList<CounterPaymentEBean>)objLocalRemote.getByCFSNo(strPK);
		cpayment = clist.get(0);
		cpayment.setRef_cfs_no(strPK);
		
		Object ret = objLocalRemote.editPCStoCHDD(cpayment);
		
	
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Payment Mode Transfer From PCS to Cheque/DD is done Successfully");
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
	* Date of Creation:		06-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {		
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		06-DEC-2012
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
	* Date of Creation:		06-DEC-2012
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
		String ref_assessment_date_s= request.getParameter("ref_assessment_date_s_rs");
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
		if(ref_assessment_date_s==null)
		{
			ref_assessment_date_s="";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				ref_tran_no,
				ref_assessment_date_s,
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
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Payment Mode Transfer.Show");
		return "show"; // Forward name
	}
	
	
	public String onGridClickForPayModeTransEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
	//	ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForPayModeTrans(request,response,actn);
		
		return ret;
		
	}
	
	public String onGridClickForPayModeTrans(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((PaymentModeTransferAction)actn).getBean(), "edi_grid_id", "bean", "bean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "0");
		
		String transactionId = ((PaymentModeTransferAction)actn).getBean().getTransaction_no();
			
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
	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
}
