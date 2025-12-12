package controller.vessel.master.uomclass;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import model.vessel.master.uomclass.IUOMClassSBeanGeneric;
import model.vessel.master.uomclass.UOMClassEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;



public class UOMClassAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IUOMClassSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> uomclassdelFlagDesc,uomdelFlagDesc;
	private UOMClassEBean bean;
	private UOMEBean uombean;

	public UOMEBean getUombean() {
		return uombean;
	}
	public void setUombean(UOMEBean uombean) {
		this.uombean = uombean;
	}
	public UOMClassEBean getBean() {
		return bean;
	}
	public void setBean(UOMClassEBean bean) {
		this.bean = bean;
	}
		
	public ArrayList<CntCombo> getUomclassdelFlagDesc() {
		return uomclassdelFlagDesc;
	}
	public void setUomclassdelFlagDesc(ArrayList<CntCombo> uomclassdelFlagDesc) {
		this.uomclassdelFlagDesc = uomclassdelFlagDesc;
	}
	public ArrayList<CntCombo> getUomdelFlagDesc() {
		return uomdelFlagDesc;
	}
	public void setUomdelFlagDesc(ArrayList<CntCombo> uomdelFlagDesc) {
		this.uomdelFlagDesc = uomdelFlagDesc;
	}
	public UOMClassAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		uomclassdelFlagDesc = new ArrayList<CntCombo>();
		uomdelFlagDesc = new ArrayList<CntCombo>();
			
		uomclassdelFlagDesc.add(new CntCombo("N", "Yes"));
		uomclassdelFlagDesc.add(new CntCombo("Y", "No")); 
		
		uomdelFlagDesc.add(new CntCombo("N", "Yes"));
		uomdelFlagDesc.add(new CntCombo("Y", "No")); 
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IUOMClassSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("UOMClassSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IUOMClassSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-APR-2012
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
//
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,UOMClassEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
	
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Add");		

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		20-APR-2012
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
			bean = ((UOMClassAction) actn).getBean();
			
		}
		
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String agentCd = sesInfo.getUserInfo().getAgent_cd();
//		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		@SuppressWarnings("rawtypes")
		ArrayList UOMList = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
		bean.setUomEBean1(UOMList);	
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		ControllerUtil.setAuditInfo(request, bean);
		
		

		/* Hard Code Start */
//		bean.setCreated_by("A0001");
//		bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"UOM Class Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
			ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Add");
		}
		
		((UOMClassAction) actn).setBean(null);
		
	
		
		return show(request,response,actn); // Forward name
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
		
		if(strPK.equals(""))
		{
			strPK = bean.getUom_class_cd();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		UOMClassEBean ret = (UOMClassEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((UOMClassAction) actn).setBean(ret);
		}
		
		  @SuppressWarnings("rawtypes")
			ArrayList UOMList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getUomEBean1().toArray(), UOMEBean.class.getName());
			
			
			ret.setUomEBean1(null);
			
			
			if (ret != null) {
				
				
				ControllerUtil.setShowPageGridData(request,"UOM_grid_id",UOMList,UOMEBean.class.getName());
				
			}
			
			ControllerUtil.multiEntryArrangeAll("UOM_grid_id", request, UOMList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Edit");
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-APR-2012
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
			bean = ((UOMClassAction) actn).getBean();
		}
		
		/********************************
		 * MULTI ENTRY START
		 *********************************/
				
		@SuppressWarnings("rawtypes")
		ArrayList UOMList = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
		bean.setUomEBean1(UOMList);
		
		
		UOMClassEBean oldBean = (UOMClassEBean) objLocalRemote.getByPK(bean.getUom_class_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"UOM Class Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Edit");
		}
		
		ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Show");
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		20-APR-2012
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
	* Date of Creation:		20-APR-2012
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
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

					if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
					return validateAddEdit(request, response, actn, "add");
					}
					
					/* ADD PAGE :: DETAIL VALIDATION STARTS */
					
					if (vTask != null && vTask.equals("onOkClickForUOMOnAddPage")) 
					{
					return validateUOMAddEdit(request, response, actn, "add");
					}
					
		/* ****************************
		 * Edit PAGE VALIDATION Starts *
		 * ****************************/
					
					if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
					{
					return validateAddEdit(request, response, actn, "edit");
					}
					
					/* EDIT PAGE :: DETAIL VALIDATION STARTS */
					
					if (vTask != null && vTask.equals("onOkClickForUOMOnEditPage")) 
					{
					return validateUOMAddEdit(request, response, actn, "edit");
					}
					
					return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateUOMAddEdit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Validate the Add/Edit Page of Service. 
	*
	********************************************************************/
	
	//----------------------	Detail-----------------------------------------------
		private Object validateUOMAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
			
  
		
		if (actn != null)
		{
			uombean = ((UOMClassAction) actn).getUombean();
		}

		if (uombean != null) 
		{
//			Boolean isDulpicate=objLocalRemote.checkDuplicateUOMPK(uombean.getUom_cd(), pageName);
//			if(isDulpicate){
//				addFieldError("uombean.uom_cd","Duplicate UOM Code");
//				found = true;
//			}
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
//			
//			/* 'UOM ' Field validation Starts */
//			if (uombean.getUom_cd() == null || uombean.getUom_cd().length() <= 0) {
//				addFieldError("uombean.uom_cd","UOM Code is required.");
//				found = true;
//			}
//			/* 'UOM ' Field validation Ends */
					
			/* 'UOM' Field validation Starts */
			if (uombean.getUom_desc() == null || uombean.getUom_desc().length() <= 0) {
				addFieldError("uombean.uom_desc","UOM Description is required.");
				found = true;
			}
			/* 'UOM' Field validation Ends */
		}
			
			ControllerUtil.setActiveTag(request, "1");
			
			if (found)
			{		
				String[] gridId={"UOM_grid_id"};
				String[] ebeanClassName={UOMEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Add");	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Edit");	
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
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((UOMClassAction) actn).getBean();
		}

		if (bean != null) 
		{
			
					
					/* ***************************************
					 * Mandatory Field Validation Starts 
					 * *************************************** */
					
					/* 'UOMClass' Field validation Starts */
//					if (bean.getUom_class_cd() == null || bean.getUom_class_cd().length() <= 0) {
//						addFieldError("bean.uom_class_cd","UOM Class Code is required.");
//						found = true;
//					}
					/* 'UOMClass ' Field validation Ends */
							
					/* 'UOMClass' Field validation Starts */
					if (bean.getUom_class_desc() == null || bean.getUom_class_desc().length() <= 0) {
						addFieldError("bean.uom_class_desc","UOM Class Description is required.");
						found = true;
					}
					/* 'UOMClass' Field validation Ends */
					
					
				
		
				/* ~~~~~~~~~~~~~~~~~~~~~
				 * Detail Validations :: 
				 * ~~~~~~~~~~~~~~~~~~~~~
				 * The following parts Validates that atleast one record exists for each detail,
				 * When the User Wants to Submit the record Permanently...
				 * ------------------------------------------------------------------------------*/
				if(bean.getUom_class_cd()!= null)
				{				
					try {
						
//						Boolean isDulpicate=objLocalRemote.checkDuplicateUOMClassPK(bean.getUom_class_cd(), pageName);
//						if(isDulpicate){
//							addFieldError("bean.uom_class_cd","Duplicate UOM Class Code");
//							found = true;
//						}else
//						{
						
								@SuppressWarnings("rawtypes")
								ArrayList UOMList = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
								
								
								if(UOMList.size() <= 0) /* Service Validations */
								{
									if(bean.getUom_class_cd() == null || bean.getUom_class_cd().length() <= 0 || bean.getUom_class_desc() == null || bean.getUom_class_desc().length() <= 0)
									{
										ControllerUtil.setActiveTag(request, "0");
									}
									else
									{
									   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One UOM Detail ");
														
									   ControllerUtil.setActiveTag(request, "1");
									   found = true;
									}
								}
							
//						}
					 } 
					 catch (Exception e)
					 {
						// TODO Auto-generated catch block
						e.printStackTrace();
					 }
				}
		        /* Detail Validations */
				
				
     }	
	
			if (found)
			{		
				String[] gridId={"UOM_grid_id"};
				String[] ebeanClassName={UOMEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Add");	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Edit");	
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
	* Method Name:			onOkClickForUOMOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on UOM Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForUOMOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		
		String ret = onOkClickForUOM(request,response,actn);
		ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Add");
		//request.getSession().setAttribute("READONLY", "noreadonly");
		return ret;
		
	}	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForUOMOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on UOM Tab Detail  Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForUOMOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		
		String ret = onOkClickForUOM(request,response,actn);
		ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Edit");
		//request.getSession().setAttribute("READONLY", "noreadonly");
		return ret;
		
	}
	/*********************************************************************
	*
	* Method Name:			onOkClickForUOM
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForUOMOnAddPage() and onOkClickForUOMOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
//		Boolean isDulpicate =true;
//		uombean = ((UOMClassAction) actn).getUombean();
//		bean = ((UOMClassAction) actn).getBean();
//		String page = (String)request.getSession().getAttribute("PAGE");
//		String nonreadonly = (String)request.getSession().getAttribute("READONLY");
//	  if(nonreadonly==null || nonreadonly.equals("noreadonly"))
//	  {
//		if (uombean != null) 
//		{
//			
//					isDulpicate=objLocalRemote.checkDuplicateUOMPK(uombean.getUom_cd(), page);
//					if(isDulpicate){
//						ControllerUtil.setActiveTag(request, "1");
//						addFieldError("uombean.uom_cd","Duplicate UOM Code exist in the system");
//						if(page.equals("add"))
//						{
//							@SuppressWarnings("rawtypes")
//							ArrayList UOMList2 = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
//							ControllerUtil.setShowPageGridData(request, "UOM_grid_id", UOMList2, UOMEBean.class.getName());
//							
//							
//							return ControllerUtil.multiEntryGetForward(request);//M.E.
//
//						}
//						else if(page.equals("edit"))
//						{
//						
//							@SuppressWarnings("rawtypes")
//							ArrayList UOMList2 = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
//							ControllerUtil.setShowPageGridData(request, "UOM_grid_id", UOMList2, UOMEBean.class.getName());
//							
//							
//							return ControllerUtil.multiEntryGetForward(request);//M.E.
//						}
//						
//					}
//					
//					
//		}
//	  }	
//		@SuppressWarnings("rawtypes")
//		ArrayList UOMList = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
//		
//		//bean.setUomEBean1(UOMList);	
//		for(int i=0;i<UOMList.size();i++)
//		{
//			UOMEBean uomEBean = (UOMEBean)UOMList.get(i);
//			String uom_cd=uomEBean.getUom_cd();
//
//				String readonly= (String)request.getSession().getAttribute("READONLY");
//				if(readonly==null)
//				{
//					String[] otherGridIds = null;
//					String[] otherEBeans = null;
//						
//					ControllerUtil.multiEntryAddEdit(actn,uombean,"UOM_grid_id",request,
//							UOMEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
//					
//					((UOMClassAction) actn).setUombean(null);
//					ControllerUtil.setActiveTag(request, "1");
//					return ControllerUtil.multiEntryGetForward(request);//M.E.
//				}
//				else if(readonly.equals("readonly"))
//				{  
//					if(bean.getDel_flag()==null || bean.getDel_flag().equals("N"))
//					{
//						String[] otherGridIds = null;
//						String[] otherEBeans = null;
//							
//						ControllerUtil.multiEntryAddEdit(actn,uombean,"UOM_grid_id",request,
//								UOMEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
//						
//						((UOMClassAction) actn).setUombean(null);
//						ControllerUtil.setActiveTag(request, "1");
//						return ControllerUtil.multiEntryGetForward(request);//M.E
//					}
//					else if(bean.getDel_flag().equals("Y"))
//					{
//						if(uombean.getDel_flag().equals("Y"))
//						{
//							String[] otherGridIds = null;
//							String[] otherEBeans = null;
//								
//							ControllerUtil.multiEntryAddEdit(actn,uombean,"UOM_grid_id",request,
//									UOMEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
//							
//							((UOMClassAction) actn).setUombean(null);
//							ControllerUtil.setActiveTag(request, "1");
//							return ControllerUtil.multiEntryGetForward(request);//M.E.
//						}
//						ControllerUtil.setActiveTag(request, "0");
//						addFieldError("bean.del_flag","New/Existing UOM cannot be added/activated untill this UOM Class is Active.Please Activate it first");
//					   ((UOMClassAction) actn).setUombean(null);
//					   @SuppressWarnings("rawtypes")
//						ArrayList UOMList2 = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
//						ControllerUtil.setShowPageGridData(request, "UOM_grid_id", UOMList2, UOMEBean.class.getName());
//						
//						
//						return ControllerUtil.multiEntryGetForward(request);//M.E.
//					}
//				}
//
//				if(uombean.getUom_cd().equals(uom_cd))
//				{
//					ControllerUtil.setActiveTag(request, "1");
//					addFieldError("uombean.uom_cd","Duplicate UOM Code.This is already entered in the grid in this session,but not saved in the system");
//					
//					@SuppressWarnings("rawtypes")
//					ArrayList UOMList2 = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
//					ControllerUtil.setShowPageGridData(request, "UOM_grid_id", UOMList2, UOMEBean.class.getName());
//					
//					
//					//return edit(request,response,actn);
//					return ControllerUtil.multiEntryGetForward(request);//M.E.
//               					
//				}
//				
//		}
//		
//		if(UOMList.size()==0)
//		{
//			String[] otherGridIds = null;
//			String[] otherEBeans = null;
//				
//			ControllerUtil.multiEntryAddEdit(actn,uombean,"UOM_grid_id",request,
//					UOMEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
//			
//			((UOMClassAction) actn).setUombean(null);
//			ControllerUtil.setActiveTag(request, "1");
//			return ControllerUtil.multiEntryGetForward(request);//M.E.
//		}else
//		{
//			if(bean.getDel_flag()==null || bean.getDel_flag().equals("N"))
//			{
//				String[] otherGridIds = null;
//				String[] otherEBeans = null;
//					
//				ControllerUtil.multiEntryAddEdit(actn,uombean,"UOM_grid_id",request,
//						UOMEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
//				
//				((UOMClassAction) actn).setUombean(null);
//				ControllerUtil.setActiveTag(request, "1");
//			}
//			else if(bean.getDel_flag().equals("Y"))
//			{
//				if(uombean.getDel_flag().equals("Y"))
//				{
//					String[] otherGridIds = null;
//					String[] otherEBeans = null;
//						
//					ControllerUtil.multiEntryAddEdit(actn,uombean,"UOM_grid_id",request,
//							UOMEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
//					
//					((UOMClassAction) actn).setUombean(null);
//					ControllerUtil.setActiveTag(request, "1");
//					return ControllerUtil.multiEntryGetForward(request);//M.E.
//				}
//				ControllerUtil.setActiveTag(request, "0");
//				addFieldError("bean.del_flag","New/Existing UOM cannot be added/activated untill this UOM Class is Active.Please Activate it first");
//			   ((UOMClassAction) actn).setUombean(null);
//			   @SuppressWarnings("rawtypes")
//				ArrayList UOMList2 = ControllerUtil.multiEntryCollectAll("UOM_grid_id",request);// M.E. ************************
//				ControllerUtil.setShowPageGridData(request, "UOM_grid_id", UOMList2, UOMEBean.class.getName());
//			}
//			
//		}
//		
	
		
		uombean = ((UOMClassAction) actn).getUombean();
		
		bean = ((UOMClassAction) actn).getBean();
		if(bean.getDel_flag()==null || bean.getDel_flag().equals("N"))
		{
			String[] otherGridIds = null;
			String[] otherEBeans = null;
				
			ControllerUtil.multiEntryAddEdit(actn,uombean,"UOM_grid_id",request,
					UOMEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
			
			((UOMClassAction) actn).setUombean(null);
			ControllerUtil.setActiveTag(request, "1");
		}
		else if(bean.getDel_flag().equals("Y"))
		{

			if(uombean.getDel_flag().equals("Y"))
			{
				String[] otherGridIds = null;
				String[] otherEBeans = null;
					
				ControllerUtil.multiEntryAddEdit(actn,uombean,"UOM_grid_id",request,
						UOMEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
				
				((UOMClassAction) actn).setUombean(null);
				ControllerUtil.setActiveTag(request, "1");
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			ControllerUtil.setActiveTag(request, "0");
			addFieldError("bean.del_flag","New/Existing UOM cannot be added/activated untill this UOM Class is Active.Please Activate it first");
		   ((UOMClassAction) actn).setUombean(null);
			return edit(request,response,actn);
		}
	
		return ControllerUtil.multiEntryGetForward(request);//M.E.
		
//		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForUOM
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn,((UOMClassAction)actn).getUombean(),"UOM_grid_id","bean","uombean",request);//SB:ME
		ControllerUtil.setActiveTag(request, "1");
	//	request.getSession().setAttribute("READONLY", "readonly");
		//String strPKs = (String) request.getParameter("pk");
		
		String page = (String)request.getSession().getAttribute("PAGE");
		
		if(page.equals("add"))
		{
			ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Add");
			//request.getSession().setAttribute("READONLY", "noreadonly");
		}
		else if(page.equals("edit") )
		{  
			
		   ControllerUtil.setPageName(request, "Vessel.Master.UOM Class.Edit");
		}
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
		
	}
	
	
}

