/*********************************************************************
*
* File  Name:				ChangeETAAction.java
* Date of Creation:		    16-JUNE-2012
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

package controller.vessel.transaction.lighterageOperation;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsDtlEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsHdrEBean;
import model.vessel.transaction.lighterageOperation.ILighterageOperationSBeanGeneric;
import model.vessel.transaction.lighterageOperation.LighterageOperationDetailEBean;
import model.vessel.transaction.lighterageOperation.LighterageOperationHeaderEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlOfDtlEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;
import controller.vessel.transaction.changeETA.ChangeETAAction;
import controller.vessel.transaction.preBerthingDetention.PreBerthingDetentionAction;

public class LighterageOperationAction extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Vessel.Transaction.Lighterage Operation.Add";
	private static final String EDIT_PAGE_NAME ="Vessel.Transaction.Lighterage Operation.Edit";	
	private static final String SHOW_PAGE_NAME ="Vessel.Transaction.Lighterage Operation.Show";
	private static final String VIEW_PAGE_NAME ="Vessel.Transaction.Lighterage Operation.View";
	
	
	
	ILighterageOperationSBeanGeneric objLocalRemote = null;
	
	
	private String sysDate = ModelUtil.dateTimeToString(new Date());	
	private LighterageOperationHeaderEBean hbean;
	private LighterageOperationDetailEBean dbean;
	
	
	
	
	// Default Constructor
	public LighterageOperationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILighterageOperationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LighterageOperationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILighterageOperationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		16-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		16-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request,SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			showGrid
	* Date of Creation:		16-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in grid of show page
	*
	********************************************************************/	
	
	public String showGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		return "edit";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		ControllerUtil.multiEntryClean(request);
		return "add";
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		16-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null) {
			hbean = ((LighterageOperationAction) actn).getHbean();
			
		}
		
		
		@SuppressWarnings("rawtypes")
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll("LighterageOperationGrid",request);
		
		hbean.setLighterageOperationDetailEBean(detailGridRecords);
		
		ControllerUtil.setAuditInfo(request, hbean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		hbean.setZone_id(zoneID);
		
		
		
		Object ret=objLocalRemote.add(hbean);
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Lighterage Operation Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return show(request,response,actn);
		}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry=strPKs.split(",");
		ControllerUtil.multiEntryClean(request);
		
		LighterageOperationHeaderEBean ret=(LighterageOperationHeaderEBean) objLocalRemote.getHeaderByPk(pkValArry[0]);
		@SuppressWarnings("rawtypes")
		ArrayList detentionDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getLighterageOperationDetailEBean().toArray(), LighterageOperationDetailEBean.class.getName());
		
		
		((LighterageOperationAction) actn).setDbean(null);	
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"LighterageOperationGrid",detentionDtlList,LighterageOperationDetailEBean.class.getName());
			((LighterageOperationAction) actn).setHbean(ret);	
		}
		
		ControllerUtil.multiEntryArrangeAll("LighterageOperationGrid", request, detentionDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");
		
		}
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null) {
			hbean = ((LighterageOperationAction) actn).getHbean();
			
		}
		
		
		@SuppressWarnings("rawtypes")
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll("LighterageOperationGrid",request);
		
		
		hbean.setLighterageOperationDetailEBean(detailGridRecords);
		ControllerUtil.setAuditInfo(request, hbean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		hbean.setZone_id(zoneID);

		Object ret=objLocalRemote.edit(hbean);
		
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"LighterageOperation Modified Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return show(request,response,actn);
	}
		
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			getAllActiveVesselNumber
	* Date of Creation:		16-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Vessel Number.
	*
	********************************************************************/	
	
	
	
	
	public String getAllActiveVesselNumber(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception 
	{
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HANDLING PAGINATION @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//
		  String[] retn =(String[])ControllerUtil.lookupPaginationParam( request,  response, actn);
		  String index =retn[0];	
		  String searchfld=retn[1];	
		  String searchVal=retn[2];
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HANDLING PAGINATION @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	
		  
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneid=sesInfo.getUserInfo().getSelectedZoneID();
		
		Object param[] ={zoneid,index,searchfld,searchVal};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllActiveVesselNumber(param);
		

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	public String getAllActiveBargeNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllActiveBargeNumber(zoneID);
		

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	public String lookupCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupCargo();
		

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CargoEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		16-JUNE-2012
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
		
		 /************** Add Page **************/ 
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForLighterageOperationDtlOnAddPage")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		
		 /************** Edit Page **************/ 
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForLighterageOperationDtlOnEditPage")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		 /************** Edit Page **************/ 
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateSave(request, response, actn, "add");
		}
		 /************** Edit Page **************/ 
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateSave(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		16-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	private Object validateAddEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		String chkFldErrMsg=null;
		if (actn != null)
		{
			
			
			hbean = ((LighterageOperationAction) actn).getHbean();
			dbean= ((LighterageOperationAction) actn).getDbean();
		}
		if (hbean != null) {
			if (hbean.getVessel_no() == null || hbean.getVessel_no().length() <= 0) {
				addFieldError("hbean.vessel_no","Vessel Number is required.");
				found = true;
			}
			 
			 
			 if (hbean.getCommence_dt() != null && hbean.getCompletion_dt() != null) {
				 
				 if(hbean.getCompletion_dt().before(hbean.getCommence_dt()))
				 {
					addFieldError("hbean.completion_dt_s","Completion Time  should not be before the Commenced Time.");
					found = true;
				 }
				}
			
									
		}
		
		
	
		
		
		if (dbean != null) {
			if (dbean.getOperation_date_s() == null ||dbean.getOperation_date_s().length() <= 0) {
				addFieldError("dbean.operation_date_s","Operation is required.");
				found = true;
			}
			if (dbean.getBarge_vessel_no() == null ||dbean.getBarge_vessel_no().length() <= 0) {
				addFieldError("dbean.barge_vessel_no","Barge Number is required.");
				found = true;
			}
			
			if (dbean.getCargo_cd() == null ||dbean.getCargo_cd().length() <= 0) {
				addFieldError("dbean.cargo_cd","Cargo is required.");
				found = true;
			}
			if (dbean.getCargo_tonnage() == null ||dbean.getCargo_tonnage().length() <= 0) {
				addFieldError("dbean.cargo_tonnage","Tonnage is required.");
				found = true;
			}else
			{
				
				
				chkFldErrMsg = ValidateUtil.chkFld(dbean.getCargo_tonnage(),"Tonnage","MPF#10,3");
				if (chkFldErrMsg != null) {
					addFieldError("dbean.cargo_tonnage",chkFldErrMsg);
					found = true;
				}
				
				
			}
			
			 
									
		}
		
		if (found)
		{	
		
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	private Object validateSave(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		if (actn != null)
		{
			
			
			hbean = ((LighterageOperationAction) actn).getHbean();
			dbean= ((LighterageOperationAction) actn).getDbean();
		}
		
		if (hbean != null) {
			if (hbean.getVessel_no() == null || hbean.getVessel_no().length() <= 0) {
				addFieldError("hbean.vessel_no","Vessel Number is required.");
				found = true;
			}
			 
			else
			if(hbean.getVessel_no()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList detDtlList = ControllerUtil.multiEntryCollectAll("LighterageOperationGrid",request);
					
					if(detDtlList.size() <= 0)
					{
						
						   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Lighterage Operation Detail");
						   found = true;
						}
					}
				catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} 
			 			
									
		}
		
		
	
		if (found)
		{	
		
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	
	public String getSysDate() {
		return sysDate;
	}
	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		13-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/


	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String vessel_no= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
		String vessel_name =ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
		String agent =ControllerUtil.getFieldValueFrmFilteredSearch("agent",request);
		String grt =ControllerUtil.getFieldValueFrmFilteredSearch("grt",request);
		String anchorage_date_s =ControllerUtil.getFieldValueFrmFilteredSearch("anchorage_date_s",request);

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vessel_no,vessel_name,agent,grt,anchorage_date_s,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret =(ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LighterageOperationHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	public LighterageOperationHeaderEBean getHbean() {
		return hbean;
	}
	public void setHbean(LighterageOperationHeaderEBean hbean) {
		this.hbean = hbean;
	}
	public LighterageOperationDetailEBean getDbean() {
		return dbean;
	}
	public void setDbean(LighterageOperationDetailEBean dbean) {
		this.dbean = dbean;
	}
	
	
	public String okClickForLighterageOperationDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request,ADD_PAGE_NAME);
		dbean = ((LighterageOperationAction) actn).getDbean();
		ControllerUtil.multiEntryAddEdit(actn,dbean,"LighterageOperationGrid",request,LighterageOperationDetailEBean.class.getName(),null,null,null);
	
		if (actn != null)
		{
					((LighterageOperationAction) actn).setDbean(null);
					((LighterageOperationAction) actn).setHbean(((LighterageOperationAction) actn).getHbean());
					
					String gridIds[]={"LighterageOperationGrid"};
					String ebeanClassName[]={LighterageOperationDetailEBean.class.getName()};
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.

	}
	
	
	
	
	
	public String okClickForLighterageOperationDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
		hbean=((LighterageOperationAction) actn).getHbean();
		dbean = ((LighterageOperationAction) actn).getDbean();
		if(dbean.getVessel_no()==null||dbean.getVessel_no().length()<=0)
		{
			
			dbean.setVessel_no(hbean.getVessel_no());
			//dbean.setSl_no(String.valueOf(objLocalRemote.getMaxSerialNoByVesselNumber(hbean.getVessel_no())));
		}
	
		ControllerUtil.multiEntryAddEdit(actn,dbean,"LighterageOperationGrid",request,LighterageOperationDetailEBean.class.getName(),null,null,null);
		
		((LighterageOperationAction) actn).setDbean(null);
		return ControllerUtil.multiEntryGetForward(request);//M.E.
		
		
		

	}

	public String onGridDeleteLighterageOperationAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, LighterageOperationDetailEBean.class, "LighterageOperationGrid", "dbean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "LighterageOperationDetailEBean";
			if(pkValArry.length>3)//when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
			
			else//when data is not saved in the DB
			{
				
				ret = null;
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Lighterage Operation Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
			
		
			
			String otherGrid[]={"LighterageOperationGrid"};
			String otherEbean[]={
					LighterageOperationDetailEBean.class.getName()};
			
			ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
				
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Lighterage Operation Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		((LighterageOperationAction) actn).setDbean(null);
		//ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	@SuppressWarnings("unchecked")
	public String onGridDeleteLighterageOperationEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntryDelete(actn, LighterageOperationDetailEBean.class, "LighterageOperationGrid", "hbean", request);
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry =strPKs.split(",");
		Object ret = null;
		
		
	
		
		if(pkValArry.length>1)
		{
						
			ret=objLocalRemote.deleteByPk(pkValArry[0],pkValArry[1]);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("LighterageOperation Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted LighterageOperation");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		String gridIds[]={"LighterageOperationGrid"};
		String ebeanClassName[]={LighterageOperationDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add")){
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
		
	}
	
	public String editRecordFromGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		//LighterageOperationDetailEBean ret = (LighterageOperationDetailEBean) objLocalRemote.getDetailByPk(pkValArry[0],pkValArry[1]);
		ControllerUtil.multiEntryGet(actn, ((LighterageOperationAction)actn).getDbean(), "LighterageOperationGrid", "hbean", "dbean", request);//AB:ME	
			
		//LighterageOperationHeaderEBean hdr=(LighterageOperationHeaderEBean) objLocalRemote.getHeaderByPk(pkValArry[0]);
		//((LighterageOperationAction) actn).setHbean(hdr);	
		//((LighterageOperationAction) actn).setDbean(ret);	
		String[] gridIds={"LighterageOperationGrid"};
		String[] ebeanClassName={LighterageOperationDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
		
		
	}
	
	public String editDetailGridDataBeforeSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			ControllerUtil.multiEntryGet(actn, ((LighterageOperationAction)actn).getDbean(), "LighterageOperationGrid", "hbean", "dbean", request);//AB:ME
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	
	}
	
}