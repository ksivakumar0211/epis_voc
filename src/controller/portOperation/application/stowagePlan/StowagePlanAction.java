/*********************************************************************
*
* File Name:StowagePlanAction.java 

* Date of Creation:		    17-MAY-2012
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
package controller.portOperation.application.stowagePlan;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderDetailEBean;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderEBean;
import model.portOperation.application.dailyTransactionSummary.VesProCalINVEBean;
import model.portOperation.application.stowagePlan.StowagePlanDtlEBean;
import model.portOperation.application.stowagePlan.StowagePlanHdrEBean;
import model.portOperation.application.stowagePlan.IStowagePlanSBeanGeneric;
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;

import controller.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;



public class StowagePlanAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	IStowagePlanSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	
	private StowagePlanHdrEBean bean;
	private StowagePlanDtlEBean detailBean;
	
	
	public StowagePlanAction()  // No Argument Constructor of The Class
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
	public StowagePlanDtlEBean getDetailBean() {
		return detailBean;
	}
	public void setDetailBean(StowagePlanDtlEBean detailBean) {
		this.detailBean = detailBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		17-MAY-2012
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
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IStowagePlanSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("StowagePlanSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IStowagePlanSBeanGeneric) obj;

	}
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		06-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String lookUpVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
				
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVcn(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesProCalINVEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Add");
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((StowagePlanAction) actn).getBean();
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		//bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());
		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		  bean.setZone_id(zoneID);
		// Stowage Plan Detail 
																					
				@SuppressWarnings("rawtypes")
				ArrayList stowagePlanDtlList = ControllerUtil.multiEntryCollectAll("stowagePlanDtl_grid_id",request);// M.E. ************************
				bean.setStowagePlanDtl(stowagePlanDtlList);
				
//				/* Hard Code Start */
//				bean.setCreated_by("A0001");
//				bean.setCreated_on(new Date());
//				/* Hard Code End */
				
				ControllerUtil.setAuditInfo(request, bean);
				
				Object ret = objLocalRemote.add(bean);
				
				if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,
							"Stowage Plan Added Successfully "+((String[])ret)[1]);
				} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);	
					return "add";
				}
				
				ControllerUtil.multiEntryClean(request);
				((StowagePlanAction) actn).setBean(null);
				
				ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Add");
				return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-MAY-2012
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
		
		StowagePlanHdrEBean ret = (StowagePlanHdrEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		ArrayList stowagePlanDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getStowagePlanDtl().toArray(), StowagePlanDtlEBean.class.getName());
		
		ret.setStowagePlanDtl(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"stowagePlanDtl_grid_id",stowagePlanDtlList,StowagePlanDtlEBean.class.getName());
			((StowagePlanAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("stowagePlanDtl_grid_id", request, stowagePlanDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Edit");
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.View");
			ControllerUtil.enableViewMode(request);				
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((StowagePlanAction) actn).getBean();
		}
		
		StowagePlanHdrEBean oldBean = (StowagePlanHdrEBean) objLocalRemote.getByPK(new String[] {bean.getStopln_document_number(),bean.getStopln_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);// 
		
		
		// Stowage Plan Detail
		
		ArrayList stowagePlanDtlList = ControllerUtil.multiEntryCollectAll("stowagePlanDtl_grid_id",request);// M.E. ************************
		bean.setStowagePlanDtl(stowagePlanDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Stowage Plan Modified Successfully");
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
	* Date of Creation:		17-MAY-2012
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
		
		String[] pk = {pkValArry[0],pkValArry[1]};
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Stowage Plan Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Stowage Plan");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Stowage Plan Application...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	
	
	}
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,StowagePlanHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Show");
		return "show"; // Forward name
	}
		
		/*********************************************************************
		*
		* Method Name:			filteredShow
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				To display the records based on Show Page Filtered Parameters.  
		*
		********************************************************************/
		
		
		public String filteredShow(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			return null;
		}
		
		
		/*********************************************************************
		*
		* Method Name:			execute
		* Date of Creation:		17-MAY-2012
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
		* Date of Creation:		17-MAY-2012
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
			
			/* ****************************
			 * ADD PAGE VALIDATION Starts *
			 * ****************************/

			if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
				return validateAdd(request, response, atn, "add");
			}
			
			/* ADD PAGE :: DETAIL VALIDATION STARTS */
			
			if (vTask != null && vTask.equals("onOkClickForStowagePlanDetailOnAddPage")) 
			{
				return validateStowagePlanDtlForAdd(request, response, atn, "add");
			}
			/* ADD PAGE :: DETAIL VALIDATION ENDS */
			
			/* *****************************
			 * EDIT PAGE VALIDATION Starts *
			 * *****************************/
			if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
			{
				return validateEdit(request, response, atn, "edit");
			}
			
			
			/* EDIT PAGE :: DETAIL VALIDATION STARTS */
			
			if (vTask != null && vTask.equals("onOkClickForStowagePlanDtlOnEditPage"))
			{
				return validateStowagePlanDtlForEdit(request, response, atn, "edit");
			}
			
			/* EDIT PAGE :: DETAIL VALIDATION ENDS */
			return null;
		}
		
		/*********************************************************************
		*
		* Method Name:			validateAdd
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Add Page of Agent Delivery Order.  
		*
		********************************************************************/
		
		private Object validateAdd(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) 
		{
			// TODO Auto-generated method stub
			
			boolean found = false;
			
			if (actn != null)
			{
				bean = ((StowagePlanAction) actn).getBean();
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
					addFieldError("bean.imo_no","IMO No is required.");
					found = true;
				}
				/* 'IMO No' Field validation Ends */
				
				/* 'Call Sign/Vessel Code' Field validation Starts */
				if (bean.getCall_sign_vessel_code() == null || bean.getCall_sign_vessel_code().length() <= 0) {
					addFieldError("bean.call_sign_vessel_code","Call Sign is required.");
					found = true;
				}
				/* 'Call Sign/Vessel Code' Field validation Ends */
				
				/* 'Bill of Voyage Number' Field validation Starts */
				if (bean.getVoyage_number() == null || bean.getVoyage_number().length() <= 0) {
					addFieldError("bean.voyage_number","Bill of Voyage Number is required.");
					found = true;
				}
				/* 'Bill of Voyage Number' Field validation End */
			}
			
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			//================================================================
				if (found)
				{		
					String[] gridIds={"stowagePlanDtl_grid_id"};
					String[] ebeanClassName={StowagePlanDtlEBean.class.getName()};
					
					ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Add");
					
					try 
					{
						ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
					} catch (Exception e) 
					{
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
		* Method Name:			validateEdit
		* Date of Creation:		17-MAY-2012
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
				bean = ((StowagePlanAction) actn).getBean();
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
				String[] gridIds={"stowagePlanDtl_grid_id"};
				String[] ebeanClassName={StowagePlanDtlEBean.class.getName()};
				
				ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Edit");
				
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
		* Method Name:			validateStowagePlanDtlForAdd
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Add Page of Detail of Agent Delivery Order.  
		*
		********************************************************************/
		
		private Object validateStowagePlanDtlForAdd(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
			// TODO Auto-generated method stub
			
			boolean found = false, emptyDateField, inValidDate, notInRange=false , nan;
			
			if (actn != null)
			{
				detailBean = ((StowagePlanAction) actn).getDetailBean();
			}
			
			/* ***************************************
			 * Mandatory & Duplicate Field Validation Starts 
			 * *************************************** */
			if (detailBean != null) {
				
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
			/*Container No starts*/
			if(detailBean.getContainer_number().length() != 11 && detailBean.getContainer_number().length() != 0)
			{
				addFieldError("detailBean.container_number","Container Number should have 11 characters.");
				found = true;			
			}
			
			/*Container No End*/
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			nan = false;// Re-initialized flag variables to false.
			///////////////////////////////////////////////////////////////////////////
			/* 'Discharge Hook Number' Field validation Starts */
			if( detailBean.getDischarge_hook_no().isEmpty() == false || detailBean.getDischarge_hook_no().length() > 0 )
			{
				/* Iff 'Amount To Be Credited' is not an empty Field... */
				try
				{					
					
					if(Integer.parseInt(detailBean.getDischarge_hook_no()) > 99 || Integer.parseInt(detailBean.getDischarge_hook_no()) < 0)
					{
						notInRange = true;
					}
					
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if (nan || notInRange) {
					addFieldError("detailBean.discharge_hook_no","Discharge Hook Number should be between 0 to 99");
					found = true;
				}
			}
			nan=false;
			notInRange=false;
				
				/* 'Discharge Hook Number' Field validation End */	
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
			//================================================================
			ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Add");
			ControllerUtil.setActiveTag(request, "1");
			if (found)
			{		
				String[] gridIds={"stowagePlanDtl_grid_id"};
				String[] ebeanClassName={StowagePlanDtlEBean.class.getName()};
				
				try 
				{
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
				} catch (Exception e) 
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
		* Method Name:			validateStowagePlanDtlForEdit
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Edit Page of Detail of Agent Delivery Order.  
		*
		********************************************************************/
		
		private Object validateStowagePlanDtlForEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
			// TODO Auto-generated method stub
			
			boolean found = false, emptyDateField, inValidDate, notInRange=false , nan;
			
			if (actn != null)
			{
				detailBean = ((StowagePlanAction) actn).getDetailBean();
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
				///////////////////////////////////////////////////////////////////////////
				/* 'Discharge Hook Number' Field validation Starts */
				if( detailBean.getDischarge_hook_no().isEmpty() == false || detailBean.getDischarge_hook_no().length() > 0 )
				{
					/* Iff 'Amount To Be Credited' is not an empty Field... */
					try
					{					
						
						if(Integer.parseInt(detailBean.getDischarge_hook_no()) > 99 || Integer.parseInt(detailBean.getDischarge_hook_no()) < 0)
						{
							notInRange = true;
						}
						
					}
					catch(Exception ne)
					{
						nan = true;
					}
					if (nan || notInRange) {
						addFieldError("detailBean.discharge_hook_no","Discharge Hook Number should be between 0 to 99");
						found = true;
					}
				}
				nan=false;
				notInRange=false;
					
					/* 'Discharge Hook Number' Field validation End */	
				/* ***********************************
				 * Numeric Field Validation Starts 
				 * *********************************** */
				
				/*Container No starts*/
				if(detailBean.getContainer_number().length() != 11 && detailBean.getContainer_number().length() != 0)
				{
					addFieldError("detailBean.container_number","Container Number should have 11 characters.");
					found = true;			
				}
				
				/*Container No End*/
			//================================================================
			
			ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Edit");
			ControllerUtil.setActiveTag(request, "1");
			
			if (found)
			{		
				String[] gridIds={"stowagePlanDtl_grid_id"};
				String[] ebeanClassName={StowagePlanDtlEBean.class.getName()};
				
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
		* Method Name:			onOkClickForStowagePlanDetailOnAddPage
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
		*
		********************************************************************/
		
		public String onOkClickForStowagePlanDetailOnAddPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"add");
			ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Add");
			String ret = onOkClickForStowagePlanDtl(request,response,actn);
			return ret;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForStowagePlanDtlOnEditPage
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Agent Delivery Order Detail Tab of Edit Page.
		*
		********************************************************************/
		
		public String onOkClickForStowagePlanDtlOnEditPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Edit");
			String ret = onOkClickForStowagePlanDtl(request,response,actn);
			return ret;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForStowagePlanDtl
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				It is a common method for onOkClickForAgentDeliveryOrderDetailOnAddPage() and onOkClickForAgentDeliveryOrderDetailOnEditPage() method for Add and Edit page respectively.
		*
		********************************************************************/
		
		private String onOkClickForStowagePlanDtl(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			detailBean = ((StowagePlanAction) actn).getDetailBean();
			ControllerUtil.multiEntryAddEdit(actn,detailBean,"stowagePlanDtl_grid_id",request,
					StowagePlanDtlEBean.class.getName(),null,null,null);// M.E.
			
			((StowagePlanAction) actn).setDetailBean(null);
			ControllerUtil.setActiveTag(request, "1");
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		
		/*********************************************************************
		*
		* Method Name:			onGridClickForStowagePlanOnAddPage
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Add Page.
		*
		********************************************************************/
			
		public String onGridClickForStowagePlanOnAddPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Add");
			
			return onGridClickForStowagePlan(request,response,actn);
		}
		
		/*********************************************************************
		*
		* Method Name:			onGridClickForStowagePlanOnEditPage
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Edit Page.
		*
		********************************************************************/
		
		public String onGridClickForStowagePlanOnEditPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Edit");
			
			return onGridClickForStowagePlan(request,response,actn);
		}
		
		/*********************************************************************
		*
		* Method Name:			onGridClickForStowagePlan
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Page.
		* 
		********************************************************************/
			
		public String onGridClickForStowagePlan(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
																							
			ControllerUtil.multiEntryGet(actn, ((StowagePlanAction)actn).getDetailBean(), "stowagePlanDtl_grid_id", "bean", "detailBean", request);//AB:ME

			ControllerUtil.setActiveTag(request, "1");
			
			String docNumber = ((StowagePlanAction)actn).getDetailBean().getStopln_document_number();
			String ammendmentNo = ((StowagePlanAction)actn).getDetailBean().getStopln_amendment_number();
			
			String[] pkValArry = new String[2];
			pkValArry[0] = docNumber;
			pkValArry[1] = ammendmentNo;
			
			if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
			{
				StowagePlanHdrEBean ret = (StowagePlanHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
				
				/* Open Edit Page in View Mode Only when		  
				 * Status Flag will be S -> Submit
				 * */
				
				if(ret.getStatus_flag().equals("S"))
				{
					ControllerUtil.setPageName(request, "Stowage Plan.View");
					ControllerUtil.enableViewMode(request);				
				}
			}
			
			String[] gridIds={"stowagePlanDtl_grid_id"};
			String[] ebeanClassName={StowagePlanDtlEBean.class.getName()};
			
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
		* Method Name:			onGridDeleteClickForStowagePlan
		* Date of Creation:		17-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When DELETE icon clicked from Grid on Agent Delivery Order Detail Tab
		*
		********************************************************************/
		
		public String onGridDeleteClickForStowagePlan(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			ControllerUtil.multiEntryDelete(actn, StowagePlanDtlEBean.class, "stowagePlanDtl_grid_id", "bean", request);//M.E.
			String strPKs = (String) request.getParameter("pk");
			StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
			String[] pkValArry = new String[stPkValues.countTokens() + 1];
			Object ret = null;
			
			if(pkValArry.length > 1)
			{
				int i = 0;
				while (stPkValues.hasMoreTokens())
					pkValArry[i++] = stPkValues.nextToken();
							
//				pkValArry[i] = "StowagePlanDtlEBean";
				
				ret = objLocalRemote.delete(pkValArry);
			}
			
			if (ret == null || ((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Stowage Plan Detail Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			} 
			else
			{
				ArrayList al = new ArrayList();
				al.add("Cannot Delete Stowage Plan Detail");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
			}
			
			ControllerUtil.setActiveTag(request, "1");
			String gridIds[]={"stowagePlanDtl_grid_id"};
			String ebeanClassName[]={StowagePlanDtlEBean.class.getName()};
			
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
			
			if(ControllerUtil.multiEntryGetForward(request).equals("add"))
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Add" );
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Stowage Plan.Edit" );
			}
			
			return ControllerUtil.multiEntryGetForward(request);
		}
		
	
		
		
	}
