/*********************************************************************
*
* File  Name:				WagonTypeAction.java
* Date of Creation:		    12-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Owing Railway Master's request 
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


package controller.railwayOperation.master.wagonType;


import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.master.wagonGroup.WagonGroupEBean;
import model.railwayOperation.master.wagonType.IWagonTypeSBeanGeneric;
import model.railwayOperation.master.wagonType.WagonTypeEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class WagonTypeAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;

	IWagonTypeSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	
	private WagonTypeEBean bean;
	
	public WagonTypeAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));	
		delFlagDesc.add(new CntCombo("Y", "No"));
		
		return null;
	}
	
		
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IWagonTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IWagonTypeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WagonTypeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWagonTypeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Railway Operation.Master.Wagon Type.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((WagonTypeAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Wagon Type Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((WagonTypeAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Railway Operation.Master.Wagon Type.Add");		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
			ControllerUtil.setShowPageGridData(request,null,ret,WagonTypeEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, "Railway Operation.Master.Wagon Type.Show");		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		12-JUL-2012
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
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,WagonTypeEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		WagonTypeEBean ret = (WagonTypeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((WagonTypeAction) actn).setBean(ret);			
		}
		
		ControllerUtil.setPageName(request, "Railway Operation.Master.Wagon Type.Edit");		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		12-JUL-2012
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
			bean = ((WagonTypeAction) actn).getBean();
		}
		
		WagonTypeEBean oldBean = (WagonTypeEBean) objLocalRemote.getByPK(bean.getWagon_type_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Wagon Type Modified Successfully");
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
	* Date of Creation:		12-JUL-2012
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
	* Date of Creation:		12-JUL-2012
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
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Wagon Type.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;	
		boolean wrongFormat =false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((WagonTypeAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Wagon Type Code' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getWagon_type_cd(),"Wagon Type Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.wagon_type_cd",chkFldErrMsg);
				found = true;
			}
			else
			{	
				Boolean result =  objLocalRemote.duplicatePK(bean); 
				if(result == true)
				{
					addFieldError("bean.wagon_type_cd","Wagon Type Code already exists");
					found = true;
				}
			}
			/* 'Wagon Type Code' Field validation Ends */
			
			/* 'Wagon Type Description' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getWagon_type_desc(),"Wagon Type Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.wagon_type_desc",chkFldErrMsg);
				found = true;
			}
			else
			{	
				Boolean result =  objLocalRemote.checkDupWagonTypeDesc(bean); 
				if(result == true)
				{
					addFieldError("bean.wagon_type_desc","Wagon Type Description already exists");
					found = true;
				}
			
			
			else if(bean.getWagon_type_desc() != null && bean.getWagon_type_desc().trim().length() != 0 && !bean.getWagon_type_desc().equals("") ){
				try
				{
					int size = bean.getWagon_type_desc().length();
					for(int i=0;i<size;i++)
					{
						if(((int)(bean.getWagon_type_desc().charAt(i))>32 && (int)(bean.getWagon_type_desc().charAt(i))<=47) || ((int)(bean.getWagon_type_desc().charAt(i))>=58 && (int)(bean.getWagon_type_desc().charAt(i))<=64 )||((int)(bean.getWagon_type_desc().charAt(i))>=91 && (int)(bean.getWagon_type_desc().charAt(i))<=96)||((int)(bean.getWagon_type_desc().charAt(i))>=123 && (int)(bean.getWagon_type_desc().charAt(i))<=126))
						{
							wrongFormat = true;
						}
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
//				if(wrongFormat)
//				{
//					ControllerUtil.setActiveTag(request, "1");
//					addFieldError("bean.wagon_type_desc","Wagon Type Description should not be alpha-numeric.");
//					found = true;
//				}
				
			}
			}// End of Else Block.
			/* 'Wagon Type Description' Field validation Ends */
			
			/* 'Wagon Group' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getWagon_group(),"Wagon Group","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.wagon_group",chkFldErrMsg);
				found = true;
			}
			//COMMENTED BY PRIYANKA STARTS://
//			else if(bean.getWagon_group() != null && bean.getWagon_group().trim().length() != 0 && !bean.getWagon_group().equals("") ){
//				try
//				{
//					int size = bean.getWagon_group().length();
//					for(int i=0;i<size;i++)
//					{
//						if(((int)(bean.getWagon_group().charAt(i))>=32 && (int)(bean.getWagon_group().charAt(i))<=47) || ((int)(bean.getWagon_group().charAt(i))>=58 && (int)(bean.getWagon_group().charAt(i))<=64 )||((int)(bean.getWagon_group().charAt(i))>=91 && (int)(bean.getWagon_group().charAt(i))<=96)||((int)(bean.getWagon_group().charAt(i))>=123 && (int)(bean.getWagon_group().charAt(i))<=126))
//						{
//							wrongFormat = true;
//						}
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(wrongFormat)
//				{
//					ControllerUtil.setActiveTag(request, "1");
//					addFieldError("bean.wagon_group","Wagon Group should not be alpha-numeric.");
//					found = true;
//				}
//				
//			}// End of If Block.
			//COMMENTED BY PRIYANKA ENDS://
			/* 'Wagon Group' Field validation Ends */
			
			/* 'Number of Wheels' Field validation Starts */

			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_wheel(),"No.of Wheel","MPI#1");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.no_of_wheel",chkFldErrMsg);
				found = true;
			}
			/* 'Number of Wheels' Field validation Ends */
			
			/* 'Chargeable Weight' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getChargeable_wt(),"chargeable_wt","PF#15,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.chargeable_wt",chkFldErrMsg);
				found = true;
			}
		}
		
		/* 'Chargeable Weight' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getChargeable_wt(),"chargeable_wt","PF#15,3");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.chargeable_wt",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
				ControllerUtil.setPageName(request, "Railway Operation.Master.Wagon Type.Edit");		
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	
	}
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;	
		boolean wrongFormat =false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((WagonTypeAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
//			/* 'Wagon Type Code' Field validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getWagon_type_cd(),"wagon_type_cd","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.wagon_type_cd",chkFldErrMsg);
//				found = true;
//			}
//			/* 'Wagon Type Code' Field validation Ends */
			
			/* 'Wagon Type Description' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getWagon_type_desc(),"Wagon Type Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.wagon_type_desc",chkFldErrMsg);
				found = true;
			}
			
			
			else if(bean.getWagon_type_desc() != null && bean.getWagon_type_desc().trim().length() != 0 && !bean.getWagon_type_desc().equals("") ){
				try
				{
					int size = bean.getWagon_type_desc().length();
					for(int i=0;i<size;i++)
					{
						if(((int)(bean.getWagon_type_desc().charAt(i))>=32 && (int)(bean.getWagon_type_desc().charAt(i))<=47) || ((int)(bean.getWagon_type_desc().charAt(i))>=58 && (int)(bean.getWagon_type_desc().charAt(i))<=64 )||((int)(bean.getWagon_type_desc().charAt(i))>=91 && (int)(bean.getWagon_type_desc().charAt(i))<=96)||((int)(bean.getWagon_type_desc().charAt(i))>=123 && (int)(bean.getWagon_type_desc().charAt(i))<=126))
						{
							wrongFormat = true;
						}
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
//				if(wrongFormat)
//				{
//					ControllerUtil.setActiveTag(request, "1");
//					addFieldError("bean.wagon_type_desc","Wagon Type Description should not be alpha-numeric.");
//					found = true;
//				}
//				
			}
			}// End of Else Block.
			/* 'Wagon Type Description' Field validation Ends */
			
			/* 'Wagon Group' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getWagon_group(),"Wagon Group","M");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.wagon_group",chkFldErrMsg);
			found = true;
		}
		//COMMENTED BY PRIYANKA STARTS://
//			else if(bean.getWagon_group() != null && bean.getWagon_group().trim().length() != 0 && !bean.getWagon_group().equals("") ){
//				try
//				{
//					int size = bean.getWagon_group().length();
//					for(int i=0;i<size;i++)
//					{
//						if(((int)(bean.getWagon_group().charAt(i))>=32 && (int)(bean.getWagon_group().charAt(i))<=47) || ((int)(bean.getWagon_group().charAt(i))>=58 && (int)(bean.getWagon_group().charAt(i))<=64 )||((int)(bean.getWagon_group().charAt(i))>=91 && (int)(bean.getWagon_group().charAt(i))<=96)||((int)(bean.getWagon_group().charAt(i))>=123 && (int)(bean.getWagon_group().charAt(i))<=126))
//						{
//							wrongFormat = true;
//						}
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(wrongFormat)
//				{
//					ControllerUtil.setActiveTag(request, "1");
//					addFieldError("bean.wagon_group","Wagon Group should not be alpha-numeric.");
//					found = true;
//				}
//				
//			}// End of If Block.
		//COMMENTED BY PRIYANKA ENDS://	
			/* 'Wagon Group' Field validation Ends */
			
			/* 'Number of Wheels' Field validation Starts */

			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_wheel(),"Number of Wheels","MPI#1");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.no_of_wheel",chkFldErrMsg);
				found = true;
			}
			/* 'Number of Wheels' Field validation Ends */
					
		
		/* 'Chargeable Weight' Field validation Starts */
		chkFldErrMsg = ValidateUtil.chkFld(bean.getChargeable_wt(),"Chargeable Weight","PF#15,3");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.chargeable_wt",chkFldErrMsg);
			found = true;
		}
		/* 'Chargeable Weight' Field validation Ends */
		
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
				ControllerUtil.setPageName(request, "Railway Operation.Master.Wagon Type.Edit");		
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	
	}
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public WagonTypeEBean getBean() {
		return bean;
	}

	public void setBean(WagonTypeEBean bean) {
		this.bean = bean;
	}
	// Priyanka starts:for wagon group
	/*********************************************************************
	*
	* Method Name:			lookUpWagonGroup
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpWagonGroup(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpWagonGroup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WagonGroupEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

}
//Priyanka end:for wagon group
