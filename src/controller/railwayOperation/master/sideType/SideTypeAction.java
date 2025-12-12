package controller.railwayOperation.master.sideType;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.master.sideType.SideEBean;
import model.railwayOperation.master.sideType.ISideTypeSBeanGeneric;
import model.railwayOperation.master.sideType.SideTypeEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SideTypeAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	ISideTypeSBeanGeneric objLocalRemote = null;
	private SideTypeEBean bean;
	private SideEBean sidebean;
	
	public SideTypeEBean getBean() {
		return bean;
	}
	public void setBean(SideTypeEBean bean) {
		this.bean = bean;
	}
	
	public SideEBean getSidebean() {
		return sidebean;
	}
	public void setSidebean(SideEBean sidebean) {
		this.sidebean = sidebean;
	} 
	
	private ArrayList<CntCombo> sideTypedelFlagDesc;
	private ArrayList<CntCombo> sidedelFlagDesc;
	public ArrayList<CntCombo> getSidedelFlagDesc() {
		return sidedelFlagDesc;
	}
	public void setSidedelFlagDesc(ArrayList<CntCombo> sidedelFlagDesc) {
		this.sidedelFlagDesc = sidedelFlagDesc;
	}
	private ArrayList<CntCombo> flgLocDesc;
	private ArrayList<CntCombo> flgDelDesc;
	
	public ArrayList<CntCombo> getFlgDelDesc() {
		return flgDelDesc;
	}
	public void setFlgDelDesc(ArrayList<CntCombo> flgDelDesc) {
		this.flgDelDesc = flgDelDesc;
	}
	
	public ArrayList<CntCombo> getSideTypedelFlagDesc() {
		return sideTypedelFlagDesc;
	}
	public void setSideTypedelFlagDesc(ArrayList<CntCombo> sideTypedelFlagDesc) {
		this.sideTypedelFlagDesc = sideTypedelFlagDesc;
	}
	public ArrayList<CntCombo> getFlgLocDesc() {
		return flgLocDesc;
	}
	public void setFlgLocDesc(ArrayList<CntCombo> flgLocDesc) {
		this.flgLocDesc = flgLocDesc;
	}
	
	
	public SideTypeAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		sideTypedelFlagDesc = new ArrayList<CntCombo>();
		sidedelFlagDesc = new ArrayList<CntCombo>();
		
		sideTypedelFlagDesc.add(new CntCombo("N", "Yes"));
		sideTypedelFlagDesc.add(new CntCombo("Y", "No")); 
		
		sidedelFlagDesc.add(new CntCombo("N", "Yes"));
		sidedelFlagDesc.add(new CntCombo("Y", "No")); 
		
		flgLocDesc = new ArrayList<CntCombo>();
		flgLocDesc.add(new CntCombo("I", "Inside"));
		flgLocDesc.add(new CntCombo("O", "Outside"));
		
		flgDelDesc = new ArrayList<CntCombo>();
		flgDelDesc.add(new CntCombo("N", "Yes"));
		flgDelDesc.add(new CntCombo("Y", "No"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.railwayOperation.ISideTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISideTypeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SideTypeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISideTypeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,SideTypeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Add");		

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((SideTypeAction) actn).getBean();
			
		}

		@SuppressWarnings("rawtypes")
		ArrayList SideList = ControllerUtil.multiEntryCollectAll("Side_grid_id",request);// M.E. ************************
		bean.setSideEBean(SideList);
		
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Side Type Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Add");
		}
		ControllerUtil.multiEntryClean(request);
		((SideTypeAction) actn).setBean(null);
		
	
		return show(request,response,actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");

		
		SideTypeEBean ret = (SideTypeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((SideTypeAction) actn).setBean(ret);			
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		
		//Side tab
        @SuppressWarnings("rawtypes")
		ArrayList SideList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getSideEBean().toArray(), SideEBean.class.getName());
		ret.setSideEBean(null);
		
		
		if (ret != null) {
		ControllerUtil.setShowPageGridData(request,"Side_grid_id",SideList,SideEBean.class.getName());
		}
		
		ControllerUtil.multiEntryArrangeAll("Side_grid_id", request, SideList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Edit");
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((SideTypeAction) actn).getBean();
		}
		
			
		/********************************
		 * MULTI ENTRY START
		 *********************************/
		
		SideTypeEBean oldBean = (SideTypeEBean) objLocalRemote.getByPK(bean.getSide_type_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		@SuppressWarnings("rawtypes")
		ArrayList SideList = ControllerUtil.multiEntryCollectAll("Side_grid_id",request);// M.E. ************************
		bean.setSideEBean(SideList);
		
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Side Type Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Edit");
		}
		
		ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Show");
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		20-JUL-2012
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
	* Date of Creation:		20-JUL-2012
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
				
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "add");
		}

		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForSideOnAddPage")) 
		{
			return validateSideAddEdit(request, response, atn, "add");
		}
		
					/* ****************************
					 * Edit PAGE VALIDATION Starts *
					 * ****************************/
			
			if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
			{
			return validateAddEdit(request, response, atn, "edit");
			}
			
			/* EDIT PAGE :: DETAIL VALIDATION STARTS */
			
			if (vTask != null && vTask.equals("onOkClickForSideOnEditPage")) 
			{
			return validateSideAddEdit(request, response, atn, "edit");
			}

         return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateSideAddEdit
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Validate the Add/Edit Page of Service. 
	*
	********************************************************************/
	
	//----------------------	Detail-----------------------------------------------
		private Object validateSideAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		
		String chkFldErrMsg = null;
		if (actn != null)
		{
			sidebean = ((SideTypeAction) actn).getSidebean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
					
			/* 'Side' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(sidebean.getSide_desc(),"Side","M");
			if (chkFldErrMsg != null) {				
				addFieldError("sidebean.side_desc",chkFldErrMsg);
				found = true;
			}
			/* 'Side' Field validation Ends */
		}
			
			ControllerUtil.setActiveTag(request, "1");
			
			if (found)
			{		
				String[] gridId={"Side_grid_id"};
				String[] ebeanClassName={SideEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Add");	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Edit");	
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
		* Date of Creation:		20-JUL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		* Outputs:				Object
		* Purpose:				Validate the Add/Edit Page of Service Type.  
		*
		********************************************************************/
		//----------------------  Header -----------------------------------------------	
		private Object validateAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) 
		{
			// TODO Auto-generated method stub
			
			boolean found = false;
			String chkFldErrMsg = null;
			if (actn != null)
			{
				bean = ((SideTypeAction) actn).getBean();
			}

			if (bean != null) 
			{
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
						
				/* 'Side Type' Field validation Starts */
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSide_type_desc(),"Side Type","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.side_type_desc",chkFldErrMsg);
					found = true;
				}
				/* 'Side Type' Field validation Ends */
			
			
			/* ~~~~~~~~~~~~~~~~~~~~~
			 * Detail Validations :: 
			 * ~~~~~~~~~~~~~~~~~~~~~
			 * The following parts Validates that at least one record exists for each detail,
			 * When the User Wants to Submit the record Permanently...
			 * ------------------------------------------------------------------------------*/
			if(bean.getSide_type_desc()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList SideList = ControllerUtil.multiEntryCollectAll("Side_grid_id",request);// M.E. ************************
					
					
					if(SideList.size() <= 0) /* Side Validations */
					{
						if(bean.getSide_type_desc() == null || bean.getSide_type_desc().length() <= 0)
						{
							ControllerUtil.setActiveTag(request, "0");
						}
						else
						{
						   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Side Detail ");
											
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
					String[] gridId={"Side_grid_id"};
					String[] ebeanClassName={SideEBean.class.getName()};
					
					try {
						ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}			
					if(pageName.equals("add"))
					{
					  ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Add");	
					}
					else if(pageName.equals("edit"))
					{
					  ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Edit");	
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
		* Method Name:			onOkClickForSideOnAddPage
		* Date of Creation:		20-JUL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Service Tab of Add Page.
		*
		********************************************************************/
		
		public String onOkClickForSideOnAddPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"add");
			
			String ret = onOkClickForSide(request,response,actn);
			ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Add");
			return ret;
			
		}	
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForSideOnEditPage
		* Date of Creation:		20-JUL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Service Tab Detail  Tab of Edit Page.
		*
		********************************************************************/
		
		public String onOkClickForSideOnEditPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			
			String ret = onOkClickForSide(request,response,actn);
			ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Edit");
			return ret;
			
		}
		/*********************************************************************
		*
		* Method Name:			onOkClickForSide
		* Date of Creation:		20-JUL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				It is a common method for onOkClickForSideOnAddPage() and onOkClickForSideOnEditPage() method for Add and Edit page respectively.
		*
		********************************************************************/
		
		private String onOkClickForSide(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			sidebean = ((SideTypeAction) actn).getSidebean();
			
			bean = ((SideTypeAction) actn).getBean();
			if(bean.getFlg_del()==null || bean.getFlg_del().equals("Y"))
			{
				String[] otherGridIds = null;
				String[] otherEBeans = null;
					
				ControllerUtil.multiEntryAddEdit(actn,sidebean,"Side_grid_id",request,
						SideEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
				
				((SideTypeAction) actn).setSidebean(null);
				ControllerUtil.setActiveTag(request, "1");
			}
			else if(bean.getFlg_del().equals("Y"))
			{
				if(sidebean.getFlg_del().equals("Y"))
				{
					String[] otherGridIds = null;
					String[] otherEBeans = null;
						
					ControllerUtil.multiEntryAddEdit(actn,sidebean,"Side_grid_id",request,
							SideEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
					
					((SideTypeAction) actn).setSidebean(null);
					ControllerUtil.setActiveTag(request, "1");
					return ControllerUtil.multiEntryGetForward(request);//M.E.
				}
				ControllerUtil.setActiveTag(request, "0");
				addFieldError("bean.del_flag","New/Existing sides cannot be added/activated untill this Side Type is Active.Please Activate it first");
			   ((SideTypeAction) actn).setSidebean(null);
				return edit(request,response,actn);
			}

			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		/*********************************************************************
		*
		* Method Name:			onGridClickForSide
		* Date of Creation:		20-JUL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Page.
		*
		********************************************************************/
			
		public String onGridClickForSide(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			ControllerUtil.multiEntryGet(actn, ((SideTypeAction)actn).getSidebean(), "Side_grid_id", "bean", "sidebean", request);//SB:ME
			ControllerUtil.setActiveTag(request, "1");
			
			String[] gridIds=null;
			String[] ebeanClassName= null;

				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				if(ControllerUtil.multiEntryGetForward(request).equals("add"))
				{
				ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Add");
				}
				else
				{
				ControllerUtil.setPageName(request, "RailwayOperation.Master.Side Type.Edit");
				}
				return ControllerUtil.multiEntryGetForward(request);

			
		}
}
