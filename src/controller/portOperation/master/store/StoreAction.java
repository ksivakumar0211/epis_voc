package controller.portOperation.master.store;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



import model.portOperation.common.PortWarehouseViewEBean;

import model.portOperation.master.store.IStoreSBeanGeneric;
import model.portOperation.master.store.StoreDetailEBean;
import model.portOperation.master.store.StoreHdrEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;


import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class StoreAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	IStoreSBeanGeneric objLocalRemote = null;
	private StoreHdrEBean bean;
	
	//Constants for Page Name
	private static final String  ADD_PAGE_NAME="Port Operation.Master.Store.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.Store.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.Store.Show";
	
	private ArrayList<CntCombo> positionFlagDesc;
	private ArrayList<CntCombo> uniformFlagDesc;
	
	//Added by Soumita on 17-09-2013 as per Issue ID - CR17SEP13_0035 //
	private ArrayList<CntCombo> groundCategoryDesc;
	
	
	
	private StoreDetailEBean storeBean;
	
	
	public StoreDetailEBean getStoreBean() {
		return storeBean;
	}

	public void setStoreBean(StoreDetailEBean storeBean) {
		this.storeBean = storeBean;
	}

	public StoreAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	public StoreHdrEBean getBean() {
		return bean;
	}
	public void setBean(StoreHdrEBean bean) {
		this.bean = bean;
	}


	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		positionFlagDesc = new ArrayList<CntCombo>();
		uniformFlagDesc = new ArrayList<CntCombo>();
		groundCategoryDesc = new ArrayList<CntCombo>();
		
		positionFlagDesc.add(new CntCombo("N", "Yes"));
		positionFlagDesc.add(new CntCombo("Y", "No"));
		
		uniformFlagDesc.add(new CntCombo("Y", "Yes"));
		uniformFlagDesc.add(new CntCombo("N", "No"));
		
		//Added by Soumita on 17-09-2013 as per Issue ID - CR17SEP13_0035 //
		groundCategoryDesc.add(new CntCombo("WAREHOUSE", "WAREHOUSE"));
		groundCategoryDesc.add(new CntCombo("YARD", "YARD"));
		groundCategoryDesc.add(new CntCombo("ROOM", "ROOM"));
		groundCategoryDesc.add(new CntCombo("PLOT", "PLOT"));
		// Adding Ends : Soumita //
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IStoreSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("StoreSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IStoreSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		30-MAY-2012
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
	* Date of Creation:		30-MAY-2012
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

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			return validateAddEdit(request, response, actn, "edit");
		}
		if (vTask != null && vTask.equals("okClickEditStore"))
		{
			return validateDetail(request, response, actn, "edit");
		}
		return null;
	}
	
	private Object validateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		if (actn != null)
		{
			storeBean = ((StoreAction) actn).getStoreBean();
		}
		
		if(storeBean != null)
		{
			String chkFldErrMsg=ValidateUtil.chkFld(storeBean.getPosition_length(), "Position Length", "PF#14,2");
			if (chkFldErrMsg != null) {
				addFieldError("storeBean.position_length",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(storeBean.getPosition_width(), "Position Width", "PF#14,2");
			if (chkFldErrMsg != null) {
				addFieldError("storeBean.position_width",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(storeBean.getSquare_area(), "Square Area", "MPF#14,5");
			if (chkFldErrMsg != null) {
				addFieldError("storeBean.square_area",chkFldErrMsg);
				found = true;
			}
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"STORE_GRID"};
				String ebeanClassName[]={StoreDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			request.setAttribute("okFlag", "active");
			ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	/*********************************************************************
	 * 
	 * Method Name: validateAddEdit Date of Creation: 27-APR-2012 Author Name:
	 * Ranjan Ghosh Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax.servlet
	 * .http.HttpServletResponse,Object,String Outputs: Object Purpose: Validate
	 * the Add/Edit Page of Country.
	 * 
	 ********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((StoreAction) actn).getBean();
		}
		
		if(bean != null)
		{
			String chkFldErrMsg=ValidateUtil.chkFld(bean.getNo_of_bay(), "Number of Bay", "PI#5");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_bay",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getWarehouse_type(), "Warehouse Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.warehouse_type",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getNo_of_row(), "Number of Row", "PI#5");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_row",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getPosition_length(), "Position Length", "MPF#14,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.position_length",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getPosition_width(), "Position Width", "MPF#14,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.position_width",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getTotal_area(), "Total Area", "MPF#20,5");
			if (chkFldErrMsg != null) {
				addFieldError("bean.total_area",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getUom(), "UOM", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.uom",chkFldErrMsg);
				found = true;
			}
			
			//Added by Soumita on 17-09-2013 as per Issue ID - CR17SEP13_0035 //
			chkFldErrMsg=ValidateUtil.chkFld(bean.getGround_category(), "Ground Category", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.ground_category",chkFldErrMsg);
				found = true;
			}
			//Adding Ends : Soumita //
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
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
	* Date of Creation:		30-MAY-2012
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
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((StoreAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
	
		Object ret = objLocalRemote.add(bean);
		//Object retDetail = objLocalRemote.addDetail(bean);
		
		
		
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Store Master Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		((StoreAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String[] param = {
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getUser_id(),
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getSelectedZoneID() };
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,StoreHdrEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupType
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateTypeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortWarehouseViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookupUOM
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupUOM(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateUOMLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Ranjan Ghosh
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");

		request.setAttribute("okFlag", "disable");
				
		StoreHdrEBean ret = (StoreHdrEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((StoreAction) actn).setBean(ret);			
		}
		// Store Tab
				ArrayList store = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(
						ret.getStoreDtl().toArray(),
						StoreDetailEBean.class.getName());
				ret.setStoreDtl(null);
				if (ret != null) {
					ControllerUtil.setShowPageGridData(request, "STORE_GRID", store,
							StoreDetailEBean.class.getName());					
				}
				ControllerUtil.multiEntryArrangeAll("STORE_GRID", request, store, actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-APR-2012
	* Author Name:			Ranjan Ghosh
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((StoreAction) actn).getBean();
			/* Hard Code Start */
			//bean.setCreated_by("A0001");
			//bean.setCreated_on(new Date());
			/* Hard Code End */
		}
		String str=bean.getWarehouse_id();
		

		StoreHdrEBean oldBean = (StoreHdrEBean) objLocalRemote.getByPK(str);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		ArrayList storeList = ControllerUtil.multiEntryCollectAll("STORE_GRID",
				request);
		bean.setStoreDtl(storeList);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Store Modified Successfully");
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
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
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
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();			
		}
		ret = objLocalRemote.delete(pkValArry);
		if(ret==null){
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else 
			if (((String[])ret)[0].equals("success")) {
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
	 * Method Name: okClickEditStore Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	
	public String okClickEditStore(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		request.setAttribute("okFlag", "disable");
		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String ret = okClickForStore(request, response, actn);
		return ret;
	}
	/*********************************************************************
	 * 
	 * Method Name: okClickForStore Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	private String okClickForStore(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		storeBean = ((StoreAction) actn).getStoreBean();

		ControllerUtil.multiEntryAddEdit(actn, storeBean, "STORE_GRID",
				request, StoreDetailEBean.class.getName(), null, null,null);

		((StoreAction) actn).setStoreBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}
	/*********************************************************************
	 * 
	 * Method Name: onGridClickStore Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridClickStore(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		request.setAttribute("okFlag", "active");
		return onGridClickForStore(request,response,actn);
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForStowagePlan
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	* 
	********************************************************************/
		
	public String onGridClickForStore(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
																						
		ControllerUtil.multiEntryGet(actn, ((StoreAction)actn).getStoreBean(), "STORE_GRID", "bean", "storeBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");						
//		String[] gridIds={"STORE_GRID"};
//		String[] ebeanClassName={StoreDetailEBean.class.getName()};		
//		try {
//			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		//String s=ControllerUtil.multiEntryGetForward(request);
		return "edit";//M.E.
	}

	public ArrayList<CntCombo> getPositionFlagDesc() {
		return positionFlagDesc;
	}

	public void setPositionFlagDesc(ArrayList<CntCombo> positionFlagDesc) {
		this.positionFlagDesc = positionFlagDesc;
	}

	public ArrayList<CntCombo> getUniformFlagDesc() {
		return uniformFlagDesc;
	}

	public void setUniformFlagDesc(ArrayList<CntCombo> uniformFlagDesc) {
		this.uniformFlagDesc = uniformFlagDesc;
	}

	public ArrayList<CntCombo> getGroundCategoryDesc() {
		return groundCategoryDesc;
	}

	public void setGroundCategoryDesc(ArrayList<CntCombo> groundCategoryDesc) {
		this.groundCategoryDesc = groundCategoryDesc;
	}
	
	
}



