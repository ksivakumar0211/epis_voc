/*********************************************************************
*
* File Name:				CargoBlockAction.java 
* Date of Creation:		    17-JULY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Cargo Block Entry Page's request 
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
package controller.portOperation.transaction.cargoBlock;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.portOperation.transaction.cargoBlock.CargoBlock139ViewEBean;
import model.portOperation.transaction.cargoBlock.CargoBlockCat161ViewEBean;
import model.portOperation.transaction.cargoBlock.CargoBlockEBean;
import model.portOperation.transaction.cargoBlock.DockChallan138ViewEBean;
import model.portOperation.transaction.cargoBlock.ICargoBlockSBeanGeneric;
import model.portOperation.transaction.cargoBlock.IaEa136ViewEBean;
import model.portOperation.transaction.cargoBlock.Logsheet137ViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoBlockAction extends CommonActionHandler
{
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Cargo Block.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Block.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Cargo Block.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Block.Show";
	
	private static final long serialVersionUID = 1L;
	ICargoBlockSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> importExportCmb;
	private String sysDate = ModelUtil.dateTimeToString(new Date());	
	
	private CargoBlockEBean bean;
	
	public CargoBlockAction()  // No Argument Constructor of The Class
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

	public CargoBlockEBean getBean() {
		return bean;
	}

	public void setBean(CargoBlockEBean bean) {
		this.bean = bean;
	}

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		12-JULY-2012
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
		
		
		
		importExportCmb = new ArrayList<CntCombo>();
		importExportCmb.add(new CntCombo("I", "Import"));
		importExportCmb.add(new CntCombo("E", "Export"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoBlockSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoBlockSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoBlockSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		
		HttpSession session=request.getSession();
		session.setAttribute("CARGO_BLOCK_IE_FLAG","I");
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CargoBlockAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
			ControllerUtil.setAuditInfo(request, bean);
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Cargo Block Added Successfully - "+((String[])ret)[1]);
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);	
				return "add";
			}
			
			ControllerUtil.multiEntryClean(request);
			((CargoBlockAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-JULY-2012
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
		
		CargoBlockEBean ret = (CargoBlockEBean) objLocalRemote.getByPK(new String[] {pkValArry[0]});
		HttpSession session=request.getSession();
		session.setAttribute("status",ret.getStatus_flag());
		session.setAttribute("CARGO_BLOCK_IE_FLAG",ret.getI_e_flag());
		if (actn != null)
			((CargoBlockAction) actn).setBean(ret);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		HttpSession session=request.getSession();
		session.setAttribute("status", null);
		
		if (actn != null)
		{
			bean = ((CargoBlockAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
		
		CargoBlockEBean oldBean = (CargoBlockEBean) objLocalRemote.getByPK(new String[] {bean.getCargo_block_id()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		if(oldBean.getStatus_flag().equalsIgnoreCase("S"))
		{
			bean.setStatus_flag(oldBean.getStatus_flag());
			
		}
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Block Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request, response, actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String cargo_block_id= ControllerUtil.getFieldValueFrmFilteredSearch("cargo_block_id",request);
		String cargo_block_date= ControllerUtil.getFieldValueFrmFilteredSearch("cargo_block_date",request);
		String ia_ea_no= ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);
		String cargo_code= ControllerUtil.getFieldValueFrmFilteredSearch("cargo_code",request);
		String logsheet_id= ControllerUtil.getFieldValueFrmFilteredSearch("logsheet_id",request);
		String logsheet_serial= ControllerUtil.getFieldValueFrmFilteredSearch("logsheet_serial",request);
		String dc_no= ControllerUtil.getFieldValueFrmFilteredSearch("dc_no",request);
		String receive_id= ControllerUtil.getFieldValueFrmFilteredSearch("receive_id",request);
		String bloking_fromdt= ControllerUtil.getFieldValueFrmFilteredSearch("blocking_from_dt",request);
		String bloking_to_dt= ControllerUtil.getFieldValueFrmFilteredSearch("blocking_to_dt",request);
		
				
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				cargo_block_id,
				cargo_block_date,
				ia_ea_no,
				cargo_code,
				logsheet_id,
				logsheet_serial,
				dc_no,
				receive_id,
				bloking_fromdt,
				bloking_to_dt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CargoBlock139ViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		17-JULY-2012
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
	* Date of Creation:		17-JULY-2012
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
		
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateEdit(request, response, atn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{ 
		
		boolean found = false;
		String chkFldErrMsg=null;
		if (actn != null)
		{
			bean = ((CargoBlockAction) actn).getBean();
		}

		if (bean != null) 
		{
			/*if (bean.getIa_ea_no() == null ||bean.getIa_ea_no() .length() <= 0) {
				addFieldError("bean.ia_ea_no","IA / EA No. is required.");
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA / EA No.","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.ia_ea_no",chkFldErrMsg);
			found = true;
			}
			
			
			if(bean.getCargo_block_date() != null)
			{
				Date blockingDate=bean.getCargo_block_date();
				Date newDate=new Date();
				int diff=blockingDate.compareTo(newDate);
					if(diff>0)
					{
						addFieldError("bean.cargo_block_date_s","Cargo Block Order Date should be Less than or Equal to the System Date");
						found = true;	
					}
			}
			
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_block_date(),"Cargo Block Order Date","D$LECD",null,null); 
					if (chkFldErrMsg != null) 
					{ addFieldError("bean.cargo_block_date_s",chkFldErrMsg);
					found = true;
					}
			*/
			
			//====================Blocking To date=======================
			/*if (bean.getBlocking_to_dt_s() == null ||bean.getBlocking_to_dt_s().length() <= 0) {
				addFieldError("bean.blocking_to_dt_s","Blocking To Date is required.");
				found = true;
			}else
			if(bean.getBlocking_to_dt() != null && bean.getBlocking_from_dt()!=null)
			{
				Date blockingFromDate=bean.getBlocking_from_dt();
				Date blockingToDate=bean.getBlocking_to_dt();
				
				
				int diff=blockingToDate.compareTo(blockingFromDate);
					if(diff<0)
					{
						addFieldError("bean.blocking_to_dt_s","Blocking To Date should be Greater than or Equal to the Blocking From Date");
						found = true;	
					}
			}
			*/
			//=================Blocking From Date====================
			
			if (bean.getBlocking_from_dt_s() == null ||bean.getBlocking_from_dt_s().length() <= 0) {
				addFieldError("bean.blocking_from_dt_s","Blocking From Date is required.");
				found = true;
			}else
			if(bean.getCargo_block_date() != null && bean.getBlocking_from_dt()!=null)
			{
				
					Date blockingFromDate=bean.getBlocking_from_dt();
					Date newDate=new Date();
					
					
					
					int diff=blockingFromDate.compareTo(newDate);
						if(diff>0)
						{
							addFieldError("bean.blocking_from_dt_s","Blocking From Date should be Less than or Equal to the System Date");
							found = true;	
						}
				
				
				 blockingFromDate=bean.getBlocking_from_dt();
				
				diff=blockingFromDate.compareTo(bean.getCargo_block_date());
					if(diff<0)
					{
						addFieldError("bean.blocking_from_dt_s","Blocking From Date should be Greater than or Equal to the Cargo Block Date");
						found = true;	
					}
				}
				
			else
				if(bean.getBlocking_from_dt()!=null)
				{
					Date blockingFromDate=bean.getBlocking_from_dt();
					Date newDate=new Date();
					
					
					
					int diff=blockingFromDate.compareTo(newDate);
						if(diff>0)
						{
							addFieldError("bean.blocking_from_dt_s","Blocking From Date should be Less than or Equal to the System Date");
							found = true;	
						}
				}
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getBlocking_from_dt(),"Blocking From Date","MD$LECD",null,null); 
			if (chkFldErrMsg != null) 
			{ addFieldError("bean.blocking_from_dt_s",chkFldErrMsg);
			found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getBlocking_from_dt(),"Blocking From Date","MD$GEUD",bean.getCargo_block_date(),"Cargo Block Order Date"); 
			if (chkFldErrMsg != null) 
			{ addFieldError("bean.blocking_from_dt_s",chkFldErrMsg);
			found = true;
			}
			*/
			
			
			
			
			if (bean.getI_e_flag() != null ||bean.getI_e_flag().length() >= 0) {
				
				if(bean.getI_e_flag().equalsIgnoreCase("I"))
				{
					if (bean.getLogsheet_id() == null ||bean.getLogsheet_id().length() <= 0)
					{
						addFieldError("bean.logsheet_id","Log Sheet Id is required.");
						found = true;
					}
					
				}
				else if(bean.getI_e_flag().equalsIgnoreCase("E"))
				{
					if (bean.getDc_no() == null ||bean.getDc_no().length() <= 0)
					{
						addFieldError("bean.dc_no","DC No is required.");
						found = true;
					}
					
				}
				
				
			}
		
		
		}
		
			
		
		if (found)
		{
			HttpSession session=request.getSession();
			/*String status=(String)session.getAttribute("status");
			bean.setStatus_flag(status);*/
			session.setAttribute("CARGO_BLOCK_IE_FLAG",bean.getI_e_flag());
			
			ControllerUtil.setPageName(request,ADD_PAGE_NAME);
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
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		

		boolean found = false;
		
		if (actn != null)
		{
			bean = ((CargoBlockAction) actn).getBean();
		}

		if (bean != null) 
		{
			if (bean.getIa_ea_no() == null ||bean.getIa_ea_no() .length() <= 0) {
				addFieldError("bean.ia_ea_no","IA / EA No. is required.");
				found = true;
			}
			if (bean.getBlocking_from_dt_s() == null ||bean.getBlocking_from_dt_s().length() <= 0) {
				addFieldError("bean.blocking_from_dt_s","Blocking From Date is required.");
				found = true;
			}
			/*if (bean.getBlocking_to_dt_s() == null ||bean.getBlocking_to_dt_s().length() <= 0) {
				addFieldError("bean.blocking_to_dt_s","Blocking To Date is required.");
				found = true;
			}*/
			if (bean.getI_e_flag() != null ||bean.getI_e_flag().length() >= 0) {
				
				if(bean.getI_e_flag().equalsIgnoreCase("I"))
				{
					if (bean.getLogsheet_id() == null ||bean.getLogsheet_id().length() <= 0)
					{
						addFieldError("bean.logsheet_id","Log Sheet Id is required.");
						found = true;
					}
					
				}
				else if(bean.getI_e_flag().equalsIgnoreCase("E"))
				{
					if (bean.getDc_no() == null ||bean.getDc_no().length() <= 0)
					{
						addFieldError("bean.dc_no","DC No is required.");
						found = true;
					}
					
				}
				
				
			}
		
		
		}
		
		
		
		if (found)
		{
			
			ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			HttpSession session=request.getSession();
			String status=(String)session.getAttribute("status");
			session.setAttribute("CARGO_BLOCK_IE_FLAG",bean.getI_e_flag());
			bean.setStatus_flag(status);
			
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	}
	
	

	public ArrayList<CntCombo> getImportExportCmb() {
		return importExportCmb;
	}

	public void setImportExportCmb(ArrayList<CntCombo> importExportCmb) {
		this.importExportCmb = importExportCmb;
	}
	
	
	
	
	

	/*********************************************************************
	*
	* Method Name:			lookupLogSheet
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupLogSheet(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateLogSheetLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, Logsheet137ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookupIaEaNumber
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupIaEaNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateIaEaNumberLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, IaEa136ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupCargoBlockType
	* Date of Creation:		24-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupCargoBlockType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCargoBlockTypeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoBlockCat161ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupDcNo
	* Date of Creation:		17-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupDcNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateDcNoLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, DockChallan138ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
}
