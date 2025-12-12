/*********************************************************************
*
* File Name:				ConsigneeExporterMasterAction.java 
* Date of Creation:		    11-FEB-2013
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

package controller.cargoOperation.master.consigneeExporterMaster;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.cargoOperation.master.consigneeExporterMaster.IConsigneeExporterMasterSBeanGeneric;
import model.portOperation.master.roomType.IRoomTypeSBeanGeneric;
import model.portOperation.master.roomType.RoomTypeEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.portOperation.master.roomType.RoomTypeAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ConsigneeExporterMasterAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final String ADD_PAGE_NAME ="Cargo Operation.Master.Consignee/Exporter Master.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Master.Consignee/Exporter Master.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Master.Consignee/Exporter Master.Show";
	private static final long serialVersionUID = 1L;
	
	IConsigneeExporterMasterSBeanGeneric objLocalRemote = null;
	
	private ConsigneeExporterMasterEBean bean;
	private ArrayList<CntCombo> consignExportFlagDesc;
	private ArrayList<CntCombo> activeFlagDesc;
	
	public ConsigneeExporterMasterEBean getBean() {
		return bean;
	}
	public void setBean(ConsigneeExporterMasterEBean bean) {
		this.bean = bean;
	}
	
	
	public ArrayList<CntCombo> getConsignExportFlagDesc() {
		return consignExportFlagDesc;
	}
	public void setConsignExportFlagDesc(ArrayList<CntCombo> consignExportFlagDesc) {
		this.consignExportFlagDesc = consignExportFlagDesc;
	}
	
	public ArrayList<CntCombo> getActiveFlagDesc() {
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(ArrayList<CntCombo> activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	
	// Default Constructor
	public ConsigneeExporterMasterAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		09-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		consignExportFlagDesc = new ArrayList<CntCombo>();
		activeFlagDesc = new ArrayList<CntCombo>();
		
		consignExportFlagDesc.add(new CntCombo("C", "Consignee"));	
		consignExportFlagDesc.add(new CntCombo("E", "Exporter"));
		consignExportFlagDesc.add(new CntCombo("B", "Both"));
		
		activeFlagDesc.add(new CntCombo("Y", "Yes"));	
		activeFlagDesc.add(new CntCombo("N", "No"));
		
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		11-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IConsigneeExporterMasterSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ConsigneeExporterMasterSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IConsigneeExporterMasterSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		11-FEB-2013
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
			ControllerUtil.setShowPageGridData(request,null,ret,ConsigneeExporterMasterEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-FEB-2013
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
	* Date of Creation:		11-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ConsigneeExporterMasterAction) actn).getBean();			
		}

		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Consignee/Exporter Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);			
		}
		
		((ConsigneeExporterMasterAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		ConsigneeExporterMasterEBean ret = (ConsigneeExporterMasterEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ConsigneeExporterMasterAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		11-FEB-2013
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
			bean = ((ConsigneeExporterMasterAction) actn).getBean();
			
		}
		ConsigneeExporterMasterEBean oldBean = (ConsigneeExporterMasterEBean) objLocalRemote.getByPK(bean.getConsignee_code());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Consignee/Exporter Modified Successfully");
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
	* Date of Creation:		11-FEB-2013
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
	* Date of Creation:		11-FEB-2013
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
			ControllerUtil.setShowPageGridData(request,null,ret,ConsigneeExporterMasterEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		11-FEB-2013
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
			return validateAdd(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		11-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((ConsigneeExporterMasterAction) actn).getBean();
		}
//		chkFldErrMsg = ValidateUtil.chkFld(bean.getConsignee_code(),"Consignee/Exporter Code","M"); 
//		if (chkFldErrMsg != null)
//			{ 
//				addFieldError("bean.consignee_code",chkFldErrMsg);
//				found = true;
//				}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getConsign_name(),"Consignee/Exporter Name","M"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.consign_name",chkFldErrMsg);
				found = true;
				}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getConsign_export_flag(),"Consignee/Exporter","M"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.consign_export_flag",chkFldErrMsg);
				found = true;
				}
		
		Boolean result =  objLocalRemote.checkForDuplicatePK(bean); 
		if(result == true)
		{
			try {
				addFieldError("bean.consignee_code","Duplicate Consignee/Exporter Code");
				found = true;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	        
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
	* Method Name:			validateEdit
	* Date of Creation:		11-FEB-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((ConsigneeExporterMasterAction) actn).getBean();
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getConsignee_code(),"Consignee/Exporter Code","M"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.consignee_code",chkFldErrMsg);
				found = true;
				}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getConsign_name(),"Consignee/Exporter Name","M"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.consign_name",chkFldErrMsg);
				found = true;
				}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getConsign_export_flag(),"Consignee/Exporter","M"); 
		if (chkFldErrMsg != null)
			{ 
				addFieldError("bean.consign_export_flag",chkFldErrMsg);
				found = true;
				}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	        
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
}
