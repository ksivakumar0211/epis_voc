package controller.vessel.transaction.servicePlan;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.util.ModelUtil;
import model.vessel.master.pilot.PilotEBean;
import model.vessel.transaction.servicePlan.IServicePlanSBeanGeneric;
import model.vessel.transaction.servicePlan.ServicePlanDtlEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlOfDtlEBean;
import model.vessel.transaction.servicePlan.TugEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class ServicePlanDODAction extends CommonActionHandler {

	private static final long serialVersionUID = 2191344865294699997L;
	IServicePlanSBeanGeneric objLocalRemote = null;
	private static final String SHOW_PAGE_NAME ="Vessel.Transaction.Service Planning.Show";
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> flgAnchorageOpDesc;
	private ArrayList<CntCombo> wharfCraneAvlFlagDesc;
	
	 private  static int sl_no=0;
	
	
	private ServicePlanDtlEBean bean;
	private ServicePlanDtlOfDtlEBean dodBean;
	private static final String DETAIL_PAGE_NAME="Vessel.Transaction.Service Planning.Detail of Detail";
	public ServicePlanDODAction() {
		super();
		populateDropDown();
		objLocalRemote= getSBean();
	}

	
	/*********************************************************************
	*
	* Method Name:			onGridDelete
	* Date of Creation:		02-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Equipment Requisition Detail Tab
	*
	********************************************************************/

	public String onGridDelete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ServicePlanDtlOfDtlEBean.class, "DODGrid", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteServicePlanDOD(pkValArry);
		}
		if(ret==null){
			ArrayList al = new ArrayList();
			al.add("Service Plan DOD Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Service Plan DOD Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			ArrayList al = new ArrayList();
			al.add("Cannot Delete Service Plan DOD");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		// Priyanka Starts
		
			ArrayList<ServicePlanDtlOfDtlEBean> detailGridRecords = ControllerUtil.multiEntryCollectAll("DODGrid",request);
			for(int i=0;i<detailGridRecords.size();i++)
			{
				ServicePlanDtlOfDtlEBean serviceDtl=(ServicePlanDtlOfDtlEBean) detailGridRecords.get(i);
				serviceDtl.setSl_no(Integer.toString(i+1));
			}
			ControllerUtil.setShowPageGridData(request,"DODGrid",detailGridRecords,ServicePlanDtlOfDtlEBean.class.getName());
			
		// Priyanka Ends
				
		ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);
		ControllerUtil.setActiveTag(request, "1");
//		return ControllerUtil.multiEntryGetForward(request);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		25-JUNE-2012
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
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.transaction.servicePlan.IServicePlanSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IServicePlanSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ServicePlanSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IServicePlanSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		25-JUNE-2012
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
	* Date of Creation:		25-JUNE-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForServiceDOD")) 
		{
			return validateDOD(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateDOD
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		
		boolean found = false;
		String chkFldErrMsg=null;
		if (actn != null)
		{
			dodBean = ((ServicePlanDODAction) actn).getdodBean();
			bean=((ServicePlanDODAction) actn).getBean();
		}
		
		if ((dodBean.getPilot_name()== null||dodBean.getPilot_name().length()<=0)&&(dodBean.getQty()== null||dodBean.getQty().length()<=0)&&(dodBean.getTug_barge_vessel_no()== null||dodBean.getTug_barge_vessel_no().length()<=0) ) 
		{
			try {
				ControllerUtil.setPageErrorMessage(request, "Atleast One field value is required");
				found=true;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		
		String serviceType_cdArr[]=bean.getService_type_cd().split(",");
		if(serviceType_cdArr[0].equalsIgnoreCase("ST/8"))
		{
						
			if(dodBean.getTug_barge_type().equalsIgnoreCase("MT"))
			{
				if(dodBean.getQty()!=null && dodBean.getQty().length()>0)
				{
					if(!isInteger(dodBean.getQty()))
					{
						addFieldError("dodBean.qty","No.Of Person should be Integer and must be between 0 to 15");
						found = true;
					}
					
					else
					{
						
						int tq=Integer.parseInt(dodBean.getQty());
						
						
						
						if(tq < 0 || tq > 15)
						{
							addFieldError("dodBean.qty","No.Of Person should be numeric and must be between 0 to 15");
							found = true;
						}
						
					}
				
				}
				
				
			}
			else 
				if(dodBean.getTug_barge_type().equalsIgnoreCase("ML"))
				{
					
					if(!isInteger(dodBean.getQty()))
					{
						addFieldError("dodBean.qty","No.Of Person should be Integer and must be between 0 to 5");
						found = true;
					}
					else{
					
							if(dodBean.getQty()!=null && dodBean.getQty().length()>0)
							{
								int tq=Integer.parseInt(dodBean.getQty());
								if(tq < 0 || tq > 5)
								{
									addFieldError("dodBean.qty","No.Of Person should be numeric and must be between 0 to 5");
									found = true;
								}
							}
					}
					
				}
				else
				{
					if(dodBean.getQty()!=null && dodBean.getQty().length()>0)
					{
						String str=dodBean.getQty().trim();
						if((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))&&(!str.startsWith("e"))&&(!str.startsWith("0")))
						{
							if(str.length()<=13 &&(!str.startsWith("-")))
							{
								if(str.contains("."))
								{
									int dotLoc=str.indexOf('.');
									if(dotLoc<=0)
									{
										addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
										found = true;
									}
									else
									{
										
										if(dotLoc<=9)
										{
											String dot[]=str.split("\\.");
											
											if(dot[1].length()<=3)
											{
												//System.out.println("valid number");
											}
											else
											{
												addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
												found = true;
											}
										}
										else
										{
											addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
											found = true;
										}
									}
									
								}
								else
								if(str.length()<=9)
								{
									
								}
								else{
									addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
									found = true;
								}
							}
							else
							{
								addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
								found = true;
							}
							
						}
						else{
							addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
							found = true;
							
						}
						
						
					}	
				}
		}
		else
			if(dodBean.getQty()!=null && dodBean.getQty().length()>0)
			{
				String str=dodBean.getQty().trim();
				if((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))&&(!str.startsWith("e"))&&(!str.startsWith("0")))
				{
					if(str.length()<=13 &&(!str.startsWith("-")))
					{
						if(str.contains("."))
						{
							int dotLoc=str.indexOf('.');
							if(dotLoc<=0)
							{
								addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
								found = true;
							}
							else
							{
								
								if(dotLoc<=9)
								{
									String dot[]=str.split("\\.");
									
									if(dot[1].length()<=3)
									{
										//System.out.println("valid number");
									}
									else
									{
										addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
										found = true;
									}
								}
								else
								{
									addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
									found = true;
								}
							}
							
						}
						else
						if(str.length()<=9)
						{
							
						}
						else{
							addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
							found = true;
						}
					}
					else
					{
						addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
						found = true;
					}
					
				}
				else{
					addFieldError("dodBean.qty","Quantity should be numeric and must be between 1 to 999999999.999");
					found = true;
					
				}
				
				
			}	
		
		
		if (found)
		{	
			try {
				
				String gridIds[]={"DODGrid"};
				String ebeanClassName[]={ServicePlanDtlOfDtlEBean.class.getName()};
				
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
	
    public boolean isInteger(String input )  
    {  
       try  
       {  
          Integer.parseInt( input );  
          return true;  
       }  
       catch(Exception e)  
       {  
          return false;  
       }  
    }  
    
   
    
	/*********************************************************************
	*
	* Method Name:			openDofDForEdit
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open DOD page For Edit
	*
	********************************************************************/

	
	public String openDofDForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		 String pk = request.getParameter("pk");
		 String pkAr[]=pk.split(",");
		this.sl_no=0;
		HttpSession session = request.getSession();
		session.setAttribute("SERVICE_PLAN_EDIT", "true");
		bean = (ServicePlanDtlEBean) ControllerUtil.multiEntryOpenDofD(request,ServicePlanDtlEBean.class.getName(), bean, actn, "detailEditGrid","DODGrid");
		
		/*if(bean.getPort_premisis_flag()==null||bean.getPort_premisis_flag().equalsIgnoreCase("D"))
			bean.setPort_premisis_flag("");
		else{

		if(bean.getPort_premisis_flag().equalsIgnoreCase("I"))
			bean.setPort_premisis_flag("Inside");
		if(bean.getPort_premisis_flag().equalsIgnoreCase("O"))
			bean.setPort_premisis_flag("Outside");
		}
		
		if(bean.getMore_than_10ton_flag()==null ||bean.getMore_than_10ton_flag().equalsIgnoreCase("D"))
			bean.setMore_than_10ton_flag("");
		else
		{
		
		if(bean.getMore_than_10ton_flag().equalsIgnoreCase("N"))
			bean.setMore_than_10ton_flag("Other Tug/Craft");
		if(bean.getMore_than_10ton_flag().equalsIgnoreCase("Y"))
			bean.setMore_than_10ton_flag("Harbour tugs of more than 10 Ton Bollard Pull");
		}*/
		
		
		((ServicePlanDODAction) actn).setBean(bean);

		ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);
		
		ArrayList<ServicePlanDtlOfDtlEBean> list=null;
		//ArrayList<ServicePlanDtlOfDtlEBean> list=(ArrayList<ServicePlanDtlOfDtlEBean>) bean.getServicePlanDtlOfDtlEBeans();
		if(pkAr.length>1)
		list=(ArrayList<ServicePlanDtlOfDtlEBean>) objLocalRemote.getServicePlanDOD(pkAr);
		if(list!=null)
		{	
			for(ServicePlanDtlOfDtlEBean dod:list)
			{
				if(bean.getIsDeletable().equalsIgnoreCase("no"))
					dod.setIsDeletable("no");
				dod.setSl_no(String.valueOf(++sl_no));
			}
		
			ArrayList sub_list = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(list.toArray(), ServicePlanDtlOfDtlEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"DODGrid",list.toArray(),ServicePlanDtlOfDtlEBean.class.getName());
			ControllerUtil.multiEntryArrangeAll("DODGrid", request,sub_list, actn);
		
			
			
		}
		return "edit";
	}
	/*********************************************************************
	*
	* Method Name:			openDofDForAdd
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open DOD page for Add
	*
	********************************************************************/

	
	public String openDofDForAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		this.sl_no=0;
		HttpSession session = request.getSession();
		session.setAttribute("SERVICE_PLAN_EDIT", "false");
		bean = (ServicePlanDtlEBean) ControllerUtil.multiEntryOpenDofD(request,ServicePlanDtlEBean.class.getName(), bean, actn, "detailGrid","DODGrid");
		
		
	if(bean.getPort_premisis_flag()==null||bean.getPort_premisis_flag().equalsIgnoreCase("D"))
			bean.setPort_premisis_flag("");
		else{
		if(bean.getPort_premisis_flag().equalsIgnoreCase("N"))
			bean.setBerthing_type_desc("Normal");
		if(bean.getPort_premisis_flag().equalsIgnoreCase("P"))
			bean.setBerthing_type_desc("Priority");
		if(bean.getPort_premisis_flag().equalsIgnoreCase("O"))
			bean.setBerthing_type_desc("Ousting Priority");
		}
		
		if(bean.getMore_than_10ton_flag()==null ||bean.getMore_than_10ton_flag().equalsIgnoreCase("D"))
			bean.setMore_than_10ton_flag("");
		else
		{
		
		if(bean.getMore_than_10ton_flag().equalsIgnoreCase("N"))
			bean.setMore_than_10ton_flag("Other Tug/Craft");
		if(bean.getMore_than_10ton_flag().equalsIgnoreCase("Y"))
			bean.setMore_than_10ton_flag("Harbour tugs of more than 10 Ton Bollard Pull");
		}
		((ServicePlanDODAction) actn).setBean(bean);

		ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);

		if (bean.getServicePlanDtlOfDtlEBeans() != null) 
		{
			ArrayList sub_list = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(bean.getServicePlanDtlOfDtlEBeans().toArray(), ServicePlanDtlOfDtlEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"detailEditGrid",bean.getServicePlanDtlOfDtlEBeans().toArray(),ServicePlanDtlOfDtlEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("detailEditGrid", request,sub_list, actn);// M.E. ************************
		}
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForLocationDOD
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForServiceDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		HttpSession session = request.getSession();
		
		// Priyanka Commented:starts
//		String clicked=(String)session.getAttribute("IS_OK_CLICKED");
//		if(clicked==null)
//		dodBean.setSl_no(String .valueOf(++sl_no));
		// Priyanka Commented:starts
		dodBean = ((ServicePlanDODAction) actn).getdodBean();
		dodBean.setIsModified("yes");
		ControllerUtil.multiEntryAddEdit(actn, dodBean,"DODGrid", request,null,null,null,null);// M.E.
//		session.setAttribute("IS_OK_CLICKED",null); //Priyanka Commented
		
		((ServicePlanDODAction) actn).setLocatonDODBean(null);
		ControllerUtil.setActiveTag(request, "1");

		// Priyanka Starts
		
		ArrayList<ServicePlanDtlOfDtlEBean> detailGridRecords = ControllerUtil.multiEntryCollectAll("DODGrid",request);
		for(int i=0;i<detailGridRecords.size();i++)
		{
			ServicePlanDtlOfDtlEBean serviceDtl=(ServicePlanDtlOfDtlEBean) detailGridRecords.get(i);
			serviceDtl.setSl_no(Integer.toString(i+1));
		}
		ControllerUtil.setShowPageGridData(request,"DODGrid",detailGridRecords,ServicePlanDtlOfDtlEBean.class.getName());
		
		// Priyanka Ends
		
		
		ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);
		return "edit";
	}

	/*********************************************************************
	*
	* Method Name:			onGridClickLocationDOD
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Container DOD page
	*
	********************************************************************/

	public String onGridClickDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		HttpSession session = request.getSession();
		session.setAttribute("IS_OK_CLICKED","true");
		ControllerUtil.multiEntryGet(actn, ((ServicePlanDODAction) actn).getdodBean(), "DODGrid", "bean","dodBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);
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
		HttpSession session = request.getSession();
		String ss=(String)session.getAttribute("SERVICE_PLAN_EDIT");
		if(ss.equals("true"))
		{
			ControllerUtil.multiEntryCloseDofD("detailEditGrid", "DODGrid",
					ServicePlanDtlEBean.class.getName(), ServicePlanDtlOfDtlEBean.class.getName(),"servicePlanDtlOfDtlEBeans", request);
			
		}else
		{
		ControllerUtil.multiEntryCloseDofD("detailGrid", "DODGrid",
				ServicePlanDtlEBean.class.getName(), ServicePlanDtlOfDtlEBean.class.getName(),"servicePlanDtlOfDtlEBeans", request);
		}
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
		

	/*	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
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
*/
		// Priyanka Commented:starts
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ServicePlanHdrEBean.class.getName());
//		}
		// Priyanka Commented:ends
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPilot
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To retrieve all Pilot name 
	*
	********************************************************************/
	public String lookupPilot(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllActivePilot();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PilotEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	/*********************************************************************
	*
	* Method Name:			lookupTug
	* Date of Creation:		17-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To retrieve all Tug name 
	*
	********************************************************************/
	public String lookupTug(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllTug();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						TugEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	
	 
	
	public ServicePlanDtlEBean getBean() {
		return bean;
	}

	public void setBean(ServicePlanDtlEBean bean) {
		this.bean = bean;
	}

	public ServicePlanDtlOfDtlEBean getdodBean() {
		return dodBean;
	}

	public void setLocatonDODBean(ServicePlanDtlOfDtlEBean dodBean) {
		this.dodBean = dodBean;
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

	public void setdodBean(ServicePlanDtlOfDtlEBean dodBean) {
		this.dodBean = dodBean;
	}

	public ServicePlanDtlOfDtlEBean getDodBean() {
		return dodBean;
	}

	public void setDodBean(ServicePlanDtlOfDtlEBean dodBean) {
		this.dodBean = dodBean;
	}

	public static int getSl_no() {
		return sl_no;
	}

	public static void setSl_no(int sl_no) {
		ServicePlanDODAction.sl_no = sl_no;
	}

	

}





