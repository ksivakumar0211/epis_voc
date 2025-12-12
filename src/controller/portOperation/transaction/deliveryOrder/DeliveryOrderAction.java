/*********************************************************************
*
* File Name:				CargoBlockAction.java 
* Date of Creation:		    26-JULY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Toll Charge Entry Page's request 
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
package controller.portOperation.transaction.deliveryOrder;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.portOperation.transaction.deliveryOrder.CargoRelease157ViewEBean;
import model.portOperation.transaction.deliveryOrder.DeliveryOrder160ViewEBean;
import model.portOperation.transaction.deliveryOrder.DeliveryOrderEBean;
import model.portOperation.transaction.deliveryOrder.IDeliveryOrderSBeanGeneric;
import model.portOperation.transaction.deliveryOrder.PackageType158ViewEBean;
import model.portOperation.transaction.deliveryOrder.Party159ViewEBean;
import model.portOperation.transaction.dockChallan.GatePassView181EBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DeliveryOrderAction extends CommonActionHandler
{
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Delivery Order.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Delivery Order.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Delivery Order.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Delivery Order.Show";
	
	private static final long serialVersionUID = 1L;
	IDeliveryOrderSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> importExportCmb;
	private String sysDate = ModelUtil.dateTimeToString(new Date());	
	
	private DeliveryOrderEBean bean;
	
	public DeliveryOrderAction()  // No Argument Constructor of The Class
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

	

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		26-JULY-2012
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
		importExportCmb.add(new CntCombo("T", "Transshipment"));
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
	
	private IDeliveryOrderSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DeliveryOrderSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDeliveryOrderSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((DeliveryOrderAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
			
			String ieFlag=bean.getI_e_flag();
			if(ieFlag.equalsIgnoreCase("Import"))
				bean.setI_e_flag("I");
			else if(ieFlag.equalsIgnoreCase("Export"))
				bean.setI_e_flag("E");
			else if(ieFlag.equalsIgnoreCase("Transshipment"))
				bean.setI_e_flag("T");
		
		}
			ControllerUtil.setAuditInfo(request, bean);
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Delivery Order Added Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);	
				return "add";
			}
			
			ControllerUtil.multiEntryClean(request);
			((DeliveryOrderAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		17-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
	
		Object ret = objLocalRemote.delete(pkValArry);
		
		if (ret != null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Delivery Order Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
				
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Delivery Order");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.multiEntryClean(request);
		((DeliveryOrderAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JULY-2012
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
		
		DeliveryOrderEBean ret = (DeliveryOrderEBean) objLocalRemote.getByPK(new String[] {pkValArry[0]});
		HttpSession session=request.getSession();
		
		if (actn != null)
		((DeliveryOrderAction) actn).setBean(ret);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		26-JULY-2012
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
			bean = ((DeliveryOrderAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
			
			
			String ieFlag=bean.getI_e_flag();
			if(ieFlag.equalsIgnoreCase("Import"))
				bean.setI_e_flag("I");
			else if(ieFlag.equalsIgnoreCase("Export"))
				bean.setI_e_flag("E");
			else if(ieFlag.equalsIgnoreCase("Transshipment"))
				bean.setI_e_flag("T");
		}
		
		DeliveryOrderEBean oldBean = (DeliveryOrderEBean) objLocalRemote.getByPK(new String[] {bean.getDo_doc_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Delivery Order Modified Successfully");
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
	* Date of Creation:		30-JULY-2012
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
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String do_doc_number= ControllerUtil.getFieldValueFrmFilteredSearch("do_doc_number",request);
		String cargo_release_id= ControllerUtil.getFieldValueFrmFilteredSearch("cargo_release_id",request);
		String release_date= ControllerUtil.getFieldValueFrmFilteredSearch("release_date",request);
		String ia_ea_no= ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);
		String item_no= ControllerUtil.getFieldValueFrmFilteredSearch("item_no",request);
		String do_time= ControllerUtil.getFieldValueFrmFilteredSearch("do_time",request);
		String do_issued_to= ControllerUtil.getFieldValueFrmFilteredSearch("do_issued_to",request);
		String agent_name= ControllerUtil.getFieldValueFrmFilteredSearch("party",request);
		String vechile_no= ControllerUtil.getFieldValueFrmFilteredSearch("vechile_no",request);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				do_doc_number,
				cargo_release_id,release_date,ia_ea_no,item_no,do_time,do_issued_to,agent_name,vechile_no,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret =(ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,DeliveryOrder160ViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		26-JULY-2012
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
	* Date of Creation:		30-JULY-2012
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
			return validateAddEdit(request, response, atn, "add");
		}
		
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{ 
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((DeliveryOrderAction) actn).getBean();
		}

		if (bean != null) 
		{
			if (bean.getCargo_release_id() == null ||bean.getCargo_release_id() .length() <= 0) {
				addFieldError("bean.cargo_release_id","Cargo Release Id is required.");
				found = true;
			}
			
			if (bean.getDo_issued_to() == null ||bean.getDo_issued_to() .length() <= 0) {
				addFieldError("bean.do_issued_to","Delivery Order Issued To is required.");
				found = true;
			}
			
			
		/*	if (bean.getDo_time_s() == null ||bean.getDo_time_s() .length() <= 0) {
				addFieldError("bean.do_time_s","Delivery Order Time is required.");
				found = true;
			}
			
			else if(bean.getDo_time() != null)
			{
				Date doDate=bean.getDo_time();
				Date newDate=new Date();
				int diff=doDate.compareTo(newDate);
					if(diff>0)
					{
						addFieldError("bean.do_time_s","Delivery Order Time should be Less than or Equal to the System Date");
						found = true;	
					}
			}*/
			
			if (bean.getDo_qty() == null ||bean.getDo_qty() .length() <= 0) {
				addFieldError("bean.do_qty","Delivery Order Qty. is required.");
				found = true;
			}
			else
				if(bean.getDo_qty()!=null && bean.getDo_qty().length()>0)
				{
					String str=bean.getDo_qty().trim();
					if((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))&&(!str.startsWith("e"))&&(!str.startsWith("0")))
					{
						if(str.length()<=15 &&(!str.startsWith("-")))
						{
							if(str.contains("."))
							{
								int dotLoc=str.indexOf('.');
								if(dotLoc<=0)
								{
									addFieldError("bean.do_qty","Delivery Order Qty. should be numeric and must be between 1 to 999999999.99999");
									found = true;
								}
								else
								{
									
									if(dotLoc<=9)
									{
										String dot[]=str.split("\\.");
										
										if(dot.length>1)//checking number like 999999999.
										{
											if(dot[1].length()<=5)
											{
												//System.out.println("valid number");
											}
											else
											{
												addFieldError("bean.do_qty","Delivery Order Qty. should be numeric and must be between 1 to 999999999.99999");
												found = true;
											}
										}
										else
										{
											addFieldError("bean.do_qty","Delivery Order Qty. should be numeric and must be between 1 to 999999999.99999");
											found = true;
										}
									}
									else
									{
										addFieldError("bean.do_qty","Delivery Order Qty. should be numeric and must be between 1 to 999999999.99999");
										found = true;
									}
								}
								
							}
							else
							if(str.length()<=9)
							{
								
							}
							else{
								addFieldError("bean.do_qty","Delivery Order Qty. should be numeric and must be between 1 to 999999999.99999");
								found = true;
							}
						}
						else
						{
							addFieldError("bean.do_qty","Delivery Order Qty. should be numeric and must be between 1 to 999999999.99999");
							found = true;
						}
						
					}
					else{
						addFieldError("bean.do_qty","Delivery Order Qty. should be numeric and must be between 1 to 999999999.99999");
						found = true;
						
					}
					
					
				}
			
			if (bean.getVechile_no() == null ||bean.getVechile_no().length() <= 0) {
				addFieldError("bean.vechile_no","Vechile No. is required.");
				found = true;
			}
			if (bean.getAgent_name() == null ||bean.getAgent_name().length() <= 0) {
				addFieldError("bean.agent_name","Party Code is required.");
				found = true;
			}
			
			if (bean.getPackage_cd_desc() == null ||bean.getPackage_cd_desc().length() <= 0) {
				addFieldError("bean.package_cd_desc","Package Code is required.");
				found = true;
			}
			
			if (bean.getGate_pass_number() == null ||bean.getGate_pass_number().length() <= 0) {
				addFieldError("bean.gate_pass_number","Gate Pass Number is required.");
				found = true;
			}
		}
		
		if (found)
		{
			ControllerUtil.setPageName(request,ADD_PAGE_NAME);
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
	* Method Name:			lookupPartyCode
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupPartyCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePartyCodeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, Party159ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPackageCode
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupPackageCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePackageCodeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PackageType158ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPartyCode
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupCargoRelEase(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCargoRelEaseLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoRelease157ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupGatePassDocNumber
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupGatePassDocNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatelookupGatePassDocNumberLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GatePassView181EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	

	public DeliveryOrderEBean getBean() {
		return bean;
	}

	public void setBean(DeliveryOrderEBean bean) {
		this.bean = bean;
	}
	
	
	
}
