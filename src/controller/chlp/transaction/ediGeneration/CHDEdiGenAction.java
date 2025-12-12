package controller.chlp.transaction.ediGeneration;

/*********************************************************************
*
* File  Name:				EdiGenAction.java
* Date of Creation:		    22-DEC-2012
* Author Name:				Debjit Moitra
* Purpose:					Generalise EDI Message Generation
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


import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.transaction.ediGeneration.ICHDEdiGenSBeanGeneric;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.finance.transaction.IEdiGenSBeanGeneric;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.SessionInfo;


import controller.common.pageControl.CntCombo;
import controller.equipment.application.equipmentRequisition.EquipmentRequisitionAction;
import controller.railwayOperation.transaction.counterPayment.CounterPaymentAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHDEdiGenAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	ICHDEdiGenSBeanGeneric objLocalRemote = null;
	
	private CounterPaymentEBean bean;
			
	public CHDEdiGenAction() {
		super();
//		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {

		return null;
	}
	
	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		20-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.transaction.ediGeneration.ICHDEdiGenSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICHDEdiGenSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHDEdiGenSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHDEdiGenSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-JAN-2013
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
	
	public String onGridClickForEdiEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		String ret = onGridClickForEdi(request,response,actn);
		
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentRequisition
	* Date of Creation:		20-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForEquipmentRequisitionOnAddPage() and onGridClickForEquipmentDetailsOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/	
	
	public String onGridClickForEdi(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((CHDEdiGenAction)actn).getBean(), "edi_grid_id", "bean", "bean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "0");
		
		String transactionId = ((CHDEdiGenAction)actn).getBean().getTransaction_no();
			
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
	
		
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		CounterPaymentEBean counter =new CounterPaymentEBean() ;
		ArrayList cpeList = new ArrayList();
		ArrayList cpeListCopy = new ArrayList();
		
		if(strPK.startsWith("R")){
			cpeList = (ArrayList) objLocalRemote.getByRefundNo(strPK);
		}else{
			cpeList = (ArrayList) objLocalRemote.getByCFSNo(strPK);
		}
		
		counter.setCpeList(cpeList);
		/*if (actn != null)
		{
			((EdiGenAction) actn).setBean(counter);
		}*/
		
		if (cpeList != null) {
			
			ControllerUtil.setShowPageGridData(request,"edi_grid_id",cpeList,CounterPaymentEBean.class.getName());
			((CHDEdiGenAction) actn).setBean(counter);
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
	
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk"); 
		CounterPaymentEBean oldBean =null;
        System.out.println("strPK "+strPK);
		if (actn != null)
		{
			bean = ((CHDEdiGenAction) actn).getBean();
		}
		
		CounterPaymentEBean cpayment = new CounterPaymentEBean();
		
		ArrayList<CounterPaymentEBean> clist = new ArrayList<CounterPaymentEBean>();
		
		clist = (ArrayList<CounterPaymentEBean>)objLocalRemote.getObjectForEDI(strPK);
		
		cpayment = clist.get(0);
		
	
		Object ret = objLocalRemote.edit(cpayment);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"EDI Message is generated Successfully. EDI file name is:"+((Object[]) ret)[1]);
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
	* Date of Creation:		20-JAN-2013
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

		return "show"; // Forward name

	}

	public CounterPaymentEBean getBean() {
		return bean;
	}


	public void setBean(CounterPaymentEBean bean) {
		this.bean = bean;
	}

}
