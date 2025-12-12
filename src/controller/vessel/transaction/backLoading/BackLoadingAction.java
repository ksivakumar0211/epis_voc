package controller.vessel.transaction.backLoading;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.IAuditEBean;
import model.util.SessionInfo;
import model.vessel.transaction.backLoading.BackLoadingEBean;
import model.vessel.transaction.backLoading.IBackLoadingSBeanGeneric;
import model.vessel.transaction.miscellaneousEndorsement.MiscellaneousEndorsementDetailEBean;
import model.vessel.transaction.miscellaneousEndorsement.MiscellaneousEndorsementEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.vessel.transaction.miscellaneousEndorsement.MiscellaneousEndorsementAction;
import controller.vessel.transaction.vesselArrival.VesselArrivalAction;

public class BackLoadingAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	IBackLoadingSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Back Loading.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Back Loading.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Back Loading.Show";
	
	private ArrayList<CntCombo> importExportTranshipmentFlagDesc;
	
	private BackLoadingEBean bean;
	
	public BackLoadingEBean getBean() {
		return bean;
	}
	public void setBean(BackLoadingEBean bean) {
		this.bean = bean;
	}
	
	
	
	public ArrayList<CntCombo> getImportExportTranshipmentFlagDesc() {
		return importExportTranshipmentFlagDesc;
	}
	public void setImportExportTranshipmentFlagDesc(
			ArrayList<CntCombo> importExportTranshipmentFlagDesc) {
		this.importExportTranshipmentFlagDesc = importExportTranshipmentFlagDesc;
	}
	public BackLoadingAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		importExportTranshipmentFlagDesc = new ArrayList<CntCombo>();
		
		importExportTranshipmentFlagDesc.add(new CntCombo("I", "Import"));
		importExportTranshipmentFlagDesc.add(new CntCombo("E", "Export"));
		importExportTranshipmentFlagDesc.add(new CntCombo("T", "Transhipment"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IBackLoadingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BackLoadingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBackLoadingSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		3-May-2012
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
	* Date of Creation:		3-May-2012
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

		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForBackLoading")) {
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
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;
		boolean wrongFormat =false;
		
		if (actn != null)
		{
			bean = ((BackLoadingAction) actn).getBean();
			System.out.println(bean);
		}
		
     if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Voyage Number' Field validation Starts */
    	 if (bean.getVessel_no() == null || bean.getVessel_no().length() <= 0) 
    	     {
				addFieldError("bean.vessel_no","Vessel No is Required.");
				found = true;
             }
    	 
    	 if (bean.getImp_exp_trns_flg() == null || bean.getImp_exp_trns_flg().length() <= 0) 
	     {
			addFieldError("bean.imp_exp_trns_flg","Import/ Export/ Transhipment Flag is Required.");
			found = true;
         }
    	 
    	 if (bean.getSv_agent_name() == null || bean.getSv_agent_name().length() <= 0) 
	     {
			addFieldError("bean.sv_agent_name","SV Agent Flag is Required.");
			found = true;
         }
    	 if (bean.getPcs_cargo_desc() == null || bean.getPcs_cargo_desc().length() <= 0) 
	     {
			addFieldError("bean.pcs_cargo_desc","Cargo is Required.");
			found = true;
         }
    	 
    	 if (bean.getTot_car_tonn() == null || bean.getTot_car_tonn().length() <= 0) 
	     {
			addFieldError("bean.tot_car_tonn","Cargo Tonnage is Required.");
			found = true;
         }

  	
    	    /* ***************************************
			 * NON Mandatory Field Validation Starts 
			 * *************************************** */
    	 
    		if( bean.getTot_car_tonn().isEmpty() == false || bean.getTot_car_tonn().length() > 0)
			{
				
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getTot_car_tonn());
					BigDecimal av2 = new BigDecimal("100000000000");
					if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

						notInRange = true;
					}
					//Check Format
					int size = bean.getTot_car_tonn().length();
				    int indexOfDecimalPt = bean.getTot_car_tonn().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) )
				    {
			    		wrongFormat = true;
				    }
					
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("bean.tot_car_tonn","Cargo Tonnage should be numeric.");
					found = true;
				}
				if(notInRange || wrongFormat)
				{
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("bean.tot_car_tonn","Cargo Tonnage must be between 0 to 99999999999.99");
					found = true;			
				}
			}// End of If Block.
     }
		if (found)
			{		
							
				try {
					//showForAdd(request,response);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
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
	* Method Name:			add
	* Date of Creation:		3-May-2012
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
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null){ 
			bean = ((BackLoadingAction) actn).getBean();
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList beanList = ControllerUtil.multiEntryCollectAll("backLoading_grid_id",request);// M.E. ************************
		if( beanList.size()!=0)
		{
			for(int i=0; i<beanList.size();i++)
			{
				BackLoadingEBean bkBean =(BackLoadingEBean)beanList.get(i);
				
				bkBean.setZone_id(zoneID);
		        Object ret = objLocalRemote.add(bkBean);
		       if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,"Added Successfully ");
					continue;
				} 
				else 
				{
					ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
					break;
				}
			}
		}		
		
		
		((BackLoadingAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	//	showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{
       
		String strPKs = (String) request.getParameter("pk");
				
		BackLoadingEBean ret = (BackLoadingEBean) objLocalRemote.getByPK(strPKs);
		
		if (actn != null)
		{
			((BackLoadingAction) actn).setBean(ret);			
		}
	
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		22-JUNE-2012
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
			bean = ((BackLoadingAction) actn).getBean();
		}
		BackLoadingEBean oldBean = (BackLoadingEBean) objLocalRemote.getByPK(bean.getSl_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		
		
		String vcn=bean.getVcn();
		String sv_agent_cd=bean.getSv_agent_cd();
		String party_cd=bean.getParty_cd();
		String pcs_cargo_cd=bean.getPcs_cargo_cd();
		String origin_country_cd=bean.getOrigin_country_cd();
		String trans_port_cd=bean.getTrans_port_cd();
		String cargo_dest=bean.getCargo_dest();
		String[] param ={vcn,sv_agent_cd,party_cd,pcs_cargo_cd,origin_country_cd,trans_port_cd,cargo_dest}; 
		Object[] retn = (Object[])objLocalRemote.allTransientfieldValue(param);
		
		bean.setSv_agent_name(retn[0].toString());
		bean.setCargo_dest_nm(retn[1].toString());
		bean.setAgent_nm(retn[2].toString());
		bean.setOrigin_Country_nm(retn[3].toString());
		bean.setTrans_port_nm(retn[4].toString());
		bean.setCargo_dest_nm(retn[5].toString());
		bean.setVessel_no(retn[6].toString());
		bean.setVessel_name(retn[7].toString());
		bean.setMv_mt_flag(retn[8].toString());
		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		3-May-2012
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
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	@SuppressWarnings("unchecked")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselNm= request.getParameter("vessel_name_rs");
		String imp_exp_trns_flg=request.getParameter("imp_exp_trns_flg_rs");
		String pcs_cargo_desc=request.getParameter("pcs_cargo_desc_rs");
		String tot_car_tonn= request.getParameter("tot_car_tonn_rs");
		String sv_agent_name= request.getParameter("sv_agent_name_rs");
		String cargo_dest_nm= request.getParameter("cargo_dest_nm_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo, 
				vesselNm,  
				imp_exp_trns_flg,  
				pcs_cargo_desc, 
				tot_car_tonn,  
				sv_agent_name, 
				cargo_dest_nm,  
				sesInfo.getUserInfo().getSelectedZoneID(),
						  };
		ArrayList<BackLoadingEBean> ret = (ArrayList<BackLoadingEBean>) objLocalRemote.filteredShow(obArry);
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BackLoadingEBean.class.getName());
		}
	
		    ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		    return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("unchecked")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList<BackLoadingEBean> ret = (ArrayList<BackLoadingEBean> ) objLocalRemote.lookUpVesselNumber(zoneId);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BackLoadingEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("unchecked")
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String param=request.getParameter("paramLists");
		ArrayList<BackLoadingEBean> ret = (ArrayList<BackLoadingEBean> ) objLocalRemote.lookUpAgent(param);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BackLoadingEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("unchecked")
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList<BackLoadingEBean> ret = (ArrayList<BackLoadingEBean> ) objLocalRemote.lookUpCargo(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BackLoadingEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSVAgent
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("unchecked")
	public String lookUpSVAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList<BackLoadingEBean> ret = (ArrayList<BackLoadingEBean> ) objLocalRemote.lookUpSVAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BackLoadingEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoOriginCountry
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("unchecked")
	public String lookUpCargoOriginCountry(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList<BackLoadingEBean> ret = (ArrayList<BackLoadingEBean> ) objLocalRemote.lookUpCargoOriginCountry(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BackLoadingEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpTranshipment
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("unchecked")
//	public String lookUpTranshipment(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
//	{
//		
//		ArrayList<BackLoadingEBean> ret = (ArrayList<BackLoadingEBean> ) objLocalRemote.lookUpTranshipment(null);
//		if (ret != null)
//		try {
//			ControllerUtil.setLookupResult(request, response, ret, BackLoadingEBean.class.getName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return "lookup"; // Forward name
//	}
	public String LookUpTranshipment(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.LookUpTranshipment(new String[]{"1",request.getParameter("term")+"%"}));
		
		    return "ajaxReturn";
	}
	public String lookupPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookUpTranshipment(request.getParameterMap()));
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoDestination
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("unchecked")
//	public String lookUpCargoDestination(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
//	{
//		
//		ArrayList<BackLoadingEBean> ret = (ArrayList<BackLoadingEBean> ) objLocalRemote.lookUpCargoDestination(null);
//		if (ret != null)
//		try {
//			ControllerUtil.setLookupResult(request, response, ret, BackLoadingEBean.class.getName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return "lookup"; // Forward name
//	}
	public String LookUpCargoDestination(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.LookUpCargoDestination(new String[]{"1",request.getParameter("term")+"%"}));
		
		    return "ajaxReturn";
	}
	public String lookupPorts(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookUpCargoDestination(request.getParameterMap()));
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForBackLoading
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String onOkClickForBackLoading(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		    if(actn!=null)
		    {
			    bean=((BackLoadingAction) actn).getBean();
		    }
		    
		    
		try {
				ControllerUtil.multiEntryAddEdit(actn, bean, "backLoading_grid_id", request,
						BackLoadingEBean.class.getName(), null, null, null);
				((BackLoadingAction) actn).setBean(null);
				//ControllerUtil.setActiveTag(request, "0");
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
	
		String[] gridIds = { "backLoading_grid_id" };
		String[] ebeanClassName = { BackLoadingEBean.class.getName() };

		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	*
	* Method Name:			onOkGridClickForBackLoading
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onOkGridClickForBackLoading(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		multiEntryGetHeader(actn, ((BackLoadingAction)actn).getBean(), "backLoading_grid_id", "bean", request);

		ControllerUtil.setActiveTag(request, "0");
		
		String[] gridIds={"backLoading_grid_id"};
		String[] ebeanClassName={BackLoadingEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	public static void multiEntryGetHeader(Object actn, Object dep, String gridID, String headerBeanName,HttpServletRequest request) 
	{
        
	    dep=null; 
	    ControllerUtil.setAuditInfo(request, (IAuditEBean) dep);
		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID);
		if (lmap == null)
			lmap = new LinkedHashMap();
		String rowid = request.getParameter("lpk");
		dep = lmap.get(rowid);
		ControllerUtil.setShowPageGridData(request,gridID,getArrayListFromLinkedHashMap(lmap),dep.getClass().getName());
		
		Method[] methods = actn.getClass().getMethods();
		
		Method mSetDep = null;
		for (int i = 0; i < methods.length; i++) {
	
			if (("set" + headerBeanName).equalsIgnoreCase(methods[i].getName()))
				mSetDep = methods[i];
		}
		try {
			
			//------- Modification By Subhajit Basak: Dated:26/07/2012 --------------------------------------------------------------
			//Reason: In previous case form value was not submitted so while editing header no change reflection was showing
			//-----------------------------------------------------------------------------------------------------------------------		
//			Object bean = mGetBean.invoke(null, (Object[]) null);
//			mSetBean.invoke(actn, bean);
			
			//---------------------------------------- END ------------------------------------------------------------------------------
			
			mSetDep.invoke(actn, dep);
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID, lmap);
	       request.getSession().setAttribute(
			"_SYS_MULTI_ENTRY_ACTION_CLASS_" + gridID, actn);
	       
//---------------- Below Code was previously Comment Cut By Anjan Da CommentDoneby:Subhajit Date:26.07.2012 ---------------------------	       
//		request.setAttribute("_SYS_MULTI_ENTRY_ROW_ID_" + gridID, rowid);// blocked by Anjan Da
//----------------------------------------------------- END ----------------------------------------------------------	       
		request.getSession().setAttribute("_SYS_MULTI_ENTRY_ROW_ID_" + gridID, rowid);
	}
	
	private static ArrayList getArrayListFromLinkedHashMap(LinkedHashMap lmap) {
		ArrayList list = new ArrayList();
		if (lmap == null) {
			return list;
		}
		Iterator iter = lmap.keySet().iterator();
		while (iter.hasNext()) {
			list.add(lmap.get(iter.next()));
		}
		return list;
	}
	
	
}
