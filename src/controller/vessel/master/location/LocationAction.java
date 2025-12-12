package controller.vessel.master.location;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.department.CHLPDepartmentEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.ILocationSBeanGeneric;
import model.vessel.master.location.LocationCategoryEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.location.LocationPositionEBean;
import model.vessel.master.port.PortEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class LocationAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	private static final String ADD_PAGE_NAME="Vessel.Master.Location.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Master.Location.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Master.Location.Show";
	ILocationSBeanGeneric objLocalRemote = null;
	private LocationCategoryEBean bean;
	
	private ArrayList<CntCombo> flgAnchorageOpDesc;
	private ArrayList<CntCombo> wharfCraneAvlFlagDesc;
	private ArrayList<CntCombo> delFlagDesc;
	
	private ArrayList<CntCombo> berthFlagDesc;				// New field added on 18.10.2012,as instructed by Suvashis da.
	
	public LocationAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		31-MAY-2012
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
		
		// new drop-down.
		berthFlagDesc = new ArrayList<CntCombo>();
		berthFlagDesc.add(new CntCombo("N", "No"));
		berthFlagDesc.add(new CntCombo("Y", "Yes")); 
		
		return null;

	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		31-MAY-2012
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
	* Date of Creation:		31-MAY-2012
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
	* Date of Creation:		31-MAY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddLocation")) 
		{
			return validateLocation(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditLocation")) 
		{
			return validateLocation(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateLocation
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		boolean nan = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			locationBean = ((LocationAction) actn).getLocationBean();
		}
		if (locationBean != null)
		{
			chkFldErrMsg = ValidateUtil.chkFld(locationBean.getMan_loc_cd(),"Location Code","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("locationBean.man_loc_cd",chkFldErrMsg);
				found = true;
			}
			else //// Manual Location Code is unique : Starts ////
			{
				String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_location_grid_id");
				@SuppressWarnings("rawtypes")
				ArrayList locationList = ControllerUtil.multiEntryCollectAll("location_grid_id",request);
				for(int i=0;i<locationList.size();i++)
				{
					LocationEBean loc=(LocationEBean) locationList.get(i);
					String manLocCode=loc.getMan_loc_cd();
					if(lpk.equalsIgnoreCase("null"))
						{
							if(manLocCode.equals(locationBean.getMan_loc_cd()))
							{
								addFieldError("locationBean.man_loc_cd","Location Code can not be Duplicate");
								found = true;
								break;
							}
						}
				}
			} //// Manual Location Code is unique : Ends ////
			
			chkFldErrMsg = ValidateUtil.chkFld(locationBean.getLocation_name(),"Location Description","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("locationBean.location_name",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(locationBean.getPortNm(),"Port Name","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("locationBean.portNm",chkFldErrMsg);
				found = true;
			}
		
			chkFldErrMsg = ValidateUtil.chkFld(locationBean.getDistance_from_anchorage(),"Distance from Anchorage","PI#3");
			if (chkFldErrMsg != null) {				
				addFieldError("locationBean.distance_from_anchorage",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(locationBean.getMin_draft_req(),"Minimum Draft","PF#4,2");
			if (chkFldErrMsg != null) {				
				addFieldError("locationBean.min_draft_req",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(locationBean.getMax_loc_length(),"Max. LOA allowed","PF#7,2");
			if (chkFldErrMsg != null) {				
				addFieldError("locationBean.max_loc_length",chkFldErrMsg);
				found = true;
			}
			
			//Checking of Berth Order from DB, whether exists within max value or not,on 18.10.2012 by Prosenjit	
			if( locationBean.getBerth_order() != null && locationBean.getBerth_order().length() > 0 ){
				
				String max_s = maxBerthOrder(locationBean);
				try{
					int max = Integer.parseInt(max_s);
					
					if(Integer.parseInt(locationBean.getBerth_order()) <= max ){
						addFieldError("locationBean.berth_order","Berth Order already exists, Maximum order: "+max+" ");
						found = true;
						locationBean.setBerth_flag("N");
					}	
				}
				catch(Exception e){
					chkFldErrMsg = ValidateUtil.chkFld(locationBean.getBerth_order(),"Berth Order","PI#3");
					if (chkFldErrMsg != null) {				
						addFieldError("locationBean.berth_order",chkFldErrMsg);
						found = true;
					}
				}
			}
			 //End of Checking of Berth Order from DB,on 18.10.2012 by Prosenjit
			
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);			
		}
		if (found)
		{	
			try {
				
				String gridIds[]={"location_grid_id"};
				String ebeanClassName[]={LocationEBean.class.getName()};
				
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
	* Method Name:			maxBerthOrder
	* Date of Creation:		18-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Function Call To Check Max Berth Order from Main table.
	*
	********************************************************************/
	//method added on 18.10.2012 by Prosenjit,as instructed by Suvashis da.
	private String maxBerthOrder (Object ob)
	{
		LocationEBean obj = (LocationEBean)ob;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql = "SELECT MAX(L.BERTH_ORDER) FROM VS_MH_LOCMASTER L WHERE L.BERTH_FLAG = 'Y' ";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return query;
	}// End of Method.
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		09-MAY-2012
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
			bean = ((LocationAction) actn).getBean();
		}
		if (bean != null) 
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLoc_cat_desc(),"Location Category Description","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.loc_cat_desc",chkFldErrMsg);
				found = true;
			}
			//Validation For atleast One Detail : Location and Location Position Required //
			
			if(bean.getLoc_cat_desc()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList locationList = ControllerUtil.multiEntryCollectAll("location_grid_id",request);
					
					if(locationList.size() <= 0)
					{
						if(bean.getLoc_cat_desc() == null || bean.getLoc_cat_desc().trim().length() <= 0)
						{
							ControllerUtil.setActiveTag(request, "0");
						}
						else
						{
						   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Location ");
											
						   ControllerUtil.setActiveTag(request, "1");
						   found = true;
						}
					}
					else
					{
						for(int i=0;i<locationList.size();i++)
						{
							LocationEBean loc=(LocationEBean) locationList.get(i);
							ArrayList locPosList=(ArrayList) loc.getLocDOD();
							if(locPosList==null || locPosList.size() <= 0)
							{
								if(bean.getLoc_cat_desc() == null || bean.getLoc_cat_desc().trim().length() <= 0)
								{
									ControllerUtil.setActiveTag(request, "0");
								}
								else
								{
								   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Location Position for "+loc.getLocation_name());
													
								   ControllerUtil.setActiveTag(request, "1");
								   found = true;
								}
							}
						}
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		
		//Validation For atleast One Detail : Location and Location Position Required //
		if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		if (found)
		{	
			try {
				
				String gridIds[]={"location_grid_id"};
				String ebeanClassName[]={LocationEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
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
	* Date of Creation:		31-MAY-2012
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
	* Date of Creation:		03-MAY-2012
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
			bean = ((LocationAction) actn).getBean();
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAuditInfo(request, bean);
		
		// Detention Detail Dtl
		
				ArrayList locationList = ControllerUtil.multiEntryCollectAll("location_grid_id",request);// M.E. ************************
				bean.setLocation(locationList);
				
				Object ret = objLocalRemote.add(bean);
				
				if (((String[])ret)[0].equals("success"))
				{	
					ControllerUtil.setPageSuccessMessage(request,
							"Location Added Successfully");
					} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);	
					return "add";
				}
				
				ControllerUtil.multiEntryClean(request);
				((LocationAction) actn).setBean(null);
				
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				return show( request,
						 response, actn); // Forward name
			}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		LocationCategoryEBean ret = (LocationCategoryEBean) objLocalRemote.getByPK(strPKs);
		
		// Detail : Location
		
		ArrayList locList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getLocation().toArray(), LocationEBean.class.getName());
		ret.setLocation(null);
		
		// Detail : Location
		
		// DOD:Location Position 
		
		if(locList != null)
		{
			for(int i = 0; i < locList.size(); i++)
			{
				LocationEBean location = (LocationEBean)locList.get(i);
				ArrayList posList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(location.getLocDOD().toArray(), LocationPositionEBean.class.getName());
				location.setLocDOD(posList);
			}
		}
	
		// DOD:Location Position 
		
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"location_grid_id",locList,LocationEBean.class.getName());
			((LocationAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("location_grid_id", request, locList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {

	if (actn != null)
	{
		bean = ((LocationAction) actn).getBean();
	}
	LocationCategoryEBean oldBean = (LocationCategoryEBean) objLocalRemote.getByPK(bean.getLoc_cat_cd());
	ControllerUtil.refheshAuditInfo(request, bean, oldBean);
	
	
	// Location
	
	ArrayList locList = ControllerUtil.multiEntryCollectAll("location_grid_id",request);// M.E. ************************
	bean.setLocation(locList);

	Object ret = objLocalRemote.edit(bean);
	
	if (((String[])ret)[0].equals("success"))
	{
		ControllerUtil.setPageSuccessMessage(request,
				"Location Modified Successfully");
	}
	else
	{		
		ControllerUtil.setPageErrorMessage(request, "Error:"
				+ ((Object[]) ret)[1]);
		return "edit";
	}
	
	return show(request, response, actn);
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
//		String strPKs = (String) request.getParameter("pk");
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		Object ret =null;
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		
//		
//		if(pkValArry[2].equals("D"))
//			ret = objLocalRemote.delete(pkValArry);
//		else
//		{
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Only Draft Records can be deleted");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			return show(request,response,actn);
//		}
//		}
//		if(ret==null){
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//		}
//		else if (((String[])ret)[0].equals("success")) {
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} else {
//
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Cannot Deleted Record");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//			
//		}
//		
//		return show(request,response,actn);
		return null;
	}
	


/*************************************************************************************************************************************
 * Location Detail Start
 *************************************************************************************************************************************/
private LocationEBean locationBean;



public LocationEBean getLocationBean() {
return locationBean;
}

public void setLocationBean(LocationEBean locationBean) {
this.locationBean = locationBean;
}

	/*********************************************************************
	*
	* Method Name:			okClickForLocation
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		locationBean = ((LocationAction) actn).getLocationBean();
		
		ControllerUtil.multiEntryAddEdit(actn,locationBean,"location_grid_id",request,
				LocationEBean .class.getName(),"locDOD",null,null);// M.E.
		
				
		((LocationAction) actn).setLocationBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddLocation
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForLocation(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditLocation
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForLocation(request,response,actn);
		return ret;
		
	}
	
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickLocation
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((LocationAction)actn).getLocationBean(), "location_grid_id", "bean", "locationBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		ControllerUtil.setActiveTag(request, "1");
		
//		String locCatCd = ((LocationAction)actn).getLocationBean().getLoc_cat_cd();
		
//		if(locCatCd != null && locCatCd.length() > 0)
//		{
//			LocationCategoryEBean ret = (LocationCategoryEBean) objLocalRemote.getByPK(locCatCd);
//					
//			
//		}
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String[] gridIds={"location_grid_id"};
		String[] ebeanClassName={LocationEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteLocation
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
//		ControllerUtil.multiEntryDelete(actn, ImportExportApplicationConventionalDetailEBean.class, "CONVENTIONAL_GRID", "bean", request);//M.E.
//		String strPKs = (String) request.getParameter("pk");
//		
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		Object ret =null;
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		
//		
//		ret = objLocalRemote.deleteConventional(pkValArry);
//		}
//		if(ret==null || ((String[])ret)[0].equals("success"))
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//		}
//		else 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Cannot Deleted Record");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//		}
//		
//		ControllerUtil.setActiveTag(request, "1");
//		
//		String gridIds[]={"CONVENTIONAL_GRID","CONTAINER_GRID"};
//		String ebeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName(),
//				ImportExportApplicationContainerDetailEBean.class.getName()};
//		
//		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
//		
//		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
//		{
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		}
//		else
//		{
//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//		}
//		
//		return ControllerUtil.multiEntryGetForward(request);
return null;
	}
/*******************************************************************************************************************************************?
 * Location Detail End	
 *******************************************************************************************************************************************/
/*******************************************************************************************************************************************
 * Location Position DOD Start
 *******************************************************************************************************************************************/
	
	//DOD:Location Position Starts
	
	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Parent settings after coming from child link
	*
	********************************************************************/
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		Object ob=ControllerUtil.multiEntryGatherDofD("location_grid_id",request);
		
		Object[] obArr=(Object[])ob;
		ArrayList locList=(ArrayList)obArr[1];
		LocationCategoryEBean  header = (LocationCategoryEBean)obArr[0];
		header.setLocation(locList);
		
		((LocationAction)actn).setBean(header);
		
		
		
		ControllerUtil.multiEntryArrangeAll("location_grid_id", request, locList,actn);
		ControllerUtil.setShowPageGridData(request,"location_grid_id",locList,LocationEBean.class.getName());
		
		
		String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
		if(forwdName!=null && forwdName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else if(forwdName!=null && forwdName.equals("edit"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String gridIds[]={"location_grid_id"};
		String ebeanClassName[]={LocationEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setActiveTag(request, "1");
		return forwdName;//M.E.
	}
	
	/*******************************************************************************************************************************************
	 * Location Position DOD End
	 *******************************************************************************************************************************************/

	
	public LocationCategoryEBean getBean() {
		return bean;
	}

	public void setBean(LocationCategoryEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpPort
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPort(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDept
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpDept(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDept(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPDepartmentEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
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

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}


	public ArrayList<CntCombo> getBerthFlagDesc() {
		return berthFlagDesc;
	}

	public void setBerthFlagDesc(ArrayList<CntCombo> berthFlagDesc) {
		this.berthFlagDesc = berthFlagDesc;
	}

	public void openDofD(HttpServletRequest request,
	        HttpServletResponse response, Object actn) throws Exception 
	{   
	    
	    Object headerBean = ((LocationAction) actn).getBean();  //  while type casting  you should give your own action class name : in these code given  RateAction
	    request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN", headerBean);
	    String lpk = request.getParameter("lpk");
	    String pk = request.getParameter("pk");
	    response.sendRedirect("LocationPositionAction?task=openDofD&lpk="+lpk+"&pk="+pk+"");
	//In  response.sendRedirect()  method you should give your own  DOD action class name : in these code given  RecursiveDetentionAction
	}
}
