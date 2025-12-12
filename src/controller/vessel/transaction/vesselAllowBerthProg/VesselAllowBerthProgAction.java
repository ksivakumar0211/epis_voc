package controller.vessel.transaction.vesselAllowBerthProg;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.common.VesselAllowBerthProgViewEBean;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.vessel.transaction.vesselAllowBerthProg.IVesselAllowBerthProgSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselAllowBerthProgAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	IVesselAllowBerthProgSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Vessel Allowed Berth Programme.Add";
	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Vessel Allowed Berth Programme.View";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Allowed Berth Programme.Show";
	
	private ArrayList<CntCombo> flagVslAllowWithoutAsstDesc;
	
	private VesselAllowBerthProgViewEBean bean;
	
	public VesselAllowBerthProgAction() {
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
		flagVslAllowWithoutAsstDesc = new ArrayList<CntCombo>();
		flagVslAllowWithoutAsstDesc.add(new CntCombo("N", "No"));
		flagVslAllowWithoutAsstDesc.add(new CntCombo("Y", "Yes"));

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
	
	private IVesselAllowBerthProgSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselAllowBerthProgSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselAllowBerthProgSBeanGeneric) obj;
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
			HttpServletResponse response, Object actn)
	{
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
		return validateAddEdit(request, response, actn, "add");
		}
		
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
		return validateAddEdit(request, response, actn, "edit");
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
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		
			return null;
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
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vslNm= request.getParameter("vessel_no_rs");
		String vcn= request.getParameter("calinv_vcn_rs");
		String flag= request.getParameter("flagVslAllowWithoutAsstDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vslNm,
				vcn,
				flag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselAllowBerthProgViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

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
		
//		flagVslAllowWithoutAsstDesc.add(new CntCombo("N", "No"));
//		flagVslAllowWithoutAsstDesc.add(new CntCombo("Y", "Yes"));
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((VesselAllowBerthProgAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Allow Berth Prog Added Successfully");
			} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((VesselAllowBerthProgAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return show( request,
				 response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		
		String strPK = (String) request.getParameter("pk");
		
		VesselAllowBerthProgViewEBean ret = (VesselAllowBerthProgViewEBean) objLocalRemote.getByPK(strPK);
		
		@SuppressWarnings("unchecked")
		ArrayList<VesselNoEBean> list = (ArrayList<VesselNoEBean>)objLocalRemote.populateCargoDtl(strPK);
		
		if (list != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",list,VesselNoEBean.class.getName());
			
		}	
		
	//	flagVslAllowWithoutAsstDesc.add(new CntCombo("N", "No"));
	//	flagVslAllowWithoutAsstDesc.add(new CntCombo("Y", "Yes"));
		
		if (actn != null)
		{
			((VesselAllowBerthProgAction) actn).setBean(ret);			
		}
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCargoDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo according to VCN
	*
	********************************************************************/
	
	public String populateCargoDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((VesselAllowBerthProgAction) actn).getBean();
		}
		
	@SuppressWarnings("unchecked")
	ArrayList<VesselNoEBean> list = (ArrayList<VesselNoEBean>)objLocalRemote.populateCargoDtl(bean.getCalinv_vcn());
	
	if (list != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",list,VesselNoEBean.class.getName());
		
	}	
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return "add";
	}
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(new Object[]{params,zoneId});
		
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselAllowBerthProgViewEBean.class.getName());
			} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	public ArrayList<CntCombo> getFlagVslAllowWithoutAsstDesc() {
		return flagVslAllowWithoutAsstDesc;
	}

	public void setFlagVslAllowWithoutAsstDesc(
			ArrayList<CntCombo> flagVslAllowWithoutAsstDesc) {
		this.flagVslAllowWithoutAsstDesc = flagVslAllowWithoutAsstDesc;
	}

	public VesselAllowBerthProgViewEBean getBean() {
		return bean;
	}

	public void setBean(VesselAllowBerthProgViewEBean bean) {
		this.bean = bean;
	}

}
	