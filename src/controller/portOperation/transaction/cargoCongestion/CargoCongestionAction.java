/*********************************************************************
*
* File Name:				CargoCongestionAction.java 
* Date of Creation:		    25-JULY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Port Free Days Page's request 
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

package controller.portOperation.transaction.cargoCongestion;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.cargoCongestion.CargoCongestionEBean;
import model.portOperation.transaction.cargoCongestion.CargoCongestionShowView163EBean;
import model.portOperation.transaction.cargoCongestion.ICargoCongestionSBeanGeneric;
import model.portOperation.transaction.cargoCongestion.IaEaNumberView162EBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CargoCongestionAction extends CommonActionHandler
{
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Cargo Congestion.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Congestion.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Congestion.Show";
	
	private static final long serialVersionUID = 1L;
	ICargoCongestionSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> equipDesc;
	
	private CargoCongestionEBean bean;
	
	public CargoCongestionAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/* Getter and Setter Methods of all Description Variables */
	public ArrayList<CntCombo> getEquipDesc() {
		return equipDesc;
	}

	public void setEquipDesc(ArrayList<CntCombo> equipDesc) {
		this.equipDesc = equipDesc;
	}

	public CargoCongestionEBean getBean() {
		return bean;
	}

	public void setBean(CargoCongestionEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		25-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		equipDesc = new ArrayList<CntCombo>();
		
		
		equipDesc.add(new CntCombo("Y", "Yes"));
		equipDesc.add(new CntCombo("N", "No"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		25-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoCongestionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoCongestionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoCongestionSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		25-JULY-2012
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
	* Date of Creation:		25-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CargoCongestionAction) actn).getBean();
			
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
						"Cargo Congestion Added Successfully - "+((String[])ret)[1]);
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);	
				return "add";
			}
			
			ControllerUtil.multiEntryClean(request);
			((CargoCongestionAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		25-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		CargoCongestionEBean ret = (CargoCongestionEBean) objLocalRemote.getByPK(strPKs);
		if (actn != null)
			((CargoCongestionAction) actn).setBean(ret);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-JULY-2012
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
			bean = ((CargoCongestionAction) actn).getBean();
		}
		CargoCongestionEBean oldBean = (CargoCongestionEBean) objLocalRemote.getByPK(bean.getCongestion_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Congestion Modified Successfully");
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
	* Method Name:			delete
	* Date of Creation:		25-JULY-2012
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
	* Date of Creation:		25-JULY-2012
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
	* Date of Creation:		25-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String iaEaNo = request.getParameter("ia_ea_no_rs");
		String itemNo = request.getParameter("item_no_rs");
		String storeOrderId = request.getParameter("store_order_id_rs");
		String occuId = request.getParameter("occupency_id_rs");
		String congDt = request.getParameter("congestion_date_s_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(iaEaNo == null)
			iaEaNo ="";
		if(itemNo == null)
			itemNo ="";
		if(storeOrderId == null)
			storeOrderId ="";
		if(occuId == null)
			occuId ="";
		if(congDt == null)
			congDt ="";
		
		
		String[] obArry = {
				iaEaNo,
				itemNo,
				storeOrderId,
				occuId,
				congDt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CargoCongestionShowView163EBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		25-JULY-2012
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
	* Date of Creation:		25-JULY-2012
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
	* Date of Creation:		25-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false,inValidate,nan,notInRange,wrongFormat;
		inValidate = false;
		if (actn != null)
		{
			bean = ((CargoCongestionAction) actn).getBean();
		}

		if (bean != null) 
		{
			if (bean.getIa_ea_no() == null || bean.getIa_ea_no().length() <= 0) {
				addFieldError("bean.ia_ea_no","IA EA Number is required.");
				found = true;
			}
			if (bean.getItem_no() == null || bean.getItem_no().length() <= 0) {
				addFieldError("bean.item_no","Item Number is required.");
				found = true;
			}
			if (bean.getStore_order_id() == null || bean.getStore_order_id().length() <= 0) {
				addFieldError("bean.store_order_id","Store Order Id is required.");
				found = true;
			}
			if(bean.getOccupency_id() == null || bean.getOccupency_id().length() <= 0)
			{
				addFieldError("bean.occupency_id","Occupency Id is required.");
				found = true;
			}
			if(bean.getCongestion_date_s() == null || bean.getCongestion_date_s().length() <= 0)
			{
				addFieldError("bean.congestion_date_s","Congestion Date is required.");
				found = true;
			}else{
				Date d = new Date();
				String onlyDateStr = ModelUtil.dateYYYYToString(d);
				Date onlyDate = ModelUtil.stringToDateYYYY(onlyDateStr);
				if(bean.getCongestion_date().compareTo(onlyDate) >= 0)
					inValidate = true;
				if(inValidate)
				{
					addFieldError("bean.congestion_date_s","Congestion Date should be less than Current Date.");
					found = true;
				}
			}
			if(bean.getPort_equip_used_flg().equalsIgnoreCase("Y"))
			{
				if(bean.getHandling_charge() == null || bean.getHandling_charge().length() <= 0)
				{
					addFieldError("bean.handling_charge","Handling Charge is required.");
					found = true;
				}else{
					nan = false;
					notInRange = false; 
					wrongFormat = false;// Re-initialized flag variables to false.
					try
					{					
						BigDecimal av1 = new BigDecimal(bean.getHandling_charge());
						BigDecimal av2 = new BigDecimal("10000000000000");
					
						if (av1.doubleValue() <= 0
								|| av1.doubleValue() >= av2.doubleValue()) {
							notInRange = true;
						}
						//Check Format
						int size = bean.getHandling_charge().length();
					    int indexOfDecimalPt = bean.getHandling_charge().indexOf('.');
				    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getHandling_charge().startsWith("0"))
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
						addFieldError("bean.handling_charge","Handling Charge should be numeric and must be between 1 to 9999999999999.99");
						found = true;
					}
				}// End Of If Block.
			}
		}
		if (found)
		{
			if(pageName.equalsIgnoreCase("add"))
				ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIaEaNumber
	* Date of Creation:		26-JULY-2012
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
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateIaEaNoLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, IaEaNumberView162EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
}
