/*********************************************************************
*
* File  Name:				PlacementForUnloadingAction.java 
* Date of Creation:		    21-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Placement For Unloading Page's request 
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

package controller.railwayOperation.transaction.placementForUnloading;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.railwayOperation.master.line.LineEBean;
import model.railwayOperation.master.sideType.SideEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingDetailEBean;
import model.railwayOperation.transaction.placementForUnloading.IPlacementForUnloadingSBeanGeneric;
import model.railwayOperation.transaction.placementForUnloading.PlacementForUnloadingDtlEBean;
import model.railwayOperation.transaction.placementForUnloading.PlacementForUnloadingHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.railwayOperation.transaction.placementForLoading.PlacementForLoadingAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PlacementForUnloadingAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;

	IPlacementForUnloadingSBeanGeneric objLocalRemote = null;
	private PlacementForUnloadingHdrEBean bean;
	
	
	private static final String ADD_PAGE_NAME="Railway Operation.Transaction.Placement for Unloading.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Placement for Unloading.Edit";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Placement for Unloading.Show";
	
	private ArrayList<CntCombo> insideOutFlagDesc;
	private ArrayList<CntCombo> releaseFlagDesc;
	private ArrayList<CntCombo> manMecFlagDesc;
	private ArrayList<CntCombo> cargoContFlagDesc;
	private ArrayList<CntCombo> contSize1Desc;
	private ArrayList<CntCombo> contSize2Desc;
	private ArrayList<CntCombo> cont1loadEmpFlagDesc;
	private ArrayList<CntCombo> cont2loadEmpFlagDesc;
	
	
	private static int slno=0;
	
	///////////// Methods Starts //////////////
	
	public PlacementForUnloadingAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-AUG-2012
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
		cont1loadEmpFlagDesc = new ArrayList<CntCombo>();
		cont2loadEmpFlagDesc = new ArrayList<CntCombo>(); 
		
		
		insideOutFlagDesc = new ArrayList<CntCombo>();
		insideOutFlagDesc.add(new CntCombo("I", "Inside"));
		insideOutFlagDesc.add(new CntCombo("O", "Outside"));
		
		releaseFlagDesc = new ArrayList<CntCombo>();
		releaseFlagDesc.add(new CntCombo("Y", "Yes"));
		releaseFlagDesc.add(new CntCombo("N", "No")); 
		
		contSize1Desc = new ArrayList<CntCombo>();
		contSize1Desc.add(new CntCombo("T", "20 Feet"));
		contSize1Desc.add(new CntCombo("F","40 Feet"));
		contSize1Desc.add(new CntCombo("G", "Above 40 Feet"));
		
		contSize2Desc = new ArrayList<CntCombo>();
		contSize2Desc.add(new CntCombo("T", "20 Feet"));
		contSize2Desc.add(new CntCombo("F","40 Feet"));
		contSize2Desc.add(new CntCombo("G","Above 40 Feet"));
		
		manMecFlagDesc = new ArrayList<CntCombo>();
		manMecFlagDesc.add(new CntCombo("MEC","Mechanical")); 
		manMecFlagDesc.add(new CntCombo("MAN", "Manual"));
		
		cargoContFlagDesc = new ArrayList<CntCombo>();
		cargoContFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoContFlagDesc.add(new CntCombo("T","Container"));
		
		cont1loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		cont1loadEmpFlagDesc.add(new CntCombo("E", "Empty"));
		
		cont2loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		cont2loadEmpFlagDesc.add(new CntCombo("E", "Empty"));
		
		return null;

	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPlacementForUnloadingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PlacementForUnloadingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPlacementForUnloadingSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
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
			placementDtlBean = ((PlacementForUnloadingAction) actn).getPlacementDtlBean();
		}
		if (bean != null) {
			
			 /***************************************
			 * Mandatory Field Validation Starts 
			 * ***************************************/

			 //'Wagon Number' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(placementDtlBean.getWagon_no(),"Wagon Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("placementDtlBean.wagon_no",chkFldErrMsg);
				found = true;
			}
			 //'Wagon Number' Field validation End
			
			//'Wagon Type' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(placementDtlBean.getWagon_type_cd(),"Wagon Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("placementDtlBean.wagon_type_cd",chkFldErrMsg);
				found = true;
			}
			 //'Wagon Type' Field validation End
			
			
			//'Manual/Mechanical' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(placementDtlBean.getMan_mec_flag(),"Manual/Mechanical","M");
			if (chkFldErrMsg != null) {				
				addFieldError("placementDtlBean.man_mec_flag",chkFldErrMsg);
				found = true;
			}
			 //'Manual/Mechanical' Field validation End
			
			//'Placement Date' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(placementDtlBean.getPlace_date(),"Placement Date","MD",null,null); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("placementDtlBean.place_date_s",chkFldErrMsg);
					found = true;
					}
			 //'Placement Date' Field validation End
			
			//'Cargo/Container' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(placementDtlBean.getCargo_cont_flag(),"Cargo/Container","M");
			if (chkFldErrMsg != null) {				
				addFieldError("placementDtlBean.cargo_cont_flag",chkFldErrMsg);
				found = true;
			}
			 //'Cargo/Container' Field validation End
			//'Finish Work Date' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(placementDtlBean.getFinish_work_date(),"Finish Work Date","D$GUD",placementDtlBean.getCommence_work_date(),"Commence Work Date"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("placementDtlBean.finish_work_date_s",chkFldErrMsg);
					found = true;
					}
			 //'Finish Work' Field validation End
			
		}	
		ControllerUtil.setActiveTag(request, "1");
			
			if (found)
			{		
				String[] gridId={"UNLOAD_GRID"};
				String[] ebeanClassName={PlacementForUnloadingDtlEBean.class.getName()};
				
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
	* Date of Creation:		21-AUG-2012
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
				bean = ((PlacementForUnloadingAction) actn).getBean();
			}
			if (bean != null) {
				
				 /***************************************
				 * Mandatory Field Validation Starts 
				 * ***************************************/

				 //'Rake Number' Field validation Starts 
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRake_no(),"Rake Number","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.rake_no",chkFldErrMsg);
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
						ArrayList detailList = ControllerUtil.multiEntryCollectAll("UNLOAD_GRID",request);// M.E. ************************
						
						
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
						String[] gridId={"UNLOAD_GRID"};
						String[] ebeanClassName={PlacementForUnloadingDtlEBean.class.getName()};
						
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		this.slno=0; 
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		request.getSession().setAttribute("FORWARD", "add");
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		21-AUG-2012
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
			bean = ((PlacementForUnloadingAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		//Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		
		 ArrayList<PlacementForUnloadingDtlEBean> modifiedDtlList = new ArrayList<PlacementForUnloadingDtlEBean>(); 
		 
		ArrayList<PlacementForUnloadingDtlEBean> unloadList =ControllerUtil.multiEntryCollectAll("UNLOAD_GRID",request);// M.E. ************************
		
		for(PlacementForUnloadingDtlEBean placementForUnloadingDtlEBean :unloadList)
		{
			if(placementForUnloadingDtlEBean.getCargo_cont_flag().equals("C"))
			{
				placementForUnloadingDtlEBean.setCont_no1(null);
				placementForUnloadingDtlEBean.setCont_no2(null);
				placementForUnloadingDtlEBean.setCont_size1(null);
				placementForUnloadingDtlEBean.setCont_size2(null);
				placementForUnloadingDtlEBean.setCont1_load_empty_flag(null);
				placementForUnloadingDtlEBean.setCont2_load_empty_flag(null);
			}
			
			if(placementForUnloadingDtlEBean.getCargo_cont_flag().equals("T"))
			{
				   if(placementForUnloadingDtlEBean.getCont_no1().equals(null) || placementForUnloadingDtlEBean.getCont_no1().equals(""))
				   {
					   placementForUnloadingDtlEBean.setCont_size1(null);
					   placementForUnloadingDtlEBean.setCont1_load_empty_flag(null);  
				   }
				   
				   if(placementForUnloadingDtlEBean.getCont_no2().equals(null) || placementForUnloadingDtlEBean.getCont_no2().equals(""))
				   {
					   placementForUnloadingDtlEBean.setCont_size2(null);
					   placementForUnloadingDtlEBean.setCont2_load_empty_flag(null);  
				   }
				   
			}
			
			modifiedDtlList.add(placementForUnloadingDtlEBean);
		}
		
		
		
		
		bean.setPlacementForUnloadingDtl(modifiedDtlList);// M.E. ************************
		
		Object ret = objLocalRemote.add(bean);
		if (ret == null)
		{
			((PlacementForUnloadingAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Placement For Unloading done Successfully ");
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
	* Date of Creation:		21-AUG-2012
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
		

		PlacementForUnloadingHdrEBean ret = (PlacementForUnloadingHdrEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((PlacementForUnloadingAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tab
		ArrayList detail = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getPlacementForUnloadingDtl().toArray(), PlacementForUnloadingDtlEBean.class.getName());
		for(int i=0;i<detail.size();i++)
		{
			PlacementForUnloadingDtlEBean placementDtlBean=(PlacementForUnloadingDtlEBean) detail.get(i);
			placementDtlBean.setSrl_no(String.valueOf(i+1));
			
		}
		
		
		ret.setPlacementForUnloadingDtl(null);

		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "UNLOAD_GRID",detail,PlacementForUnloadingDtlEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("UNLOAD_GRID", request, detail,actn);
	
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		request.getSession().setAttribute("FORWARD", "edit");
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ArrayList<PlacementForUnloadingDtlEBean> detail =ControllerUtil.multiEntryCollectAll("UNLOAD_GRID",request);
		
		if (actn != null) {
			bean = ((PlacementForUnloadingAction) actn).getBean();
		}
		
	//	String[] pk = {bean.getRake_no(),bean.getSide_cd()};
		
		String pk = bean.getRake_no()+","+bean.getSide_cd();
		
		PlacementForUnloadingHdrEBean oldBean = (PlacementForUnloadingHdrEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		//Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		 
		 ArrayList<PlacementForUnloadingDtlEBean> modifiedDtlList = new ArrayList<PlacementForUnloadingDtlEBean>();
		 for(PlacementForUnloadingDtlEBean placementForUnloadingDtlEBean :detail)
			{
				if(placementForUnloadingDtlEBean.getCargo_cont_flag().equals("C"))
				{
					placementForUnloadingDtlEBean.setCont_no1(null);
					placementForUnloadingDtlEBean.setCont_no2(null);
					placementForUnloadingDtlEBean.setCont_size1(null);
					placementForUnloadingDtlEBean.setCont_size2(null);
					placementForUnloadingDtlEBean.setCont1_load_empty_flag(null);
					placementForUnloadingDtlEBean.setCont2_load_empty_flag(null);
				}
				
				if(placementForUnloadingDtlEBean.getCargo_cont_flag().equals("T"))
				{
					   if(placementForUnloadingDtlEBean.getCont_no1().equals(null) || placementForUnloadingDtlEBean.getCont_no1().equals(""))
					   {
						   placementForUnloadingDtlEBean.setCont_size1(null);
						   placementForUnloadingDtlEBean.setCont1_load_empty_flag(null);  
					   }
					   
					   if(placementForUnloadingDtlEBean.getCont_no2().equals(null) || placementForUnloadingDtlEBean.getCont_no2().equals(""))
					   {
						   placementForUnloadingDtlEBean.setCont_size2(null);
						   placementForUnloadingDtlEBean.setCont2_load_empty_flag(null);  
					   }
					   
				}
				
				modifiedDtlList.add(placementForUnloadingDtlEBean);
			}
		 
		 
		 
		 
		bean.setPlacementForUnloadingDtl(modifiedDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Placement For Unloading Modified Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
	
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-AUG-2012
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
	
	
	
	@SuppressWarnings("unchecked")
	public List<Hashtable<String,String>> readExcel(String fileName){

		try {
		     
		    List<Hashtable<String,String>> list = new ArrayList<Hashtable<String,String>>();
			
			FileInputStream file = new FileInputStream(new File(fileName));
		    HSSFWorkbook workbook = new HSSFWorkbook(file);
		    HSSFSheet sheet = workbook.getSheetAt(0);
		    
		    List<String> headings = null; 
		     
		    //Iterate through each rows from first sheetList
		    Iterator<HSSFRow > rowIterator = sheet.rowIterator();
		    while(rowIterator.hasNext()) {
		    	
		    	
	        	List<String> data = new ArrayList<String>();
		    	
		    	HSSFRow  row = rowIterator.next();
		         
		    	for(short i=0;i<row.getLastCellNum();i++){
		    		HSSFCell cell = row.getCell(i);
		    		if(cell==null)data.add("");
		    		else{
			            switch(cell.getCellType()) {
		                case HSSFCell.CELL_TYPE_BOOLEAN:
		                    data.add(cell.getBooleanCellValue() + "");
		                    break;
		                case HSSFCell.CELL_TYPE_NUMERIC:
		                	data.add(cell.getNumericCellValue() + "");
		                    break;
		                case HSSFCell.CELL_TYPE_STRING:
		                	data.add(cell.getRichStringCellValue() + "");
		                    break;
		                default:
		                	data.add("");
			            }
		    		}
		    	}
		        
		        if(headings==null)headings = data;
		        else{
		        	Hashtable<String,String> hrow = new Hashtable<String,String>();
		        	for(int i=0;i<headings.size();i++){
		        		hrow.put(headings.get(i), data.get(i));
		        	}
		        	list.add(hrow);
		        }
		        	
		    }
		    file.close();
		    return list;
		}
		catch(Exception e){e.printStackTrace();return null;}
	}
	
	
	
	
	
	public String upload(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		bean = ((PlacementForUnloadingAction)actn).getBean();
		List<Hashtable<String,String>> list = readExcel(bean.getFile_path());
		
		ArrayList<PlacementForUnloadingDtlEBean> dtlList = new  ArrayList<PlacementForUnloadingDtlEBean>();
		for(Hashtable<String,String> hrow: list){
			PlacementForUnloadingDtlEBean dtl = new PlacementForUnloadingDtlEBean();
			dtl.setWagon_no(hrow.get("WAGON_NO"));
			dtl.setOr_cd(hrow.get("OR_CD"));
			dtl.setWagon_type_cd(hrow.get("WAGON_TYPE_CD"));
			dtl.setLoad_emp_flag(hrow.get("LOAD_EMP_FLAG"));
			dtl.setSeal_flag(hrow.get("SEAL_FLAG"));
			dtl.setCont_no1(hrow.get("CONT_NO1"));
			dtl.setCont_no2(hrow.get("CONT_NO2"));
			dtl.setCont_size1(hrow.get("CONT_SIZE1"));
			dtl.setCont_size2(hrow.get("CONT_SIZE2"));
			dtl.setCont1_load_empty_flag(hrow.get("CONT1_LOAD_EMPTY_FLAG"));
			dtl.setCont2_load_empty_flag(hrow.get("CONT2_LOAD_EMPTY_FLAG"));
			dtl.setCargo_type_cd(hrow.get("CARGO_TYPE_CD"));
			dtl.setCargo_cd(hrow.get("CARGO_CD"));
			dtl.setCargo_quantity(  (new Double((hrow.get("CARGO_QUANTITY"))).intValue()+"" ));
			dtl.setPlace_date_s(hrow.get("PLACE_DATE").replaceAll("[.]", "-"));
			dtl.setRelease_date_s(hrow.get("RELEASE_DATE").replaceAll("[.]", "-"));
			dtl.setCommence_work_date_s(hrow.get("COMMENCE_WORK_DATE").replaceAll("[.]", "-"));
			dtl.setFinish_work_date_s(hrow.get("FINISH_WORK_DATE").replaceAll("[.]", "-"));
			dtlList.add(dtl);
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setShowPageGridData(request, "UNLOAD_GRID",dtlList,PlacementForUnloadingDtlEBean.class.getName());

		ControllerUtil.multiEntryArrangeAll("UNLOAD_GRID", request, dtlList,actn);
		
		return "add";
		
	}
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-AUG-2012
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
				//totCargoQty, //Priyanka Commented
//				uomCd,
				uom, //Priyanka Added
				totCargoQty, //Priyanka Added
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PlacementForUnloadingHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		21-AUG-2012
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
		String[] pkValArry = strPKs.split(",");
		
		Object ret = objLocalRemote.delete(pkValArry);
		if (((String[])ret)[0].equals("success"))
		{				
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			slno=slno-1;
			placementDtlBean.setSrl_no(String.valueOf(slno));
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		}
		else {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Shipping Bill");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
		}		
//		else {
//
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Cannot Deleted Record");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			
//		}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.setBeanAttributeInRequest(request, "placementDtlBean");
		placementDtlBean = ((PlacementForUnloadingAction) actn).getPlacementDtlBean();
		
		slno=slno+1;
		placementDtlBean.setSrl_no(String.valueOf(slno));
		String otherGrid[]={"UNLOAD_GRID"};
		String otherEbean[]={PlacementForUnloadingDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,placementDtlBean,"UNLOAD_GRID",request,
				PlacementForUnloadingDtlEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((PlacementForUnloadingAction) actn).setPlacementDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String onGridClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		if(strPK.endsWith(","))strPK+="N";
		
		String strPKArry[] = strPK.split(",");
		
		if(strPKArry[3].equals("N"))
		{	
			ControllerUtil.multiEntryGet(actn, ((PlacementForUnloadingAction)actn).getPlacementDtlBean(), "UNLOAD_GRID", "bean", "placementDtlBean", request);
		}
		else if(strPKArry[3].equals("Y"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't Edit Detail");
			al.add("Wagon Already Released...");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
		}
		
		String[] gridId={"UNLOAD_GRID"};
		String[] ebeanClassName={PlacementForUnloadingDtlEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		
		ControllerUtil.setActiveTag(request, "1");
		return (String)request.getSession().getAttribute("FORWARD");
		//return ControllerUtil.multiEntryGetForward(request);
	}
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		21-AUG-2012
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

		
		ControllerUtil.multiEntryDelete(actn, PlacementForUnloadingDtlEBean.class, "UNLOAD_GRID", "bean", request);//M.E.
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
			ArrayList al = new ArrayList();
			al.add("Placement For Unloading Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Placement For Unloading Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		return ControllerUtil.multiEntryGetForward(request);
		
		}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpRakeNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
		
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRakeNo(null);
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookUpRakeNo(null);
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpWagon(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		
		PlacementForUnloadingHdrEBean placementForUnloadingHdrEBean = new PlacementForUnloadingHdrEBean();
		
		@SuppressWarnings("rawtypes")
		ArrayList dtlList = ControllerUtil.multiEntryCollectAll("UNLOAD_GRID",request);// M.E. ************************
		placementForUnloadingHdrEBean.setPlacementForUnloadingDtl(dtlList);
		
		Object ob[] = {
				params,
				placementForUnloadingHdrEBean
		};
		
		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.lookUpWagon(params);
		ArrayList ret = (ArrayList) objLocalRemote.lookUpWagon(ob);
		
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpWagon(params);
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargoCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists"); //Priyanka Added
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoCode(params); //Priyanka Added
		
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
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
	
////////// End of Methods ///////////////
	

	public PlacementForUnloadingHdrEBean getBean() {
		return bean;
	}

	public void setBean(PlacementForUnloadingHdrEBean bean) {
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

	private PlacementForUnloadingDtlEBean placementDtlBean;


	public PlacementForUnloadingDtlEBean getPlacementDtlBean() {
		return placementDtlBean;
	}

	public void setPlacementDtlBean(PlacementForUnloadingDtlEBean placementDtlBean) {
		this.placementDtlBean = placementDtlBean;
	}
		
	
	public ArrayList<CntCombo> getCont1loadEmpFlagDesc() {
		return cont1loadEmpFlagDesc;
	}

	public void setCont1loadEmpFlagDesc(ArrayList<CntCombo> cont1loadEmpFlagDesc) {
		this.cont1loadEmpFlagDesc = cont1loadEmpFlagDesc;
	}

	public ArrayList<CntCombo> getCont2loadEmpFlagDesc() {
		return cont2loadEmpFlagDesc;
	}

	public void setCont2loadEmpFlagDesc(ArrayList<CntCombo> cont2loadEmpFlagDesc) {
		this.cont2loadEmpFlagDesc = cont2loadEmpFlagDesc;
	}

	/* Achintya Start - 31082012, as instructed by Debjit Da...
	 * Purpose: Released Wagon Detail Can't be modified... */
	/*********************************************************************
	*
	* Method Name:			onGridClickDetailOnAddPage
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				
		return onGridClickDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickDetailOnEditPage
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
		
		return onGridClickDetail(request,response,actn);
	}
	/* Achintya End - 31082012 */
}