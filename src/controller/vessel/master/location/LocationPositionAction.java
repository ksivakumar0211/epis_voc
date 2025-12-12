package controller.vessel.master.location;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.ILocationSBeanGeneric;
import model.vessel.master.location.LocationCategoryEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.location.LocationPositionEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class LocationPositionAction extends CommonActionHandler {

	private static final long serialVersionUID = 2191344865294699997L;
	ILocationSBeanGeneric objLocalRemote = null;

	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> flgAnchorageOpDesc;
	private ArrayList<CntCombo> wharfCraneAvlFlagDesc;
	
	
	
	private LocationEBean bean;
	private LocationPositionEBean locDODBean;
	private static final String DOD_PAGE_NAME="Vessel.Master.Location.Location Position";
	private static final String SHOW_PAGE_NAME="Vessel.Master.Location.Location.Show";	
	public LocationPositionAction() {
		super();
		populateDropDown();
		objLocalRemote= getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		flgAnchorageOpDesc = new ArrayList<CntCombo>();
		flgAnchorageOpDesc.add(new CntCombo("Y", "Yes"));
		flgAnchorageOpDesc.add(new CntCombo("N", "No")); 
		
		wharfCraneAvlFlagDesc = new ArrayList<CntCombo>();
		wharfCraneAvlFlagDesc.add(new CntCombo("Y", "Yes"));
		wharfCraneAvlFlagDesc.add(new CntCombo("N", "No")); 
		
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILocationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LocationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILocationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-MAY-2012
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
	* Date of Creation:		03-MAY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForLocationDOD")) 
		{
			return validateDOD(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateDOD
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			locDODBean = ((LocationPositionAction) actn).getLocDODBean();
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(locDODBean.getPosition_name(),"Position Description","M");
		if (chkFldErrMsg != null) 
		{
			addFieldError("locDODBean.position_name",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(locDODBean.getDeptNm(),"Department Description","M");
		if (chkFldErrMsg != null) 
		{
			addFieldError("locDODBean.deptNm",chkFldErrMsg);
			found = true;
		}
		
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		if (found)
		{	
			try {
				
				String gridIds[]={"location_position_grid_id"};
				String ebeanClassName[]={LocationPositionEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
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
	* Method Name:			openDofD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open DOD page
	*
	********************************************************************/

	
	public String openDofD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bean = (LocationEBean) ControllerUtil.multiEntryOpenDofD(request,
				LocationEBean.class.getName(), bean, actn, "location_grid_id","location_position_grid_id");
		((LocationPositionAction) actn).setBean(bean);

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);

		if (bean.getLocDOD() != null) 
		{
			ArrayList sub_list = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(bean.getLocDOD()
							.toArray(), LocationPositionEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"location_position_grid_id",bean.getLocDOD().toArray(),LocationPositionEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("location_position_grid_id", request,sub_list, actn);// M.E. ************************
		}
		
		if(bean.getDel_flag().equals("Y"))
			this.enableDisableMode(request);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForLocationDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForLocationDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		locDODBean = ((LocationPositionAction) actn).getLocDODBean();
		
		ControllerUtil.multiEntryAddEdit(actn, locDODBean,"location_position_grid_id", request,null,null,null,null);// M.E.
		
		
		((LocationPositionAction) actn).setLocatonDODBean(null);
		ControllerUtil.setActiveTag(request, "1");

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		return "edit";
	}

	/*********************************************************************
	*
	* Method Name:			onGridClickLocationDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Container DOD page
	*
	********************************************************************/

	public String onGridClickLocationDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((LocationPositionAction) actn).getLocDODBean(), "location_position_grid_id", "bean","locDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		if(bean.getDel_flag().equals("Y"))
			this.enableDisableMode(request);
		return "edit";// ME
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		08--2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add/edit a record in DataBase.
	*
	********************************************************************/
	
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryCloseDofD("location_grid_id", "location_position_grid_id",
				LocationEBean.class.getName(), LocationPositionEBean.class.getName(),"locDOD", request);
		return "parent";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID() 
						};
		ArrayList ret = (ArrayList) objLocalRemote.show(user);
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LocationCategoryEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	public void enableDisableMode(HttpServletRequest request) {
		request.setAttribute("_DISABLE_MODE_ENABLED", "true");
	}
	
	public LocationEBean getBean() {
		return bean;
	}

	public void setBean(LocationEBean bean) {
		this.bean = bean;
	}

	public LocationPositionEBean getLocDODBean() {
		return locDODBean;
	}

	public void setLocatonDODBean(LocationPositionEBean locDODBean) {
		this.locDODBean = locDODBean;
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public ArrayList<CntCombo> getFlgAnchorageOpDesc() {
		return flgAnchorageOpDesc;
	}

	public void setFlgAnchorageOpDesc(ArrayList<CntCombo> flgAnchorageOpDesc) {
		this.flgAnchorageOpDesc = flgAnchorageOpDesc;
	}

	public ArrayList<CntCombo> getWharfCraneAvlFlagDesc() {
		return wharfCraneAvlFlagDesc;
	}

	public void setWharfCraneAvlFlagDesc(ArrayList<CntCombo> wharfCraneAvlFlagDesc) {
		this.wharfCraneAvlFlagDesc = wharfCraneAvlFlagDesc;
	}

	public void setLocDODBean(LocationPositionEBean locDODBean) {
		this.locDODBean = locDODBean;
	}

	

}


