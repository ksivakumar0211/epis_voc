package controller.portOperation.application.cargoChargeAssesment;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentCommDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentContDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentEBean;
import model.portOperation.application.cargoChargeAssesment.ICargoChargeAssesmentSBeanGeneric;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.util.ModelUtil;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.vessel.master.location.LocationPositionAction;

public class CargoChargeAssesmentDODAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ICargoChargeAssesmentSBeanGeneric objLocalRemote = null;
	
	private CargoChargeAssesmentDetailEBean bean;
	private CargoChargeAssesmentContDODEBean contDODBean;
	private CargoChargeAssesmentCommDODEBean commDODBean;
	
	private ArrayList<CntCombo> applTypeFlagDesc;
	private ArrayList<CntCombo> serviceCategoryDesc;
	private ArrayList<CntCombo> cargoTradeDesc;
	private ArrayList<CntCombo> tdsToDeductedDesc;
	private ArrayList<CntCombo> stampdutyRecoveryDesc;
	private ArrayList<CntCombo> octroiDesc;
	private ArrayList<CntCombo> paymentModeDesc;
	
	
	//For Detail 
	private ArrayList<CntCombo> handlingTypeDesc;
	private ArrayList<CntCombo> disposalModeDesc;
	private ArrayList<CntCombo> isCharitableDesc;
	private ArrayList<CntCombo> destinationDesc;
	private ArrayList<CntCombo> modeOfOperationDesc;
	
	private static final String  DOD_PAGE_NAME="Port Operation.Application.Cargo Charge Assesment.Requisition For Cargo Charge Assessment Detail";
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Cargo Charge Assesment.Show";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Cargo Charge Assesment.View";
	public CargoChargeAssesmentDODAction() {
		super();
		populateDropDown();
		objLocalRemote= getSBean();
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		applTypeFlagDesc = new ArrayList<CntCombo>();
		serviceCategoryDesc = new ArrayList<CntCombo>();
		cargoTradeDesc = new ArrayList<CntCombo>();
		tdsToDeductedDesc = new ArrayList<CntCombo>();
		stampdutyRecoveryDesc = new ArrayList<CntCombo>();
		octroiDesc = new ArrayList<CntCombo>();
		paymentModeDesc = new ArrayList<CntCombo>();
		
		handlingTypeDesc = new ArrayList<CntCombo>();
		disposalModeDesc = new ArrayList<CntCombo>();
		isCharitableDesc = new ArrayList<CntCombo>();
		destinationDesc = new ArrayList<CntCombo>();
		modeOfOperationDesc = new ArrayList<CntCombo>();
		
		applTypeFlagDesc.add(new CntCombo("I", "Import"));
		applTypeFlagDesc.add(new CntCombo("E", "Export")); 
		applTypeFlagDesc.add(new CntCombo("B", "Both")); 
		applTypeFlagDesc.add(new CntCombo("T", "Transhipment")); 
		
		serviceCategoryDesc.add(new CntCombo("V", "Vessel"));
		serviceCategoryDesc.add(new CntCombo("G", "Cargo")); 
		serviceCategoryDesc.add(new CntCombo("C", "Container")); 
		
		cargoTradeDesc.add(new CntCombo("F", "Foreign"));
		cargoTradeDesc.add(new CntCombo("C", "Costal")); 
		cargoTradeDesc.add(new CntCombo("I", "IWT")); 
		
		tdsToDeductedDesc.add(new CntCombo("Y", "Yes"));
		tdsToDeductedDesc.add(new CntCombo("N", "No")); 
		
		stampdutyRecoveryDesc.add(new CntCombo("Y", "Yes"));
		stampdutyRecoveryDesc.add(new CntCombo("N", "No")); 
		
		octroiDesc.add(new CntCombo("Y", "Yes"));
		octroiDesc.add(new CntCombo("N", "No")); 
		
		paymentModeDesc.add(new CntCombo("E", "E"));
		paymentModeDesc.add(new CntCombo("P", "P")); 
		
		handlingTypeDesc.add(new CntCombo("M","Mechanical"));
		handlingTypeDesc.add(new CntCombo("C","Conventional"));
		
		disposalModeDesc.add(new CntCombo("L","Loose"));
		disposalModeDesc.add(new CntCombo("B","Bag"));
		
		isCharitableDesc.add(new CntCombo("Y", "Yes"));
		isCharitableDesc.add(new CntCombo("N", "No")); 
		
		destinationDesc.add(new CntCombo("Y", "Yes"));
		destinationDesc.add(new CntCombo("N", "No")); 
		
		modeOfOperationDesc.add(new CntCombo("A", "Mechanical"));
		modeOfOperationDesc.add(new CntCombo("B", "Manual")); 
		return null;

	}
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.application.cargoChargeAssesment.ICargoChargeAssesmentSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoChargeAssesmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoChargeAssesmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoChargeAssesmentSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			openDofD
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open DOD page
	*
	********************************************************************/

	//method modified by Prosenjit on 15.01.2013,as instructed by Subhabrata da.
	public String openDofD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String status = request.getParameter("status");
		if(status.equals("S")){
			//ControllerUtil.enableViewMode(request);
			request.getSession().setAttribute("SUBMIT", "S");	
		}else{
			request.getSession().setAttribute("SUBMIT", "D");
		}
				
		
		bean = (CargoChargeAssesmentDetailEBean) ControllerUtil.multiEntryOpenDofD(request,
				CargoChargeAssesmentDetailEBean.class.getName(), bean, actn, "DETAIL_GRID",
				"CONTAINER_DOD_GRID");
		
		((CargoChargeAssesmentDODAction) actn).setBean(bean);

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
//		Boolean viewMode = (Boolean)request.getSession().getAttribute("IE_VIEW_MODE");
//		if(viewMode != null && viewMode)
//		{
//			ControllerUtil.enableViewMode(request);
//			ControllerUtil.setPageName(request, DOD_PAGE_NAME);
//		}
//		else
//		{
//			ControllerUtil.setPageName(request, DOD_PAGE_NAME);
//			
//		}
		
		if (bean.getCommDOD() != null) 
		{
			@SuppressWarnings("unchecked")
			ArrayList<CargoChargeAssesmentCommDODEBean> sub_list = (ArrayList<CargoChargeAssesmentCommDODEBean>) ModelUtil.getArrayListFromPersistanceBag(bean.getCommDOD().toArray(), CargoChargeAssesmentCommDODEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"COMMODITY_DOD_GRID",bean.getCommDOD().toArray(),CargoChargeAssesmentCommDODEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("COMMODITY_DOD_GRID", request,
					sub_list, actn);// M.E. ************************
		}
		
		if (bean.getContDOD() != null) 
		{
			@SuppressWarnings("unchecked")
			ArrayList<CargoChargeAssesmentContDODEBean> sub_list = (ArrayList<CargoChargeAssesmentContDODEBean>) ModelUtil.getArrayListFromPersistanceBag(bean.getContDOD().toArray(), CargoChargeAssesmentContDODEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"CONTAINER_DOD_GRID",bean.getContDOD().toArray(),CargoChargeAssesmentContDODEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("CONTAINER_DOD_GRID", request,
					sub_list, actn);// M.E. ************************
		}
		
		
//		CargoChargeAssesmentEBean cargoChargeAssesment = new CargoChargeAssesmentEBean();
//		if( cargoChargeAssesment.getStatus_flag().equals("S") )
//		{
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//			ControllerUtil.enableViewMode(request);				
//		}
		
		return "edit";
	}
	
	//For Container DOD Starts
	/*********************************************************************
	*
	* Method Name:			okClickForContDOD
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForContDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		contDODBean = ((CargoChargeAssesmentDODAction) actn).getContDODBean();
		
		String otherGrid[]={"COMMODITY_DOD_GRID"};
		String otherEbean[]={CargoChargeAssesmentCommDODEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn, contDODBean,"CONTAINER_DOD_GRID", request,
				null,null,otherGrid,otherEbean);// M.E.
		
		
		((CargoChargeAssesmentDODAction) actn).setContDODBean(null);
		ControllerUtil.setActiveTag(request, "1");

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickContainerDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Container DOD page
	*
	********************************************************************/

	public String onGridClickContainerDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoChargeAssesmentDODAction) actn).getContDODBean(), "CONTAINER_DOD_GRID", "bean",
				"contDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGridIds[]={"COMMODITY_DOD_GRID"};
		String otherEbeanClassName[]={CargoChargeAssesmentCommDODEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		
		// Added for View-mode 
		//CargoChargeAssesmentEBean ret = (CargoChargeAssesmentEBean)((CargoChargeAssesmentAction)actn).getBean();
		CargoChargeAssesmentDetailEBean ret = (CargoChargeAssesmentDetailEBean)((CargoChargeAssesmentDODAction)actn).getBean();		
		if( ret.getStatusDraftSubmit()!= null  )
		{
			if(ret.getStatusDraftSubmit().equalsIgnoreCase("S")){
				ControllerUtil.setPageName(request, DOD_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);				
			}
				return ControllerUtil.multiEntryGetForward(request);
			}else{			
				//vsl.setStatus_flag("S");
				ControllerUtil.setPageName(request, DOD_PAGE_NAME);			
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
				return ControllerUtil.multiEntrySetForward(request, "edit");			
			}
		//return "edit";// ME
	}

	//For Container DOD Ends
	
	//For Commodity DOD Starts
	
	/*********************************************************************
	*
	* Method Name:			okClickForCommDOD
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForCommDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		commDODBean = ((CargoChargeAssesmentDODAction) actn).getCommDODBean();
		
		String otherGrid[]={"CONTAINER_DOD_GRID"};
		String otherEbean[]={CargoChargeAssesmentContDODEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn, commDODBean,"COMMODITY_DOD_GRID", request,
				null,null,otherGrid,otherEbean);// M.E
		
		
		((CargoChargeAssesmentDODAction) actn).setCommDODBean(null);
		ControllerUtil.setActiveTag(request, "2");

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickCommodityDOD
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Commodity DOD page
	*
	********************************************************************/

	/*public String onGridClickCommodityDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoChargeAssesmentDODAction) actn).getCommDODBean(), "COMMODITY_DOD_GRID", "bean",
				"commDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGridIds[]={"CONTAINER_DOD_GRID"};
		String otherEbeanClassName[]={CargoChargeAssesmentContDODEBean.class.getName()};
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		
		// Added for View-mode 
		//CargoChargeAssesmentEBean ret = (CargoChargeAssesmentEBean)((CargoChargeAssesmentAction)actn).getBean();
		CargoChargeAssesmentDetailEBean ret = (CargoChargeAssesmentDetailEBean)((CargoChargeAssesmentDODAction)actn).getBean();
						
		if( ret.getStatusDraftSubmit()!= null  )
		{
			if(ret.getStatusDraftSubmit().equalsIgnoreCase("S")){
				ControllerUtil.setPageName(request, DOD_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);				
			}
				return ControllerUtil.multiEntryGetForward(request);
			}else{			
					//vsl.setStatus_flag("S");
					ControllerUtil.setPageName(request, DOD_PAGE_NAME);			
					ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
					return ControllerUtil.multiEntrySetForward(request, "edit");			
			}
		
		//return "edit";// ME
	}*/
	
	public String onGridClickCommodityDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((CargoChargeAssesmentDODAction) actn).getCommDODBean(), "COMMODITY_DOD_GRID", "bean", "commDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "2");
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		if(bean.getStatusDraftSubmit().equals("S"))
			this.enableDisableMode(request);
		return "edit";// ME
	}
	
	public void enableDisableMode(HttpServletRequest request) {
		request.setAttribute("_DISABLE_MODE_ENABLED", "true");
	}
	//For Commodity DOD Ends
	
	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add/edit a record in DataBase.
	*
	********************************************************************/
	
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryCloseDofD("DETAIL_GRID", "CONTAINER_DOD_GRID",
				CargoChargeAssesmentDetailEBean.class.getName(), CargoChargeAssesmentContDODEBean.class.getName(),
				"contDOD", request);
		
		ControllerUtil.multiEntryCloseDofD("DETAIL_GRID", "COMMODITY_DOD_GRID",
				CargoChargeAssesmentDetailEBean.class.getName(), CargoChargeAssesmentCommDODEBean.class.getName(),
				"commDOD", request);
		
		return "parent";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteContainerDOD
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Container DOD page
	*
	********************************************************************/

	
	public String onGridDeleteContainerDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoChargeAssesmentContDODEBean.class, "CONTAINER_DOD_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteContainerDOD(pkValArry);
		}
		if(ret==null){
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGridIds[]={"COMMODITY_DOD_GRID"};
		String otherEbeanClassName[]={CargoChargeAssesmentCommDODEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
	
		
		//return ControllerUtil.multiEntryGetForward(request);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteCommodityDOD
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Commodity DOD page
	*
	********************************************************************/

	
	public String onGridDeleteCommodityDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoChargeAssesmentCommDODEBean.class, "COMMODITY_DOD_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteCommodityDOD(pkValArry);
		}
		if(ret==null){
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGridIds[]={"CONTAINER_DOD_GRID"};
		String otherEbeanClassName[]={CargoChargeAssesmentContDODEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
	
		//return ControllerUtil.multiEntryGetForward(request);
		return "edit";
	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForContDOD")) 
		{
			ControllerUtil.setPageName(request, DOD_PAGE_NAME);
			return validateContDOD(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForCommDOD")) 
		{
			ControllerUtil.setPageName(request, DOD_PAGE_NAME);
			return validateCommDOD(request, response, actn, "edit");
		}
		return null;
	}
	
	private Object validateContDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		
		boolean found = false;
		
		if (actn != null)
		{
			contDODBean = ((CargoChargeAssesmentDODAction) actn).getContDODBean();
		}
		
		if (contDODBean.getRecord_number()== null || contDODBean.getRecord_number().equals("") || contDODBean.getRecord_number().length() <= 0) 
		{
			addFieldError("contDODBean.record_number","Record Number is required");
			found = true;
		}else{
			if(contDODBean.getRecord_number() != null || contDODBean.getRecord_number().length() != 0){
				try{
					Integer recordNo = Integer.parseInt(contDODBean.getRecord_number().toString());
					if(recordNo < 0)
					{
						addFieldError("contDODBean.record_number", "Please Enter a positive Record Number");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("contDODBean.record_number", "Record Number is a Numeric Field");
					found = true;
				}
			}
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONTAINER_DOD_GRID","COMMODITY_DOD_GRID"};
				String ebeanClassName[]={CargoChargeAssesmentContDODEBean.class.getName(),
						CargoChargeAssesmentCommDODEBean.class.getName()};
				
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
	
	private Object validateCommDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		
		boolean found = false;
		
		if (actn != null)
		{
			commDODBean = ((CargoChargeAssesmentDODAction) actn).getCommDODBean();
		}
		
		if (commDODBean.getRecord_number()== null || commDODBean.getRecord_number().equals("") || commDODBean.getRecord_number().length() <= 0) 
		{
			addFieldError("commDODBean.record_number","Record Number is required");
			found = true;
		}else{
			if(commDODBean.getRecord_number() != null || commDODBean.getRecord_number().length() != 0){
				try{
					Integer recordNo = Integer.parseInt(commDODBean.getRecord_number().toString());
					if(recordNo < 0)
					{
						addFieldError("commDODBean.record_number", "Please Enter a positive Record Number");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("commDODBean.record_number", "Record Number is a Numeric Field");
					found = true;
				}
			}
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONTAINER_DOD_GRID","COMMODITY_DOD_GRID"};
				String ebeanClassName[]={CargoChargeAssesmentContDODEBean.class.getName(),
						CargoChargeAssesmentCommDODEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "2");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}

	}
	
	//Lookup Starts
	/*********************************************************************
	*
	* Method Name:			lookUpContainerStatus
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpContainerStatus(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpContainerStatus(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerLoadEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCommodityCode
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCommodityCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCommodityCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	//Lookup Ends
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CargoChargeAssesmentEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	
	//For Getters and Setters Starts
	
	public ICargoChargeAssesmentSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ICargoChargeAssesmentSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public CargoChargeAssesmentDetailEBean getBean() {
		return bean;
	}

	public void setBean(CargoChargeAssesmentDetailEBean bean) {
		this.bean = bean;
	}

	public CargoChargeAssesmentContDODEBean getContDODBean() {
		return contDODBean;
	}

	public void setContDODBean(CargoChargeAssesmentContDODEBean contDODBean) {
		this.contDODBean = contDODBean;
	}

	public CargoChargeAssesmentCommDODEBean getCommDODBean() {
		return commDODBean;
	}

	public void setCommDODBean(CargoChargeAssesmentCommDODEBean commDODBean) {
		this.commDODBean = commDODBean;
	}

	public ArrayList<CntCombo> getApplTypeFlagDesc() {
		return applTypeFlagDesc;
	}

	public void setApplTypeFlagDesc(ArrayList<CntCombo> applTypeFlagDesc) {
		this.applTypeFlagDesc = applTypeFlagDesc;
	}

	public ArrayList<CntCombo> getServiceCategoryDesc() {
		return serviceCategoryDesc;
	}

	public void setServiceCategoryDesc(ArrayList<CntCombo> serviceCategoryDesc) {
		this.serviceCategoryDesc = serviceCategoryDesc;
	}

	public ArrayList<CntCombo> getCargoTradeDesc() {
		return cargoTradeDesc;
	}

	public void setCargoTradeDesc(ArrayList<CntCombo> cargoTradeDesc) {
		this.cargoTradeDesc = cargoTradeDesc;
	}

	public ArrayList<CntCombo> getTdsToDeductedDesc() {
		return tdsToDeductedDesc;
	}

	public void setTdsToDeductedDesc(ArrayList<CntCombo> tdsToDeductedDesc) {
		this.tdsToDeductedDesc = tdsToDeductedDesc;
	}

	public ArrayList<CntCombo> getStampdutyRecoveryDesc() {
		return stampdutyRecoveryDesc;
	}

	public void setStampdutyRecoveryDesc(ArrayList<CntCombo> stampdutyRecoveryDesc) {
		this.stampdutyRecoveryDesc = stampdutyRecoveryDesc;
	}

	public ArrayList<CntCombo> getOctroiDesc() {
		return octroiDesc;
	}

	public void setOctroiDesc(ArrayList<CntCombo> octroiDesc) {
		this.octroiDesc = octroiDesc;
	}

	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}

	public ArrayList<CntCombo> getHandlingTypeDesc() {
		return handlingTypeDesc;
	}

	public void setHandlingTypeDesc(ArrayList<CntCombo> handlingTypeDesc) {
		this.handlingTypeDesc = handlingTypeDesc;
	}

	public ArrayList<CntCombo> getDisposalModeDesc() {
		return disposalModeDesc;
	}

	public void setDisposalModeDesc(ArrayList<CntCombo> disposalModeDesc) {
		this.disposalModeDesc = disposalModeDesc;
	}

	public ArrayList<CntCombo> getIsCharitableDesc() {
		return isCharitableDesc;
	}

	public void setIsCharitableDesc(ArrayList<CntCombo> isCharitableDesc) {
		this.isCharitableDesc = isCharitableDesc;
	}

	public ArrayList<CntCombo> getDestinationDesc() {
		return destinationDesc;
	}

	public void setDestinationDesc(ArrayList<CntCombo> destinationDesc) {
		this.destinationDesc = destinationDesc;
	}

	public ArrayList<CntCombo> getModeOfOperationDesc() {
		return modeOfOperationDesc;
	}

	public void setModeOfOperationDesc(ArrayList<CntCombo> modeOfOperationDesc) {
		this.modeOfOperationDesc = modeOfOperationDesc;
	}

	//For Getters and Setters Ends
	
}
