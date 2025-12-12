package controller.equipment.transaction.equipmentHireEndorsement;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.equipment.transaction.equipmentHireEndorsement.EndorseHireDetailEBean;
import model.equipment.transaction.equipmentHireEndorsement.EndorseHireHeaderEBean;
import model.equipment.transaction.equipmentHireEndorsement.EndorsementValueViewEBean;
import model.equipment.transaction.equipmentHireEndorsement.IEndorseHireSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class EquipmentHireEndorsementAction extends CommonActionHandler {


	private static final long serialVersionUID = 1L;
	IEndorseHireSBeanGeneric objLocalRemote = null;
	private EndorseHireHeaderEBean bean;
	private EndorseHireDetailEBean endorseHireDetailEBean;	
	private final String SHOW_PAGE = "Equipment.Transaction.Endorsement - Equipment Hire.Show";
	private final String ADD_PAGE = "Equipment.Transaction.Endorsement - Equipment Hire.Add";
	private final String EDIT_PAGE = "Equipment.Transaction.Endorsement - Equipment Hire.Edit";
	
	/* Achintya Start - 09102012; for EDI */
	private ArrayList<CntCombo> paymentModeDesc;
	/* Achintya End - 09102012; */
	
	/* Achintya Start - 18102012; for View Page */
	private final String VIEW_PAGE = "Equipment.Transaction.Endorsement - Equipment Hire.View";
	/* Achintya Start - 18102012; for View Page */	


	public EquipmentHireEndorsementAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		09-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/

	public String populateDropDown() {
		
		paymentModeDesc = new ArrayList<CntCombo>();
	//	paymentModeDesc.add(new CntCombo("P", "PCS"));
		paymentModeDesc.add(new CntCombo("E", "EDI"));
	//	paymentModeDesc.add(new CntCombo("S", "Counter"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.equipmentHireEndorsement.IEndorseHireSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IEndorseHireSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EndorseHireSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEndorseHireSBeanGeneric) obj;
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
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.equals("onOkClickForEndorseHireDetailOnAddPage")) 
		{
			return validateHireEndorsementForAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}		
		
		if (vTask != null && vTask.equals("onOkClickForEndorseHireDetailOnEditPage"))
		{
			return validateHireEndorsementForAddEdit(request, response, atn, "edit");
		}		
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Hire Charges.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean notInRange = false;
		boolean nan = false;
		
		if (actn != null)
		{
			bean = ((EquipmentHireEndorsementAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			/* 'Agent' Field validation Starts */
			if (bean.getAgentName() == null || bean.getAgentName().length() <= 0) {
				addFieldError("bean.vcn","Agent is required.");
				found = true;
			}			
            /* 'Agent' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */					
			
		  }
			
		if (found)
		{		
			String[] gridIds={"equipmentHireEndorsement_grid_id"};
			String[] ebeanClassName={EndorseHireDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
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
	* Method Name:			validateHireEndorsementForAddEdit
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateHireEndorsementForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		boolean notInRange = false;
		
		if (actn != null)
		{
			endorseHireDetailEBean = ((EquipmentHireEndorsementAction) actn).getEndorseHireDetailEBean();
		}

		if (endorseHireDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'CFS No' Field validation Starts */
			if (endorseHireDetailEBean.getCfs_no() == null || endorseHireDetailEBean.getCfs_no().length() <= 0) {
				addFieldError("endorseHireDetailEBean.cfs_no","CFS is required.");
				found = true;
			}
            /* 'CFS No' Field validation Ends */
			
			/* 'Payment Status' Field validation Starts */
			if (endorseHireDetailEBean.getPaymentRealizeFlag() != null && endorseHireDetailEBean.getPaymentRealizeFlag().equals("Payment Pending")) {
				addFieldError("endorseHireDetailEBean.paymentRealizeFlag","Endorsement can not be Done.Payment is Pending.");
				found = true;
			}
            /* 'Payment Status' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"equipmentHireEndorsement_grid_id"};
			String[] ebeanClassName={EndorseHireDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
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
	* Method Name:			show
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentHeaderEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE);		
		return "show"; // Forward name

	}	
	
	/*********************************************************************
	*
	* Method Name:			hireRefundOrder
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the hire Refund Order page.
	*
	********************************************************************/
	
	public String hireRefundOrder(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		request.getSession().setAttribute("PARAM", strPKs.split(",")[0]);
		return "hireRefundOrder";
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		08-DECEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Endorsement report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		request.getSession().setAttribute("PARAM", strPKs);
		return "hireRefundOrder";
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		31-JULY-2012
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
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((EquipmentHireEndorsementAction) actn).getBean();
		}
		
		// Equipment Detail Detail
		
		ArrayList hireEndorsementDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireEndorsement_grid_id",request);// M.E. ************************
		bean.setEndorseHireDetail(hireEndorsementDetaillList);
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setEndorse_date(new Date());
		bean.setZone_id(zoneID);	
		bean.setAuthorized_by(user);
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Endorsement - Equipment Hire (<font color=blue><b> Endorsement No. : "+((String[])ret)[1]+"</b></font>) Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((EquipmentHireEndorsementAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return show( request,
				 response, actn); // Forward name
	}	
	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		EndorseHireHeaderEBean ret = (EndorseHireHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		ArrayList hireEndorsementDetaillList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEndorseHireDetail().toArray(), EndorseHireDetailEBean.class.getName());
		
		ret.setEndorseHireDetail(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"equipmentHireEndorsement_grid_id",hireEndorsementDetaillList,EndorseHireDetailEBean.class.getName());
			((EquipmentHireEndorsementAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("equipmentHireEndorsement_grid_id", request, hireEndorsementDetaillList,actn);// M.E. ************************
		
//		ControllerUtil.setPageName(request, EDIT_PAGE);	
		
		/* Achintya Start - 18102012; for View Page */		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE);	
		/* Achintya End - 18102012; for View Page */	
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		31-JULY-2012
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
			bean = ((EquipmentHireEndorsementAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getEndorse_no();
		
		EndorseHireHeaderEBean oldBean = (EndorseHireHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Indent Detail
		
		ArrayList hireEndorsementDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireEndorsement_grid_id",request);// M.E. ************************
		bean.setEndorseHireDetail(hireEndorsementDetaillList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Endorsement - Equipment Hire Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}	
	
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateAgentLookup();

		if (ret != null)
			try {
			//	ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
				ControllerUtil.setLookupResult(request, response, ret, ResourceIndentHeaderEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEqHireAssmId
	* Date of Creation:		08-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Assessment Id and corresponding endorsement value.
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String lookupEqHireAssmId(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}

		ArrayList ret = (ArrayList) objLocalRemote.populateEqHireAssmIdLookup(pkValArry[0],pkValArry[1],pkValArry[2]);

		ArrayList hireEndorsementDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireEndorsement_grid_id",request);// M.E. ************************
		for(Object ob: hireEndorsementDetaillList){
			EndorseHireDetailEBean db = (EndorseHireDetailEBean)ob;
			for(int i=ret.size()-1;i>=0;i--){
				EndorsementValueViewEBean lb = (EndorsementValueViewEBean)ret.get(i);
				if(lb.getCfs_no().equals(db.getCfs_no()))ret.remove(i);
			}
		}

		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EndorsementValueViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEndorseHireDetailOnAddPage
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForEndorseHireDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onOkClickForEndorseHireDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEndorseHireDetailOnEditPage
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForEndorseHireDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		String ret = onOkClickForEndorseHireDetail(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEndorseHireDetail
	* Date of Creation:		09-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForEndorseHireDetailOnAddPage() and onOkClickForEndorseHireDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForEndorseHireDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		float assGrandAmount = 0;
		float assSerTaxGrandAmount = 0;
		float assTDSGrandAmount = 0;
		float actGrandAmount = 0;
		float actSerTaxGrandAmount = 0;
		float actTDSGrandAmount = 0;
		float refundGrandAmount = 0;
		float stCharges = 0;
		String key = "gn.refundStampCharge.Value";
		// bean.setEndorse_date(new Date());
		// Date transactionDate = bean.getEndorse_date();
		// DateFormat formatter = new SimpleDateFormat("dd-MM-yy");
		DateFormat formatterDateYYYY = new SimpleDateFormat("dd-MM-yyyy");
		String date_s = formatterDateYYYY.format(new Date());
	//	bean.setEndorse_date_s(date_s);
		
		DecimalFormat df = new DecimalFormat("########0"); 		
		
		endorseHireDetailEBean = ((EquipmentHireEndorsementAction) actn).getEndorseHireDetailEBean();
		ControllerUtil.multiEntryAddEdit(actn,endorseHireDetailEBean,"equipmentHireEndorsement_grid_id",request,
				EndorseHireDetailEBean.class.getName(),null,null,null);// M.E.
		
		((EquipmentHireEndorsementAction) actn).setEndorseHireDetailEBean(null);
		
        ArrayList hireEndorsementDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireEndorsement_grid_id",request);
		
		for(int srl = 0;hireEndorsementDetaillList != null && srl < hireEndorsementDetaillList.size();srl++)
		{
			EndorseHireDetailEBean endorseHireDetailEBean = (EndorseHireDetailEBean)hireEndorsementDetaillList.get(srl);	
			
			assGrandAmount = assGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAss_amount());	
			assSerTaxGrandAmount = assSerTaxGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAss_st());	
			assTDSGrandAmount = assTDSGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAss_tds());	
			actGrandAmount = actGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAct_amount());	
			actSerTaxGrandAmount = actSerTaxGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAct_st());	
			actTDSGrandAmount = actTDSGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAct_tds());	
			refundGrandAmount = refundGrandAmount + Float.parseFloat(endorseHireDetailEBean.getRefund_amt());	
		}
		
		if(refundGrandAmount > 0)
		{
			stCharges = (Float)objLocalRemote.getStampChargesAmount(key,date_s);
			refundGrandAmount = refundGrandAmount - Math.round(stCharges);
		}
		bean.setAssessed_tot_amt(df.format(assGrandAmount));
		bean.setAssessed_tot_ser_tax(df.format(assSerTaxGrandAmount));
		bean.setAssessed_tot_tds(df.format(assTDSGrandAmount));
		bean.setActual_tot_amt(df.format(actGrandAmount));
		bean.setActual_tot_ser_tax(df.format(actSerTaxGrandAmount));
		bean.setActual_tot_tds(df.format(actTDSGrandAmount));
		bean.setTot_refund_amt(df.format(refundGrandAmount));
		bean.setTot_refund_amt_abs(df.format(Math.abs(refundGrandAmount)));
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEndorseHireOnAddPage
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Add Page.
	*
	********************************************************************/
	
	public String onGridClickForEndorseHireOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onGridClickForEndorseHire(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEndorseHireOnEditPage
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForEndorseHireOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
//		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		/* Achintya Start - 18102012; for View Page */		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE);	
		/* Achintya End - 18102012; for View Page */
		
		String ret = onGridClickForEndorseHire(request,response,actn);
		
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEndorseHire
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForEndorseHireOnAddPage() and onGridClickForEndorseHireOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	
	public String onGridClickForEndorseHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((EquipmentHireEndorsementAction)actn).getEndorseHireDetailEBean(), "equipmentHireEndorsement_grid_id", "bean", "endorseHireDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String endorseNo = ((EquipmentHireEndorsementAction)actn).getEndorseHireDetailEBean().getEndorse_no();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = endorseNo;	
		
		if((endorseNo != null && endorseNo.length() > 0))
		 {
			EndorseHireHeaderEBean ret = (EndorseHireHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"equipmentHireEndorsement_grid_id"};
		String[] ebeanClassName={EndorseHireDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}		
		
	//	String[] pk = {pkValArry[0],pkValArry[1]};
		String[] pk = {pkValArry[0]};
		
		
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Endorsement - Equipment Hire Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Endorsement - Equipment Hire");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForHireEndorsement
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Equipment Requisition Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForHireEndorsement(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EndorseHireDetailEBean.class, "equipmentHireEndorsement_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "EndorseHireDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		
		float assGrandAmount = 0;
		float assSerTaxGrandAmount = 0;
		float assTDSGrandAmount = 0;
		float actGrandAmount = 0;
		float actSerTaxGrandAmount = 0;
		float actTDSGrandAmount = 0;
		float refundGrandAmount = 0;
		float stCharges = 0;
		String key = "gn.refundStampCharge.Value";
		DateFormat formatterDateYYYY = new SimpleDateFormat("dd-MM-yyyy");
		String date_s = formatterDateYYYY.format(new Date());
		DecimalFormat df = new DecimalFormat("########0"); 		
        ArrayList hireEndorsementDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireEndorsement_grid_id",request);
		for(int srl = 0;hireEndorsementDetaillList != null && srl < hireEndorsementDetaillList.size();srl++)
		{
			EndorseHireDetailEBean endorseHireDetailEBean = (EndorseHireDetailEBean)hireEndorsementDetaillList.get(srl);	
			if(endorseHireDetailEBean.getCfs_no().equals(""))continue;
			assGrandAmount = assGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAss_amount());	
			assSerTaxGrandAmount = assSerTaxGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAss_st());	
			assTDSGrandAmount = assTDSGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAss_tds());	
			actGrandAmount = actGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAct_amount());	
			actSerTaxGrandAmount = actSerTaxGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAct_st());	
			actTDSGrandAmount = actTDSGrandAmount + Float.parseFloat(endorseHireDetailEBean.getAct_tds());	
			refundGrandAmount = refundGrandAmount + Float.parseFloat(endorseHireDetailEBean.getRefund_amt());	
		}
		if(refundGrandAmount > 0)
		{
			stCharges = (Float)objLocalRemote.getStampChargesAmount(key,date_s);
			refundGrandAmount = refundGrandAmount - Math.round(stCharges);
		}
		bean.setAssessed_tot_amt(df.format(assGrandAmount));
		bean.setAssessed_tot_ser_tax(df.format(assSerTaxGrandAmount));
		bean.setAssessed_tot_tds(df.format(assTDSGrandAmount));
		bean.setActual_tot_amt(df.format(actGrandAmount));
		bean.setActual_tot_ser_tax(df.format(actSerTaxGrandAmount));
		bean.setActual_tot_tds(df.format(actTDSGrandAmount));
		bean.setTot_refund_amt(df.format(refundGrandAmount));
		bean.setTot_refund_amt_abs(df.format(Math.abs(refundGrandAmount)));

		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Equipment Hire Endorsement Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Equipment Hire Endorsement Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		31-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String endorse_no= request.getParameter("endorse_no_rs");
		String endorse_date_s= request.getParameter("endorse_date_s_rs");		
		String agentName= request.getParameter("agentName_rs");
		String authorized_by= request.getParameter("authorized_by_rs");	
		String vessel_no= request.getParameter("vessel_no_rs");
		
		
		if(endorse_no == null)
		{
			endorse_no="";
		}
		
		if(endorse_date_s == null)
		{
			endorse_date_s="";
		}		
				
		if(agentName == null)
		{
			agentName="";
		}
		
		if(authorized_by == null)
		{
			authorized_by="";
		}
		
		if(vessel_no == null)
		{
			vessel_no="";
		}
		
				
		String[] obArry = {
				endorse_no,
				endorse_date_s,
				agentName,
				authorized_by,
				vessel_no
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,EndorseHireHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);	
		
		return "show"; // Forward name

	}	

	public IEndorseHireSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IEndorseHireSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}	

	public EndorseHireHeaderEBean getBean() {
		return bean;
	}

	public void setBean(EndorseHireHeaderEBean bean) {
		this.bean = bean;
	}

	public EndorseHireDetailEBean getEndorseHireDetailEBean() {
		return endorseHireDetailEBean;
	}

	public void setEndorseHireDetailEBean(
			EndorseHireDetailEBean endorseHireDetailEBean) {
		this.endorseHireDetailEBean = endorseHireDetailEBean;
	}


	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}


	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	

}
