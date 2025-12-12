/*********************************************************************
* File Name:				DischargePlanningAction.java 
* Date of Creation:		    23-AUGUST-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Agent Delivery Order Application Page's request 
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
*********************************************************************/
package controller.portOperation.transaction.dischargePlanning;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.stowagePlan.StowagePlanDtlEBean;
import model.portOperation.application.stowagePlan.StowagePlanHdrEBean;
import model.portOperation.transaction.dischargePlanning.DischargePlanningEBean;
import model.portOperation.transaction.dischargePlanning.IDischargePlanningSBeanGeneric;
import model.portOperation.transaction.stowagePlanning.StowagePlanningHdrEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DischargePlanningAction extends CommonActionHandler
{
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Discharge Planning.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Discharge Planning.Show";
	
	private static final long serialVersionUID = 1L;
	IDischargePlanningSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	
	private StowagePlanHdrEBean bean;
	private DischargePlanningEBean detailBean;
	
	public DischargePlanningAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/* Getter and Setter Methods of all Description Variables */
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public StowagePlanHdrEBean getBean() {
		return bean;
	}

	public void setBean(StowagePlanHdrEBean bean) {
		this.bean = bean;
	}

	public DischargePlanningEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(DischargePlanningEBean detailBean) {
		this.detailBean = detailBean;
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() 
	{
		statusFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IDischargePlanningSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DischargePlanningSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDischargePlanningSBeanGeneric) obj;

	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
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
		
		StowagePlanHdrEBean ret = (StowagePlanHdrEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		ArrayList stowagePlanDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getStowagePlanDtl().toArray(), StowagePlanDtlEBean.class.getName());
		ArrayList disPlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDischargePlanningDtl().toArray(), DischargePlanningEBean.class.getName());
		
		ArrayList dischargePlanningList = new ArrayList();
		
		if(stowagePlanDtlList != null)
		{
			for(int i=0; i<stowagePlanDtlList.size(); i++)
			{
				StowagePlanDtlEBean ob1 = (StowagePlanDtlEBean)stowagePlanDtlList.get(i);
				DischargePlanningEBean ob2 = new DischargePlanningEBean();
				
				ob2.setDtl_sl_number(ob1.getDtl_sl_number());
				ob2.setStopln_document_number(ob1.getStopln_document_number());
				ob2.setStopln_amendment_number(ob1.getStopln_amendment_number());
				ob2.setEquipment_status(ob1.getEquipment_status());
				ob2.setBl_sb_no(ob1.getBl_sb_no());
				ob2.setVessel_row(ob1.getVessel_row());
				ob2.setVessel_sub_tier(ob1.getVessel_sub_tier());
				ob2.setDischarge_hook_no(ob1.getDischarge_hook_no());
				ob2.setContainer_number(ob1.getContainer_number());
				ob2.setVessel_bay(ob1.getVessel_bay());
				ob2.setVessel_tier(ob1.getVessel_tier());
				ob2.setDeck_hold_indicator(ob1.getDeck_hold_indicator());
				ob2.setLoad_hook_no(ob1.getLoad_hook_no());
				ob2.setCreated_by(ob1.getCreated_by());
				ob2.setCreated_on(ob1.getCreated_on());
				if(disPlList != null)
				{
					DischargePlanningEBean ob3 = (DischargePlanningEBean)disPlList.get(i);
					ob2.setDischarge_sequence(ob3.getDischarge_sequence());
				}
				dischargePlanningList.add(ob2);
			}
		}
		
		ret.setStowagePlanDtl(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"dischargePlanDtl_grid_id",dischargePlanningList,DischargePlanningEBean.class.getName());
			((DischargePlanningAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("dischargePlanDtl_grid_id", request, dischargePlanningList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((DischargePlanningAction) actn).getBean();
		}
		
		StowagePlanHdrEBean oldBean = (StowagePlanHdrEBean) objLocalRemote.getByPK(new String[] {bean.getStopln_document_number(),bean.getStopln_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);// 
		
		
		// Stowage Plan Detail
		
		ArrayList stowagePlanDtlList = ControllerUtil.multiEntryCollectAll("dischargePlanDtl_grid_id",request);// M.E. ************************
		bean.setDischargePlanningDtl(stowagePlanDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Discharge Planning Modified Successfully");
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
	* Method Name:			delete
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("unused")
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
		
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vcn = request.getParameter("vcn_rs");
		String imoNo = request.getParameter("imo_no_rs");
		String vslCode = request.getParameter("call_sign_vessel_code_rs");
		String voyageNo = request.getParameter("voyage_number_rs");
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(vcn == null)
			vcn ="";
		if(imoNo == null)
			imoNo ="";
		if(vslCode == null)
			vslCode ="";
		if(voyageNo == null)
			voyageNo ="";
		
		String[] obArry = {
				vcn,
				imoNo,
				vslCode,
				voyageNo,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,StowagePlanHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
		
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		23-AUGUST-2012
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
				
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateEdit(request, response, atn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForDischargePlanDtlOnEditPage"))
		{
			return validateDischargePlanDtlForEdit(request, response, atn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		return null;
	}
		
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Agent Delivery Order.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((DischargePlanningAction) actn).getBean();
		}

		if (bean != null) 
		{
			/* ***************************************
			 * Mandatory & Duplicate Field Validation Starts 
			 * *************************************** */
				
				/* 'VCN' Field validation Starts */
				if (bean.getVcn() == null || bean.getVcn().length() <= 0) {
					addFieldError("bean.vcn","VCN is required.");
					found = true;
				}
				/* 'VCN' Field validation Ends */
				
				/* 'IMO No' Field validation Starts */
				if (bean.getImo_no() == null || bean.getImo_no().length() <= 0) {
					addFieldError("bean.imo_number","IMO No is required.");
					found = true;
				}
				/* 'IMO No' Field validation Ends */
				
				/* 'Call Sign/Vessel Code' Field validation Starts */
				if (bean.getCall_sign_vessel_code() == null || bean.getCall_sign_vessel_code().length() <= 0) {
					addFieldError("bean.call_sign_vessel_code","Call Sign is required.");
					found = true;
				}
				/* 'Call Sign' Field validation Ends */
				
				/* 'Bill of Voyage Number' Field validation Starts */
				if (bean.getVoyage_number() == null || bean.getVoyage_number().length() <= 0) {
					addFieldError("bean.voyage_number","Bill of Voyage Number is required.");
					found = true;
				}
			}
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
	
		if (found)
		{		
			String[] gridIds={"dischargePlanDtl_grid_id"};
			String[] ebeanClassName={StowagePlanDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setActiveTag(request, "0");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}	
	
	/*********************************************************************
	*
	* Method Name:			validateDischargePlanDtlForEdit
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Detail of Agent Delivery Order.  
	*
	********************************************************************/
	
	@SuppressWarnings("unused")
	private Object validateDischargePlanDtlForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange=false , nan,noSize,wrongFormat;
		
		if (actn != null)
		{
			detailBean = ((DischargePlanningAction) actn).getDetailBean();
		}

		/* ***************************************
		 * Mandatory Field Validation Starts 
		 * *************************************** */
						
			if (detailBean != null) 
			{
				
				if (detailBean.getEquipment_status() == null || detailBean.getEquipment_status().length() <= 0) {
					addFieldError("detailBean.equipment_status","Equipment Status is required.");
					found = true;
				}
				
				if (detailBean.getContainer_number() == null || detailBean.getContainer_number().length() <= 0) {
					addFieldError("detailBean.container_number","Container Number is required.");
					found = true;
				}
				
				if (detailBean.getBl_sb_no() == null || detailBean.getBl_sb_no().length() <= 0) {
					addFieldError("detailBean.bl_sb_no","Bill of loading number is required.");
					found = true;
				}
				
				if (detailBean.getVessel_bay() == null || detailBean.getVessel_bay().length() <= 0) {
					addFieldError("detailBean.vessel_bay","Vessel Bay is required.");
					found = true;
				}
				
				if (detailBean.getVessel_row() == null || detailBean.getVessel_row().length() <= 0) {
					addFieldError("detailBean.vessel_row","Vessel Row is required.");
					found = true;
				}
				
				if (detailBean.getVessel_tier() == null || detailBean.getVessel_tier().length() <= 0) {
					addFieldError("detailBean.vessel_tier","Vessel Tier is required.");
					found = true;
				}
				
				if (detailBean.getVessel_sub_tier() == null || detailBean.getVessel_sub_tier().length() <= 0) {
					addFieldError("detailBean.vessel_sub_tier","Vessel Sub Tier is required.");
					found = true;
				}
				
				if (detailBean.getDeck_hold_indicator() == null || detailBean.getDeck_hold_indicator().length() <= 0) {
					addFieldError("detailBean.deck_hold_indicator","Deck Hold Indicator is required.");
					found = true;
				}
				
				if (detailBean.getDischarge_hook_no() == null || detailBean.getDischarge_hook_no().length() <= 0) {
					addFieldError("detailBean.discharge_hook_no","Discharge Hook No is required.");
					found = true;
				}
				
				if (detailBean.getLoad_hook_no() == null || detailBean.getLoad_hook_no().length() <= 0) {
					addFieldError("detailBean.load_hook_no","Load Hook No is required.");
					found = true;
				}
			}
		
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
			
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		nan = false;// Re-initialized flag variables to false.
		/* 'Discharge Sequence' Field Validation Starts */
		if( detailBean.getDischarge_sequence().isEmpty() == false || detailBean.getDischarge_sequence().length() > 0 )
		{
			/* Iff 'Amount To Be Credited' is not an empty Field... */
			try
			{					
				
				if(Integer.parseInt(detailBean.getDischarge_sequence()) > 99999 || Integer.parseInt(detailBean.getDischarge_sequence()) < 0)
				{
					notInRange = true;
				}
				
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("detailBean.discharge_sequence","Discharge Sequence should be between 0 to 99999");
				found = true;
			}
		}
		/* 'Discharge Sequence' Field Validation Ends */
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		//================================================================
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"dischargePlanDtl_grid_id"};
			String[] ebeanClassName={DischargePlanningEBean.class.getName()};
			
			try 
			{
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} 
			catch (Exception e) 
			{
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
	* Method Name:			onOkClickForDischargePlanDtlOnEditPage
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Agent Delivery Order Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForDischargePlanDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForDischargePlanDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDischargePlanDtl
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForAgentDeliveryOrderDetailOnAddPage() and onOkClickForAgentDeliveryOrderDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForDischargePlanDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((DischargePlanningAction) actn).getDetailBean();
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"dischargePlanDtl_grid_id",request,
				DischargePlanningEBean.class.getName(),null,null,null);// M.E.
		
		((DischargePlanningAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}	
		
	/*********************************************************************
	*
	* Method Name:			onGridClickForDischargePlanOnEditPage
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForDischargePlanOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForDischargePlan(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDischargePlan
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	* 
	********************************************************************/
		
	@SuppressWarnings("unused")
	public String onGridClickForDischargePlan(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
																						
		ControllerUtil.multiEntryGet(actn, ((DischargePlanningAction)actn).getDetailBean(), "dischargePlanDtl_grid_id", "bean", "detailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String docNumber = ((DischargePlanningAction)actn).getDetailBean().getStopln_document_number();
		String ammendmentNo = ((DischargePlanningAction)actn).getDetailBean().getStopln_amendment_number();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			StowagePlanHdrEBean ret = (StowagePlanHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
			/* Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * */
			
//			if(ret.getStatus_flag().equals("S"))
//			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//				ControllerUtil.enableViewMode(request);				
//			}
		}
		
		String[] gridIds={"dischargePlanDtl_grid_id"};
		String[] ebeanClassName={StowagePlanningHdrEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForDischargePlan
	* Date of Creation:		23-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Agent Delivery Order Detail Tab
	*
	********************************************************************/
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridDeleteClickForDischargePlan(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, DischargePlanningEBean.class, "dischargePlanDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "StowagePlanDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Discharge Planning Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Discharge Planning Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
}
