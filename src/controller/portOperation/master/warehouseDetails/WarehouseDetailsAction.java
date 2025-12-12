/*********************************************************************
*
* File Name:				WarehouseDetailsAction.java
* Date of Creation:		    10-JAN-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Country Page's request 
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

package controller.portOperation.master.warehouseDetails;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.plotDetails.GroundTypeViewEBean;
import model.portOperation.master.store.StoreHdrEBean;
import model.portOperation.master.warehouseDetails.IWarehouseDetailsSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.portOperation.master.plotDetails.PlotDetailsAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class WarehouseDetailsAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final String ADD_PAGE_NAME ="Port Operation.Master.Warehouse Details.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Master.Warehouse Details.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Master.Warehouse Details.Show";
	private static final long serialVersionUID = 1L;
	
	IWarehouseDetailsSBeanGeneric objLocalRemote = null;
	
	private StoreHdrEBean bean;
	private ArrayList<CntCombo> locDesc;
	
	public StoreHdrEBean getBean() {
		return bean;
	}
	public void setBean(StoreHdrEBean bean) {
		this.bean = bean;
	}
	
	
	public ArrayList<CntCombo> getLocDesc() {
		return locDesc;
	}
	public void setLocDesc(ArrayList<CntCombo> locDesc) {
		this.locDesc = locDesc;
	}
	// Default Constructor
	public WarehouseDetailsAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		09-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		locDesc = new ArrayList<CntCombo>();
		
		locDesc.add(new CntCombo("I", "Inside"));	
		locDesc.add(new CntCombo("O", "Outside"));
		
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IWarehouseDetailsSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WarehouseDetailsSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWarehouseDetailsSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String userID = sesInfo.getUserInfo().getUser_id();					  
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(userID);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,StoreHdrEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((WarehouseDetailsAction) actn).getBean();			
		}

		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Warehouse Details Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);			
		}
		
		((WarehouseDetailsAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		StoreHdrEBean ret = (StoreHdrEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((WarehouseDetailsAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((WarehouseDetailsAction) actn).getBean();
			
		}
		StoreHdrEBean oldBean = (StoreHdrEBean) objLocalRemote.getByPK(bean.getWarehouse_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Warehouse Details Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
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
	* Method Name:			showForAdd
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),
				 		  sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,StoreHdrEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		09-JAN-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((WarehouseDetailsAction) actn).getBean();
		}
		
		if (bean != null) {
					
			/* 'Total Area' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTotal_area(),"Total Area","PF#20,5");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.total_area",chkFldErrMsg);
				found = true;
			}
			/* 'Total Area' Field validation Ends */
			
			//unit_length
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUnit_length(),"Unit Lenght","MPF#10,2"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.unit_length",chkFldErrMsg);
					found = true;
					}
			
			//getUnit_width
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUnit_width(),"Unit Width","MPF#10,2"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.unit_width",chkFldErrMsg);
					found = true;
					}
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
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
	 * Method Name: 			lookupGroundType 
	 * Date of Creation:        09-JAN-2013 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Railway Zone.
	 * 
	 ********************************************************************/

	public String lookupGroundType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		//@SuppressWarnings("rawtypes")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupGroundType(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						GroundTypeViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
}
