/*********************************************************************
*
* File Name:				GeneralMasterAction.java 
* Date of Creation:		    17-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Daily Transaction Summary Page's request 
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

package controller.portOperation.master.generalMaster;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.generalMaster.GeneralMasterDtlEBean;
import model.portOperation.master.generalMaster.GeneralMasterHdrEBean;
import model.portOperation.master.generalMaster.IGeneralMasterSBeanGeneric;

import model.util.ModelUtil;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GeneralMasterAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	IGeneralMasterSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> delFlagDesc;
	
	GeneralMasterHdrEBean bean;
	GeneralMasterDtlEBean detailBean;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Master.General Master.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Master.General Master.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Master.General Master.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Master.General Master.View";
	
	public GeneralMasterHdrEBean getBean() {
		return bean;
	}

	public void setBean(GeneralMasterHdrEBean bean) {
		this.bean = bean;
	}

	public GeneralMasterDtlEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(GeneralMasterDtlEBean detailBean) {
		this.detailBean = detailBean;
	}

	public GeneralMasterAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
		
	/*Drop Down Getter Setters Start */
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	/*Drop Down Getter Setters End */
	
	/* ***************************************************************** *
	*																	 *
	* Method Name:			populateDropDown							 *
	* Date of Creation:		27-APR-2012									 *
	* Author Name:			Data Core India Pvt. Ltd.					 *
	* Inputs Params:		N/A											 *
	* Outputs:				java.lang.String							 *
	* Purpose:				Populates the drop down list				 *
	*																	 *
	* ***************************************************************** */
	
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
				
		return null;
	}
	
	/* *********************************************************************** *
	*																		   *
	* Method Name:			getSBean										   *
	* Date of Creation:		27-APR-2012										   *
	* Author Name:			Data Core India Pvt. Ltd.						   *
	* Inputs Params:		N/A												   *
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric   *
	* Purpose:				To get the instance of the session bean			   *
	*																		   *
	* ************************************************************************ */
	private IGeneralMasterSBeanGeneric getSBean() {
	Object obj = null;
		try {
		obj = ControllerUtil.getGenericSessionBean("GeneralMasterSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
	return (IGeneralMasterSBeanGeneric) obj;

	}
	
	/* ****************************************************************** *
	*																	  *
	* Method Name:			show										  *
	* Date of Creation:		27-APR-2012									  *
	* Author Name:			Data Core India Pvt. Ltd.					  *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,		  *
	* 						javax.servlet.http.HttpServletResponse,Object *
	* Outputs:				java.lang.String							  *	
	* Purpose:				Show records in show page					  *
	*																	  *
	* ******************************************************************* */
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
		
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		ArrayList ret = (ArrayList) objLocalRemote.show(param);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GeneralMasterHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(param);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,GeneralMasterAction.class.getName());
		
		return "add"; // Forward name
	}
	
	
	/* ********************************************************************* *
	*																		 *
	* Method Name:			add												 *
	* Date of Creation:		17-MAY-2012										 *
	* Author Name:			Data Core India Pvt. Ltd.						 *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,			 *
	* 						javax.servlet.http.HttpServletResponse,Object    *
	* Outputs:				java.lang.String								 *
	* Purpose:				To display the add page.						 *
	*																		 *
	* ********************************************************************** */
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/* ********************************************************************* *
	*																		 *
	* Method Name:			addSave											 *
	* Date of Creation:		17-MAY-2012										 *
	* Author Name:			Data Core India Pvt. Ltd.					  	 *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,			 *
	* 						javax.servlet.http.HttpServletResponse,Object	 *
	* Outputs:				Object											 *
	* Purpose:				To add a record in DataBase.					 *
	*																		 *
	* ********************************************************************** */
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		//System.out.println("++++++++++++++++++++++");
		if (actn != null) {
			bean = ((GeneralMasterAction) actn).getBean();
		}
		// General Master Detail
		
				@SuppressWarnings("rawtypes")
				ArrayList generalMasterDtlList = ControllerUtil.multiEntryCollectAll("generalMasterDtl_grid_id",request);// M.E. ************************
				bean.setGeneralMasterDtl(generalMasterDtlList);
//				/* Hard Code Start */
//				bean.setCreated_by("A0001");
//				bean.setCreated_on(new Date());
//				/* Hard Code End */
				 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				ControllerUtil.setAuditInfo(request, bean);
				
				String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
				
				
				/* Duplicate checking starts of Functional Keys in the table for Manual Entry */ 
				/*Object ret = null;
				String rtn = duplicateEntryCheck(bean);
				
				if(rtn.equalsIgnoreCase("Y")){
					ControllerUtil.setPageErrorMessage(request, "Berman Application Record is already Exist");
					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
					return ControllerUtil.multiEntrySetForward(request, "add");
				}
				else if(rtn.equalsIgnoreCase("N")){
					ret = objLocalRemote.add(bean);
				}*/
				/* Duplicate checking ends of Functional Keys in the table for Manual Entry*/ 
				
				Object ret = objLocalRemote.add(new Object[]{bean,zoneId});
				
				if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,
							"General Master Added Successfully");
				} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);	
					return "add";
				}
				
				ControllerUtil.multiEntryClean(request);
				((GeneralMasterAction) actn).setBean(null);
				
				ControllerUtil.setPageName(request,ADD_PAGE_NAME);
				return show( request, response, actn); // Forward name
	}
	
	/* ********************************************************************* *
	*																		 *
	* Method Name:			edit											 *
	* Date of Creation:		17-MAY-2012										 *
	* Author Name:			Data Core India Pvt. Ltd.						 *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,			 *
	* 						javax.servlet.http.HttpServletResponse,Object	 *
	* Outputs:				java.lang.String								 *
	* Purpose:				To display the edit page.						 *
	*																		 *
	* ********************************************************************* */
	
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
		
		GeneralMasterHdrEBean ret = (GeneralMasterHdrEBean) objLocalRemote.getByPK(new String[] {pkValArry[0]});
		//GeneralMasterHdrEBean ret = (GeneralMasterHdrEBean) objLocalRemote.getByPK(strPKs);
		
		/* Detail Part - Record Fetching Start. */
		ArrayList generalMasterDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getGeneralMasterDtl().toArray(), GeneralMasterDtlEBean.class.getName());
		
		ret.setGeneralMasterDtl(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"generalMasterDtl_grid_id",generalMasterDtlList,GeneralMasterDtlEBean.class.getName());
			((GeneralMasterAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("generalMasterDtl_grid_id", request, generalMasterDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/* ********************************************************************* *
	*																		 *
	* Method Name:			editSave										 *
	* Date of Creation:		17-MAY-2012										 *
	* Author Name:			Data Core India Pvt. Ltd.						 *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,			 *
	* 						javax.servlet.http.HttpServletResponse,Object	 *
	* Outputs:				Object											 *
	* Purpose:				To edit a record in DataBase.					 *
	*																		 *
	* ********************************************************************** */
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((GeneralMasterAction) actn).getBean();
		}
		String[] s = new String[] {bean.getTabtype()};
		//GeneralMasterHdrEBean oldBean = (GeneralMasterHdrEBean) objLocalRemote.getByPK(new String[] {bean.getTabtype()});
		GeneralMasterHdrEBean oldBean = (GeneralMasterHdrEBean) objLocalRemote.getByPK(new String[]{bean.getTabtype()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
 		 String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
 		 
 		 // General Master Detail
		
		@SuppressWarnings("rawtypes")
		ArrayList generalMasterDtlList = ControllerUtil.multiEntryCollectAll("generalMasterDtl_grid_id",request);// M.E. ************************
		bean.setGeneralMasterDtl(generalMasterDtlList);
		Object ret = objLocalRemote.edit(new Object[]{bean,zoneId});
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"General Master Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	/* ********************************************************************* *
	*																		 *
	* Method Name:			delete											 *
	* Date of Creation:		17-MAY-2012										 *
	* Author Name:			Data Core India Pvt. Ltd.						 *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,			 *
	* 						javax.servlet.http.HttpServletResponse,Object	 *
	* Outputs:				java.lang.String								 *
	* Purpose:				To delete data from database.					 *
	*																		 *
	* ********************************************************************** */	
	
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
		
		String[] pk = {pkValArry[0]};
		
/*		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("General Master Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("General Master");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}*/
		ret = objLocalRemote.delete(pk);
		if (((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("General Master Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			ArrayList al = new ArrayList();
			al.add("General Master");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		/*else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete General Master...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}*/
		return show(request,response,actn);
	}
	
	/* ******************************************************************* *
	*																	   *
	* Method Name:			execute										   *
	* Date of Creation:		17-MAY-2012									   *
	* Author Name:			Data Core India Pvt. Ltd.					   *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,		   *
	* 						javax.servlet.http.HttpServletResponse		   *
	* Outputs:				java.lang.String							   *
	* Purpose:				executes when no task is specified 			   *
	*																	   *
	* ******************************************************************** */
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/* ******************************************************************* *
	*																	   *
	* Method Name:			formValidate								   *
	* Date of Creation:		17-MAY-2012									   *
	* Author Name:			Data Core India Pvt. Ltd.					   *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,		   *
	* 					 	javax.servlet.http.HttpServletResponse,Object  *
	* Outputs:				Object										   *
	* Purpose:				To validate the input forms 				   *
	*																	   *
	* ******************************************************************** */
	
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
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForDailyTransactionSummaryDtlOnAddPage")) 
		{
			return validateGeneralMasterDtlForAddEdit(request, response, atn, "add");
		}
		/* ADD PAGE :: DETAIL VALIDATION ENDS */
		
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForDailyTransactionSummaryDtlOnEditPage"))
		{
			return validateGeneralMasterDtlForAddEdit(request, response, atn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		return null;
	}
	private String duplicateEntryCheck (String check) {
		
		if(check.equals(true))
			return "New";
		else
			return "Existing";
		
	}
	
	/* ***************************************************************************** *
	*																				 *
	* Method Name:			validateAddEdit											 *
	* Date of Creation:		17-MAY-2012												 *
	* Author Name:			Data Core India Pvt. Ltd.								 *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,					 *
	* 						javax.servlet.http.HttpServletResponse,Object,String	 *
	* Outputs:				Object													 *
	* Purpose:				Validate the Add Page of Daily Transaction Summary.  	 *
	*																				 *
	* ****************************************************************************** */

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange=false , nan=false;
		
		/* ************************************** *
		 * Mandatory & Duplicate Field Validation 
		 * Starts 
		 * ************************************** */
		/* 'TabType' Field validation Starts */
		if (bean.getTabtype() == null || bean.getTabtype().length() <= 0) {
			addFieldError("bean.tabtype","General Type is Required.");
			found = true;
		}
		
		Boolean isUnique=objLocalRemote.checkUnique(bean,pageName);
		if(isUnique){
			//addFieldError("bean.tabtype","Tab Type is Duplicated.");
			found = true;
			try {
				ControllerUtil.setPageErrorMessage(request, "General Master Type already exist");
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
			catch(Exception e) {}
			
			//return ControllerUtil.multiEntrySetForward(request, "add");
		}
		if (found)
		{	
			String[] gridIds={"generalMasterDtl_grid_id"};
			String[] ebeanClassName={GeneralMasterDtlEBean.class.getName()};
			try {
				//showForAdd(request, response);
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request,ADD_PAGE_NAME);		
			}
			else
			{
				ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
		/* ************************************** *
		 * Mandatory & Duplicate Field Validation
		 * Ends 
		 * ************************************** */
	}
	
	/* ***************************************************************************** *
	*																				 *
	* Method Name:			validateGeneralMasterDtlForAddEdit						 *
	* Date of Creation:		17-MAY-2012												 *
	* Author Name:			Data Core India Pvt. Ltd.								 *
	* Inputs Params:		javax.servlet.http.HttpServletRequest,					 *
	* 						javax.servlet.http.HttpServletResponse,Object,String	 *
	* Outputs:				Object													 *
	* Purpose:				Validate the Add Page of Daily Transaction Summary.  	 *
	*																				 *
	* ****************************************************************************** */

	private Object validateGeneralMasterDtlForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange=false , nan=false;
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForGeneralMasterDtlOnAddPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForGeneralMasterDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request,ADD_PAGE_NAME);
		String ret = onOkClickForGeneralMasterDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForGeneralMasterDtlOnEditPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Daily Transaction Summary Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForGeneralMasterDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
		String ret = onOkClickForGeneralMasterDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDailyTransactionSummaryDtl
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForDailyTransactionSummaryDtlOnAddPage() and onOkClickForDailyTransactionSummaryDtlOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForGeneralMasterDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((GeneralMasterAction) actn).getDetailBean();
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"generalMasterDtl_grid_id",request,
				GeneralMasterDtlEBean.class.getName(),null,null,null);// M.E.
		
		((GeneralMasterAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForGeneralMasterOnAddPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForGeneralMasterOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request,ADD_PAGE_NAME);
		
		return onGridClickForGeneralMaster(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForGeneralMasterOnEditPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForGeneralMasterOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
		
		return onGridClickForGeneralMaster(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForGeneralMaster
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForGeneralMaster(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((GeneralMasterAction)actn).getDetailBean(), "generalMasterDtl_grid_id", "bean", "detailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		/*String docNumber = ((GeneralMasterAction)actn).getDetailBean().getDlysum_document_number();
		String ammendmentNo = ((GeneralMasterAction)actn).getDetailBean().getDlysum_amendment_number();*/
		String tabType = ((GeneralMasterAction)actn).getDetailBean().getTabtype();
		
		
		String[] pkValArry = new String[1];
		pkValArry[0] = tabType;
		/*pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;*/
		//pkValArry[0] = tabType;
		//String pkValArry = new String();
		//pkValArry = tabType;
		
		//if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		if((tabType != null && tabType.length() > 0))
		{
			//DailyTransactionSummaryHdrEBean ret = (DailyTransactionSummaryHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			GeneralMasterHdrEBean ret = (GeneralMasterHdrEBean) objLocalRemote.getByPK(new String[]{pkValArry[0]});
			//GeneralMasterHdrEBean ret = (GeneralMasterHdrEBean) objLocalRemote.getByPK(bean.getTabtype());
			
			/* Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * */
			
			/*if(ret.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}*/
		}
		
		String[] gridIds={"generalMasterDtl_grid_id"};
		String[] ebeanClassName={GeneralMasterDtlEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForGeneralMaster
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Daily Transaction Summary Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForGeneralMaster(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, GeneralMasterDtlEBean.class, "generalMasterDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "GeneralMasterDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("General Master Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete General Master Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
}
