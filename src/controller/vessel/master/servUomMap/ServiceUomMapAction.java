
/*********************************************************************
*
* File  Name:				ServiceUomMapAction.java
* Date of Creation:		    09-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Levy Page's request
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
**/

package controller.vessel.master.servUomMap;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.master.levy.ILevySBeanGeneric;
import model.vessel.master.servUomMap.IServiceUomMapSBeanGeneric;
import model.vessel.master.servUomMap.ServiceUomMapEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ServiceUomMapAction extends CommonActionHandler {
private static final long serialVersionUID = 1L;

IServiceUomMapSBeanGeneric objLocalRemote = null;



private ArrayList<CntCombo> delFlagDesc;     // Generate Combo for Active Flag
private ArrayList<CntCombo> actualFlag; 
private ServiceUomMapEBean bean;

public ServiceUomMapAction() {
	super();
	objLocalRemote = getSBean();
	populateDropDown();
	
}

/*********************************************************************
*
* Method Name:			populateDropDown
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		N/A
* Outputs:				java.lang.String
* Purpose:				Populates the drop down list
*
********************************************************************/

@SuppressWarnings("unchecked")
public String populateDropDown() {
	delFlagDesc = new ArrayList<CntCombo>();
	delFlagDesc.add(new CntCombo("N", "Yes"));
	delFlagDesc.add(new CntCombo("Y", "No"));
	
	
	
	actualFlag = new ArrayList<CntCombo>();
	actualFlag.add(new CntCombo("N", "No"));
	actualFlag.add(new CntCombo("Y", "Yes"));
	
	
	return null;
}


/*********************************************************************
*
* Method Name:			getLevySBean
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		N/A
* Outputs:				model.vessel.master.levy.ILevySBeanGeneric
* Purpose:				To get the instance of the session bean
*
********************************************************************/

private ILevySBeanGeneric getLevySBean() {
	Object obj = null;
	try {
		obj = ControllerUtil.getGenericSessionBean("LevySBean");
	} catch (Exception e) {
		e.printStackTrace();
	}
	return (ILevySBeanGeneric) obj;
}


/*********************************************************************
*
* Method Name:			getSBean
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		N/A
* Outputs:				model.vessel.master.servUomMap.IServiceUomMapSBeanGeneric
* Purpose:				To get the instance of the session bean
*
********************************************************************/
private IServiceUomMapSBeanGeneric getSBean() {
	Object obj = null;
	try {
		obj = ControllerUtil.getGenericSessionBean("ServiceUomMapSBean");
	} catch (Exception e) {
		e.printStackTrace();
	}
	return (IServiceUomMapSBeanGeneric) obj;
}

/*********************************************************************
*
* Method Name:			show
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				Show records in show page
*
********************************************************************/

public String show(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	

	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
	@SuppressWarnings("unused")
	String[] obArry = {
		sesInfo.getUserInfo().getUser_id()
				  };
	
	@SuppressWarnings("rawtypes")
	ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
	if (ret != null) {
		ControllerUtil.setShowPageGridData(request,null,ret,ServiceUomMapEBean.class.getName());
	}
	ControllerUtil.setPageName(request, "Vessel.Master.Service UOM Map.Show");
	return "show"; // Forward name

}

/*********************************************************************
*
* Method Name:			add
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				To display the add page.
*
********************************************************************/

public String add(HttpServletRequest request, HttpServletResponse response,
		Object actn) throws Exception {	
	
	showForAdd(request, response);
	ControllerUtil.setPageName(request, "Vessel.Master.Service UOM Map.Add");		

	return "add";
}

public ArrayList<CntCombo> getDelFlagDesc() {
	return delFlagDesc;
}
public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
	this.delFlagDesc = delFlagDesc;
}
public ServiceUomMapEBean getBean() {
	return bean;
}
public void setBean(ServiceUomMapEBean bean) {
	this.bean = bean;
}

/*********************************************************************
*
* Method Name:			addSave
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				Object
* Purpose:				To add a record in DataBase.
*
********************************************************************/
public String addSave(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ServiceUomMapAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
	
	if (((String[])ret)[0].equals("success"))
	{	
		ControllerUtil.setPageSuccessMessage(request,
				"Service UOM Map Added Successfully");
	} else {
		ControllerUtil.setPageErrorMessage(request, "Error:"
				+ ((Object[]) ret)[1]);			
	}
	
	

	((ServiceUomMapAction) actn).setBean(null);
	ControllerUtil.setPageName(request, "Vessel.Master.Service UOM Map.Add");
	
	showForAdd(request, response);
	
	return "add"; // Forward name
}

/*********************************************************************
*
* Method Name:			edit
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				To display the edit page.
*
********************************************************************/

public String edit(HttpServletRequest request, HttpServletResponse response,
		Object actn) throws Exception {
	
	String strPK = (String) request.getParameter("pk");
	
	ServiceUomMapEBean ret = (ServiceUomMapEBean) objLocalRemote.getByPK(strPK);
	
	if (actn != null)
	{
		((ServiceUomMapAction) actn).setBean(ret);			
	}
	ControllerUtil.setPageName(request, "Vessel.Master.Service UOM Map.Edit");
	return "edit";
}

/*********************************************************************
*
* Method Name:			editSave
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				Object
* Purpose:				To edit a record in DataBase.
*
********************************************************************/
public String editSave(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	
		if (actn != null) {
			bean = ((ServiceUomMapAction) actn).getBean();
			
		}
	ServiceUomMapEBean oldBean = (ServiceUomMapEBean) objLocalRemote.getByPK(bean.getService_uom_map_cd());
	ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
	
	Object ret = objLocalRemote.edit(bean);
	
	if (((String[])ret)[0].equals("success"))
	{
		ControllerUtil.setPageSuccessMessage(request,
				"Service UOM Map Modified Successfully");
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
* Method Name:			execute
* Date of Creation:		09-MAY-2012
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
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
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
* Method Name:			showForAdd
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
* Outputs:				java.lang.String
* Purpose:				Show records in add page in this session by this User
*
********************************************************************/
private String showForAdd(HttpServletRequest request,
		HttpServletResponse response) throws Exception {

	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
	Object[] user = { 
			sesInfo.getUserInfo().getUser_id(),
			sesInfo.getUserInfo().getLastLoginDate() };
	

	@SuppressWarnings("rawtypes")
	ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
	
	if (ret != null)
		ControllerUtil.setShowPageGridData(request,null,ret,ServiceUomMapEBean.class.getName());
	
	return "add"; // Forward name
}

/*********************************************************************
 * 
 * Method Name: 			lookupService
 * Date of Creation:        09-MAY-2012 
 * Author Name: 			Data Core India Pvt. Ltd. 
 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
 * Outputs: 				java.lang.String  
 * Purpose:				 	Generate LOV for Service.
 * 
 ********************************************************************/

public String lookupService(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {

	@SuppressWarnings("unused")
	String paramLists = (String) request.getParameter("paramLists");
	// this paramLists contains the comma seperated paramLists value

	@SuppressWarnings("rawtypes")
	ArrayList ret = (ArrayList) objLocalRemote.getAllActiveServiceType();
	if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret,
					ServiceTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
	return "lookup"; // Forward name NOTE : you must return that string
}

/*********************************************************************
 * 
 * Method Name: 			lookupUOM
 * Date of Creation:        11-MAY-2012 
 * Author Name: 			Data Core India Pvt. Ltd. 
 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
 * Outputs: 				java.lang.String  
 * Purpose:				 	Generate LOV for UOM.
 * 
 ********************************************************************/


public String lookupUOM(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {

	@SuppressWarnings("unused")
	String paramLists = (String) request.getParameter("paramLists");
	ArrayList ret = (ArrayList) objLocalRemote.getAllUMOList();
	ArrayList<UOMEBean> uomList=new ArrayList<UOMEBean>();
	ArrayList<UOMEBean> tempUOMList=new ArrayList<UOMEBean>();
	for(Object obj:ret)
	{
		uomList.add((UOMEBean)obj);	
		
	}
	//**********List of UOM which are already mapped******************
	//**********here paramLists containing the service_cd*************
	ArrayList mapedUomList = (ArrayList) objLocalRemote.getAllUMOListByServiceCd((String) request.getParameter("paramLists"));
		for(Object obj:mapedUomList)
		{
			ServiceUomMapEBean sue=(ServiceUomMapEBean)obj;
			for(UOMEBean bean:uomList)
			{
				if(sue.getUom_cd().equals(bean.getUom_cd()))
				{
					tempUOMList.add(bean);
				
				}
				
			}
		
		
	}
	//**********remove mapped UOM from actual UOM list********************
		for(UOMEBean sue:tempUOMList)
		{
			uomList.remove(sue);
			
		}
	
	if (uomList != null)
		try {
			ControllerUtil.setLookupResult(request, response, uomList,
					UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
	return "lookup"; // Forward name NOTE : you must return that string
}


/*********************************************************************
*
* Method Name:			validateAddEdit
* Date of Creation:		09-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
* Outputs:				Object
* Purpose:				Validate the Add/Edit Page of ServiceUomMap.  
*
********************************************************************/

private Object validateAddEdit(HttpServletRequest request,
		HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg=null;
		if (actn != null)
		{
			bean = ((ServiceUomMapAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Service' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getService_type_cd(),"Service Type","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.service_type_cd",chkFldErrMsg);
			found = true;
			}
			/* 'Service' Field validation Ends */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUom_cd(),"UOM","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.uom_cd",chkFldErrMsg);
			found = true;
			}
			/* 'UMO' Field validation Ends */
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Master.Service UOM Map.Add");	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Vessel.Master.Service UOM Map.Edit");	
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	
}

public ArrayList<CntCombo> getActualFlag() {
	return actualFlag;
}

public void setActualFlag(ArrayList<CntCombo> actualFlag) {
	this.actualFlag = actualFlag;
}


}

