/*********************************************************************
*
* File  Name:				NoticeToVacateBerthAction.java 
* Date of Creation:		    29-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Notice To Vacate Berth Page's request 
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

package controller.vessel.transaction.noticeToVacateBerth;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.berthPilotageMovementMod.BerthPilotageMovementModPOJO;
import model.vessel.transaction.noticeToVacateBerth.INoticeToVacateBerthSBeanGeneric;
import model.vessel.transaction.noticeToVacateBerth.NoticeToVacateBerthEBean;
import model.vessel.transaction.noticeToVacateBerth.NoticeToVacateBerthPojo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class NoticeToVacateBerthAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	INoticeToVacateBerthSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private NoticeToVacateBerthEBean bean;
	
	public NoticeToVacateBerthAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		29-JUN-2012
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
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.INoticeToVacateBerthSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private INoticeToVacateBerthSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("NoticeToVacateBerthSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (INoticeToVacateBerthSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		
		NoticeToVacateBerthEBean noticeToVacateBerthEBean = new NoticeToVacateBerthEBean();
		
		noticeToVacateBerthEBean.setNotice_issued_dt(new Date());
				
		if (actn != null) {
			((NoticeToVacateBerthAction) actn).setBean(noticeToVacateBerthEBean);
		}
		
		ControllerUtil.setPageName(request, "Vessel.Transaction.Notice To Vacate Berth.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((NoticeToVacateBerthAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		
		/* Set the Selected Zone ID - End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Notice To Vacate Berth Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((NoticeToVacateBerthAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Vessel.Transaction.Notice To Vacate Berth.Add");		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,NoticeToVacateBerthEBean.class.getName());
//		}

		
		ControllerUtil.setPageName(request, "Vessel.Transaction.Notice To Vacate Berth.Show");

		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		NoticeToVacateBerthEBean ret = (NoticeToVacateBerthEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((NoticeToVacateBerthAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, "Vessel.Transaction.Notice To Vacate Berth.Edit");		
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		29-JUN-2012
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
			bean = ((NoticeToVacateBerthAction) actn).getBean();
		}
		
		NoticeToVacateBerthEBean oldBean = (NoticeToVacateBerthEBean) objLocalRemote.getByPK(bean.getNotice_vb_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Notice To Vacate Berth Modified Successfully");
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
	* Date of Creation:		03-JUL-2012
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
	* Date of Creation:		03-JUL-2012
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
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public NoticeToVacateBerthEBean getBean() {
		return bean;
	}

	public void setBean(NoticeToVacateBerthEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	*
	* Method Name:			lookupVesselInfo
	* Date of Creation:		02-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Vessel Info lookup table.
	*
	********************************************************************/
	
	@SuppressWarnings( "unchecked" )
	public String lookupVesselInfo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HANDLING PAGINATION- Added on 24-04-2015 @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//
		  String[] retn =(String[])ControllerUtil.lookupPaginationParam( request,  response, actn);
		  String index =retn[0];	
		  String searchfld=retn[1];	
		  String searchVal=retn[2];
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HANDLING PAGINATION @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	
	
		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateVesselInfoLookup(null); //Priyanka commented as per instruction of suvashish da @ 03.04.2013//
//		Priyanka added as per instruction of suvashish da @ 03.04.2013//
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		Object param[] ={zoneId,index,searchfld,searchVal};
		
		ArrayList<NoticeToVacateBerthPojo> ret = (ArrayList<NoticeToVacateBerthPojo>) objLocalRemote.populateVesselInfoLookup(param);
		
		if (ret != null)
			try {
				//ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
				ControllerUtil.setLookupResult(request, response, ret, NoticeToVacateBerthPojo.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page Notice To Vacate Berth.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((NoticeToVacateBerthAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Vessel No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}			
			/* 'Vessel No' Field validation Ends */	
						
			/* 'Notice Issued Date' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNotice_issued_dt(),"Notice Issued Date","MD", null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.notice_issued_dt_s",chkFldErrMsg);
				found = true;
			}
			else
			{
				if(pageName.equals("edit"))
				{
					
					String finYrStart = bean.getNotice_vb_id().substring(4, 6);
					String finYrEnd = bean.getNotice_vb_id().substring(7, 9);
					
					String finYrStDt_s = "01-04-20" + finYrStart;
					String finYrEndDt_s = "31-03-20" + finYrEnd;
					
					Date finYrStDt = ModelUtil.stringToDateYYYY(finYrStDt_s);
					Date finYrEndDt = ModelUtil.stringToDateYYYY(finYrEndDt_s);
					
					if(bean.getNotice_issued_dt().before(finYrStDt) || bean.getNotice_issued_dt().after(finYrEndDt))
					{
						addFieldError("bean.notice_issued_dt_s","Notice Issued Date must be in between 01-04-20" + finYrStart + " and 31-03-20" + finYrEnd);
						found = true;
					}
				}
			}
			/* 'Notice Issued Date' Field validation Ends */
			
//			/* 'Additional Charges Starting Date' Field validation Starts */
//			if (bean.getAdd_charg_st_dt_s() == null || bean.getAdd_charg_st_dt_s().length() <= 0) {
//				addFieldError("bean.add_charg_st_dt_s","Additional Charges Starting Date is required.");
//				found = true;
//			}
//			/* 'Additional Charges Starting Date' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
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
				ControllerUtil.setPageName(request, "Vessel.Transaction.Notice To Vacate Berth.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Vessel.Transaction.Notice To Vacate Berth.Edit");		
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
	* Method Name:			showForAdd
	* Date of Creation:		03-JUL-2012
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
				sesInfo.getUserInfo().getLastLoginDate(),
				sesInfo.getUserInfo().getSelectedZoneID() //Priyanka added as per instruction of suvashish da @ 03.04.2013//
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,NoticeToVacateBerthEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		09-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo = (request.getParameter("vessel_no_rs") == null)?"" : request.getParameter("vessel_no_rs");
		String vesselName = (request.getParameter("vesselName_rs") == null)?"" : request.getParameter("vesselName_rs");
		String calinvVCN = (request.getParameter("calinv_vcn_rs") == null)?"" : request.getParameter("calinv_vcn_rs");
		String agentName = (request.getParameter("agentName_rs") == null)?"" : request.getParameter("agentName_rs");
		String currentLocation = (request.getParameter("currentLocation_rs") == null)?"" : request.getParameter("currentLocation_rs");
		String noticeIssuedDt_s = (request.getParameter("notice_issued_dt_s_rs") == null)?"" : request.getParameter("notice_issued_dt_s_rs");
		String additionalChargeStartDt_s = (request.getParameter("add_charg_st_dt_s_rs") == null)?"" : request.getParameter("add_charg_st_dt_s_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				vesselNo,
				vesselName,
				calinvVCN,
				agentName,
				currentLocation,
				noticeIssuedDt_s,
				additionalChargeStartDt_s,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,NoticeToVacateBerthEBean.class.getName());
		}

		ControllerUtil.setPageName(request, "Vessel.Transaction.Notice To Vacate Berth.Show");	
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
		
		NoticeToVacateBerthEBean noticeToVacateBerthEBean = (NoticeToVacateBerthEBean) objLocalRemote.getByPK(strPK);
		
		noticeToVacateBerthEBean.setDel_flag("Y"); /* Make Logical Delete as Hard Delete as instructed by Suvasis Da. */
		
		Object ret = objLocalRemote.edit(noticeToVacateBerthEBean);
			
		if (((String[])ret)[0].equals("success"))
		{				
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Notice To Vacate Berth Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Notice To Vacate Berth");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		return "show";
	}
}
