package controller.portOperation.transaction.cargoChargeAssessmentEntry;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentCommDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentContDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailEBean;
import model.portOperation.application.cargoChargeAssesment.ICargoChargeAssesmentSBeanGeneric;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryDODEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryDetailEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryHeaderEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.ICargoChargeAssessmentEntrySBeanGeneric;
import model.util.ModelUtil;

import controller.common.pageControl.CntCombo;
import controller.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDODAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CargoChargeAssesmentEntryDODAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ICargoChargeAssessmentEntrySBeanGeneric objLocalRemote = null;
	private CargoChargeAssessmentEntryDetailEBean bean;
	private CargoChargeAssessmentEntryDODEBean dodBean;
	
	public CargoChargeAssesmentEntryDODAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	private static final String DOD_PAGE_NAME="Port Operation.Transaction.Cargo Charge Assessment Entry.Cargo Service Details.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Charge Assessment Entry.Cargo Service Details.Show";	
	
	private ArrayList<CntCombo> handlingTypeDesc;
	private ArrayList<CntCombo> disposalModeDesc;
	private ArrayList<CntCombo> isCharitableDesc;
	private ArrayList<CntCombo> destinationDesc;
	private ArrayList<CntCombo> modeOfOperationDesc;
	private ArrayList<CntCombo> backToTownDesc;
	private ArrayList<CntCombo> cargoTradeDesc;
	
	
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
		
		handlingTypeDesc = new ArrayList<CntCombo>();
		disposalModeDesc = new ArrayList<CntCombo>();
		isCharitableDesc = new ArrayList<CntCombo>();
		destinationDesc = new ArrayList<CntCombo>();
		modeOfOperationDesc = new ArrayList<CntCombo>();
		backToTownDesc = new ArrayList<CntCombo>();
		cargoTradeDesc = new ArrayList<CntCombo>();
		
		
		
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
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		15-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.application.cargoChargeAssesmentEntry.ICargoChargeAssessmentEntrySBeanGeneric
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
	* Method Name:			openDofD
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open DOD page
	*
	********************************************************************/

	
	public String openDofD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bean = (CargoChargeAssessmentEntryDetailEBean) ControllerUtil.multiEntryOpenDofD(request,
				CargoChargeAssessmentEntryDetailEBean.class.getName(), bean, actn, "DETAIL_GRID",
				"DOD_GRID");
		
		((CargoChargeAssesmentEntryDODAction) actn).setBean(bean);

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);

		if (bean.getDodList() != null) 
		{
			@SuppressWarnings("unchecked")
			ArrayList<CargoChargeAssessmentEntryDODEBean> sub_list = (ArrayList<CargoChargeAssessmentEntryDODEBean>) ModelUtil.getArrayListFromPersistanceBag(bean.getDodList().toArray(), CargoChargeAssessmentEntryDODEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"DOD_GRID",bean.getDodList().toArray(),CargoChargeAssessmentEntryDODEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("DOD_GRID", request,
					sub_list, actn);// M.E. ************************
		}
		return "edit";
	}

	//DOD Starts
	/*********************************************************************
	*
	* Method Name:			onGridClickDOD
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String onGridClickDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((CargoChargeAssesmentEntryDODAction) actn)
				.getDodBean(), "DOD_GRID", "bean",
				"dodBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		return "edit";// ME
	}
	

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
	
	public String okClickForDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		dodBean = ((CargoChargeAssesmentEntryDODAction) actn).getDodBean();
		
		ControllerUtil.multiEntryAddEdit(actn, dodBean,"DOD_GRID", request,
				null,null,null,null);// M.E
		
		
		((CargoChargeAssesmentEntryDODAction) actn).setDodBean(null);
		ControllerUtil.setActiveTag(request, "1");

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		return "edit";
	}
	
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

		ControllerUtil.multiEntryCloseDofD("DETAIL_GRID", "DOD_GRID",
				CargoChargeAssessmentEntryDetailEBean.class.getName(), CargoChargeAssessmentEntryDODEBean.class.getName(),
				"dodList", request);
		return "parent";
	}
	//DOD Ends
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		18-JUNE-2012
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

	public ArrayList<CntCombo> getCargoTradeDesc() {
		return cargoTradeDesc;
	}

	public void setCargoTradeDesc(ArrayList<CntCombo> cargoTradeDesc) {
		this.cargoTradeDesc = cargoTradeDesc;
	}

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}

	
	public ICargoChargeAssessmentEntrySBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(
			ICargoChargeAssessmentEntrySBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public CargoChargeAssessmentEntryDetailEBean getBean() {
		return bean;
	}

	public void setBean(CargoChargeAssessmentEntryDetailEBean bean) {
		this.bean = bean;
	}

	public CargoChargeAssessmentEntryDODEBean getDodBean() {
		return dodBean;
	}

	public void setDodBean(CargoChargeAssessmentEntryDODEBean dodBean) {
		this.dodBean = dodBean;
	}
	
	

}
