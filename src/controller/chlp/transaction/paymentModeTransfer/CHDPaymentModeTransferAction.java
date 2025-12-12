package controller.chlp.transaction.paymentModeTransfer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.chlp.transaction.paymentModeTransfer.ICHDPaymentModeTransferSBeanGeneric;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.SessionInfo;

/*********************************************************************
*
* File  Name:				CHDPaymentModeTransferAction.java
* Date of Creation:		    29-JUL-2013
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


public class CHDPaymentModeTransferAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	ICHDPaymentModeTransferSBeanGeneric objLocalRemote = null;
	private CounterPaymentEBean bean;	
	

	public CHDPaymentModeTransferAction() {
		super();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		29-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.transaction.paymentModeTransfer.IPaymentModeTransferSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICHDPaymentModeTransferSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHDPaymentModeTransferSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHDPaymentModeTransferSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		29-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, "CHD-CallPointOperation.Transaction.Payment Mode Transfer.Show");
		return "show";		
	}		

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		29-JUL-2013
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
			((CHDPaymentModeTransferAction) actn).setBean(counter);
		}
				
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
	* Date of Creation:		29-JUL-2013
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
			bean = ((CHDPaymentModeTransferAction) actn).getBean();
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
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		29-JUL-2013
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
		ControllerUtil.setPageName(request, "CHD-CallPointOperation.Transaction.Payment Mode Transfer.Show");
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

		ControllerUtil.multiEntryGet(actn, ((CHDPaymentModeTransferAction)actn).getBean(), "edi_grid_id", "bean", "bean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "0");
		
		String transactionId = ((CHDPaymentModeTransferAction)actn).getBean().getTransaction_no();
			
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
	
}
