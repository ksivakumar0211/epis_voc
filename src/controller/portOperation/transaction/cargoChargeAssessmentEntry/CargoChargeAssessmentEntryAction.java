package controller.portOperation.transaction.cargoChargeAssessmentEntry;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryDODEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryDetailEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryHeaderEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoViewEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.ICargoChargeAssessmentEntrySBeanGeneric;
import model.portOperation.transaction.cargoChargeAssessmentEntry.PartyViewEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.ModelUtil;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.view.CargoOccupancyWareHouseTypeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoChargeAssessmentEntryAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ICargoChargeAssessmentEntrySBeanGeneric objLocalRemote = null;
	private CargoChargeAssessmentEntryHeaderEBean bean;
	private CargoChargeAssessmentEntryDetailEBean detailBean;
	
	public CargoChargeAssessmentEntryAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Charge Assessment Entry.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Cargo Charge Assessment Entry.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Charge Assessment Entry.Show";	
	
	private ArrayList<CntCombo> applTypeFlagDesc;
	
	//For Detail 
	private ArrayList<CntCombo> handlingTypeDesc;
	private ArrayList<CntCombo> disposalModeDesc;
	private ArrayList<CntCombo> isCharitableDesc;
	private ArrayList<CntCombo> destinationDesc;
	private ArrayList<CntCombo> modeOfOperationDesc;
	private ArrayList<CntCombo> backToTownDesc;
	private ArrayList<CntCombo> cargoTradeDesc;
	
	
	public ArrayList<CntCombo> getCargoTradeDesc() {
		return cargoTradeDesc;
	}
	public void setCargoTradeDesc(ArrayList<CntCombo> cargoTradeDesc) {
		this.cargoTradeDesc = cargoTradeDesc;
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
		
		handlingTypeDesc = new ArrayList<CntCombo>();
		disposalModeDesc = new ArrayList<CntCombo>();
		isCharitableDesc = new ArrayList<CntCombo>();
		destinationDesc = new ArrayList<CntCombo>();
		modeOfOperationDesc = new ArrayList<CntCombo>();
		backToTownDesc = new ArrayList<CntCombo>();
		cargoTradeDesc = new ArrayList<CntCombo>();
		
		applTypeFlagDesc.add(new CntCombo("S", "Select"));
		applTypeFlagDesc.add(new CntCombo("I", "Import"));
		applTypeFlagDesc.add(new CntCombo("E", "Export")); 
		applTypeFlagDesc.add(new CntCombo("B", "Both")); 
		applTypeFlagDesc.add(new CntCombo("T", "Transhipment")); 
		
		handlingTypeDesc.add(new CntCombo("M","Mechanical"));
		handlingTypeDesc.add(new CntCombo("C","Conventional"));
		
		disposalModeDesc.add(new CntCombo("L","Loose"));
		disposalModeDesc.add(new CntCombo("B","Bag"));
		
		isCharitableDesc.add(new CntCombo("N", "No")); 
		isCharitableDesc.add(new CntCombo("Y", "Yes"));
		
		destinationDesc.add(new CntCombo("N", "No")); 
		destinationDesc.add(new CntCombo("Y", "Yes"));

		modeOfOperationDesc.add(new CntCombo("A", "Mechanical"));
		modeOfOperationDesc.add(new CntCombo("B", "Manual")); 
		
		backToTownDesc.add(new CntCombo("Y", "Yes"));
		backToTownDesc.add(new CntCombo("N", "No"));
		
		cargoTradeDesc.add(new CntCombo("F", "Foreign"));
		cargoTradeDesc.add(new CntCombo("C", "Costal")); 
		cargoTradeDesc.add(new CntCombo("I", "IWT")); 
		
		return null;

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
		
		/** Validation has been added by PROSENJIT on 27.08.2012 **/
		String vTask = (String) request.getParameter("task");
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		/** End of Validation **/		
		
		
		// TODO Auto-generated method stub
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	/* Validation method has been added by PROSENJIT on 27.08.2012 */
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((CargoChargeAssessmentEntryAction) actn).getBean();
		}
		
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Zone' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getZone_id(),"Zone","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.zone_id",chkFldErrMsg);
				found = true;
			}
			/* 'Zone' Field validation Ends */
			/* 'Application Type Flag' Field validation Starts */
			if(bean.getAppl_type_flag()==null || bean.getAppl_type_flag().equalsIgnoreCase("S")){
				addFieldError("bean.appl_type_flag","Application Type is required.");
				found = true;
			}
			/* 'Application Type Flag' Field validation Ends */
			
		}
			
		if (found)
		{		
			String[] gridId={"DETAIL_GRID"};
			String[] ebeanClassName={CargoChargeAssessmentEntryDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			return (Object) new Object[] {pageName,getFieldErrors() };
		} 
		else
		{
			return null;
		}
			
	}
	/* End of Validation by PROSENJIT on 27.08.2012 */
	
	
	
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
	public ArrayList<CntCombo> getBackToTownDesc() {
		return backToTownDesc;
	}
	public void setBackToTownDesc(ArrayList<CntCombo> backToTownDesc) {
		this.backToTownDesc = backToTownDesc;
	}
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.application.cargoChargeAssesmentEntry.ICargoChargeAssesmentEntrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoChargeAssessmentEntrySBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoChargeAssessmentEntrySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoChargeAssessmentEntrySBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		CargoChargeAssessmentEntryHeaderEBean cargoChargeAssessmentEntryHeader = (CargoChargeAssessmentEntryHeaderEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1],pkValArry[2]});
		
		if (actn != null)
			((CargoChargeAssessmentEntryAction) actn).setBean(cargoChargeAssessmentEntryHeader);
		
		ControllerUtil.multiEntryClean(request);
		
		// Assess Detail Tab
		ArrayList<CargoChargeAssessmentEntryDetailEBean> detailList = (ArrayList<CargoChargeAssessmentEntryDetailEBean>)ModelUtil.getArrayListFromPersistanceBag(cargoChargeAssessmentEntryHeader.getCargoChargeAssEntDetail().toArray(), CargoChargeAssessmentEntryDetailEBean.class.getName());
		cargoChargeAssessmentEntryHeader.setCargoChargeAssEntDetail(null);

		// Assess DOD Tab
		if(detailList != null)
		{
			for(int i = 0; i < detailList.size(); i++)
			{
				CargoChargeAssessmentEntryDetailEBean detailObj = (CargoChargeAssessmentEntryDetailEBean)detailList.get(i);
				ArrayList<CargoChargeAssessmentEntryDODEBean> assessDODList= (ArrayList<CargoChargeAssessmentEntryDODEBean>)ModelUtil.getArrayListFromPersistanceBag(detailObj.getDodList().toArray(), CargoChargeAssessmentEntryDODEBean.class.getName());
				detailObj.setDodList(assessDODList);
			}
		}
		
		
		if(cargoChargeAssessmentEntryHeader != null)
		{
			ControllerUtil.setShowPageGridData(request, "DETAIL_GRID",detailList,CargoChargeAssessmentEntryDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, detailList,actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		11-JUNE-2012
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
		ControllerUtil.setShowPageGridData(request,null,ret,CargoChargeAssessmentEntryHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		
	}

	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpParty(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PartyViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpService(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpService(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ServiceTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupZone
	* Date of Creation:		27-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	// Zone_id LOV has been added by PROSENJIT on 27.08.2012, as instructed by Subhabrata da.
	public String lookupZone(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateZoneLookup(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	// End of LOV Addition by PROSENJIT.
	
	
	//Detail Starts
	/*********************************************************************
	*
	* Method Name:			onGridClickDetail
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on DetailList page
	*
	********************************************************************/
	public String onGridClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((CargoChargeAssessmentEntryAction)actn).getDetailBean(), "DETAIL_GRID", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.multiEntryRefreshData(request, null, null);	
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntryGetForward(request);
			
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDetail
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Detail Edit Page
	*
	********************************************************************/	
	
	public String okClickEditDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		detailBean = ((CargoChargeAssessmentEntryAction) actn).getDetailBean();
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"DETAIL_GRID",request,
				IGMCargoDetailEBean .class.getName(),null,null,null);// M.E.
		
		((CargoChargeAssessmentEntryAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Parent settings after coming from child link
	*
	********************************************************************/
	
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		Object ob=ControllerUtil.multiEntryGatherDofD("DETAIL_GRID",request);
		
		Object[] obArr=(Object[])ob;
		ArrayList<CargoChargeAssessmentEntryDetailEBean> detailList=(ArrayList<CargoChargeAssessmentEntryDetailEBean>)obArr[1];
		
		/// done() method modified by PROSENJIT on 05.09.2012, as instructed by Subhabrata da.
		//CargoChargeAssessmentEntryHeaderEBean  header = (CargoChargeAssessmentEntryHeaderEBean)((CargoChargeAssessmentEntryAction)obArr[0]).getBean();
		CargoChargeAssessmentEntryHeaderEBean  header = ((CargoChargeAssessmentEntryHeaderEBean)obArr[0]);
		header.setCargoChargeAssEntDetail(detailList);
		/// End of modification.
		
		((CargoChargeAssessmentEntryAction)actn).setBean(header);
		
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, detailList,actn);
		ControllerUtil.setShowPageGridData(request,"DETAIL_GRID",detailList,CargoChargeAssessmentEntryDetailEBean.class.getName());
		
		String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String gridIds[]={"DETAIL_GRID"};
		String ebeanClassName[]={CargoChargeAssessmentEntryDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setActiveTag(request, "1");
		return forwdName;//M.E.
	}
	//Detail Ends
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		14-JUNE-2012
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
			bean = ((CargoChargeAssessmentEntryAction) actn).getBean();
		}		
		CargoChargeAssessmentEntryHeaderEBean oldBean = (CargoChargeAssessmentEntryHeaderEBean) objLocalRemote.getByPK(new String[]{bean.getAssess_document_number(),bean.getReqcoc_document_number(),bean.getReqcoc_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		// Cargo Details
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		bean.setCargoChargeAssEntDetail(detailList);
		
		Object ret = objLocalRemote.edit(bean);
		
		/** Procedure Call has been added by PROSENJIT on 05.09.2012,as instructed by Subhabrata da. **/		
		if (((String[])ret)[0].equals("success"))
		{
			//Procedure Call			
			Object ret1 = procCall(bean);
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				ControllerUtil.setPageSuccessMessage(request,"Cargo Charge Assessment Modified Successfully");
			}else {
				ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret1)[1]);
			}
			//Procedure Call Complete
					
			//ControllerUtil.setPageSuccessMessage(request, "Cargo Charge Assessment Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		05-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	/** Procedure has been added by PROSENJIT on 05.09.2012,as instructed by Subhabrata da. **/
	public Object procCall(Object obj) {
		// TODO Auto-generated method stub
		try {
			CargoChargeAssessmentEntryHeaderEBean ob = (CargoChargeAssessmentEntryHeaderEBean)obj;
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call po_process_pkg.po_cargo_charge_assessment('"+ob.getAssess_document_number()+"')}");
				cs.execute();
				conn.close();
									
				return new String[] { "success",""};
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();				
				return new String[] { "err", e.getMessage() };
				
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		}
	}// End of Procedure call.
	
	
	public void openDofD(HttpServletRequest request,
            HttpServletResponse response, Object actn) throws Exception 
    {   
        Object headerBean = ((CargoChargeAssessmentEntryAction) actn).getBean(); 
        request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN", headerBean);
        String lpk = request.getParameter("lpk");
        String pk = request.getParameter("pk");
        response.sendRedirect("CargoChargeAssesmentEntryDODAction?task=openDofD&lpk="+lpk+"&pk="+pk+"");
    }

	public CargoChargeAssessmentEntryHeaderEBean getBean() {
		return bean;
	}

	public void setBean(CargoChargeAssessmentEntryHeaderEBean bean) {
		this.bean = bean;
	}

	public ICargoChargeAssessmentEntrySBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(
			ICargoChargeAssessmentEntrySBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public CargoChargeAssessmentEntryDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(CargoChargeAssessmentEntryDetailEBean detailBean) {
		this.detailBean = detailBean;
	}

	public ArrayList<CntCombo> getApplTypeFlagDesc() {
		return applTypeFlagDesc;
	}

	public void setApplTypeFlagDesc(ArrayList<CntCombo> applTypeFlagDesc) {
		this.applTypeFlagDesc = applTypeFlagDesc;
	}

	
// Priyanka Starts
	
	/*********************************************************************
	*
	* Method Name:			lookupWareHouseType
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupWareHouseType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupWareHouseType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyWareHouseTypeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
// Priyanka Ends
	
	

}
