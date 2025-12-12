/*********************************************************************
*
* File Name:				AgentDeliveryOrderAction.java 
* Date of Creation:		    05-MAY-2012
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
package controller.portOperation.application.agentDeliveryOrder;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.math.BigDecimal;
import java.math.BigInteger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderDetailEBean;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderEBean;
import model.portOperation.application.agentDeliveryOrder.IAgentDeliveryOrderSBeanGeneric;
import model.portOperation.common.PortInfoViewEBean;
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class AgentDeliveryOrderAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	IAgentDeliveryOrderSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc,foreignCostalDesc,deliveryOrderExamDesc,containerisedDesc,freightPaidDesc,
	directTransitDesc,stageDesc,stampDutyDesc;
	
	private AgentDeliveryOrderEBean bean;
	private AgentDeliveryOrderDetailEBean detailBean;
	
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Agent Delivery Order.Upload";
	
	public AgentDeliveryOrderAction()  // No Argument Constructor of The Class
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
	public ArrayList<CntCombo> getForeignCostalDesc() {
		return foreignCostalDesc;
	}
	public void setForeignCostalDesc(ArrayList<CntCombo> foreignCostalDesc) {
		this.foreignCostalDesc = foreignCostalDesc;
	}
	public ArrayList<CntCombo> getDeliveryOrderExamDesc() {
		return deliveryOrderExamDesc;
	}
	public void setDeliveryOrderExamDesc(ArrayList<CntCombo> deliveryOrderExamDesc) {
		this.deliveryOrderExamDesc = deliveryOrderExamDesc;
	}
	public ArrayList<CntCombo> getContainerisedDesc() {
		return containerisedDesc;
	}
	public void setContainerisedDesc(ArrayList<CntCombo> containerisedDesc) {
		this.containerisedDesc = containerisedDesc;
	}
	public ArrayList<CntCombo> getFreightPaidDesc() {
		return freightPaidDesc;
	}
	public void setFreightPaidDesc(ArrayList<CntCombo> freightPaidDesc) {
		this.freightPaidDesc = freightPaidDesc;
	}
	public ArrayList<CntCombo> getDirectTransitDesc() {
		return directTransitDesc;
	}
	public void setDirectTransitDesc(ArrayList<CntCombo> directTransitDesc) {
		this.directTransitDesc = directTransitDesc;
	}
	public ArrayList<CntCombo> getStageDesc() {
		return stageDesc;
	}
	public void setStageDesc(ArrayList<CntCombo> stageDesc) {
		this.stageDesc = stageDesc;
	}
	public ArrayList<CntCombo> getStampDutyDesc() {
		return stampDutyDesc;
	}
	public void setStampDutyDesc(ArrayList<CntCombo> stampDutyDesc) {
		this.stampDutyDesc = stampDutyDesc;
	}
	public AgentDeliveryOrderEBean getBean() {
		return bean;
	}
	public void setBean(AgentDeliveryOrderEBean bean) {
		this.bean = bean;
	}
	public AgentDeliveryOrderDetailEBean getDetailBean() {
		return detailBean;
	}
	public void setDetailBean(AgentDeliveryOrderDetailEBean detailBean) {
		this.detailBean = detailBean;
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		statusFlagDesc = new ArrayList<CntCombo>();
		foreignCostalDesc = new ArrayList<CntCombo>();
		deliveryOrderExamDesc = new ArrayList<CntCombo>();
		
		/*Detail Tab Drop Down Starts Here*/
		containerisedDesc = new ArrayList<CntCombo>();
		freightPaidDesc = new ArrayList<CntCombo>();		
		directTransitDesc = new ArrayList<CntCombo>();
		stageDesc = new ArrayList<CntCombo>();
		stampDutyDesc = new ArrayList<CntCombo>();
		/*Detail Tab Drop Down Ends Here*/
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		foreignCostalDesc.add(new CntCombo("F", "Foreign"));
		foreignCostalDesc.add(new CntCombo("C", "Costal"));
		
		deliveryOrderExamDesc.add(new CntCombo("Y", "Yes"));
		deliveryOrderExamDesc.add(new CntCombo("N", "No"));
		
		/*Detail Tab Drop Down Starts Here*/
		containerisedDesc.add(new CntCombo("Y", "Yes"));
		containerisedDesc.add(new CntCombo("N", "No"));
		
		freightPaidDesc.add(new CntCombo("Y", "Yes"));
		freightPaidDesc.add(new CntCombo("N", "No"));
		
		directTransitDesc.add(new CntCombo("D", "Direct"));
		directTransitDesc.add(new CntCombo("T", "Transit"));
		
		stageDesc.add(new CntCombo("F", "Full Delivery"));
		stageDesc.add(new CntCombo("P", "Part Delivery"));
		
		stampDutyDesc.add(new CntCombo("Y", "Yes"));
		stampDutyDesc.add(new CntCombo("N", "No"));
		/*Detail Tab Drop Down Ends Here*/
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAgentDeliveryOrderSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AgentDeliveryOrderSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAgentDeliveryOrderSBeanGeneric) obj;

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Add");
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((AgentDeliveryOrderAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
		// Agent Delivery Order Detail 
		
				ArrayList agentDeliveryOrderDtlList = ControllerUtil.multiEntryCollectAll("agentDeliveryOrderDtl_grid_id",request);// M.E. ************************
				bean.setAgentDeliveryOrderDtl(agentDeliveryOrderDtlList);				
				
				ControllerUtil.setAuditInfo(request, bean);
				
				Object ret = objLocalRemote.add(bean);
				
				if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,
							"Agent Delivery Order Added Successfully "+((String[])ret)[1]);
				} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);	
					return "add";
				}
				
				ControllerUtil.multiEntryClean(request);
				((AgentDeliveryOrderAction) actn).setBean(null);
				
				ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Add");
				return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		07-MAY-2012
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
		
		AgentDeliveryOrderEBean ret = (AgentDeliveryOrderEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		ArrayList agentDeliveryOrderDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAgentDeliveryOrderDtl().toArray(), AgentDeliveryOrderDetailEBean.class.getName());
		
		ret.setAgentDeliveryOrderDtl(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"agentDeliveryOrderDtl_grid_id",agentDeliveryOrderDtlList,AgentDeliveryOrderDetailEBean.class.getName());
			((AgentDeliveryOrderAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("agentDeliveryOrderDtl_grid_id", request, agentDeliveryOrderDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Edit");
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.View");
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
			bean = ((AgentDeliveryOrderAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
		
		AgentDeliveryOrderEBean oldBean = (AgentDeliveryOrderEBean) objLocalRemote.getByPK(new String[] {bean.getAgdord_document_number(),bean.getAgdord_ammendment_no()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Agent Delivery Order Detail
		
		ArrayList agentDeliveryOrderDtlList = ControllerUtil.multiEntryCollectAll("agentDeliveryOrderDtl_grid_id",request);// M.E. ************************
		bean.setAgentDeliveryOrderDtl(agentDeliveryOrderDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Agent Delivery Order Modified Successfully");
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
	* Date of Creation:		07-MAY-2012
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
				ArrayList al = new ArrayList();
				al.add("Agent Delivery Order Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Agent Delivery Order");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Agent Delivery Order Application...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Show");
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String adoDocNo = request.getParameter("agdord_document_number_rs");
		String adoAmmNo = request.getParameter("agdord_ammendment_no_rs");
		String vcn = request.getParameter("vcn_rs");
		String callSignVcode = request.getParameter("call_sign_vessel_code_rs");
		String imoNumber = request.getParameter("imo_number_rs");
		String statFlag = request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(adoDocNo == null)
			adoDocNo ="";
		if(adoAmmNo == null)
			adoAmmNo ="";
		if(vcn == null)
			vcn ="";
		if(callSignVcode == null)
			callSignVcode ="";
		if(imoNumber == null)
			imoNumber ="";
		if(statFlag == null)
			statFlag ="";
		
		String[] obArry = {
				adoDocNo,
				adoAmmNo,
				vcn,
				callSignVcode,
				imoNumber,
				statFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AgentDeliveryOrderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Show");
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		05-MAY-2012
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
	* Date of Creation:		05-MAY-2012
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
		
		if (vTask != null && vTask.equals("onOkClickForAgentDeliveryOrderDetailOnAddPage")) 
		{
			return validateAgentDeliveryOrderDtlForAdd(request, response, atn, "add");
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
		
		if (vTask != null && vTask.equals("onOkClickForAgentDeliveryOrderDetailOnEditPage"))
		{
			return validateAgentDeliveryOrderDtlForEdit(request, response, atn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		05-MAY-2012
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
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan;
		
		if (actn != null)
		{
			bean = ((AgentDeliveryOrderAction) actn).getBean();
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
			
			/* 'Call Sign' Field validation Starts */
			if (bean.getCall_sign_vessel_code() == null || bean.getCall_sign_vessel_code().length() <= 0) {
				addFieldError("bean.call_sign_vessel_code","Call Sign is required.");
				found = true;
			}
			/* 'Call Sign' Field validation Ends */
			
			/* 'IMO Number' Field validation Starts */
			if (bean.getImo_number() == null || bean.getImo_number().length() <= 0) {
				addFieldError("bean.imo_number","IMO Number is required.");
				found = true;
			}
			/* 'IMO Number' Field validation Ends */
			
			/* 'Bill of Ladding No' Field validation Starts */
			if (bean.getBill_of_lading_no() == null || bean.getBill_of_lading_no().length() <= 0) {
				addFieldError("bean.bill_of_lading_no","Bill of Ladding No is required.");
				found = true;
			}
			else
			{
				/* Duplicate Checking for 'Bill_Of_Lading_Number' */
				Boolean result =  objLocalRemote.checkBLNoAdd(bean); 
				if(result == true)
				{
					addFieldError("bean.bill_of_lading_no","Bill Of Lading Number already exists.");
					found = true;
				}
			}
			/* 'Bill of Ladding No' Field validation Ends */
			
			/* 'Bill of Ladding Date' Field validation Starts */
			if (bean.getBill_of_lading_date_s() == null || bean.getBill_of_lading_date_s().length() <= 0) {
				addFieldError("bean.bill_of_lading_date_s","Bill of Ladding Date is required.");
				found = true;
			}
			else
			{
				/* Duplicate Checking for 'Bill_Of_Lading_Date' */
				Boolean result =  objLocalRemote.checkBLNoAdd(bean); 
				if(result == true)
				{
					addFieldError("bean.bill_of_lading_date_s","Bill Of Lading Date already exists.");
					found = true;
				}
			}
			/* 'Bill of Ladding Date' Field validation Ends */
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		
		nan = false; // Re-initialized flag variables to false.
		
		/* 'IGM Number' Field validation Starts */
		if( bean.getIgm_number().isEmpty() == false || bean.getIgm_number().length() > 0)
		{
			/* Iff 'IGM Number' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getIgm_number());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_number","IGM Number should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'IGM Number' Field validation Ends */
		
		nan = false;
		/* 'IGM Line Number' Field validation Starts */
		if( bean.getIgm_line_number().isEmpty() == false || bean.getIgm_line_number().length() > 0)
		{
			/* Iff 'IGM Line Number' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getIgm_line_number());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_line_number","IGM Line Number should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'IGM Line Number' Field validation Ends */
		
		nan = false;
		/* 'IGM Sub Line Number' Field validation Starts */
		if( bean.getIgm_sub_line_number().isEmpty() == false || bean.getIgm_sub_line_number().length() > 0)
		{
			/* Iff 'IGM Sub Line Number' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getIgm_sub_line_number());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_sub_line_number","IGM Sub Line Number should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'IGM Sub Line Number' Field validation Ends */
		
		nan = false;
		/* 'House Bill Of Ladding' Field validation Starts */
		if( bean.getHouse_bill_of_lading().isEmpty() == false || bean.getHouse_bill_of_lading().length() > 0)
		{
			/* Iff 'House Bill Of Ladding' is not an empty Field... */
			try
			{	
				new BigInteger(bean.getHouse_bill_of_lading());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.house_bill_of_lading","House Bill Of Ladding should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'House Bill Of Ladding' Field validation Ends */
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * IGM Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getIgm_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getIgm_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'IGM Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.igm_date_s","IGM Date should be less than or equal to Current Date.");
			found = true;
		}
		/* IGM Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Delivery Order Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getDelivery_order_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getDelivery_order_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Delivery Order Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.delivery_order_date_s","Delivery Order Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Delivery Order Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Bill of Ladding Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getBill_of_lading_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getBill_of_lading_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Bill of Ladding Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.bill_of_lading_date_s","Bill of Ladding Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Bill of Ladding Date Validation Ends*/
		
		/* Validation Logic:: 
		 * House Bill Of Ladding Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getHouse_bill_of_lading_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getHouse_bill_of_lading_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'House Bill Of Ladding Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.house_bill_of_lading_date_s","House Bill Of Ladding Date should be less than or equal to Current Date.");
			found = true;
		}
		/* House Bill Of Ladding Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Validity Period Upto > Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getValidity_period_up_to_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getValidity_period_up_to().compareTo(new Date()) <= 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Validity Period Upto' is greater than Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.validity_period_up_to_s","Validity Period Upto should be greater than Current Date.");
			found = true;
		}
		/* Validity Period Upto Validation Ends*/
		
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		if (found)
		{		
			String[] gridIds={"agentDeliveryOrderDtl_grid_id"};
			String[] ebeanClassName={AgentDeliveryOrderDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request,"PortOperation.Application.Agent Delivery Order.Add");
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
	* Date of Creation:		05-MAY-2012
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
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan;
		
		if (actn != null)
		{
			bean = ((AgentDeliveryOrderAction) actn).getBean();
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
			
			/* 'Call Sign' Field validation Starts */
			if (bean.getCall_sign_vessel_code() == null || bean.getCall_sign_vessel_code().length() <= 0) {
				addFieldError("bean.call_sign_vessel_code","Call Sign is required.");
				found = true;
			}
			/* 'Call Sign' Field validation Ends */
			
			/* 'IMO Number' Field validation Starts */
			if (bean.getImo_number() == null || bean.getImo_number().length() <= 0) {
				addFieldError("bean.imo_number","IMO Number is required.");
				found = true;
			}
			/* 'IMO Number' Field validation Ends */
			
			/* 'Bill of Ladding No' Field validation Starts */
			if (bean.getBill_of_lading_no() == null || bean.getBill_of_lading_no().length() <= 0) {
				addFieldError("bean.bill_of_lading_no","Bill of Ladding No is required.");
				found = true;
			}
			else
			{
				/* Duplicate Checking for 'Bill_Of_Lading_Number' */
				Boolean result =  objLocalRemote.checkBLNoEdit(bean); 
				if(result == true)
				{
					addFieldError("bean.bill_of_lading_no","Bill Of Lading Number already exists.");
					found = true;
				}
			}
			/* 'Bill of Ladding No' Field validation Ends */
			
			/* 'Bill of Ladding Date' Field validation Starts */
			if (bean.getBill_of_lading_date_s() == null || bean.getBill_of_lading_date_s().length() <= 0) {
				addFieldError("bean.bill_of_lading_date_s","Bill of Ladding Date is required.");
				found = true;
			}
			else
			{
				/* Duplicate Checking for 'Bill_Of_Lading_Date' */
				Boolean result =  objLocalRemote.checkBLNoEdit(bean); 
				if(result == true)
				{
					addFieldError("bean.bill_of_lading_date_s","Bill Of Lading Date already exists.");
					found = true;
				}
			}
			/* 'Bill of Ladding Date' Field validation Ends */
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		
		nan = false; // Re-initialized flag variables to false.
		
		/* 'IGM Number' Field validation Starts */
		if( bean.getIgm_number().isEmpty() == false || bean.getIgm_number().length() > 0)
		{
			/* Iff 'IGM Number' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getIgm_number());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_number","IGM Number should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'IGM Number' Field validation Ends */
		
		nan = false;
		/* 'IGM Line Number' Field validation Starts */
		if( bean.getIgm_line_number().isEmpty() == false || bean.getIgm_line_number().length() > 0)
		{
			/* Iff 'IGM Line Number' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getIgm_line_number());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_line_number","IGM Line Number should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'IGM Line Number' Field validation Ends */
		
		nan = false;
		/* 'IGM Sub Line Number' Field validation Starts */
		if( bean.getIgm_sub_line_number().isEmpty() == false || bean.getIgm_sub_line_number().length() > 0)
		{
			/* Iff 'IGM Sub Line Number' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getIgm_sub_line_number());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_sub_line_number","IGM Sub Line Number should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'IGM Sub Line Number' Field validation Ends */
		
		nan = false;
		/* 'House Bill Of Lading' Field validation Starts */
		if( bean.getHouse_bill_of_lading().isEmpty() == false || bean.getHouse_bill_of_lading().length() > 0)
		{
			/* Iff 'House Bill Of Lading' is not an empty Field... */
			try
			{					
				new BigInteger(bean.getHouse_bill_of_lading());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.house_bill_of_lading","House Bill Of Lading should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'House Bill Of Lading' Field validation Ends */
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * IGM Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getIgm_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getIgm_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'IGM Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.igm_date_s","IGM Date should be less than or equal to Current Date.");
			found = true;
		}
		/* IGM Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Delivery Order Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getDelivery_order_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getDelivery_order_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Delivery Order Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.delivery_order_date_s","Delivery Order Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Delivery Order Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Bill of Ladding Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getBill_of_lading_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getBill_of_lading_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Bill of Ladding Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.bill_of_lading_date_s","Bill of Ladding Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Bill of Ladding Date Validation Ends*/
		
		/* Validation Logic:: 
		 * House Bill Of Ladding Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getHouse_bill_of_lading_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getHouse_bill_of_lading_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'House Bill Of Ladding Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.house_bill_of_lading_date_s","House Bill Of Ladding Date should be less than or equal to Current Date.");
			found = true;
		}
		/* House Bill Of Ladding Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Validity Period Upto > Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getValidity_period_up_to_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getValidity_period_up_to().compareTo(new Date()) <= 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Validity Period Upto' is greater than Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.validity_period_up_to_s","Validity Period Upto should be greater than Current Date.");
			found = true;
		}
		/* Validity Period Upto Validation Ends*/
		
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		if (found)
		{		
			String[] gridIds={"agentDeliveryOrderDtl_grid_id"};
			String[] ebeanClassName={AgentDeliveryOrderDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request,"PortOperation.Application.Agent Delivery Order.Edit");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAgentDeliveryOrderDtlForAdd
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Detail of Agent Delivery Order.  
	*
	********************************************************************/
	
	private Object validateAgentDeliveryOrderDtlForAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan,notInRange,negNumber,nonNumber,emptyDateField,inValidDate,noSize;
		boolean wrongFormat = false;
		
		if (actn != null)
		{
			detailBean = ((AgentDeliveryOrderAction) actn).getDetailBean();
		}
		
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
		if (detailBean != null) {
			
			if (detailBean.getName_of_consignee() == null || detailBean.getName_of_consignee().length() <= 0) {
				addFieldError("detailBean.name_of_consignee","Name Of Consignee is required.");
				found = true;
			}
			
			if (detailBean.getConsignee_address_1() == null || detailBean.getConsignee_address_1().length() <= 0) {
				addFieldError("detailBean.consignee_address_1","Consignee Address1 is required.");
				found = true;
			}
			
			if (detailBean.getConsignee_city() == null || detailBean.getConsignee_city().length() <= 0) {
				addFieldError("detailBean.consignee_city","Consignee City is required.");
				found = true;
			}
			
			if (detailBean.getPort_of_loading() == null || detailBean.getPort_of_loading().length() <= 0) {
				addFieldError("detailBean.port_of_loading","Port of Loading is required.");
				found = true;
			}
			
			if (detailBean.getPort_of_discharge() == null || detailBean.getPort_of_discharge().length() <= 0) {
				addFieldError("detailBean.port_of_discharge","Port of Discharge is required.");
				found = true;
			}
			
			if (detailBean.getCargo_description() == null || detailBean.getCargo_description().length() <= 0) {
				addFieldError("detailBean.cargo_description","Cargo Description is required.");
				found = true;
			}
			
			if (detailBean.getMarks_and_numbers() == null || detailBean.getMarks_and_numbers().length() <= 0) {
				addFieldError("detailBean.marks_and_numbers","Marks and Number is required.");
				found = true;
			}
			
			if (detailBean.getFreight_paid() == null || detailBean.getFreight_paid().length() <= 0) {
				addFieldError("detailBean.freight_paid","Freight Paid is required.");
				found = true;
			}
			
			if (detailBean.getStamp_duty() == null || detailBean.getStamp_duty().length() <= 0) {
				addFieldError("detailBean.stamp_duty","Stamp Duty is required.");
				found = true;
			}
			
			if (detailBean.getDelivery_to() == null || detailBean.getDelivery_to().length() <= 0) {
				addFieldError("detailBean.delivery_to","Delivery To is required.");
				found = true;
			}
			
			if (detailBean.getTotal_gross_weight() == null || detailBean.getTotal_gross_weight().length() <= 0) {
				addFieldError("detailBean.total_gross_weight","	Total Gross Weight is required.");
				found = true;
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		
		/* 'Number Of Packages' Field validation Starts */
		if( detailBean.getNumber_of_packages().isEmpty() == false || detailBean.getNumber_of_packages().length() > 0)
		{
			/* Iff 'Number Of Packages' is not an empty Field... */
			try
			{					
				Integer.parseInt(detailBean.getNumber_of_packages());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("detailBean.number_of_packages","Number Of Packages should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Number Of Packages' Field validation Ends */
		
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		/* 'Stamp Duty Paid' Field validation Starts */
		if( detailBean.getStamp_duty_paid().isEmpty() == false || detailBean.getStamp_duty_paid().length() > 0)
		{
			/* Iff 'Stamp Duty Paid' is not an empty Field... */
			try
			{					
				BigDecimal sdp1 = new BigDecimal(detailBean.getStamp_duty_paid());
				BigDecimal sdp2 = new BigDecimal("100000000000");
				//float x = 100000000000;
				if (sdp1.doubleValue() <= 0
						|| sdp1.doubleValue() >= sdp2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = detailBean.getStamp_duty_paid().length();
			    int indexOfDecimalPt = detailBean.getStamp_duty_paid().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || detailBean.getStamp_duty_paid().startsWith("0"))
			    {
				    wrongFormat = true;
			    }
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan || notInRange || wrongFormat)
			{
				ControllerUtil.setActiveTag(request, "1");
				addFieldError("detailBean.stamp_duty_paid","Stamp Duty Paid should be numeric and must be between 1 to 99999999999.99.");
				found = true;
			}
		}// End Of If Block.
		/* 'Stamp Duty Paid' Field validation Ends */
		
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		/* 'Total Gross Weight' Field validation Starts */
		if( detailBean.getTotal_gross_weight().isEmpty() == false || detailBean.getTotal_gross_weight().length() > 0)
		{
			/* Iff 'Total Gross Weight' is not an empty Field... */
			try
			{					
				BigDecimal tgw = new BigDecimal(Double.parseDouble(detailBean.getTotal_gross_weight()));
				if(tgw.doubleValue() <= 0 || tgw.doubleValue() >= 100000000)
				{
					notInRange = true;
				}
				
				//Check Format
				int size = detailBean.getTotal_gross_weight().length();
			    int indexOfDecimalPt = detailBean.getTotal_gross_weight().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || detailBean.getTotal_gross_weight().startsWith("0"))
			    {
				    wrongFormat = true;
			    }
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan || notInRange || wrongFormat)
			{
				ControllerUtil.setActiveTag(request, "1");
				addFieldError("detailBean.total_gross_weight","Total Gross Weight should be numeric and must be between 1 to 99999999.99.");
				found = true;
			}
		}// End Of If Block.
		/* 'Total Gross Weight' Field validation Ends */
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Receipt Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getReceipt_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(detailBean.getReceipt_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Receipt Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.receipt_date_s","Receipt Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Receipt Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Stamp Duty Paid Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getStamp_duty_paid_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(detailBean.getStamp_duty_paid_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Stamp Duty Paid Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.stamp_duty_paid_date_s","Stamp Duty Paid Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Stamp Duty Paid Date Validation Ends*/
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		noSize = false;
		wrongFormat = false;
		if(detailBean.getContainer_no().isEmpty() == false || detailBean.getContainer_no().length() > 0)
		{
			String s = detailBean.getContainer_no();
			try
			{	
				int size = detailBean.getContainer_no().length();
				if(size == 11)
				{
					 Pattern p = Pattern.compile("[^A-Za-z0-9]");
					 Matcher m = p.matcher(s);
					 boolean b = m.find();

					 if (b)
						 wrongFormat = true;
				}
				else
					noSize = true; 
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			if(noSize || wrongFormat)
			{
				ControllerUtil.setActiveTag(request, "1");
				addFieldError("detailBean.container_no","Container No should be of 11 digit Alphanumeric and Should not contain any special Character.");
				found = true;
			}
		}
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"agentDeliveryOrderDtl_grid_id"};
			String[] ebeanClassName={AgentDeliveryOrderDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request,"PortOperation.Application.Agent Delivery Order.Add");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAgentDeliveryOrderDtlForEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Detail of Agent Delivery Order.  
	*
	********************************************************************/
	
	private Object validateAgentDeliveryOrderDtlForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan,notInRange,emptyDateField,inValidDate,noSize;
		boolean wrongFormat = false;
		
		if (actn != null)
		{
			detailBean = ((AgentDeliveryOrderAction) actn).getDetailBean();
		}

		/* ***************************************
		 * Mandatory Field Validation Starts 
		 * *************************************** */
		if (detailBean != null) {
			
			if (detailBean.getName_of_consignee() == null || detailBean.getName_of_consignee().length() <= 0) {
				addFieldError("detailBean.name_of_consignee","Name Of Consignee is required.");
				found = true;
			}
			
			if (detailBean.getConsignee_address_1() == null || detailBean.getConsignee_address_1().length() <= 0) {
				addFieldError("detailBean.consignee_address_1","Consignee Address1 is required.");
				found = true;
			}
			
			if (detailBean.getConsignee_city() == null || detailBean.getConsignee_city().length() <= 0) {
				addFieldError("detailBean.consignee_city","Consignee City is required.");
				found = true;
			}
			
			if (detailBean.getPort_of_loading() == null || detailBean.getPort_of_loading().length() <= 0) {
				addFieldError("detailBean.port_of_loading","Port of Loading is required.");
				found = true;
			}
			
			if (detailBean.getPort_of_discharge() == null || detailBean.getPort_of_discharge().length() <= 0) {
				addFieldError("detailBean.port_of_discharge","Port of Discharge is required.");
				found = true;
			}
			
			if (detailBean.getCargo_description() == null || detailBean.getCargo_description().length() <= 0) {
				addFieldError("detailBean.cargo_description","Cargo Description is required.");
				found = true;
			}
			
			if (detailBean.getMarks_and_numbers() == null || detailBean.getMarks_and_numbers().length() <= 0) {
				addFieldError("detailBean.marks_and_numbers","Marks and Number is required.");
				found = true;
			}
			
			if (detailBean.getFreight_paid() == null || detailBean.getFreight_paid().length() <= 0) {
				addFieldError("detailBean.freight_paid","Freight Paid is required.");
				found = true;
			}
			
			if (detailBean.getStamp_duty() == null || detailBean.getStamp_duty().length() <= 0) {
				addFieldError("detailBean.stamp_duty","Stamp Duty is required.");
				found = true;
			}
			
			if (detailBean.getDelivery_to() == null || detailBean.getDelivery_to().length() <= 0) {
				addFieldError("detailBean.delivery_to","Delivery To is required.");
				found = true;
			}
			
			if (detailBean.getTotal_gross_weight() == null || detailBean.getTotal_gross_weight().length() <= 0) {
				addFieldError("detailBean.total_gross_weight","	Total Gross Weight is required.");
				found = true;
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		
		/* 'Number Of Packages' Field validation Starts */
		if( detailBean.getNumber_of_packages().isEmpty() == false || detailBean.getNumber_of_packages().length() > 0)
		{
			/* Iff 'Number Of Packages' is not an empty Field... */
			try
			{					
				Integer.parseInt(detailBean.getNumber_of_packages());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("detailBean.number_of_packages","Number Of Packages should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Number Of Packages' Field validation Ends */
		
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		/* 'Stamp Duty Paid' Field validation Starts */
		if( detailBean.getStamp_duty_paid().isEmpty() == false || detailBean.getStamp_duty_paid().length() > 0)
		{
			/* Iff 'Stamp Duty Paid' is not an empty Field... */
			try
			{					
				BigDecimal sdp1 = new BigDecimal(detailBean.getStamp_duty_paid());
				BigDecimal sdp2 = new BigDecimal("100000000000");
				//float x = 100000000000;
				if (sdp1.doubleValue() <= 0
						|| sdp1.doubleValue() >= sdp2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = detailBean.getStamp_duty_paid().length();
			    int indexOfDecimalPt = detailBean.getStamp_duty_paid().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || detailBean.getStamp_duty_paid().startsWith("0"))
			    {
				    wrongFormat = true;
			    }
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan || notInRange || wrongFormat)
			{
				ControllerUtil.setActiveTag(request, "1");
				addFieldError("detailBean.stamp_duty_paid","Stamp Duty Paid should be numeric and must be between 1 to 99999999999.99.");
				found = true;
			}
		}// End Of If Block.
		/* 'Stamp Duty Paid' Field validation Ends */
		
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		/* 'Total Gross Weight' Field validation Starts */
		if( detailBean.getTotal_gross_weight().isEmpty() == false || detailBean.getTotal_gross_weight().length() > 0)
		{
			/* Iff 'Total Gross Weight' is not an empty Field... */
			try
			{					
				BigDecimal tgw = new BigDecimal(Double.parseDouble(detailBean.getTotal_gross_weight()));
				if(tgw.doubleValue() <= 0 || tgw.doubleValue() >= 100000000)
				{
					notInRange = true;
				}
				
				//Check Format
				int size = detailBean.getTotal_gross_weight().length();
			    int indexOfDecimalPt = detailBean.getTotal_gross_weight().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || detailBean.getTotal_gross_weight().startsWith("0"))
			    {
				    wrongFormat = true;
			    }
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan || notInRange || wrongFormat)
			{
				ControllerUtil.setActiveTag(request, "1");
				addFieldError("detailBean.total_gross_weight","Total Gross Weight should be numeric and must be between 1 to 99999999.99.");
				found = true;
			}
		}// End Of If Block.
		/* 'Total Gross Weight' Field validation Ends */
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Receipt Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getReceipt_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(detailBean.getReceipt_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Receipt Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.receipt_date_s","Receipt Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Receipt Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Stamp Duty Paid Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(detailBean.getStamp_duty_paid_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(detailBean.getStamp_duty_paid_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Stamp Duty Paid Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("detailBean.stamp_duty_paid_date_s","Stamp Duty Paid Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Stamp Duty Paid Date Validation Ends*/
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		noSize = false;
		wrongFormat = false;
		if(detailBean.getContainer_no().isEmpty() == false || detailBean.getContainer_no().length() > 0)
		{
			String s = detailBean.getContainer_no();
			try
			{	
				int size = detailBean.getContainer_no().length();
				if(size == 11)
				{
					 Pattern p = Pattern.compile("[^A-Za-z0-9]");
					 Matcher m = p.matcher(s);
					 boolean b = m.find();

					 if (b)
						 wrongFormat = true;
				}
				else
					noSize = true; 
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			if(noSize || wrongFormat)
			{
				ControllerUtil.setActiveTag(request, "1");
				addFieldError("detailBean.container_no","Container No should be of 11 digit Alphanumeric and Should not contain any special Character.");
				found = true;
			}
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"agentDeliveryOrderDtl_grid_id"};
			String[] ebeanClassName={AgentDeliveryOrderDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request,"PortOperation.Application.Agent Delivery Order.Edit");
     		return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentDeliveryOrderDetailOnAddPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForAgentDeliveryOrderDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Add");
		String ret = onOkClickForAgentDeliveryOrderDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentDeliveryOrderDetailOnEditPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Agent Delivery Order Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForAgentDeliveryOrderDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Edit");
		String ret = onOkClickForAgentDeliveryOrderDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentDeliveryOrderDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForAgentDeliveryOrderDetailOnAddPage() and onOkClickForAgentDeliveryOrderDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForAgentDeliveryOrderDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((AgentDeliveryOrderAction) actn).getDetailBean();
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"agentDeliveryOrderDtl_grid_id",request,
				AgentDeliveryOrderDetailEBean.class.getName(),null,null,null);// M.E.
		
		((AgentDeliveryOrderAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentDeliveryOrderOnAddPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentDeliveryOrderOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Add");
		
		return onGridClickForAgentDeliveryOrder(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentDeliveryOrderOnEditPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentDeliveryOrderOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.Edit");
		
		return onGridClickForAgentDeliveryOrder(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentDeliveryOrder
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentDeliveryOrder(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((AgentDeliveryOrderAction)actn).getDetailBean(), "agentDeliveryOrderDtl_grid_id", "bean", "detailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String docNumber = ((AgentDeliveryOrderAction)actn).getDetailBean().getAgdord_document_number();
		String ammendmentNo = ((AgentDeliveryOrderAction)actn).getDetailBean().getAgdord_ammendment_no();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			AgentDeliveryOrderEBean ret = (AgentDeliveryOrderEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
			/* Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * */
			
			if(ret.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request, "PortOperation.Application.Agent Delivery Order.View");
				ControllerUtil.enableViewMode(request);				
			}
		}
		
		String[] gridIds={"agentDeliveryOrderDtl_grid_id"};
		String[] ebeanClassName={AgentDeliveryOrderDetailEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForAgentDeliveryOrder
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Agent Delivery Order Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForAgentDeliveryOrder(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, AgentDeliveryOrderDetailEBean.class, "agentDeliveryOrderDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "AgentDeliveryOrderDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Agent delivery Order Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Agent Delivery Order Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPackageTypeCode
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPackageTypeCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePackageCodeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PCSPackageTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupISOCodeOfContainer
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupISOCodeOfContainer(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateContainerISOCodeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerISOCodeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVIAVCN
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVIAVCN(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateVIAVCNLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPortOfLoading
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPortOfLoading(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePortLoadingLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPortOfDischarge
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPortOfDischarge(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePortDischargeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCHACode
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupCHACode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCHACodeLookup(params);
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
	* Method Name:			lookupIECode
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupIECode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateIECodeLookup(params);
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
	* Method Name:			upload
	* Date of Creation:		21-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		21-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((AgentDeliveryOrderAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
			//Procedure Call
			ControllerUtil.setPageSuccessMessage(request,"Uploaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((AgentDeliveryOrderAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('AGDORD')}");
				cs.execute();
				conn.close();

				return new String[] { "success",""};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}// End of Method.
	//XML Upload ends
}
