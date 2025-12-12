/*********************************************************************
*
* File  Name:				PlacementForLoadEmptyLoadingAction.java 
* Date of Creation:		    22-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Placement For Load Empty Loading Page's request 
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


package controller.railwayOperation.transaction.placementForLoadEmptyLoading;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.railwayOperation.master.line.LineEBean;
import model.railwayOperation.master.sideType.SideEBean;
import model.railwayOperation.transaction.placementForLoadEmptyLoading.IPlacementForLoadEmptyLoadingSBeanGeneric;
import model.railwayOperation.transaction.placementForLoadEmptyLoading.PlacementForLoadEmptyLoadingDtlEBean;
import model.railwayOperation.transaction.placementForLoadEmptyLoading.PlacementForLoadEmptyLoadingHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PlacementForLoadEmptyLoadingAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;

	IPlacementForLoadEmptyLoadingSBeanGeneric objLocalRemote = null;
	private PlacementForLoadEmptyLoadingHdrEBean bean;
	
	
	private static final String ADD_PAGE_NAME="Railway Operation.Transaction.Placement for Load-Empty-Load and Release.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Placement for Load-Empty-Load and Release.Edit";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Placement for Load-Empty-Load and Release.Show";
	
	private ArrayList<CntCombo> insideOutFlagDesc;
	private ArrayList<CntCombo> releaseFlagDesc;
	private ArrayList<CntCombo> manMecFlagDesc;
	private ArrayList<CntCombo> cargoContFlagDesc;
	private ArrayList<CntCombo> contSize1Desc;
	private ArrayList<CntCombo> contSize2Desc;
	
	///////////// Methods Starts //////////////
	
	public PlacementForLoadEmptyLoadingAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		insideOutFlagDesc = new ArrayList<CntCombo>();
		releaseFlagDesc = new ArrayList<CntCombo>();
		contSize1Desc = new ArrayList<CntCombo>();
		contSize2Desc = new ArrayList<CntCombo>();
		manMecFlagDesc = new ArrayList<CntCombo>();
		cargoContFlagDesc = new ArrayList<CntCombo>();
		
		insideOutFlagDesc = new ArrayList<CntCombo>();
		insideOutFlagDesc.add(new CntCombo("I", "Inside"));
		insideOutFlagDesc.add(new CntCombo("O", "Outside"));
		
		releaseFlagDesc = new ArrayList<CntCombo>();
		releaseFlagDesc.add(new CntCombo("L", "Yes"));
		releaseFlagDesc.add(new CntCombo("E", "No")); 
		
		contSize1Desc = new ArrayList<CntCombo>();
		contSize1Desc.add(new CntCombo("T", "TEU(20)"));
		contSize1Desc.add(new CntCombo("F","FEU(Greater Than 20)")); 
		
		contSize2Desc = new ArrayList<CntCombo>();
		contSize2Desc.add(new CntCombo("T", "TEU(20)"));
		contSize2Desc.add(new CntCombo("F","FEU(Greater Than 20)")); 
		
		manMecFlagDesc = new ArrayList<CntCombo>();
		manMecFlagDesc.add(new CntCombo("MAN", "Manual"));
		manMecFlagDesc.add(new CntCombo("MEC","Mechanical")); 
		
		cargoContFlagDesc = new ArrayList<CntCombo>();
		cargoContFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoContFlagDesc.add(new CntCombo("T","Container"));
		
		return null;

	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPlacementForLoadEmptyLoadingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PlacementForLoadEmptyLoadingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPlacementForLoadEmptyLoadingSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		22-AUG-2012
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
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddDetail")) 
		{
			return validateDetail(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditDetail")) 
		{
			return validateDetail(request, response, actn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateDetail
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			loadPlacementDtlBean = ((PlacementForLoadEmptyLoadingAction) actn).getLoadPlacementDtlBean();
		}
		if (bean != null) {
			
			 /***************************************
			 * Mandatory Field Validation Starts 
			 * ***************************************/

			 //'Wagon Number' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(loadPlacementDtlBean.getWagon_no(),"Wagon Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("loadPlacementDtlBean.wagon_no",chkFldErrMsg);
				found = true;
			}
			 //'Wagon Number' Field validation End
			
			//'Manual/Mechanical' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(loadPlacementDtlBean.getMan_mec_flag(),"Manual/Mechanical","M");
			if (chkFldErrMsg != null) {				
				addFieldError("loadPlacementDtlBean.man_mec_flag",chkFldErrMsg);
				found = true;
			}
			 //'Manual/Mechanical' Field validation End
			
			//'Placement Date' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(loadPlacementDtlBean.getPlace_date(),"Placement Date","MD",null,null); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("loadPlacementDtlBean.place_date_s",chkFldErrMsg);
					found = true;
					}
			 //'Placement Date' Field validation End
			
			//'Cargo/Container' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(loadPlacementDtlBean.getCargo_cont_flag(),"Cargo/Container","M");
			if (chkFldErrMsg != null) {				
				addFieldError("loadPlacementDtlBean.cargo_cont_flag",chkFldErrMsg);
				found = true;
			}
			 //'Cargo/Container' Field validation End
			
			//'UOM' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(loadPlacementDtlBean.getUom_cd(),"UOM","M");
			if (chkFldErrMsg != null) {				
				addFieldError("loadPlacementDtlBean.uom_cd",chkFldErrMsg);
				found = true;
			}
			 //'UOM' Field validation End
			
			//'Finish Work Date' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(loadPlacementDtlBean.getFinish_work_date(),"Finish Work Date","D$GUD",loadPlacementDtlBean.getCommence_work_date(),"Commence Work Date"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("loadPlacementDtlBean.finish_work_date_s",chkFldErrMsg);
					found = true;
					}
			 //'Finish Work' Field validation End
			
		}	
		ControllerUtil.setActiveTag(request, "1");
			
			if (found)
			{		
				String[] gridId={"LOAD_EMPTY_LOAD_GRID"}; 
//				String[] ebeanClassName={SideEBean.class.getName()}; //Priyanka Commented
				String[] ebeanClassName={PlacementForLoadEmptyLoadingDtlEBean.class.getName()}; //Priyanka Added
				
				try {
					ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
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
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

		private Object validateAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {

			boolean found = false;
			String chkFldErrMsg = null;
			if (actn != null)
			{
				bean = ((PlacementForLoadEmptyLoadingAction) actn).getBean();
			}
			if (bean != null) {
				
				 /***************************************
				 * Mandatory Field Validation Starts 
				 * ***************************************/

				 //'Rake Number' Field validation Starts 
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRake_no(),"Rake Number","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.wagon_no",chkFldErrMsg);
					found = true;
				}
				 //'Rake Number' Field validation End
				
				//'Side' Field validation Starts 
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSide_cd(),"Side","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.side_cd",chkFldErrMsg);
					found = true;
				}
				 //'Side' Field validation End
				
				//'Line' Field validation Starts 
				chkFldErrMsg = ValidateUtil.chkFld(bean.getLine_cd(),"Line","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.line_cd",chkFldErrMsg);
					found = true;
				}
				 //'Line' Field validation End
				
				
				/* ~~~~~~~~~~~~~~~~~~~~~
				 * Detail Validations :: 
				 * ~~~~~~~~~~~~~~~~~~~~~
				 * The following parts Validates that atleast one record exists for each detail,
				 * When the User Wants to Submit the record Permanently...
				 * ------------------------------------------------------------------------------*/
				if(bean.getRake_no()!= null)
				{				
					try {
						@SuppressWarnings("rawtypes")
						ArrayList detailList = ControllerUtil.multiEntryCollectAll("LOAD_EMPTY_LOAD_GRID",request);// M.E. ************************
						
						
						if(detailList.size() <= 0) /* Side Validations */
						{
							if(bean.getRake_no() == null || bean.getRake_no().length() <= 0)
							{
								ControllerUtil.setActiveTag(request, "0");
							}
							else
							{
							   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Detail ");
												
							   ControllerUtil.setActiveTag(request, "1");
							   found = true;
							}
						}
						
						
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				/* Detail Validations */
		             
				}	
			
					if (found)
					{		
						String[] gridId={"LOAD_EMPTY_LOAD_GRID"};
						String[] ebeanClassName={PlacementForLoadEmptyLoadingDtlEBean.class.getName()};
						
						try {
							ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}			
						if(pageName.equals("add"))
						{
						  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
						}
						else if(pageName.equals("edit"))
						{
						  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
						}
						return (Object) new Object[] {pageName,getFieldErrors() };
					} 
					else
					{
						return null;
					}
					
		}


	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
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
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


			if (actn != null) {
				bean = ((PlacementForLoadEmptyLoadingAction) actn).getBean();
			}
			ControllerUtil.setAuditInfo(request, bean);
			
			//Added for ZONE-Id
			 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			 bean.setZone_id(zoneID);
			 ///End
			 
			@SuppressWarnings("rawtypes")
			ArrayList<PlacementForLoadEmptyLoadingDtlEBean> loadEmList =ControllerUtil.multiEntryCollectAll("LOAD_EMPTY_LOAD_GRID",request);// M.E. ************************
			bean.setPlacementForLoadEmptyLoadingDtl(loadEmList);// M.E. ************************
			
			Object ret = objLocalRemote.add(bean);
			if (ret == null)
			{
				((PlacementForLoadEmptyLoadingAction) actn).setBean(null);
				ControllerUtil.setPageSuccessMessage(request,"Added Successfully ");
			}
			else
			{
				ControllerUtil.setPageErrorMessage(request, "Error");
			}
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return show(request,response,actn);
		
		}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings( "rawtypes")
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		

		PlacementForLoadEmptyLoadingHdrEBean ret = (PlacementForLoadEmptyLoadingHdrEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((PlacementForLoadEmptyLoadingAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tab
		ArrayList detail = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getPlacementForLoadEmptyLoadingDtl().toArray(), PlacementForLoadEmptyLoadingDtlEBean.class.getName());
		ret.setPlacementForLoadEmptyLoadingDtl(null);

		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "LOAD_EMPTY_LOAD_GRID",detail,PlacementForLoadEmptyLoadingDtlEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("LOAD_EMPTY_LOAD_GRID", request, detail,actn);
	
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ArrayList detail =ControllerUtil.multiEntryCollectAll("LOAD_EMPTY_LOAD_GRID",request);
		
		if (actn != null) {
			bean = ((PlacementForLoadEmptyLoadingAction) actn).getBean();
		}
		
		PlacementForLoadEmptyLoadingHdrEBean oldBean = (PlacementForLoadEmptyLoadingHdrEBean) objLocalRemote.getByPK(bean.getRake_no());
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		//Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		 
		bean.setPlacementForLoadEmptyLoadingDtl(detail);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Placement for Load-Empty-Load and Release Modified Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
	
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
				 
		String rakeNo= request.getParameter("rake_no_rs");
		String sideCd= request.getParameter("side_cd_rs");
		String lineCd= request.getParameter("line_cd_rs");
		
		
		//String totCargoQty= request.getParameter("total_cargo_qty_rs"); //Priyanka Commented
//		String uomCd= request.getParameter("uom_cd_rs");
		
		String totCargoQty= request.getParameter("total_cargo_qty_rs"); //Priyanka Added
		String uom= request.getParameter("uom_cd_rs"); //Priyanka Added
		
	
		if(rakeNo == null)
		{
			rakeNo = "";
		}
		if(sideCd == null)
		{
			sideCd = "";
		}
		if(lineCd == null)
		{
			lineCd = "";
		}
		// Priyanka Starts Comment //
		
//		if(totCargoQty == null)
//		{
//			totCargoQty = "";
//		}
		
//		if(uomCd == null)
//		{
//			uomCd = "";
//		}
		
		// Priyanka Ends Comment //
		
		//Priyanka Starts Modifications //
		
		if(uom == null)
		{
			uom = "";
		}
		if(totCargoQty == null)
			{
				totCargoQty = "";
			}
		
		//Priyanka Ends Modifications //
			
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				rakeNo,
				sideCd,
				lineCd,
				
//				totCargoQty, //Priyanka Commented
//				uomCd,
				
				uom, //Priyanka Added
				totCargoQty, //Priyanka Added
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PlacementForLoadEmptyLoadingHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String strPKs = (String) request.getParameter("pk");
		Object ret = objLocalRemote.delete(strPKs);
		if(ret==null){
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		loadPlacementDtlBean = ((PlacementForLoadEmptyLoadingAction) actn).getLoadPlacementDtlBean();
		
		String otherGrid[]={"LOAD_EMPTY_LOAD_GRID"};
		String otherEbean[]={PlacementForLoadEmptyLoadingDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,loadPlacementDtlBean,"LOAD_EMPTY_LOAD_GRID",request,
				PlacementForLoadEmptyLoadingDtlEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((PlacementForLoadEmptyLoadingAction) actn).setLoadPlacementDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForDetail(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDetail
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickDetail
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((PlacementForLoadEmptyLoadingAction)actn).getLoadPlacementDtlBean(), "LOAD_EMPTY_LOAD_GRID", "bean", "loadPlacementDtlBean", request);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		
		ControllerUtil.multiEntryDelete(actn, PlacementForLoadEmptyLoadingDtlEBean.class, "UNLOAD_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Record Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		return ControllerUtil.multiEntryGetForward(request);
		
		}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpRakeNo
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpRakeNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRakeNo(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, RakeGenerationHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSideCode
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpSideCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpSideCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, SideEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLineCode
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLineCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLineCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LineEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWagon
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpWagon(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpWagon(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WagonDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoCode
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists"); //Priyanka Added
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoCode(params);
		
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoCode(null); //Priyanka Commented
		
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOM
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOM(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOM(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	
	
//////////End of Methods ///////////////

	

	public PlacementForLoadEmptyLoadingHdrEBean getBean() {
		return bean;
	}
	public void setBean(PlacementForLoadEmptyLoadingHdrEBean bean) {
		this.bean = bean;
	}
	
	public ArrayList<CntCombo> getInsideOutFlagDesc() {
		return insideOutFlagDesc;
	}

	public void setInsideOutFlagDesc(ArrayList<CntCombo> insideOutFlagDesc) {
		this.insideOutFlagDesc = insideOutFlagDesc;
	}
	
	public ArrayList<CntCombo> getReleaseFlagDesc() {
		return releaseFlagDesc;
	}

	public void setReleaseFlagDesc(ArrayList<CntCombo> releaseFlagDesc) {
		this.releaseFlagDesc = releaseFlagDesc;
	}
	
	public ArrayList<CntCombo> getManMecFlagDesc() {
		return manMecFlagDesc;
	}

	public void setManMecFlagDesc(ArrayList<CntCombo> manMecFlagDesc) {
		this.manMecFlagDesc = manMecFlagDesc;
	}
	
	public ArrayList<CntCombo> getCargoContFlagDesc() {
		return cargoContFlagDesc;
	}

	public void setCargoContFlagDesc(ArrayList<CntCombo> cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}
	
	public ArrayList<CntCombo> getContSize1Desc() {
		return contSize1Desc;
	}

	public void setContSize1Desc(ArrayList<CntCombo> contSize1Desc) {
		this.contSize1Desc = contSize1Desc;
	}

	public ArrayList<CntCombo> getContSize2Desc() {
		return contSize2Desc;
	}

	public void setContSize2Desc(ArrayList<CntCombo> contSize2Desc) {
		this.contSize2Desc = contSize2Desc;
	}
	
	private PlacementForLoadEmptyLoadingDtlEBean loadPlacementDtlBean;
		
	public PlacementForLoadEmptyLoadingDtlEBean getLoadPlacementDtlBean() {
		return loadPlacementDtlBean;
	}

	public void setLoadPlacementDtlBean(
			PlacementForLoadEmptyLoadingDtlEBean loadPlacementDtlBean) {
		this.loadPlacementDtlBean = loadPlacementDtlBean;
	}

}