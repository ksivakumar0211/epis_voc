package controller.vessel.master.serviceType;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.serviceType.IServiceTypeSBeanGeneric;
import model.vessel.master.serviceType.ServiceTypeEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ServiceTypeAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IServiceTypeSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> serviceTypedelFlagDesc,servicedelFlagDesc;
	public ArrayList<CntCombo> getServicedelFlagDesc() {
		return servicedelFlagDesc;
	}
	public void setServicedelFlagDesc(ArrayList<CntCombo> servicedelFlagDesc) {
		this.servicedelFlagDesc = servicedelFlagDesc;
	}
	private ArrayList<CntCombo> flagOneApplicationDesc;
	private ArrayList<CntCombo> flagtwoServiceDesc;
	private ServiceTypeEBean bean;
	private ServiceEBean servicebean;
	
	
	public ArrayList<CntCombo> getServiceTypedelFlagDesc() {
		return serviceTypedelFlagDesc;
	}
	public void setServiceTypedelFlagDesc(ArrayList<CntCombo> serviceTypedelFlagDesc) {
		this.serviceTypedelFlagDesc = serviceTypedelFlagDesc;
	}
	public ArrayList<CntCombo> getFlagOneApplicationDesc() {
		return flagOneApplicationDesc;
	}
	public void setFlagOneApplicationDesc(ArrayList<CntCombo> flagOneApplicationDesc) {
		this.flagOneApplicationDesc = flagOneApplicationDesc;
	}
	public ArrayList<CntCombo> getFlagtwoServiceDesc() {
		return flagtwoServiceDesc;
	}
	public void setFlagtwoServiceDesc(ArrayList<CntCombo> flagtwoServiceDesc) {
		this.flagtwoServiceDesc = flagtwoServiceDesc;
	}
	
	public ServiceEBean getServicebean() {
		return servicebean;
	}
	public void setServicebean(ServiceEBean servicebean) {
		this.servicebean = servicebean;
	}
	public ServiceTypeAction() {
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
		serviceTypedelFlagDesc = new ArrayList<CntCombo>();
		servicedelFlagDesc = new ArrayList<CntCombo>();
		
		serviceTypedelFlagDesc.add(new CntCombo("N", "Yes"));
		serviceTypedelFlagDesc.add(new CntCombo("Y", "No")); 
		servicedelFlagDesc.add(new CntCombo("N", "Yes"));
		servicedelFlagDesc.add(new CntCombo("Y", "No")); 
		
		
		flagOneApplicationDesc = new ArrayList<CntCombo>();
		flagtwoServiceDesc= new ArrayList<CntCombo>();
		
		flagOneApplicationDesc.add(new CntCombo("Y", "Yes"));
		flagOneApplicationDesc.add(new CntCombo("N", "No"));
		
		flagtwoServiceDesc.add(new CntCombo("T", "Time Service"));
		flagtwoServiceDesc.add(new CntCombo("Q", "Quantitive Service"));
		
		
				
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
	
	private IServiceTypeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ServiceTypeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IServiceTypeSBeanGeneric) obj;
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
			ControllerUtil.setShowPageGridData(request,null,ret,ServiceTypeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Show");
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
		ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Add");		

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
	}
	
	

	public ServiceTypeEBean getBean() {
		return bean;
	}
	public void setBean(ServiceTypeEBean bean) {
		this.bean = bean;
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
			bean = ((ServiceTypeAction) actn).getBean();
			
		}

		//SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		//String agentCd = sesInfo.getUserInfo().getAgent_cd();
		//String portID = sesInfo.getUserInfo().getSelectedZoneID();

		@SuppressWarnings("rawtypes")
		ArrayList ServiceList = ControllerUtil.multiEntryCollectAll("Service_grid_id",request);// M.E. ************************
		bean.setServiceEBean(ServiceList);
		
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		ControllerUtil.setAuditInfo(request, bean);
		
	

//		/* Hard Code Start */
//		bean.setCreated_by("A0001");
//		bean.setCreated_on(new Date());
//		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Service Type Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Add");
		}
		ControllerUtil.multiEntryClean(request);
		((ServiceTypeAction) actn).setBean(null);
		
		
		
	
		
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
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length > 0)
//		{
//			int i = 0;
//			while (stPkValues.hasMoreTokens())
//				pkValArry[i++] = stPkValues.nextToken();
//		}
			if(strPK.equals(""))
			{
				strPK = bean.getService_type_cd();
			}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ServiceTypeEBean ret = (ServiceTypeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ServiceTypeAction) actn).setBean(ret);			
		}
        @SuppressWarnings("rawtypes")
		ArrayList ServiceList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getServiceEBean().toArray(), ServiceEBean.class.getName());
		
		
		ret.setServiceEBean(null);
		
		
		if (ret != null) {
			
			
			ControllerUtil.setShowPageGridData(request,"Service_grid_id",ServiceList,ServiceEBean.class.getName());
			
		}
		
		ControllerUtil.multiEntryArrangeAll("Service_grid_id", request, ServiceList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Edit");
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
			bean = ((ServiceTypeAction) actn).getBean();
		}
		
			
		/********************************
		 * MULTI ENTRY START
		 *********************************/
				
		@SuppressWarnings("rawtypes")
		ArrayList ServiceList = ControllerUtil.multiEntryCollectAll("Service_grid_id",request);// M.E. ************************
		bean.setServiceEBean(ServiceList);
		
		
		ServiceTypeEBean oldBean = (ServiceTypeEBean) objLocalRemote.getByPK(bean.getService_type_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Service Type Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Edit");
		}
		
		ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Show");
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
	* Date of Creation:		26-JUL-2011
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
		
		if (vTask != null && vTask.equals("onOkClickForServiceOnAddPage")) 
		{
			return validateServiceAddEdit(request, response, atn, "add");
		}
		
					/* ****************************
					 * Edit PAGE VALIDATION Starts *
					 * ****************************/
			
			if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
			{
			return validateAddEdit(request, response, atn, "edit");
			}
			
			/* EDIT PAGE :: DETAIL VALIDATION STARTS */
			
			if (vTask != null && vTask.equals("onOkClickForServiceOnEditPage")) 
			{
			return validateServiceAddEdit(request, response, atn, "edit");
			}

         return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateServiceAddEdit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Validate the Add/Edit Page of Service. 
	*
	********************************************************************/
	
	//----------------------	Detail-----------------------------------------------
		private Object validateServiceAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		String chkFldErrMsg = null;// Priyanka Added	
  
		
		if (actn != null)
		{
			servicebean = ((ServiceTypeAction) actn).getServicebean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Service' Field validation Starts */
//			if (servicebean.getService_type_desc() == null || servicebean.getService_type_desc().length() <= 0) {
//				addFieldError("servicebean.service_type_desc","Service Type is required.");
//				found = true;
//			}
			/* 'Service' Field validation Ends */
					
			/* 'Service' Field validation Starts */
			if (servicebean.getService_desc() == null || servicebean.getService_desc().length() <= 0) {
				addFieldError("servicebean.service_desc","Service is required.");
				found = true;
			}
			/* 'Service' Field validation Ends */
			
			// Priyanka Starts
			
			chkFldErrMsg = ValidateUtil.chkFld(servicebean.getMan_code(),"Service Code","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("servicebean.man_code",chkFldErrMsg);
				found = true;
			}/*else //// Manual Code is unique : Starts ////
			{
				String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_Service_grid_id");
				@SuppressWarnings("rawtypes")
				ArrayList servList = ControllerUtil.multiEntryCollectAll("Service_grid_id",request);
				for(int i=0;i<servList.size();i++)
				{
					ServiceEBean serv=(ServiceEBean) servList.get(i);
					String manCode=serv.getMan_code();
					if(lpk.equalsIgnoreCase("null"))
						{
							if(manCode.equals(servicebean.getMan_code()))
							{
								String errMsg = ValidateUtil.getValidateErrorMessage(servicebean.getMan_code(), "Service Code", "UNIQUE");
								addFieldError("servicebean.man_code", errMsg);
								found = true;
//								addFieldError("servicebean.man_code","Service Code can not be Duplicate");
//								found = true;
								break;
							}
						}
				}
			}*/ //// Manual Code is unique : Ends ////
						
			//Priyanka Ends
			
			/*  Sub Service Code, added by Prosenjit on 25.10.2012,as instructed by Suvashis da */
			chkFldErrMsg = ValidateUtil.chkFld(servicebean.getPcs_service_cd(),"Sub Service Code","MPI#3");
			if (chkFldErrMsg != null) 
			{
				addFieldError("servicebean.pcs_service_cd",chkFldErrMsg);
				found = true;
			}
			/* Sub Service Code */
			
			/* Sub Service Type, added by Prosenjit on 25.10.2012,as instructed by Suvashis da */
			if(servicebean.getPcs_vsl_service_type_cd() != null && servicebean.getPcs_vsl_service_type_cd().length() > 0){
				try{
					int n = Integer.parseInt(servicebean.getPcs_vsl_service_type_cd());
					if(n >= 0){
						addFieldError("servicebean.pcs_vsl_service_type_cd","Please enter a chracter.");
						found = true;
					}
				}catch(Exception e){				
						System.out.println(servicebean.getPcs_vsl_service_type_cd());
					}
			}
			chkFldErrMsg = ValidateUtil.chkFld(servicebean.getPcs_vsl_service_type_cd(),"Sub Service Type","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("servicebean.pcs_vsl_service_type_cd",chkFldErrMsg);
				found = true;
			}
			/* Sub Service Type */
			
		}
			
			ControllerUtil.setActiveTag(request, "1");
			
			if (found)
			{		
				String[] gridId={"Service_grid_id"};
				String[] ebeanClassName={ServiceEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Add");	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Edit");	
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
				bean = ((ServiceTypeAction) actn).getBean();
			}

			if (bean != null) 
			{
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
						
				/* 'Service Type' Field validation Starts */
				if (bean.getService_type_desc() == null || bean.getService_type_desc().length() <= 0) 
				{
					addFieldError("bean.service_type_desc","ServiceType is required.");
					found = true;
				}
				/* 'Service Type' Field validation Ends */
				
				/* PCS Service Type Code, added by Prosenjit on 25.10.2012,as instructed by Suvashis da */
				if(bean.getPcs_service_type_cd() != null && bean.getPcs_service_type_cd().length() > 0){
					try{
						int n = Integer.parseInt(bean.getPcs_service_type_cd());
						if(n >= 0){
							addFieldError("bean.pcs_service_type_cd","Please enter a chracter.");
							found = true;
						}
					}catch(Exception e){				
							System.out.println(bean.getPcs_service_type_cd());
						}
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getPcs_service_type_cd(),"PCS Service Type Code","M");
				if (chkFldErrMsg != null) {
				addFieldError("bean.pcs_service_type_cd",chkFldErrMsg);
				found = true;
				}
				/* PCS Service Type Code */
				
				/* PCS Service Category, added by Prosenjit on 25.10.2012,as instructed by Suvashis da */
				if(bean.getService_category() != null && bean.getService_category().length() > 0){
					try{
						int n = Integer.parseInt(bean.getService_category());
						if(n >= 0){
							addFieldError("bean.service_category","Please enter a chracter.");
							found = true;
						}
					}catch(Exception e){				
							System.out.println(bean.getService_category());
						}
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getService_category(),"PCS Service Category","M");
				if (chkFldErrMsg != null) {
				addFieldError("bean.service_category",chkFldErrMsg);
				found = true;
				}
				/* PCS Service Category */
				
			
			/* ~~~~~~~~~~~~~~~~~~~~~
			 * Detail Validations :: 
			 * ~~~~~~~~~~~~~~~~~~~~~
			 * The following parts Validates that atleast one record exists for each detail,
			 * When the User Wants to Submit the record Permanently...
			 * ------------------------------------------------------------------------------*/
			if(bean.getService_type_desc()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList ServiceList = ControllerUtil.multiEntryCollectAll("Service_grid_id",request);// M.E. ************************
					
					
					if(ServiceList.size() <= 0) /* Service Validations */
					{
						if(bean.getService_type_desc() == null || bean.getService_type_desc().length() <= 0)
						{
							ControllerUtil.setActiveTag(request, "0");
						}
						else
						{
						   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Service Detail ");
											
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
					String[] gridId={"Service_grid_id"};
					String[] ebeanClassName={ServiceEBean.class.getName()};
					
					try {
						ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}			
					if(pageName.equals("add"))
					{
					  ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Add");	
					}
					else if(pageName.equals("edit"))
					{
					  ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Edit");	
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
		* Method Name:			onOkClickForServiceOnAddPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Service Tab of Add Page.
		*
		********************************************************************/
		
		public String onOkClickForServiceOnAddPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"add");
			
			String ret = onOkClickForService(request,response,actn);
			ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Add");
			return ret;
			
		}	
		
		/*********************************************************************
		*
		* Method Name:			onOkClickForServiceOnEditPage
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				On OK button Clicked on Service Tab Detail  Tab of Edit Page.
		*
		********************************************************************/
		
		public String onOkClickForServiceOnEditPage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			
			String ret = onOkClickForService(request,response,actn);
			ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Edit");
			return ret;
			
		}
		/*********************************************************************
		*
		* Method Name:			onOkClickForService
		* Date of Creation:		19-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				It is a common method for onOkClickForServiceOnAddPage() and onOkClickForServiceOnEditPage() method for Add and Edit page respectively.
		*
		********************************************************************/
		
		private String onOkClickForService(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			servicebean = ((ServiceTypeAction) actn).getServicebean();
			
			bean = ((ServiceTypeAction) actn).getBean();
			if(bean.getDel_flag()==null || bean.getDel_flag().equals("N"))
			{
				String[] otherGridIds = null;
				String[] otherEBeans = null;
					
				ControllerUtil.multiEntryAddEdit(actn,servicebean,"Service_grid_id",request,
						ServiceEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
				
				((ServiceTypeAction) actn).setServicebean(null);
				ControllerUtil.setActiveTag(request, "1");
			}
			else if(bean.getDel_flag().equals("Y"))
			{
//				ControllerUtil.setPageErrorMessage(request, "New/Existing services cannot be added/activated untill Service Type"
//						+ bean.getService_type_desc() +"is Active. Please Activate it first" );	
				if(servicebean.getDel_flag().equals("Y"))
				{
					String[] otherGridIds = null;
					String[] otherEBeans = null;
						
					ControllerUtil.multiEntryAddEdit(actn,servicebean,"Service_grid_id",request,
							ServiceEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
					
					((ServiceTypeAction) actn).setServicebean(null);
					ControllerUtil.setActiveTag(request, "1");
					return ControllerUtil.multiEntryGetForward(request);//M.E.
				}
				ControllerUtil.setActiveTag(request, "0");
				addFieldError("bean.del_flag","New/Existing services cannot be added/activated untill this Service Type is Active.Please Activate it first");
			   ((ServiceTypeAction) actn).setServicebean(null);
				return edit(request,response,actn);
			}
			
			
			
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		/*********************************************************************
		*
		* Method Name:			onGridClickForService
		* Date of Creation:		23-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data Selected from Grid on Page.
		*
		********************************************************************/
			
		public String onGridClickForService(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			ControllerUtil.multiEntryGet(actn, ((ServiceTypeAction)actn).getServicebean(), "Service_grid_id", "bean", "servicebean", request);//SB:ME
			ControllerUtil.setActiveTag(request, "1");
			String strPKs = (String) request.getParameter("pk");
			if(strPKs.equals(","))
			{
				ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Add");
				return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
			ControllerUtil.setPageName(request, "Vessel.Master.Service Type.Edit");
			
			return ControllerUtil.multiEntryGetForward(request);//M.E.
			
		}
		
		
	

}
