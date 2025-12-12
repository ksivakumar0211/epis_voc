package controller.cargoOperation.transaction.iaEaClosure;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.iaEaClosure.IIaEaClosureSBeanGeneric;
import model.cargoOperation.transaction.iaEaClosure.IaEaClosureDummyHdrEBean;
import model.cargoOperation.transaction.iaEaClosure.IaEaClosureEBean;
import model.cargoOperation.transaction.iaEaClosure.IaEaClosureVslViewEBean;
import model.portOperation.transaction.rentalEndorsement.RentalEndorseHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.IaEaClosureEditViewEBean;
import model.view.IaEaClosureShowNewViewEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class IaEaClosureAction  extends CommonActionHandler  {
	
private static final long serialVersionUID = 1L;
	
	IIaEaClosureSBeanGeneric objLocalRemote = null;
	
	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.IA/EA Closure.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.IA/EA Closure.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.IA/EA Closure.Show";
	
	private IaEaClosureDummyHdrEBean bean;
	private IaEaClosureEBean dtlBean;
	
	public IaEaClosureAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDtl
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates Details
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateAddDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
	if (actn != null)
		{
			bean = ((IaEaClosureAction) actn).getBean();
		}
		String param=(bean.getVesselNo());
	
		ArrayList<Object> dtllist=(ArrayList<Object>)objLocalRemote.populateAddDtl(param);
	
	
	if (dtllist != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"dtl_grid_id",dtllist,IaEaClosureEBean.class.getName());
		
	}	
	ControllerUtil.multiEntryArrangeAll("dtl_grid_id", request, dtllist,actn);// M.E. ************************
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return "add";
}
	
	/*********************************************************************
	*
	* Method Name:			populateDtl
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates Details
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateEditDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
	if (actn != null)
		{
			bean = ((IaEaClosureAction) actn).getBean();
		}
		String param=(bean.getVesselNo());
	
		ArrayList<Object> dtllist=(ArrayList<Object>)objLocalRemote.populateEditDtl(param);
	
	
	if (dtllist != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"dtl_grid_id",dtllist,IaEaClosureEBean.class.getName());
		
	}	
	ControllerUtil.multiEntryArrangeAll("dtl_grid_id", request, dtllist,actn);// M.E. ************************
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return "add";
}
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IIaEaClosureSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("IaEaClosureSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IIaEaClosureSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-Jun-2012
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
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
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
	* Method Name:			add
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);			// M.E. 
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((IaEaClosureAction) actn).getBean();
		
		ControllerUtil.setAuditInfo(request, dtlBean);
				
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 dtlBean.setZone_id(zoneID);
		
		//Detail
		@SuppressWarnings("rawtypes")
		ArrayList dtlList = ControllerUtil.multiEntryCollectAll("dtl_grid_id",request);// M.E. ************************
		bean.setIaEabean(dtlList);
		
		Object ret = objLocalRemote.add(new Object[]{bean,zoneID});
		
		if (((String[])ret)[0].equals("success"))
		{
			((IaEaClosureAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,
					"IA/EA Closure Added Successfully");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error :"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}

		ControllerUtil.multiEntryClean(request);
		((IaEaClosureAction) actn).setBean(null);
		
		return show(request,response,actn);
	}

	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		//String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
//		this.getSession(zone);
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);		// M.E. ***********
		
		IaEaClosureShowNewViewEBean ret = (IaEaClosureShowNewViewEBean) objLocalRemote.getByPK(pkValArry[0]);
		bean= new IaEaClosureDummyHdrEBean();
		bean.setVesselNo(ret.getVessel_no());
		bean.setVesselName(ret.getVessel_name());
		
		ArrayList<Object> dtllist=(ArrayList<Object>)objLocalRemote.populateEditDtl(pkValArry[1]);
		
		
		if (dtllist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"dtl_grid_id",dtllist,IaEaClosureEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("dtl_grid_id", request, dtllist,actn);// M.E. ************************
				
		/*IaEaClosureEBean ret = (IaEaClosureEBean) objLocalRemote.getByPK(strPKs);
		bean= new IaEaClosureDummyHdrEBean();
		bean.setVesselNo(ret.getVessel_no());
		bean.setVesselName(ret.getVesselNameDesc());
		if (actn != null)
		{
			((IaEaClosureAction) actn).setDtlBean(ret);
		}*/
		
//		
//		//Detail Starts//
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList dtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getIaEabean().toArray(), IaEaClosureEBean.class.getName());
//		
//		ret.setIaEabean(null);
//		
//		if (ret != null) 
//		{			
//			ControllerUtil.setShowPageGridData(request,"dtl_grid_id",dtlList,IaEaClosureEBean.class.getName());
//			
//		}
//		ControllerUtil.multiEntryArrangeAll("dtl_grid_id", request, dtlList,actn);// M.E. ************************
				
		//Detail Ends//
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		return ControllerUtil.multiEntrySetForward(request, "edit"); 	// M.E. **************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-AUG-2011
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
			bean = ((IaEaClosureAction) actn).getBean();
			dtlBean =((IaEaClosureAction) actn).getDtlBean();
		}	
	
//			@SuppressWarnings("rawtypes")
//			ArrayList dtlList = ControllerUtil.multiEntryCollectAll("dtl_grid_id",request);// M.E. ************************
//			bean.setIaEabean(dtlList);
		dtlBean.setVessel_no(bean.getVesselNo());	
		Object ret = objLocalRemote.edit(dtlBean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"IA/EA Closure Modified Successfully");			
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return edit(request, response, actn);
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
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
		Object ret =null;
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		ret = objLocalRemote.delete(pkValArry[0]);
		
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
	* Method Name:			deleteDtl
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String deleteDtl(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
				
		
		String strPKs = (String) request.getParameter("pk");
		String pageNm = (String) request.getParameter("pageName");
		Object ret=null;
		if(pageNm.equalsIgnoreCase("edit"))
		{
			int count=Integer.parseInt(objLocalRemote.readOnlyDtl(strPKs).toString());
			if(count>0)
				{
					ArrayList al = new ArrayList();
					al.add("Cannot Deleted Endorsed Record");
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
					
					String[] gridIds={"dtl_grid_id"};
					String[] ebeanClassName={IaEaClosureEBean.class.getName()};
					
					try {
						ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}		
					
					return ControllerUtil.multiEntryGetForward(request);
				}
			else
			{
				ControllerUtil.multiEntryDelete(actn, IaEaClosureEBean.class, "dtl_grid_id", "bean", request);//M.E.
				ret = objLocalRemote.deleteDtl(strPKs);
			}
			if(ret==null || ((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Record Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			}
			else 
			{
				ArrayList al = new ArrayList();
				al.add("Cannot Deleted Record");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
			
			ControllerUtil.setActiveTag(request, "0");
			
			if(ControllerUtil.multiEntryGetForward(request).equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
			
			return ControllerUtil.multiEntryGetForward(request);
		}
		else
		{
			ControllerUtil.multiEntryDelete(actn, IaEaClosureEBean.class, "dtl_grid_id", "bean", request);//M.E.
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			return ControllerUtil.multiEntryGetForward(request);
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDtlOnAddPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDtlOnEditPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	@SuppressWarnings({ })
	public String okClickForDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		//String ret = okClickForDtl(request,response,actn);
		
		dtlBean = ((IaEaClosureAction) actn).getDtlBean();
		bean=((IaEaClosureAction) actn).getBean();
		
		String[] ret =  getDetail(dtlBean.getIa_ea_no());
		
		dtlBean.setAssess_total(ret[0]);
		dtlBean.setActual_total(ret[1]);
		dtlBean.setRefund_total(ret[2]);
	
		//ControllerUtil.multiEntryArrangeAll("dtl_grid_id", request, dtllist,actn);// M.E. ************************
		
		ControllerUtil.multiEntryAddEdit(actn,dtlBean,"dtl_grid_id",request,
				IaEaClosureEBean.class.getName(),null,null,null);// M.E.
		
		((IaEaClosureAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "0");
		String retrn = ControllerUtil.multiEntryGetForward(request);
		return retrn;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDtl
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		dtlBean = ((IaEaClosureAction) actn).getDtlBean();
		bean=((IaEaClosureAction) actn).getBean();
		
		ControllerUtil.multiEntryAddEdit(actn,dtlBean,"dtl_grid_id",request,
				IaEaClosureEBean.class.getName(),null,null,null);// M.E.
		
		((IaEaClosureAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "0");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	@SuppressWarnings("unchecked")
	public String onGridClickForDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		/*ControllerUtil.multiEntryGet(actn, ((IaEaClosureAction)actn).getDtlBean(), "dtl_grid_id", "bean", "dtlBean", request);
		String iaEaNo=dtlBean.getIa_ea_no();
		int count=Integer.parseInt(objLocalRemote.readOnlyDtl(iaEaNo).toString());
		if(count>0)9
		{
			this.enableDetailViewMode(request);
			ControllerUtil.setPageSuccessMessage(request,iaEaNo+" This IA/EA No is Already Endorsed");
		}*/
		
		//Detail
		@SuppressWarnings("rawtypes")
		ArrayList dtlList = ControllerUtil.multiEntryCollectAll("dtl_grid_id",request);// M.E. ************************
		bean.setIaEabean(dtlList);
		
		String strPKs = (String) request.getParameter("pk");
		
		IaEaClosureEditViewEBean ret = (IaEaClosureEditViewEBean) objLocalRemote.getGridDetail(strPKs);
		
		String endNo = ret.getEndorsement_no();
			
		if(endNo!=null)
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot be Modified as Endorsement is Already Done");
			try {
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			
			if (dtlList != null) 
			{
				
				ControllerUtil.setShowPageGridData(request,"dtl_grid_id",dtlList,IaEaClosureEBean.class.getName());
				
			}	
			
			ControllerUtil.multiEntryArrangeAll("dtl_grid_id", request, dtlList,actn);// M.E. ************************
			
			return "edit";
		}
		else
		{
			return onGridClickForDtl(request,response,actn);
		}
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDtl
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((IaEaClosureAction)actn).getDtlBean(), "dtl_grid_id", "bean", "dtlBean", request);
		ControllerUtil.setActiveTag(request, "0");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	// Form Validation starts.
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		27-APR-2012
	* Author Name:			Priyanka Bhattacharyya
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
		
	
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
	
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForDtlOnAddPage")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateDtlAddEdit(request, response, actn,"add");
		}		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForDtlOnEditPage")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateDtlAddEdit(request, response, actn,"edit");
		}
		
		return null;
	}
	

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-APR-2012
	* Author Name:			Priyanka Bhattacharyya
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((IaEaClosureAction) actn).getBean();
		}
		if (bean != null) {
		
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVesselNo(),"Vessel No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vesselNo",chkFldErrMsg);
				found = true;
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
		{	if(pageName.equals("edit"))
				return validateDtlAddEdit(request,response,actn,"edit");
			else
				return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateDtlAddEdit
	* Date of Creation:		27-APR-2012
	* Author Name:			Priyanka Bhattacharyya
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateDtlAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			dtlBean = ((IaEaClosureAction) actn).getDtlBean();
		}
		if (dtlBean != null) {
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getIa_ea_no(),"IA EA No.","M");
			if (chkFldErrMsg != null) {				
				addFieldError("dtlBean.ia_ea_no",chkFldErrMsg);
				found = true;
			}	
	
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getActual_quantity(),"Actual Quantity","PF#12,3");
			if (chkFldErrMsg != null) {				
				addFieldError("dtlBean.actual_quantity",chkFldErrMsg);
				found = true;
			}	
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getFiled_quantity(),"Filed Quantity","PF#12,3");
			if (chkFldErrMsg != null) {				
				addFieldError("dtlBean.filed_quantity",chkFldErrMsg);
				found = true;
			}	
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getActual_qty_mt(),"Actual Quantity MT","PF#12,3");
			if (chkFldErrMsg != null) {				
				addFieldError("dtlBean.actual_qty_mt",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getFiled_qty_mt(),"Filed Quantity MT","PF#12,3");
			if (chkFldErrMsg != null) {				
				addFieldError("dtlBean.filed_qty_mt",chkFldErrMsg);
				found = true;
			}
			
				
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getActual_fob_cif(),"Actual FOB/CIF","PF#12,2");
			if (chkFldErrMsg != null) {				
				addFieldError("dtlBean.actual_fob_cif",chkFldErrMsg);
				found = true;
			}	
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getFiled_fob_cif(),"Filed FOB/CIF","PF#12,2");
			if (chkFldErrMsg != null) {				
				addFieldError("dtlBean.filed_fob_cif",chkFldErrMsg);
				found = true;
			}	
			
			if(dtlBean.getActual_quantity().length()>0 && dtlBean.getFiled_quantity().length()>0)
			{
				Double actQuantity=(double) 0;
				try {
					actQuantity = Double.parseDouble(dtlBean.getActual_quantity());
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				Double filedQuantity=(double) 0;
				try {
					filedQuantity = Double.parseDouble(dtlBean.getFiled_quantity());
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				int diff=filedQuantity.compareTo(actQuantity);
				
				if(diff < 0)
				{
					addFieldError("dtlBean.actual_quantity","Actual Quantity is less than equal to Filed Quantity");
					found = true;
				}
			}
			
			if(dtlBean.getActual_fob_cif().length()>0 && dtlBean.getFiled_fob_cif().length()>0)
			{
				Double actFobCif=(double) 0;
				try {
					actFobCif=Double.parseDouble(dtlBean.getActual_fob_cif());
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
					Double filedFobCif=(double) 0;
					try {
						filedFobCif = Double.parseDouble(dtlBean.getFiled_fob_cif());
					} catch (NumberFormatException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					int diff=filedFobCif.compareTo(actFobCif);
					
					if(diff < 0)
					{
						addFieldError("dtlBean.actual_fob_cif","Actual FOB/CIF is less than equal to Filed FOB/CIF");
						found = true;
					}
				
			}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
	
		ControllerUtil.setActiveTag(request, "0");
		if (found)
		{		
			String[] gridIds={"dtl_grid_id"};
			String[] ebeanClassName={IaEaClosureEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		//String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		//this.getSession(zone);
		
		
		
		// Commented By Soumita on 01.08.2013 as per new spec sent by Subhabrata Da
		
		/*String iaEa =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);
		String chaName =  ControllerUtil.getFieldValueFrmFilteredSearch("cha_name",request);
		String cargoName =  ControllerUtil.getFieldValueFrmFilteredSearch("cargoNameDesc",request);
		String filedQty =  ControllerUtil.getFieldValueFrmFilteredSearch("filed_quantity",request);
		String filedUom =  ControllerUtil.getFieldValueFrmFilteredSearch("filed_uom_desc",request);
		String filedQtyMt =  ControllerUtil.getFieldValueFrmFilteredSearch("filed_qty_mt",request);
		//String assPkgs =  ControllerUtil.getFieldValueFrmFilteredSearch("assNoOfPackages",request);
		String filedFobCif =  ControllerUtil.getFieldValueFrmFilteredSearch("filed_fob_cif",request);
		String actQty =  ControllerUtil.getFieldValueFrmFilteredSearch("actual_quantity",request);
		String actUom =  ControllerUtil.getFieldValueFrmFilteredSearch("actual_uom_desc",request);
		String actQtyMt =  ControllerUtil.getFieldValueFrmFilteredSearch("actual_qty_mt",request);
		//String actPkgs =  ControllerUtil.getFieldValueFrmFilteredSearch("actualNoOfPackages",request);
		String actFobCif =  ControllerUtil.getFieldValueFrmFilteredSearch("actual_fob_cif",request);*/
		
		
		
		/*String[] obArry = {
				iaEa,chaName,cargoName,filedQty,filedUom,filedQtyMt,filedFobCif,actQty,actUom,actQtyMt,actFobCif,
				sesInfo.getUserInfo().getUser_id(),sesInfo.getUserInfo().getSelectedZoneID()
			 };*/	
		/* Commenting Ends : Soumita */
		
		/* Added By Soumita on 01.08.2013 as per new spec sent by Subhabrata Da */
		String vessel_no =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
		String vessel_name =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
		String arrival_date =  ControllerUtil.getFieldValueFrmFilteredSearch("arrival_date_s",request);
		String sailed_dt =  ControllerUtil.getFieldValueFrmFilteredSearch("sailed_dt_s",request);
		
		String[] obArry = {
				vessel_no,vessel_name,arrival_date,sailed_dt,
				sesInfo.getUserInfo().getUser_id(),sesInfo.getUserInfo().getSelectedZoneID()
			 };
		/* Adding Ends: Soumita */
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,IaEaClosureShowNewViewEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNo
	* Date of Creation:		09-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNo(zoneID);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, IaEaClosureVslViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
		public String lookUpAutoVesselNo(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoVesselNo(new String[]{"vessel_no","%"+request.getParameter("term")+"%"
																												,"zoneId",zoneID}));
			return "ajaxReturn";
		}
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//

	
	private void enableDetailViewMode(HttpServletRequest request) {
		request.setAttribute("_PAGE_DETAIL_VIEW_MODE_ENABLED", "true");
	}
	
	/*********************************************************************
	*
	* Method Name:			getConvertedQuantity
	* Date of Creation:		21-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To get Converted Quantity
	*
	********************************************************************/
	
	public String getConvertedQuantity(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String pageName = (String) request.getParameter("pageName");
		String quantity=request.getParameter("quantity");
		String uom=request.getParameter("uom");
		String qtyMt=request.getParameter("qtyMt");
		String cargoCode=request.getParameter("cargoCode");

		Object[] param={uom,quantity,qtyMt,"1",cargoCode};
		
		if (!quantity.equalsIgnoreCase("") && !uom.equalsIgnoreCase("")) {
			String ret = objLocalRemote.getConvertedQuantity(param).toString();
			String data=ret+"|||"+quantity;
			ControllerUtil.setAjaxReturnData(request,response,data);
			return "ajaxReturn";
		}
		ControllerUtil.setAjaxReturnData(request,response,"|||");
		return "ajaxReturn";
	}
	
	
	public void getSession(String zone_id) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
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
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
/////////////////////////////////////////////////////////////
	
	
	public IaEaClosureDummyHdrEBean getBean() {
		return bean;
	}


	public void setBean(IaEaClosureDummyHdrEBean bean) {
		this.bean = bean;
	}


	public IaEaClosureEBean getDtlBean() {
		return dtlBean;
	}


	public void setDtlBean(IaEaClosureEBean dtlBean) {
		this.dtlBean = dtlBean;
	}


	// Added by Soumita on 26-AUG-2013 as per new spec sent by Subhabrata da
	/*********************************************************************
	*
	* Method Name:			batchEndorse
	* Date of Creation:		26-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object batchEndorseAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((IaEaClosureAction) actn).getBean();
		}
				 
		dtlBean.setVessel_no(bean.getVesselNo());
		
		//Detail
		@SuppressWarnings("rawtypes")
		ArrayList dtlList = ControllerUtil.multiEntryCollectAll("dtl_grid_id",request);// M.E. ************************
		bean.setIaEabean(dtlList);
		
		Object ret = objLocalRemote.batchEndorse(dtlBean);
				
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"IA/EA Closure Added Successfully");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error :"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}
				
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			callAddSave
	* Date of Creation:		26-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object callAddSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.setAuditInfo(request, dtlBean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
 		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		//Detail
		@SuppressWarnings("rawtypes")
		ArrayList dtlList = ControllerUtil.multiEntryCollectAll("dtl_grid_id",request);// M.E. ************************
		bean.setIaEabean(dtlList);
		
		if (dtlList != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"dtl_grid_id",dtlList,IaEaClosureEBean.class.getName());
			
		}	
		
		ControllerUtil.multiEntryArrangeAll("dtl_grid_id", request, dtlList,actn);// M.E. ************************
		
		objLocalRemote.add(new Object[]{bean,zoneID});
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		request.setAttribute("_POP_UP_MSG","true");
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			callEditSave
	* Date of Creation:		26-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object callEditSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.setAuditInfo(request, dtlBean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
 		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 dtlBean.setZone_id(zoneID);
		
		//Detail
		@SuppressWarnings("rawtypes")
		ArrayList dtlList = ControllerUtil.multiEntryCollectAll("dtl_grid_id",request);// M.E. ************************
		bean.setIaEabean(dtlList);
		
		if (dtlList != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"dtl_grid_id",dtlList,IaEaClosureEBean.class.getName());
			
		}	
		
		ControllerUtil.multiEntryArrangeAll("dtl_grid_id", request, dtlList,actn);// M.E. ************************
		
		objLocalRemote.edit(new Object[]{bean,zoneID});
		
//		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		request.setAttribute("_POP_UP_MSG","true");
//		
//		return "add";
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		request.setAttribute("_POP_UP_MSG","true");
		
		return "edit";

	}
	
	/*********************************************************************
	*
	* Method Name:			batchEndorse
	* Date of Creation:		26-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object batchEndorseEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((IaEaClosureAction) actn).getBean();
		}
			
		ControllerUtil.setAuditInfo(request, dtlBean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 String user = sesInfo.getUserInfo().getCreated_by();
		 dtlBean.setZone_id(zoneID);
		 dtlBean.setCreated_by(user);
		 
		dtlBean.setVessel_no(bean.getVesselNo());
		
		//Detail
		@SuppressWarnings("rawtypes")
		ArrayList dtlList = ControllerUtil.multiEntryCollectAll("dtl_grid_id",request);// M.E. ************************
		bean.setIaEabean(dtlList);
		
		Object ret = objLocalRemote.batchEndorse(dtlBean);
				
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"IA/EA Closure Modified Successfully");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error :"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "edit");  //M.E
		}
				
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onClickCancelButton
	* Date of Creation:		30-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	public Object onClickCancelButton(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	public String[] getDetail(String ia_ea_no) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" select assess_total,actual_total,refund_total "+
					" from PO_IAEA_IGM_EGM_EDIT_VW "+
					" where ia_ea_no='"+ia_ea_no+"' ";
					
		
		String str1 = "";
		String str2 = "";
		String str3 = "";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
			
			while(rs1!=null && rs1.next()){
				str1 = rs1.getString(1);
				str2 = rs1.getString(2);
				str3 = rs1.getString(3);
				}
			
			rs1.close();
			stmt1.close();
			pstmt.close();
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
		
		return new String[] {str1,str2,str3};
	}
}

