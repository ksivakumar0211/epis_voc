/*********************************************************************
*
* File Name:				OutOfChargeAction.java 
* Date of Creation:		    12-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Out Of Charge Application Page's request 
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

package controller.portOperation.application.outOfCharge;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.outOfCharge.IOutOfChargeSBeanGeneric;
import model.portOperation.application.outOfCharge.OutOfChargeCargoDtlEBean;
import model.portOperation.application.outOfCharge.OutOfChargeContainerDtlEBean;
import model.portOperation.application.outOfCharge.OutOfChargeHdrEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class OutOfChargeAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	IOutOfChargeSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	
	private OutOfChargeHdrEBean bean;
	private OutOfChargeCargoDtlEBean cargoDetailBean;
	private OutOfChargeContainerDtlEBean contDetailBean;
	
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Out Of Charge.Upload";
	
	public OutOfChargeAction()  // No Argument Constructor of The Class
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

	public OutOfChargeHdrEBean getBean() {
		return bean;
	}

	public void setBean(OutOfChargeHdrEBean bean) {
		this.bean = bean;
	}

	public OutOfChargeCargoDtlEBean getCargoDetailBean() {
		return cargoDetailBean;
	}

	public void setCargoDetailBean(OutOfChargeCargoDtlEBean cargoDetailBean) {
		this.cargoDetailBean = cargoDetailBean;
	}

	public OutOfChargeContainerDtlEBean getContDetailBean() {
		return contDetailBean;
	}

	public void setContDetailBean(OutOfChargeContainerDtlEBean contDetailBean) {
		this.contDetailBean = contDetailBean;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		12-MAY-2012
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
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IOutOfChargeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("OutOfChargeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IOutOfChargeSBeanGeneric) obj;

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((OutOfChargeAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
				// Out Of Charge Cargo Detail 
		
				ArrayList cargoDtlList = ControllerUtil.multiEntryCollectAll("oocCargoDtl_grid_id",request);// M.E. ************************
				bean.setOutOfChargeCargoDtl(cargoDtlList);
				
				// Out Of Charge Container Detail
				ArrayList contDtlList = ControllerUtil.multiEntryCollectAll("oocContDtl_grid_id",request);// M.E. ************************
				bean.setOutOfChargeContDtl(contDtlList);
				
				ControllerUtil.setAuditInfo(request, bean);
				
				Object ret = objLocalRemote.add(bean);
				
				if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,
							"Out Of Charge Added Successfully "+((String[])ret)[1]);
				} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);	
					return "add";
				}
				
				ControllerUtil.multiEntryClean(request);
				((OutOfChargeAction) actn).setBean(null);
				
				ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
				return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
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
		
		OutOfChargeHdrEBean ret = (OutOfChargeHdrEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		if (actn != null)
			((OutOfChargeAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		//Out Of Charge Cargo Detail Tab
		ArrayList cargoDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getOutOfChargeCargoDtl().toArray(), OutOfChargeCargoDtlEBean.class.getName());
		ret.setOutOfChargeCargoDtl(null);
		
		//Out Of Charge Container Detail Tab
		ArrayList contDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getOutOfChargeContDtl().toArray(), OutOfChargeContainerDtlEBean.class.getName());
		ret.setOutOfChargeContDtl(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"oocCargoDtl_grid_id",cargoDtlList,OutOfChargeCargoDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request,"oocContDtl_grid_id",contDtlList,OutOfChargeContainerDtlEBean.class.getName());
		}
		
		ControllerUtil.multiEntryArrangeAll("oocCargoDtl_grid_id", request, cargoDtlList,actn);// M.E. ************************
		ControllerUtil.multiEntryArrangeAll("oocContDtl_grid_id", request, contDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Edit");
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.View");
			ControllerUtil.enableViewMode(request);				
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((OutOfChargeAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
		
		OutOfChargeHdrEBean oldBean = (OutOfChargeHdrEBean) objLocalRemote.getByPK(new String[] {bean.getChpoi10_document_number(),bean.getChpoi10_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Out Of Charge Cargo Detail
		
		ArrayList cargoDtlList = ControllerUtil.multiEntryCollectAll("oocCargoDtl_grid_id",request);// M.E. ************************
		bean.setOutOfChargeCargoDtl(cargoDtlList);
		
		// Out Of Charge Container Detail
		
		ArrayList contDtlList = ControllerUtil.multiEntryCollectAll("oocContDtl_grid_id",request);// M.E. ************************
		bean.setOutOfChargeContDtl(contDtlList);
				

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Out Of Charge Modified Successfully");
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
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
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
				al.add("Out Of Charge Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Out Of Charge");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Out Of Charge Application...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String igmNo = request.getParameter("igm_no_rs");
		String igmDate = request.getParameter("igm_date_s_rs");
		String lineNo = request.getParameter("line_number_rs");
		String subLineNo = request.getParameter("sub_line_no_rs");
		String billOfEntryNo = request.getParameter("bill_of_entry_no_rs");
		String billOfEntryDate = request.getParameter("bill_of_entry_date_s_rs");
		String statFlag = request.getParameter("statusFlagDesc_rs");
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(igmNo == null)
			igmNo ="";
		if(igmDate == null)
			igmDate ="";
		if(lineNo == null)
			lineNo ="";
		if(subLineNo == null)
			subLineNo ="";
		if(billOfEntryNo == null)
			billOfEntryNo ="";
		if(billOfEntryDate == null)
			billOfEntryDate ="";
		if(statFlag == null)
			statFlag ="";
		
		String[] obArry = {
				igmNo,
				igmDate,
				lineNo,
				subLineNo,
				billOfEntryNo,
				billOfEntryDate,
				statFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,OutOfChargeHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Show");
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		12-MAY-2012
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
	* Date of Creation:		12-MAY-2012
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
		//Cargo Tab
		if (vTask != null && vTask.equals("onOkClickForOutOfChargeCargoDetailOnAddPage")) 
		{
			return validateOutOfChargeCargoDtlForAdd(request, response, atn, "add");
		}
		
		//Container Tab
		if (vTask != null && vTask.equals("onOkClickForOutOfChargeContDetailOnAddPage")) 
		{
			return validateOutOfChargeContDtlForAdd(request, response, atn, "add");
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
		//Cargo Tab
		if (vTask != null && vTask.equals("onOkClickForOutOfChargeCargoDetailOnEditPage"))
		{
			return validateOutOfChargeCargoDtlForEdit(request, response, atn, "edit");
		}
		
		//Container Tab
		if (vTask != null && vTask.equals("onOkClickForOutOfChargeContDetailOnEditPage"))
		{
			return validateOutOfChargeContDtlForEdit(request, response, atn, "edit");
		}
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Out Of Charge.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		//emptyDateField, inValidDate, notInRange ,  wrongFormat;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((OutOfChargeAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* *******************
		 *  Validation Starts 
		 * ******************* */
			
			/* 'Custom House Code' Field validation Starts */
			if (bean.getCustom_house_code() == null || bean.getCustom_house_code().length() <= 0) {
				addFieldError("bean.custom_house_code","Custom House Code is required.");
				found = true;
			}
			/* 'Custom House Code' Field validation Ends */
			
//			/* 'IGM No' Field validation Starts */
//			if (bean.getIgm_no() == null || bean.getIgm_no().length() <= 0) {
//				addFieldError("bean.igm_no","IGM No is required.");
//				found = true;
//			}
//			/* 'IGM No' Field validation Ends */
			
//			/* 'Line Number' Field validation Starts */
//			if (bean.getLine_number() == null || bean.getLine_number().length() <= 0) {
//				addFieldError("bean.line_number","Line Number is required.");
//				found = true;
//			}
//			/* 'Line Number' Field validation Ends */
			
//			/* 'Sub Line No' Field validation Starts */
//			if (bean.getSub_line_no() == null || bean.getSub_line_no().length() <= 0) {
//				addFieldError("bean.sub_line_no","Sub Line No is required.");
//				found = true;
//			}
//			/* 'Sub Line No' Field validation Ends */
			
//			/* 'Bill of Entry No.' Field validation Starts */
//			if (bean.getBill_of_entry_no() == null || bean.getBill_of_entry_no().length() <= 0) {
//				addFieldError("bean.bill_of_entry_no","Bill of Entry No. is required.");
//				found = true;
//			}
//			/* 'Bill of Entry No.' Field validation Ends */
			
			/* 'IE Code' Field validation Starts */
			if (bean.getIe_code() == null || bean.getIe_code().length() <= 0) {
				addFieldError("bean.ie_code","IE Code is required.");
				found = true;
			}
			/* 'IE Code' Field validation Ends */
			
			/* 'Importers Name' Field validation Starts */
			if (bean.getImporter_name() == null || bean.getImporter_name().length() <= 0) {
				addFieldError("bean.importer_name","Importer's Name is required.");
				found = true;
			}
			/* 'Importers Name' Field validation Ends */
			
			/* 'Importers Address' Field validation Starts */
			if (bean.getImporter_address() == null || bean.getImporter_address().length() <= 0) {
				addFieldError("bean.importer_address","Importer's Address is required.");
				found = true;
			}
			/* 'Importers Address' Field validation Ends */
			
			/* 'CHA Code' Field validation Starts */
			if (bean.getCha_code() == null || bean.getCha_code().length() <= 0) {
				addFieldError("bean.cha_code","CHA Code is required.");
				found = true;
			}
			/* 'CHA Code' Field validation Ends */
			
			/* 'OOC Number' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOut_of_charge_no(),"OOC Number","MPI#10"); 
			if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.out_of_charge_no",chkFldErrMsg);
					found = true;
					}
			else
			{	
				nan = false;
				if( bean.getOut_of_charge_no().isEmpty() == false || bean.getOut_of_charge_no().length() > 0)
				{
					/* Iff 'OOC Number' is not an empty Field... */
					try
					{
						new BigInteger(bean.getOut_of_charge_no());
					}
					catch(Exception ne)
					{
						ne.printStackTrace();
						nan = true;
					}
					if(nan)
					{
						addFieldError("bean.out_of_charge_no","OOC Number should be numeric.");
						found = true;			
					}
				}
				if (!nan)
				{
					/* Duplicate Checking for 'OOC Number' */
					Boolean result =  objLocalRemote.checkOOCNoForAdd(bean); 
					if(result == true)
					{
						addFieldError("bean.out_of_charge_no","OOC Number already exists.");
						found = true;
					}
				}
			}
			/* 'OOC Number' Field validation Ends */
			
			/* 'OOC Date' Field validation Starts */
			/* OOC Date <= Current Date */
			
			/* Commented by Soumita to modify validation message */
			
//			emptyDateField = inValidDate = false;// Initialized flag variables to false.
//			
//			if(bean.getOut_of_charge_date_s().isEmpty())
//			{
//				emptyDateField = true;
//			}
//			else
//			{				
//				if(bean.getOut_of_charge_date().compareTo(new Date()) > 0)
//				{
//					inValidDate = true;
//				}
//			}
//			/* If 'OOC Date' is either empty or 'OOC Date' is less than or equal to Current Date*/
//			if(emptyDateField || inValidDate)
//			{
//				addFieldError("bean.out_of_charge_date_s","OOC Date can't be empty and should be less than or equal to Current Date.");
//				found = true;
//			}
//			else
//			{
			
			// Added by Soumita to modify validation message
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOut_of_charge_date(),"OOC Date","MD$LECD",null,"Current Date"); 
			if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.out_of_charge_date_s",chkFldErrMsg);
					found = true;
					}
			// Adding ends : Soumita
			
				nan = false;
				if( bean.getOut_of_charge_no().isEmpty() == true || bean.getOut_of_charge_no().length() == 0)
				{
					/* Iff 'OOC Number' is not an empty Field... */
//					try
//					{					
//						new BigInteger(bean.getOut_of_charge_no());
//					}
//					catch(Exception ne)
//					{
//						ne.printStackTrace();
						nan = true;
//					}
//					if(nan)
//					{
//						addFieldError("bean.out_of_charge_date_s","Enter OOC Number in the previous field,which should be numeric.");
//						found = true;			
//					}
				}
				if(!nan) 
				{
					/* Duplicate Checking for 'OOC Date' */
					Boolean result =  objLocalRemote.checkOOCNoForAdd(bean); 
					if(result == true)
					{
						addFieldError("bean.out_of_charge_date_s","OOC Date already exists.");
						found = true;
					}
				}
			//}
			/* 'OOC Date' Field validation Ends */
			
			/* 'Nature of Cargo' Field validation Starts */
			if (bean.getNature_of_cargo() == null || bean.getNature_of_cargo().length() <= 0) {
				addFieldError("bean.nature_of_cargo","Nature of Cargo is required.");
				found = true;
			}
			/* 'Nature of Cargo' Field validation Ends */
			
			/* 'Country of Origin' Field validation Starts */
			if (bean.getCountry_of_origin() == null || bean.getCountry_of_origin().length() <= 0) {
				addFieldError("bean.country_of_origin","Country of Origin is required.");
				found = true;
			}
			/* 'Country of Origin' Field validation Ends */
			
			/* Commented by Soumita to modify validation messages */
			
//			/* 'Custom Assessed Assessable Value' Field validation Starts */
//			if (bean.getAssessable_value() == null || bean.getAssessable_value().length() <= 0) {
//				addFieldError("bean.assessable_value","Custom Assessed Assessable Value is required.");
//				found = true;
//			}
//			/* 'Custom Assessed Assessable Value' Field validation Ends */
//			
//			/* 'Custom assessed CIF value' Field validation Starts */
//			if (bean.getCif_value() == null || bean.getCif_value().length() <= 0) {
//				addFieldError("bean.cif_value","Custom assessed CIF value is required.");
//				found = true;
//			}
//			/* 'Custom assessed CIF value' Field validation Ends */
//			
//			/* 'Total Custom Duty Paid' Field validation Starts */
//			if (bean.getTotal_customs_duty_paid() == null || bean.getTotal_customs_duty_paid().length() <= 0) {
//				addFieldError("bean.total_customs_duty_paid","Total Custom Duty Paid is required.");
//				found = true;
//			}
//			/* 'Total Custom Duty Paid' Field validation Ends */
			
			/* Commenting ends : Soumita */
		}
				
				
		//Added by SOUMITA 
		
		/* IGM Number' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no(),"IGM Number","MPI#7");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.igm_no",chkFldErrMsg);
			found = true;
		}
		/* 'IGM Number' Field validation Ends */
		
		/* 'Line Number' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getLine_number(),"Line Number","MPI#4");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.line_number",chkFldErrMsg);
			found = true;
		}
		/* 'Line Number' Field validation Ends */
		
		/* 'Sub Line No' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getSub_line_no(),"Sub Line Number","MPI#4");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.sub_line_no",chkFldErrMsg);
			found = true;
		}
		/* 'Sub Line No' Field validation Ends */
		
		/* 'Bill of Entry No.' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_of_entry_no(),"Bill of Entry Number","MPI#7");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.bill_of_entry_no",chkFldErrMsg);
			found = true;
		}
		/* 'Bill of Entry No.' Field validation Ends */
		
		/* 'Quantity Out of Charged' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity_out_of_charged(),"Quantity Out of Charged","MPI#10");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.quantity_out_of_charged",chkFldErrMsg);
			found = true;
		}
		/* 'Quantity Out of Charged' Field validation Ends */
		
		/* 'No of Packages' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getNumber_of_packages(),"No of Packages","PI#8");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.number_of_packages",chkFldErrMsg);
			found = true;
		}
		/* 'No of Packages' Field validation Ends */
		
		/* 'Custom Assessed Assessable Value' Field validation Starts */
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getAssessable_value(),"Custom Assessed Assessable Value","MPF#16,2");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.assessable_value",chkFldErrMsg);
			found = true;
		}
		/* 'Custom Assessed Assessable Value' Field validation Ends */
		
		/* 'Custom assessed CIF value' Field validation Starts */
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getCif_value(),"Custom assessed CIF value","MPF#16,2");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.cif_value",chkFldErrMsg);
			found = true;
		}
		/* 'Custom assessed CIF value' Field validation Ends */
		
		/* 'Total Custom Duty Paid' Field validation Starts */
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getTotal_customs_duty_paid(),"Total Custom Duty Paid","MPF#16,2");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.total_customs_duty_paid",chkFldErrMsg);
			found = true;
		}
		/* 'Total Custom Duty Paid' Field validation Ends */
		/* Adding Ends : Soumita */
		
		// Commented By Soumita To modify numeric field validation messages//
//		nan = false; // Re-initialized flag variables to false.
//		
//		/* IGM Number' Field validation Starts */
//		if( bean.getIgm_no().isEmpty() == false || bean.getIgm_no().length() > 0)
//		{
//			/* Iff 'IGM Number' is not an empty Field... */
//			try
//			{					
//				Integer.parseInt(bean.getIgm_no());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("bean.igm_no","IGM Number should be numeric.");
//				found = true;			
//			}
//		}// End Of If Block.
//		/* 'IGM Number' Field validation Ends */
//		
//		nan = false; // Re-initialized flag variables to false.
//		/* 'Line Number' Field validation Starts */
//		if( bean.getLine_number().isEmpty() == false || bean.getLine_number().length() > 0)
//		{
//			/* Iff 'Line Number' is not an empty Field... */
//			try
//			{					
//				Integer.parseInt(bean.getLine_number());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("bean.line_number","Line Number should be numeric.");
//				found = true;			
//			}
//		}// End Of If Block.
//		/* 'Line Number' Field validation Ends */
//		
//		nan = false; // Re-initialized flag variables to false.
//		/* 'Sub Line Number' Field validation Starts */
//		if( bean.getSub_line_no().isEmpty() == false || bean.getSub_line_no().length() > 0)
//		{
//			/* Iff 'Sub Line Number' is not an empty Field... */
//			try
//			{					
//				Integer.parseInt(bean.getSub_line_no());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("bean.sub_line_no","Sub Line Number should be numeric.");
//				found = true;			
//			}
//		}// End Of If Block.
//		/* 'Sub Line Number' Field validation Ends */
//		
//		nan = false; // Re-initialized flag variables to false.
//		/* 'Bill of Entry Number' Field validation Starts */
//		if( bean.getBill_of_entry_no().isEmpty() == false || bean.getBill_of_entry_no().length() > 0)
//		{
//			/* Iff 'Bill of Entry Number' is not an empty Field... */
//			try
//			{					
//				Integer.parseInt(bean.getBill_of_entry_no());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("bean.bill_of_entry_no","Bill of Entry Number should be numeric.");
//				found = true;			
//			}
//		}// End Of If Block.
//		/* 'Bill of Entry Number' Field validation Ends */
//		
//		nan = false; // Re-initialized flag variables to false.
//		/* 'No of Packages' Field validation Starts */
//		if( bean.getNumber_of_packages().isEmpty() == false || bean.getNumber_of_packages().length() > 0)
//		{
//			/* Iff 'No of Packages' is not an empty Field... */
//			try
//			{					
//				Integer.parseInt(bean.getNumber_of_packages());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("bean.number_of_packages","No of Packages should be numeric.");
//				found = true;			
//			}
//		}// End Of If Block.
//		/* 'No of Packages' Field validation Ends */
//		
//		nan = false;
//		notInRange = false; 
//		wrongFormat = false;// Re-initialized flag variables to false.
//		/* 'Custom Assessed Assessable Value' Field validation Starts */
//		if( bean.getAssessable_value().isEmpty() == false || bean.getAssessable_value().length() > 0)
//		{
//			/* Iff 'Custom Assessed Assessable Value' is not an empty Field... */
//			try
//			{					
//				BigDecimal av1 = new BigDecimal(bean.getAssessable_value());
//				BigDecimal av2 = new BigDecimal("100000000000000");
//			
//				if (av1.doubleValue() <= 0
//						|| av1.doubleValue() >= av2.doubleValue()) {
//					notInRange = true;
//				}
//				//Check Format
//				int size = bean.getAssessable_value().length();
//			    int indexOfDecimalPt = bean.getAssessable_value().indexOf('.');
//		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getAssessable_value().startsWith("0"))
//			    {
//				    wrongFormat = true;
//			    }
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan || notInRange || wrongFormat)
//			{
//				ControllerUtil.setActiveTag(request, "0");
//				addFieldError("bean.assessable_value","Custom Assessed Assessable Value should be numeric and must be between 1 to 99999999999999.99");
//				found = true;
//			}
//		}// End Of If Block.
//		/* 'Custom Assessed Assessable Value' Field validation Ends */
//		
//		nan = false;
//		notInRange = false; 
//		wrongFormat = false;// Re-initialized flag variables to false.
//		/* 'Custom assessed CIF value' Field validation Starts */
//		if( bean.getCif_value().isEmpty() == false || bean.getCif_value().length() > 0)
//		{
//			/* Iff 'Custom assessed CIF value' is not an empty Field... */
//			try
//			{					
//				BigDecimal cifV1 = new BigDecimal(bean.getCif_value());
//				BigDecimal cifV2 = new BigDecimal("100000000000000");
//			
//				if (cifV1.doubleValue() <= 0
//						|| cifV1.doubleValue() >= cifV2.doubleValue()) {
//					notInRange = true;
//				}
//				//Check Format
//				int size = bean.getCif_value().length();
//			    int indexOfDecimalPt = bean.getCif_value().indexOf('.');
//		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getCif_value().startsWith("0"))
//			    {
//				    wrongFormat = true;
//			    }
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan || notInRange || wrongFormat)
//			{
//				ControllerUtil.setActiveTag(request, "0");
//				addFieldError("bean.cif_value","Custom assessed CIF value should be numeric and must be between 1 to 99999999999999.99");
//				found = true;
//			}
//		}// End Of If Block.
//		/* 'Custom assessed CIF value' Field validation Ends */
//		
//		nan = false;
//		notInRange = false; 
//		wrongFormat = false;// Re-initialized flag variables to false.
//		/* 'Total Custom Duty Paid' Field validation Starts */
//		if( bean.getTotal_customs_duty_paid().isEmpty() == false || bean.getTotal_customs_duty_paid().length() > 0)
//		{
//			/* Iff 'Total Custom Duty Paid' is not an empty Field... */
//			try
//			{					
//				BigDecimal totCustDutyV1 = new BigDecimal(bean.getTotal_customs_duty_paid());
//				BigDecimal totCustDutyV2 = new BigDecimal("100000000000000");
//			
//				if (totCustDutyV1.doubleValue() <= 0
//						|| totCustDutyV1.doubleValue() >= totCustDutyV2.doubleValue()) {
//					notInRange = true;
//				}
//				//Check Format
//				int size = bean.getTotal_customs_duty_paid().length();
//			    int indexOfDecimalPt = bean.getTotal_customs_duty_paid().indexOf('.');
//		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getTotal_customs_duty_paid().startsWith("0"))
//			    {
//				    wrongFormat = true;
//			    }
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan || notInRange || wrongFormat)
//			{
//				ControllerUtil.setActiveTag(request, "0");
//				addFieldError("bean.total_customs_duty_paid","Total Custom Duty Paid should be numeric and must be between 1 to 99999999999999.99");
//				found = true;
//			}
//		}// End Of If Block.
//		/* 'Total Custom Duty Paid' Field validation Ends */
//		
//		nan = false;
//		notInRange = false; 
//		wrongFormat = false;// Re-initialized flag variables to false.
//		/* 'Quantity Out of Charged' Field validation Starts */
//		if( bean.getQuantity_out_of_charged().isEmpty() == false || bean.getQuantity_out_of_charged().length() > 0)
//		{
//			/* Iff 'Quantity Out of Charged' is not an empty Field... */
//			try
//			{					
//				BigDecimal totCustDutyV1 = new BigDecimal(bean.getQuantity_out_of_charged());
//				BigDecimal totCustDutyV2 = new BigDecimal("1000000000");
//			
//				if (totCustDutyV1.doubleValue() <= 0
//						|| totCustDutyV1.doubleValue() >= totCustDutyV2.doubleValue()) {
//					notInRange = true;
//				}
//				//Check Format
//				int size = bean.getQuantity_out_of_charged().length();
//			    int indexOfDecimalPt = bean.getQuantity_out_of_charged().indexOf('.');
//		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 3 < size - 1) || bean.getQuantity_out_of_charged().startsWith("0"))
//			    {
//				    wrongFormat = true;
//			    }
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan || notInRange || wrongFormat)
//			{
//				ControllerUtil.setActiveTag(request, "0");
//				addFieldError("bean.quantity_out_of_charged","Quantity Out of Charged should be numeric and must be between 1 to 999999999.999");
//				found = true;
//			}
//		}// End Of If Block.
//		/* 'Quantity Out of Charged' Field validation Ends */
//		
		
			
		/* Validation Logic:: 
		 * IGM Date <= Current Date */
	
//		emptyDateField = inValidDate = false;// Initialized flag variables to false.
//		
//		if(bean.getIgm_date_s().isEmpty())
//		{
//			emptyDateField = true;
//		}
//		else
//		{				
//			if(bean.getIgm_date().compareTo(new Date()) > 0)
//			{
//				inValidDate = true;
//			}
//		}
//		/* If 'IGM Date' is either empty or 'IGM Date' is less than or equal to Current Date*/
//		if(emptyDateField || inValidDate)
//		{
//			addFieldError("bean.igm_date_s","IGM Date can't be empty and should be less than or equal to Current Date.");
//			found = true;
//		}
		
		// Commenting ends : Soumita
		
		// Added by Soumita to modify validation message
		chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_date(),"IGM Date","MD$LEUD",bean.getBill_of_entry_date(),"Bill of Entry Date"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.igm_date_s",chkFldErrMsg);
				found = true;
				}
		// Adding ends : Soumita
		
		/* IGM Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Bill of Entry Date <= Current Date */
		
		/* Commented by Soumita to modify validation message */
//		emptyDateField = inValidDate = false;// Initialized flag variables to false.
//		
//		if(bean.getBill_of_entry_date_s().isEmpty())
//		{
//			emptyDateField = true;
//		}
//		else
//		{				
//			if(bean.getBill_of_entry_date().compareTo(new Date()) > 0)
//			{
//				inValidDate = true;
//			}
//		}
//		/* If 'Bill of Entry Date' is either empty or 'Bill of Entry Date' is less than or equal to Current Date*/
//		if(emptyDateField || inValidDate)
//		{
//			addFieldError("bean.bill_of_entry_date_s","Bill of Entry Date can't be empty and should be less than or equal to Current Date.");
//			found = true;
//		}
		
		// Commenting ends : Soumita
		
		// Added by Soumita to modify validation message
		chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_of_entry_date(),"Bill of Entry Date","MD$LECD",null,"Current Date"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.bill_of_entry_date_s",chkFldErrMsg);
				found = true;
				}
		// Adding ends : Soumita
		
		/* Bill of Entry Date Validation Ends*/
		
		/* ****************
		 * Validation Ends 
		 * **************** */
		if (found)
		{		
			String[] gridIds={"oocCargoDtl_grid_id","oocContDtl_grid_id"};
			String[] ebeanClassName={OutOfChargeCargoDtlEBean.class.getName(),OutOfChargeContainerDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateOutOfChargeCargoDtlForAdd
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Out Of Charge Cargo Detail.  
	*
	********************************************************************/
	
	private Object validateOutOfChargeCargoDtlForAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		//nan,notInRange,wrongFormat;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			cargoDetailBean = ((OutOfChargeAction) actn).getCargoDetailBean();
		}
		
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
		if (cargoDetailBean != null) {
			
			if (cargoDetailBean.getInvoice_number() == null || cargoDetailBean.getInvoice_number().length() <= 0) {
				addFieldError("cargoDetailBean.invoice_number","Invoice Number is required.");
				found = true;
			}
			
			
			chkFldErrMsg = ValidateUtil.chkFld(cargoDetailBean.getItem_sr_no_in_invoice(),"Item Sr. No in Invoice","MPI#4");
			if (chkFldErrMsg != null) {				
				addFieldError("cargoDetailBean.item_sr_no_in_invoice",chkFldErrMsg);
				found = true;
			}
			
			if (cargoDetailBean.getItem_description_as_declared() == null || cargoDetailBean.getItem_sr_no_in_invoice().length() <= 0) {
				addFieldError("cargoDetailBean.item_description_as_declared","Item Description as Declared is required.");
				found = true;
			}
			
			
			chkFldErrMsg = ValidateUtil.chkFld(cargoDetailBean.getHs_classification(),"HS Classification","MPI#8");
			if (chkFldErrMsg != null) {				
				addFieldError("cargoDetailBean.hs_classification",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(cargoDetailBean.getCif_value(),"CIF Value","MPF#16,2");
			if (chkFldErrMsg != null) {				
				addFieldError("cargoDetailBean.cif_value",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(cargoDetailBean.getAssessable_value_declared(),"Assessable Value declared","MPF#16,2");
			if (chkFldErrMsg != null) {				
				addFieldError("cargoDetailBean.assessable_value_declared",chkFldErrMsg);
				found = true;
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		
		/* Commented by Soumita to modify validation messages */
		
//		//================================================================
//		/* ***********************************
//		 * Numeric Field Validation Starts 
//		 * *********************************** */
//		nan = false;// Re-initialized flag variables to false.
//		
//		/* 'Item Sr. No in Invoice' Field validation Starts */
//		if( cargoDetailBean.getItem_sr_no_in_invoice().isEmpty() == false || cargoDetailBean.getItem_sr_no_in_invoice().length() > 0)
//		{
//			/* Iff 'Item Sr. No in Invoice' is not an empty Field... */
//			try
//			{					
//				Integer.parseInt(cargoDetailBean.getItem_sr_no_in_invoice());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("cargoDetailBean.item_sr_no_in_invoice","Item Sr. No in Invoice should be numeric.");
//				found = true;			
//			}
//		}// End Of If Block.
//		/* 'Item Sr. No in Invoice' Field validation Ends */
//		
//		nan = false;
//		/* 'HS Classification' Field validation Starts */
//		if( cargoDetailBean.getHs_classification().isEmpty() == false || cargoDetailBean.getHs_classification().length() > 0)
//		{
//			/* Iff 'HS Classification' is not an empty Field... */
//			try
//			{					
//				Integer.parseInt(cargoDetailBean.getHs_classification());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("cargoDetailBean.hs_classification","HS Classification should be numeric.");
//				found = true;			
//			}
//		}// End Of If Block.
//		/* 'HS Classification' Field validation Ends */
//		
//		nan = false;
//		notInRange = false; 
//		wrongFormat = false;// Re-initialized flag variables to false.
//		/* 'CIF Value' Field validation Starts */
//		if( cargoDetailBean.getCif_value().isEmpty() == false || cargoDetailBean.getCif_value().length() > 0)
//		{
//			/* Iff 'CIF Value' is not an empty Field... */
//			try
//			{					
//				BigDecimal cv1 = new BigDecimal(cargoDetailBean.getCif_value());
//				BigDecimal cv2 = new BigDecimal("100000000000000");
//			
//				if (cv1.doubleValue() <= 0
//						|| cv1.doubleValue() >= cv2.doubleValue()) {
//					notInRange = true;
//				}
//				//Check Format
//				int size = cargoDetailBean.getCif_value().length();
//			    int indexOfDecimalPt = cargoDetailBean.getCif_value().indexOf('.');
//		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || cargoDetailBean.getCif_value().startsWith("0"))
//			    {
//				    wrongFormat = true;
//			    }
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan || notInRange || wrongFormat)
//			{
//				ControllerUtil.setActiveTag(request, "1");
//				addFieldError("cargoDetailBean.cif_value","CIF Value should be numeric and must be between 1 to 99999999999999.99");
//				found = true;
//			}
//		}// End Of If Block.
//		/* 'CIF Value' Field validation Ends */
//		
//		nan = false;
//		notInRange = false; 
//		wrongFormat = false;// Re-initialized flag variables to false.
//		/* 'Assessable Value declared' Field validation Starts */
//		if( cargoDetailBean.getAssessable_value_declared().isEmpty() == false || cargoDetailBean.getAssessable_value_declared().length() > 0)
//		{
//			/* Iff 'Assessable Value declared' is not an empty Field... */
//			try
//			{					
//				BigDecimal cv1 = new BigDecimal(cargoDetailBean.getAssessable_value_declared());
//				BigDecimal cv2 = new BigDecimal("100000000000000");
//			
//				if (cv1.doubleValue() <= 0
//						|| cv1.doubleValue() >= cv2.doubleValue()) {
//					notInRange = true;
//				}
//				//Check Format
//				int size = cargoDetailBean.getAssessable_value_declared().length();
//			    int indexOfDecimalPt = cargoDetailBean.getAssessable_value_declared().indexOf('.');
//		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || cargoDetailBean.getAssessable_value_declared().startsWith("0"))
//			    {
//				    wrongFormat = true;
//			    }
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan || notInRange || wrongFormat)
//			{
//				ControllerUtil.setActiveTag(request, "1");
//				addFieldError("cargoDetailBean.assessable_value_declared","Assessable Value declared should be numeric and must be between 1 to 99999999999999.99");
//				found = true;
//			}
//		}// End Of If Block.
//		/* 'Assessable Value declared' Field validation Ends */
//		
//		/* ***********************************
//		 * Numeric Field Validation Ends 
//		 * *********************************** */
		
		/* Commenting Ends : Soumita */
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"oocCargoDtl_grid_id","oocContDtl_grid_id"};
			String[] ebeanClassName={OutOfChargeCargoDtlEBean.class.getName(),OutOfChargeContainerDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateOutOfChargeContDtlForAdd
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Out Of Charge Cargo Detail.  
	*
	********************************************************************/
	
	private Object validateOutOfChargeContDtlForAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,noSize,wrongFormat;
		
		if (actn != null)
		{
			contDetailBean = ((OutOfChargeAction) actn).getContDetailBean();
		}
		
		/* ***************************************
		 * Mandatory Field Validation Starts 
		 * *************************************** */
		if (contDetailBean != null) {
			
			if (contDetailBean.getContainer_no() == null || contDetailBean.getContainer_no().length() <= 0) {
				addFieldError("contDetailBean.container_no","Container Number is required.");
				found = true;
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		noSize = false;
		wrongFormat = false;
		if(contDetailBean.getContainer_no().isEmpty() == false || contDetailBean.getContainer_no().length() > 0)
		{
			String s = contDetailBean.getContainer_no();
			try
			{	
				int size = contDetailBean.getContainer_no().length();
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
				ControllerUtil.setActiveTag(request, "2");
				addFieldError("contDetailBean.container_no","Container No should be of 11 digit Alphanumeric and Should not contain any special Character.");
				found = true;
			}
		}
		ControllerUtil.setActiveTag(request, "2");
		
		if (found)
		{		
			String[] gridIds={"oocCargoDtl_grid_id","oocContDtl_grid_id"};
			String[] ebeanClassName={OutOfChargeCargoDtlEBean.class.getName(),OutOfChargeContainerDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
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
	* Purpose:				Validate the Edit Page of Out Of Charge.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan, wrongFormat;
		
		if (actn != null)
		{
			bean = ((OutOfChargeAction) actn).getBean();
		}

		if (bean != null) 
		{
			/* ***************************************
			 * Mandatory & Duplicate Field Validation Starts 
			 * *************************************** */
				
				/* 'Custom House Code' Field validation Starts */
				if (bean.getCustom_house_code() == null || bean.getCustom_house_code().length() <= 0) {
					addFieldError("bean.custom_house_code","Custom House Code is required.");
					found = true;
				}
				/* 'Custom House Code' Field validation Ends */
				
				/* 'IGM No' Field validation Starts */
				if (bean.getIgm_no() == null || bean.getIgm_no().length() <= 0) {
					addFieldError("bean.igm_no","IGM No is required.");
					found = true;
				}
				/* 'IGM No' Field validation Ends */
				
				/* 'IGM Date' Field validation Starts */
				if (bean.getIgm_date_s() == null || bean.getIgm_date_s().length() <= 0) {
					addFieldError("bean.igm_date_s","IGM Date is required.");
					found = true;
				}
				/* 'IGM Date' Field validation Ends */
				
				/* 'Line Number' Field validation Starts */
				if (bean.getLine_number() == null || bean.getLine_number().length() <= 0) {
					addFieldError("bean.line_number","Line Number is required.");
					found = true;
				}
				/* 'Line Number' Field validation Ends */
				
				/* 'Sub Line No' Field validation Starts */
				if (bean.getSub_line_no() == null || bean.getSub_line_no().length() <= 0) {
					addFieldError("bean.sub_line_no","Sub Line No is required.");
					found = true;
				}
				/* 'Sub Line No' Field validation Ends */
				
				/* 'Bill of Entry No.' Field validation Starts */
				if (bean.getBill_of_entry_no() == null || bean.getBill_of_entry_no().length() <= 0) {
					addFieldError("bean.bill_of_entry_no","Bill of Entry No. is required.");
					found = true;
				}
				/* 'Bill of Entry No.' Field validation Ends */
												
				/* 'IE Code' Field validation Starts */
				if (bean.getIe_code() == null || bean.getIe_code().length() <= 0) {
					addFieldError("bean.ie_code","IE Code is required.");
					found = true;
				}
				/* 'IE Code' Field validation Ends */
				
				/* 'Importers Name' Field validation Starts */
				if (bean.getImporter_name() == null || bean.getImporter_name().length() <= 0) {
					addFieldError("bean.importer_name","Importer's Name is required.");
					found = true;
				}
				/* 'Importers Name' Field validation Ends */
				
				/* 'Importers Address' Field validation Starts */
				if (bean.getImporter_address() == null || bean.getImporter_address().length() <= 0) {
					addFieldError("bean.importer_address","Importer's Address is required.");
					found = true;
				}
				/* 'Importers Address' Field validation Ends */
				
				/* 'CHA Code' Field validation Starts */
				if (bean.getCha_code() == null || bean.getCha_code().length() <= 0) {
					addFieldError("bean.cha_code","CHA Code is required.");
					found = true;
				}
				/* 'CHA Code' Field validation Ends */
				
				/* 'OOC Number' Field validation Starts */
				if (bean.getOut_of_charge_no() == null || bean.getOut_of_charge_no().length() <= 0) {
					addFieldError("bean.out_of_charge_no","OOC Number is required.");
					found = true;
				}
				else
				{	
					nan = false;
					if( bean.getOut_of_charge_no().isEmpty() == false || bean.getOut_of_charge_no().length() > 0)
					{
						/* Iff 'OOC Number' is not an empty Field... */
						try
						{
							new BigInteger(bean.getOut_of_charge_no());
						}
						catch(Exception ne)
						{
							ne.printStackTrace();
							nan = true;
						}
						if(nan)
						{
							addFieldError("bean.out_of_charge_no","OOC Number should be numeric.");
							found = true;			
						}
					}
					if (!nan)
					{
						/* Duplicate Checking for 'OOC Number' */
						Boolean result =  objLocalRemote.checkOOCNoForEdit(bean); 
						if(result == true)
						{
							addFieldError("bean.out_of_charge_no","OOC Number already exists.");
							found = true;
						}
					}
				}
				/* 'OOC Number' Field validation Ends */
				
				/* 'OOC Date' Field validation Starts */
				/* OOC Date <= Current Date */
				emptyDateField = inValidDate = false;// Initialized flag variables to false.
				
				if(bean.getOut_of_charge_date_s().isEmpty())
				{
					emptyDateField = true;
				}
				else
				{				
					if(bean.getOut_of_charge_date().compareTo(new Date()) > 0)
					{
						inValidDate = true;
					}
				}
				/* If 'OOC Date' is either empty or 'OOC Date' is less than or equal to Current Date*/
				if(emptyDateField || inValidDate)
				{
					addFieldError("bean.out_of_charge_date_s","OOC Date can't be empty and should be less than or equal to Current Date.");
					found = true;
				}
				else
				{
					nan = false;
					if( bean.getOut_of_charge_no().isEmpty() == false || bean.getOut_of_charge_no().length() > 0)
					{
						/* Iff 'OOC Number' is not an empty Field... */
						try
						{					
							new BigInteger(bean.getOut_of_charge_no());
						}
						catch(Exception ne)
						{
							ne.printStackTrace();
							nan = true;
						}
						if(nan)
						{
							addFieldError("bean.out_of_charge_date_s","Check OOC Number in the previous field,which should be numeric.");
							found = true;			
						}
					}
					if(!nan) 
					{
						/* Duplicate Checking for 'OOC Date' */
						Boolean result =  objLocalRemote.checkOOCNoForEdit(bean); 
						if(result == true)
						{
							addFieldError("bean.out_of_charge_date_s","OOC Date already exists.");
							found = true;
						}
					}
				}
				/* 'OOC Date' Field validation Ends */
				
				/* 'Nature of Cargo' Field validation Starts */
				if (bean.getNature_of_cargo() == null || bean.getNature_of_cargo().length() <= 0) {
					addFieldError("bean.nature_of_cargo","Nature of Cargo is required.");
					found = true;
				}
				/* 'Nature of Cargo' Field validation Ends */
				
				/* 'Country of Origin' Field validation Starts */
				if (bean.getCountry_of_origin() == null || bean.getCountry_of_origin().length() <= 0) {
					addFieldError("bean.country_of_origin","Country of Origin is required.");
					found = true;
				}
				/* 'Country of Origin' Field validation Ends */
				
				/* 'Custom Assessed Assessable Value' Field validation Starts */
				if (bean.getAssessable_value() == null || bean.getAssessable_value().length() <= 0) {
					addFieldError("bean.assessable_value","Custom Assessed Assessable Value is required.");
					found = true;
				}
				/* 'Custom Assessed Assessable Value' Field validation Ends */
				
				/* 'Custom assessed CIF value' Field validation Starts */
				if (bean.getCif_value() == null || bean.getCif_value().length() <= 0) {
					addFieldError("bean.cif_value","Custom assessed CIF value is required.");
					found = true;
				}
				/* 'Custom assessed CIF value' Field validation Ends */
				
				/* 'Total Custom Duty Paid' Field validation Starts */
				if (bean.getTotal_customs_duty_paid() == null || bean.getTotal_customs_duty_paid().length() <= 0) {
					addFieldError("bean.total_customs_duty_paid","Total Custom Duty Paid is required.");
					found = true;
				}
				/* 'Total Custom Duty Paid' Field validation Ends */
			}
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			//================================================================
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
			nan = false; // Re-initialized flag variables to false.
			
			/* IGM Number' Field validation Starts */
			if( bean.getIgm_no().isEmpty() == false || bean.getIgm_no().length() > 0)
			{
				/* Iff 'IGM Number' is not an empty Field... */
				try
				{					
					Integer.parseInt(bean.getIgm_no());
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.igm_no","IGM Number should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'IGM Number' Field validation Ends */
			nan = false;
			/* 'Line Number' Field validation Starts */
			if( bean.getLine_number().isEmpty() == false || bean.getLine_number().length() > 0)
			{
				/* Iff 'Line Number' is not an empty Field... */
				try
				{					
					Integer.parseInt(bean.getLine_number());
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.line_number","Line Number should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Line Number' Field validation Ends */
			nan = false;
			/* 'Sub Line Number' Field validation Starts */
			if( bean.getSub_line_no().isEmpty() == false || bean.getSub_line_no().length() > 0)
			{
				/* Iff 'Sub Line Number' is not an empty Field... */
				try
				{					
					Integer.parseInt(bean.getSub_line_no());
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.sub_line_no","Sub Line Number should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Sub Line Number' Field validation Ends */
			nan = false;
			/* 'Bill of Entry Number' Field validation Starts */
			if( bean.getBill_of_entry_no().isEmpty() == false || bean.getBill_of_entry_no().length() > 0)
			{
				/* Iff 'Bill of Entry Number' is not an empty Field... */
				try
				{					
					Integer.parseInt(bean.getBill_of_entry_no());
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.bill_of_entry_no","Bill of Entry Number should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Bill of Entry Number' Field validation Ends */
			
			nan = false; // Re-initialized flag variables to false.
			/* 'No of Packages' Field validation Starts */
			if( bean.getNumber_of_packages().isEmpty() == false || bean.getNumber_of_packages().length() > 0)
			{
				/* Iff 'No of Packages' is not an empty Field... */
				try
				{					
					Integer.parseInt(bean.getNumber_of_packages());
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.number_of_packages","No of Packages should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'No of Packages' Field validation Ends */
			
			nan = false;
			notInRange = false; 
			wrongFormat = false;// Re-initialized flag variables to false.
			/* 'Custom Assessed Assessable Value' Field validation Starts */
			if( bean.getAssessable_value().isEmpty() == false || bean.getAssessable_value().length() > 0)
			{
				/* Iff 'Custom Assessed Assessable Value' is not an empty Field... */
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getAssessable_value());
					BigDecimal av2 = new BigDecimal("100000000000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getAssessable_value().length();
				    int indexOfDecimalPt = bean.getAssessable_value().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getAssessable_value().startsWith("0"))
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
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("bean.assessable_value","Custom Assessed Assessable Value should be numeric and must be between 1 to 99999999999999.99");
					found = true;
				}
			}// End Of If Block.
			/* 'Custom Assessed Assessable Value' Field validation Ends */
			
			nan = false;
			notInRange = false; 
			wrongFormat = false;// Re-initialized flag variables to false.
			/* 'Custom assessed CIF value' Field validation Starts */
			if( bean.getCif_value().isEmpty() == false || bean.getCif_value().length() > 0)
			{
				/* Iff 'Custom assessed CIF value' is not an empty Field... */
				try
				{					
					BigDecimal cifV1 = new BigDecimal(bean.getCif_value());
					BigDecimal cifV2 = new BigDecimal("100000000000000");
				
					if (cifV1.doubleValue() <= 0
							|| cifV1.doubleValue() >= cifV2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getCif_value().length();
				    int indexOfDecimalPt = bean.getCif_value().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getCif_value().startsWith("0"))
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
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("bean.cif_value","Custom assessed CIF value should be numeric and must be between 1 to 99999999999999.99");
					found = true;
				}
			}// End Of If Block.
			/* 'Custom assessed CIF value' Field validation Ends */
			
			nan = false;
			notInRange = false; 
			wrongFormat = false;// Re-initialized flag variables to false.
			/* 'Total Custom Duty Paid' Field validation Starts */
			if( bean.getTotal_customs_duty_paid().isEmpty() == false || bean.getTotal_customs_duty_paid().length() > 0)
			{
				/* Iff 'Total Custom Duty Paid' is not an empty Field... */
				try
				{					
					BigDecimal totCustDutyV1 = new BigDecimal(bean.getTotal_customs_duty_paid());
					BigDecimal totCustDutyV2 = new BigDecimal("100000000000000");
				
					if (totCustDutyV1.doubleValue() <= 0
							|| totCustDutyV1.doubleValue() >= totCustDutyV2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getTotal_customs_duty_paid().length();
				    int indexOfDecimalPt = bean.getTotal_customs_duty_paid().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getTotal_customs_duty_paid().startsWith("0"))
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
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("bean.total_customs_duty_paid","Total Custom Duty Paid should be numeric and must be between 1 to 99999999999999.99");
					found = true;
				}
			}// End Of If Block.
			/* 'Total Custom Duty Paid' Field validation Ends */
			
			nan = false;
			notInRange = false; 
			wrongFormat = false;// Re-initialized flag variables to false.
			/* 'Quantity Out of Charged' Field validation Starts */
			if( bean.getQuantity_out_of_charged().isEmpty() == false || bean.getQuantity_out_of_charged().length() > 0)
			{
				/* Iff 'Quantity Out of Charged' is not an empty Field... */
				try
				{					
					BigDecimal totCustDutyV1 = new BigDecimal(bean.getQuantity_out_of_charged());
					BigDecimal totCustDutyV2 = new BigDecimal("1000000000");
				
					if (totCustDutyV1.doubleValue() <= 0
							|| totCustDutyV1.doubleValue() >= totCustDutyV2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getQuantity_out_of_charged().length();
				    int indexOfDecimalPt = bean.getQuantity_out_of_charged().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 3 < size - 1) || bean.getQuantity_out_of_charged().startsWith("0"))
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
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("bean.quantity_out_of_charged","Quantity Out of Charged should be numeric and must be between 1 to 999999999.999");
					found = true;
				}
			}// End Of If Block.
			/* 'Quantity Out of Charged' Field validation Ends */
			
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
			/* If 'IGM Date' is either empty or 'IGM Date' is less than or equal to Current Date*/
			if(emptyDateField || inValidDate)
			{
				addFieldError("bean.igm_date_s","IGM Date can't be empty and should be less than or equal to Current Date.");
				found = true;
			}
			/* IGM Date Validation Ends*/
			
			/* Validation Logic:: 
			 * Bill of Entry Date <= Current Date */
			emptyDateField = inValidDate = false;// Initialized flag variables to false.
			
			if(bean.getBill_of_entry_date_s().isEmpty())
			{
				emptyDateField = true;
			}
			else
			{				
				if(bean.getBill_of_entry_date().compareTo(new Date()) > 0)
				{
					inValidDate = true;
				}
			}
			/* If 'Bill of Entry Date' is either empty or 'Bill of Entry Date' is less than or equal to Current Date*/
			if(emptyDateField || inValidDate)
			{
				addFieldError("bean.bill_of_entry_date_s","Bill of Entry Date can't be empty and should be less than or equal to Current Date.");
				found = true;
			}
			/* Bill of Entry Date Validation Ends*/
			
			/* ***********************************
			 * Date Field Validation Ends 
			 * *********************************** */
		if (found)
		{		
			String[] gridIds={"oocCargoDtl_grid_id","oocContDtl_grid_id"};
			String[] ebeanClassName={OutOfChargeCargoDtlEBean.class.getName(),OutOfChargeContainerDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Edit");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateOutOfChargeCargoDtlForEdit
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Out Of Charge Cargo Detail.  
	*
	********************************************************************/
	
	private Object validateOutOfChargeCargoDtlForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan,notInRange,wrongFormat;
		
		if (actn != null)
		{
			cargoDetailBean = ((OutOfChargeAction) actn).getCargoDetailBean();
		}
		
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
		if (cargoDetailBean != null) {
			
			if (cargoDetailBean.getInvoice_number() == null || cargoDetailBean.getInvoice_number().length() <= 0) {
				addFieldError("cargoDetailBean.invoice_number","Invoice Number is required.");
				found = true;
			}
			
			if (cargoDetailBean.getItem_sr_no_in_invoice() == null || cargoDetailBean.getItem_sr_no_in_invoice().length() <= 0) {
				addFieldError("cargoDetailBean.item_sr_no_in_invoice","Item Sr No in Invoice is required.");
				found = true;
			}
			
			if (cargoDetailBean.getItem_description_as_declared() == null || cargoDetailBean.getItem_sr_no_in_invoice().length() <= 0) {
				addFieldError("cargoDetailBean.item_description_as_declared","Item Description as Declared is required.");
				found = true;
			}
			
			if (cargoDetailBean.getHs_classification() == null || cargoDetailBean.getHs_classification().length() <= 0) {
				addFieldError("cargoDetailBean.hs_classification","HS Classification is required.");
				found = true;
			}
			
			if (cargoDetailBean.getCif_value() == null || cargoDetailBean.getCif_value().length() <= 0) {
				addFieldError("cargoDetailBean.cif_value","CIF Value is required.");
				found = true;
			}
			
			if (cargoDetailBean.getAssessable_value_declared() == null || cargoDetailBean.getAssessable_value_declared().length() <= 0) {
				addFieldError("cargoDetailBean.assessable_value_declared","	Assessable Value declared is required.");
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
		nan = false;	 // Re-initialized flag variables to false.
		
		/* 'Item Sr. No in Invoice' Field validation Starts */
		if( cargoDetailBean.getItem_sr_no_in_invoice().isEmpty() == false || cargoDetailBean.getItem_sr_no_in_invoice().length() > 0)
		{
			/* Iff 'Item Sr. No in Invoice' is not an empty Field... */
			try
			{					
				Integer.parseInt(cargoDetailBean.getItem_sr_no_in_invoice());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("cargoDetailBean.item_sr_no_in_invoice","Item Sr. No in Invoice should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'Item Sr. No in Invoice' Field validation Ends */
		nan = false;
		/* 'HS Classification' Field validation Starts */
		if( cargoDetailBean.getHs_classification().isEmpty() == false || cargoDetailBean.getHs_classification().length() > 0)
		{
			/* Iff 'HS Classification' is not an empty Field... */
			try
			{					
				Integer.parseInt(cargoDetailBean.getHs_classification());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("cargoDetailBean.hs_classification","HS Classification should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'HS Classification' Field validation Ends */
		
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		/* 'CIF Value' Field validation Starts */
		if( cargoDetailBean.getCif_value().isEmpty() == false || cargoDetailBean.getCif_value().length() > 0)
		{
			/* Iff 'CIF Value' is not an empty Field... */
			try
			{					
				BigDecimal cv1 = new BigDecimal(cargoDetailBean.getCif_value());
				BigDecimal cv2 = new BigDecimal("100000000000000");
			
				if (cv1.doubleValue() <= 0
						|| cv1.doubleValue() >= cv2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = cargoDetailBean.getCif_value().length();
			    int indexOfDecimalPt = cargoDetailBean.getCif_value().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || cargoDetailBean.getCif_value().startsWith("0"))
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
				addFieldError("cargoDetailBean.cif_value","CIF Value should be numeric and must be between 1 to 99999999999999.99");
				found = true;
			}
		}// End Of If Block.
		/* 'CIF Value' Field validation Ends */
		
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		/* 'Assessable Value declared' Field validation Starts */
		if( cargoDetailBean.getAssessable_value_declared().isEmpty() == false || cargoDetailBean.getAssessable_value_declared().length() > 0)
		{
			/* Iff 'Assessable Value declared' is not an empty Field... */
			try
			{					
				BigDecimal cv1 = new BigDecimal(cargoDetailBean.getAssessable_value_declared());
				BigDecimal cv2 = new BigDecimal("100000000000000");
			
				if (cv1.doubleValue() <= 0
						|| cv1.doubleValue() >= cv2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = cargoDetailBean.getAssessable_value_declared().length();
			    int indexOfDecimalPt = cargoDetailBean.getAssessable_value_declared().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || cargoDetailBean.getAssessable_value_declared().startsWith("0"))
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
				addFieldError("cargoDetailBean.assessable_value_declared","Assessable Value declared should be numeric and must be between 1 to 99999999999999.99");
				found = true;
			}
		}// End Of If Block.
		/* 'Assessable Value declared' Field validation Ends */
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"oocCargoDtl_grid_id","oocContDtl_grid_id"};
			String[] ebeanClassName={OutOfChargeCargoDtlEBean.class.getName(),OutOfChargeContainerDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Edit");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateOutOfChargeContDtlForEdit
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Out Of Charge Cargo Detail.  
	*
	********************************************************************/
	
	private Object validateOutOfChargeContDtlForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,noSize,wrongFormat;
		
		if (actn != null)
		{
			contDetailBean = ((OutOfChargeAction) actn).getContDetailBean();
		}
		
		/* ***************************************
		 * Mandatory Field Validation Starts 
		 * *************************************** */
		if (contDetailBean != null) {
			
			if (contDetailBean.getContainer_no() == null || contDetailBean.getContainer_no().length() <= 0) {
				addFieldError("contDetailBean.container_no","Container Number is required.");
				found = true;
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		noSize = false;
		wrongFormat = false;
		if(contDetailBean.getContainer_no().isEmpty() == false || contDetailBean.getContainer_no().length() > 0)
		{
			String s = contDetailBean.getContainer_no();
			try
			{	
				int size = contDetailBean.getContainer_no().length();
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
				ControllerUtil.setActiveTag(request, "2");
				addFieldError("contDetailBean.container_no","Container No should be of 11 digit Alphanumeric and Should not contain any special Character.");
				found = true;
			}
		}
		
		ControllerUtil.setActiveTag(request, "2");
		
		if (found)
		{		
			String[] gridIds={"oocCargoDtl_grid_id","oocContDtl_grid_id"};
			String[] ebeanClassName={OutOfChargeCargoDtlEBean.class.getName(),OutOfChargeContainerDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Edit");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForOutOfChargeCargoDetailOnAddPage
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForOutOfChargeCargoDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
		String ret = onOkClickForOutOfChargeCargoDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForOutOfChargeContDetailOnAddPage
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForOutOfChargeContDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
		String ret = onOkClickForOutOfChargeContDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForOutOfChargeCargoDetailOnEditPage
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Out Of Charge Cargo Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForOutOfChargeCargoDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Edit");
		String ret = onOkClickForOutOfChargeCargoDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForOutOfChargeContDetailOnEditPage
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Out Of Charge Container Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForOutOfChargeContDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Edit");
		String ret = onOkClickForOutOfChargeContDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForOutOfChargeCargoDetail
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForOutOfChargeCargoDetailOnAddPage() and onOkClickForOutOfChargeCargoDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForOutOfChargeCargoDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		cargoDetailBean = ((OutOfChargeAction) actn).getCargoDetailBean();
		ControllerUtil.multiEntryAddEdit(actn,cargoDetailBean,"oocCargoDtl_grid_id",request,
				OutOfChargeCargoDtlEBean.class.getName(),null,null,null);// M.E.
		
		((OutOfChargeAction) actn).setCargoDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		

		String otherGridIds[]={"oocContDtl_grid_id"};
		String otherEbeanClassName[]={OutOfChargeContainerDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForOutOfChargeContDetail
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForOutOfChargeContDetailOnAddPage() and onOkClickForOutOfChargeContDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForOutOfChargeContDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		contDetailBean = ((OutOfChargeAction) actn).getContDetailBean();
		ControllerUtil.multiEntryAddEdit(actn,contDetailBean,"oocContDtl_grid_id",request,
				OutOfChargeContainerDtlEBean.class.getName(),null,null,null);// M.E.
		
		((OutOfChargeAction) actn).setContDetailBean(null);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGridIds[]={"oocCargoDtl_grid_id"};
		String otherEbeanClassName[]={OutOfChargeCargoDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForOutOfChargeCargoDetailOnAddPage
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForOutOfChargeCargoDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
		
		return onGridClickForOutOfChargeCargoDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForOutOfChargeCargoDetailOnEditPage
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForOutOfChargeCargoDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Edit");
		
		return onGridClickForOutOfChargeCargoDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForOutOfChargeCargoDetail
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForOutOfChargeCargoDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((OutOfChargeAction)actn).getCargoDetailBean(), "oocCargoDtl_grid_id", "bean", "cargoDetailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String docNumber = ((OutOfChargeAction)actn).getCargoDetailBean().getChpoi10_document_number();
		String ammendmentNo = ((OutOfChargeAction)actn).getCargoDetailBean().getChpoi10_amendment_number();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			OutOfChargeHdrEBean ret = (OutOfChargeHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
			/* Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * */
			
			if(ret.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.View");
				ControllerUtil.enableViewMode(request);				
			}
		}
		
		String[] gridIds={"oocCargoDtl_grid_id","oocContDtl_grid_id"};
		String[] ebeanClassName={OutOfChargeCargoDtlEBean.class.getName(),OutOfChargeContainerDtlEBean.class.getName()};
		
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
	* Method Name:			onGridClickForOutOfChargeContDetailOnAddPage
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForOutOfChargeContDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Add");
		
		return onGridClickForOutOfChargeContDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForOutOfChargeContDetailOnEditPage
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForOutOfChargeContDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.Edit");
		
		return onGridClickForOutOfChargeContDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForOutOfChargeContDetail
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForOutOfChargeContDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((OutOfChargeAction)actn).getContDetailBean(), "oocContDtl_grid_id", "bean", "contDetailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "2");
		
		String docNumber = ((OutOfChargeAction)actn).getContDetailBean().getChpoi10_document_number();
		String ammendmentNo = ((OutOfChargeAction)actn).getContDetailBean().getChpoi10_amendment_number();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			OutOfChargeHdrEBean ret = (OutOfChargeHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
			/* Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * */
			
			if(ret.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request, "PortOperation.Application.Out Of Charge.View");
				ControllerUtil.enableViewMode(request);				
			}
		}
		
		String[] gridIds={"oocCargoDtl_grid_id","oocContDtl_grid_id"};
		String[] ebeanClassName={OutOfChargeCargoDtlEBean.class.getName(),OutOfChargeContainerDtlEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForOutOfChargeCargoDetail
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Out Of Charge Cargo Detail Tab
	*
	********************************************************************/
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridDeleteClickForOutOfChargeCargoDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, OutOfChargeCargoDtlEBean.class, "oocCargoDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "OutOfChargeCargoDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Out Of Charge Cargo Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Out Of Charge Cargo Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGridIds[]={"oocContDtl_grid_id"};
		String otherEbeanClassName[]={OutOfChargeContainerDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForOutOfChargeContainerDetail
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Out Of Charge Cargo Detail Tab
	*
	********************************************************************/
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridDeleteClickForOutOfChargeContainerDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, OutOfChargeContainerDtlEBean.class, "oocContDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "OutOfChargeContainerDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Out Of Charge Container Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Out Of Charge Container Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGridIds[]={"oocCargoDtl_grid_id"};
		String otherEbeanClassName[]={OutOfChargeCargoDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		return ControllerUtil.multiEntryGetForward(request);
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
	
	@SuppressWarnings("unchecked")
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
	
	@SuppressWarnings("unchecked")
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
	* Method Name:			lookupHSSIEC
	* Date of Creation:		28-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupHSSIEC(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateHSSIECodeLookup(params);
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
	* Method Name:			lookupUOMCode
	* Date of Creation:		13-June-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupUOMCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateUOMLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		27-JUNE-2012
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
	* Date of Creation:		27-JUNE-2012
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
			bean = ((OutOfChargeAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully ");
			}
			//Procedure Call
			
			//ControllerUtil.setPageSuccessMessage(request,"Uploaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
			return "upload";
		}
		
		((OutOfChargeAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		27-JUNE-2012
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
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHPOI10')}");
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
	
	/*********************************************************************
	*
	* Method Name:			generateReport
	* Date of Creation:		31-JAN-2014
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report from Show Page.
	*
	********************************************************************/
	
	public String generateReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String pkArry[] = request.getParameter("pk").split(",");
		bean = new OutOfChargeHdrEBean();
		bean.setChpoi10_document_number(pkArry[0]);
		bean.setChpoi10_amendment_number(pkArry[1]);
		return "reportFrmShowPage";
	}
}
