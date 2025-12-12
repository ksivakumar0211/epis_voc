package controller.portOperation.application.bermanApplication;

import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.common.pageControl.CntCombo;
import controller.portOperation.agent.application.importExportApplication.ImportExportApplicationDODAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationDODEBean;
import model.portOperation.application.bermanApplication.BermanApplicationDODEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.application.bermanApplication.CargoSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.IBermanApplicationSBeanGeneric;
import model.util.ModelUtil;

public class BermanApplicationDODAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	IBermanApplicationSBeanGeneric objLocalRemote = null;
	
	private BermanApplicationHdrEBean bermanHdrEBean;
	private CargoSummeryDetailsDtlEBean bean;
	private BermanApplicationDODEBean bermanDODBean;

	private static final String  DOD_PAGE_NAME="Agent.Application.Berman Application.Cargo Summary Detail";
	private static final String SHOW_PAGE_NAME = "Agent.Application.Berman Application.Show";
	
	Boolean tonnage_Flag = true;
	
	private ArrayList<CntCombo> anchorageBerth;
	private ArrayList<CntCombo> ispsLevel;
	private ArrayList<CntCombo> previousPortIspsLevel;
	private ArrayList<CntCombo> typeOfPropeller;
	private ArrayList<CntCombo> hazardousCargoOnBoard;
	private ArrayList<CntCombo> sludgeDisposal;
	private ArrayList<CntCombo> comingFromYellowFeverArea;
	private ArrayList<CntCombo> stowawayOnBoard;
	private ArrayList<CntCombo> exportCargoReady;
	private ArrayList<CntCombo> doubleBankingRequired;
	private ArrayList<CntCombo> lighterageOperationRequired;
	private ArrayList<CntCombo> floatingCraneRequired;
	private ArrayList<CntCombo> shoreCraneRequired;
	private ArrayList<CntCombo> freshWaterRequired;
	private ArrayList<CntCombo> gasFreeCertAttached;
	private ArrayList<CntCombo> portChargesAfterSailing;
	private ArrayList<CntCombo> radarOperational;
	private ArrayList<CntCombo> aisOperational;
	private ArrayList<CntCombo> gyroOperational;
	private ArrayList<CntCombo> combinationLaddar;
	private ArrayList<CntCombo> anchorSeaworthy;
	private ArrayList<CntCombo> healthClearance;
	private ArrayList<CntCombo> vesselMetWithAcc;
	private ArrayList<CntCombo> impExpTrnsFlg;
	private ArrayList<CntCombo> statusFlagDesc;
	
	public BermanApplicationDODAction() {
		// TODO Auto-generated constructor stub
	
		super();
		populateDropDown();
		objLocalRemote= getSBean();
	}
	
	public String populateDropDown() {
		
		anchorageBerth = new ArrayList<CntCombo>();
		ispsLevel = new ArrayList<CntCombo>();
		previousPortIspsLevel = new ArrayList<CntCombo>();
		typeOfPropeller = new ArrayList<CntCombo>();
		hazardousCargoOnBoard = new ArrayList<CntCombo>();
		sludgeDisposal = new ArrayList<CntCombo>();
		comingFromYellowFeverArea = new ArrayList<CntCombo>();
		stowawayOnBoard = new ArrayList<CntCombo>();
		exportCargoReady = new ArrayList<CntCombo>();
		doubleBankingRequired = new ArrayList<CntCombo>();
		lighterageOperationRequired = new ArrayList<CntCombo>();
		floatingCraneRequired = new ArrayList<CntCombo>();
		shoreCraneRequired = new ArrayList<CntCombo>();
		freshWaterRequired = new ArrayList<CntCombo>();
		gasFreeCertAttached = new ArrayList<CntCombo>();
		portChargesAfterSailing = new ArrayList<CntCombo>();
		radarOperational = new ArrayList<CntCombo>();
		aisOperational = new ArrayList<CntCombo>();
		gyroOperational = new ArrayList<CntCombo>();
		combinationLaddar = new ArrayList<CntCombo>();
		anchorSeaworthy = new ArrayList<CntCombo>();
		healthClearance = new ArrayList<CntCombo>();
		vesselMetWithAcc = new ArrayList<CntCombo>();
		impExpTrnsFlg = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();

		anchorageBerth.add(new CntCombo("A", "Anchorage"));
		anchorageBerth.add(new CntCombo("B", "Berth"));
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));

		hazardousCargoOnBoard.add(new CntCombo("Y", "No"));
		hazardousCargoOnBoard.add(new CntCombo("N", "Yes"));

		sludgeDisposal.add(new CntCombo("Y", "No"));
		sludgeDisposal.add(new CntCombo("N", "Yes"));

		comingFromYellowFeverArea.add(new CntCombo("Y", "No"));
		comingFromYellowFeverArea.add(new CntCombo("N", "Yes"));

		stowawayOnBoard.add(new CntCombo("Y", "No"));
		stowawayOnBoard.add(new CntCombo("N", "Yes"));

		exportCargoReady.add(new CntCombo("Y", "No"));
		exportCargoReady.add(new CntCombo("N", "Yes"));

		doubleBankingRequired.add(new CntCombo("Y", "No"));
		doubleBankingRequired.add(new CntCombo("N", "Yes"));

		lighterageOperationRequired.add(new CntCombo("Y", "No"));
		lighterageOperationRequired.add(new CntCombo("N", "Yes"));

		floatingCraneRequired.add(new CntCombo("Y", "No"));
		floatingCraneRequired.add(new CntCombo("N", "Yes"));

		shoreCraneRequired.add(new CntCombo("Y", "No"));
		shoreCraneRequired.add(new CntCombo("N", "Yes"));

		freshWaterRequired.add(new CntCombo("Y", "No"));
		freshWaterRequired.add(new CntCombo("N", "Yes"));

		gasFreeCertAttached.add(new CntCombo("Y", "No"));
		gasFreeCertAttached.add(new CntCombo("N", "Yes"));

		portChargesAfterSailing.add(new CntCombo("Y", "No"));
		portChargesAfterSailing.add(new CntCombo("N", "Yes"));

		radarOperational.add(new CntCombo("Y", "No"));
		radarOperational.add(new CntCombo("N", "Yes"));

		aisOperational.add(new CntCombo("Y", "No"));
		aisOperational.add(new CntCombo("N", "Yes"));

		gyroOperational.add(new CntCombo("Y", "No"));
		gyroOperational.add(new CntCombo("N", "Yes"));

		combinationLaddar.add(new CntCombo("Y", "No"));
		combinationLaddar.add(new CntCombo("N", "Yes"));

		anchorSeaworthy.add(new CntCombo("Y", "No"));
		anchorSeaworthy.add(new CntCombo("N", "Yes"));

		healthClearance.add(new CntCombo("Y", "No"));
		healthClearance.add(new CntCombo("N", "Yes"));

		vesselMetWithAcc.add(new CntCombo("Y", "No"));
		vesselMetWithAcc.add(new CntCombo("N", "Yes"));

		ispsLevel.add(new CntCombo("1", "1"));
		ispsLevel.add(new CntCombo("2", "2"));
		ispsLevel.add(new CntCombo("3", "3"));

		previousPortIspsLevel.add(new CntCombo("1", "1"));
		previousPortIspsLevel.add(new CntCombo("2", "2"));
		previousPortIspsLevel.add(new CntCombo("3", "3"));

		typeOfPropeller.add(new CntCombo("V", "VRP"));
		typeOfPropeller.add(new CntCombo("F", "Fixed"));

		impExpTrnsFlg.add(new CntCombo("I", "Import"));
		impExpTrnsFlg.add(new CntCombo("E", "Export"));
		impExpTrnsFlg.add(new CntCombo("T", "Transshipment"));
		impExpTrnsFlg.add(new CntCombo("S", "Same Bottom"));

		return null;
	}

	private IBermanApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil
					.getGenericSessionBean("BermanApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBermanApplicationSBeanGeneric) obj;
	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	
	public IBermanApplicationSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IBermanApplicationSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
	public ArrayList<CntCombo> getAnchorageBerth() {
		return anchorageBerth;
	}
	public void setAnchorageBerth(ArrayList<CntCombo> anchorageBerth) {
		this.anchorageBerth = anchorageBerth;
	}
	public ArrayList<CntCombo> getIspsLevel() {
		return ispsLevel;
	}
	public void setIspsLevel(ArrayList<CntCombo> ispsLevel) {
		this.ispsLevel = ispsLevel;
	}
	public ArrayList<CntCombo> getPreviousPortIspsLevel() {
		return previousPortIspsLevel;
	}
	public void setPreviousPortIspsLevel(ArrayList<CntCombo> previousPortIspsLevel) {
		this.previousPortIspsLevel = previousPortIspsLevel;
	}
	public ArrayList<CntCombo> getTypeOfPropeller() {
		return typeOfPropeller;
	}
	public void setTypeOfPropeller(ArrayList<CntCombo> typeOfPropeller) {
		this.typeOfPropeller = typeOfPropeller;
	}
	public ArrayList<CntCombo> getHazardousCargoOnBoard() {
		return hazardousCargoOnBoard;
	}
	public void setHazardousCargoOnBoard(ArrayList<CntCombo> hazardousCargoOnBoard) {
		this.hazardousCargoOnBoard = hazardousCargoOnBoard;
	}
	public ArrayList<CntCombo> getSludgeDisposal() {
		return sludgeDisposal;
	}
	public void setSludgeDisposal(ArrayList<CntCombo> sludgeDisposal) {
		this.sludgeDisposal = sludgeDisposal;
	}
	public ArrayList<CntCombo> getComingFromYellowFeverArea() {
		return comingFromYellowFeverArea;
	}
	public void setComingFromYellowFeverArea(
			ArrayList<CntCombo> comingFromYellowFeverArea) {
		this.comingFromYellowFeverArea = comingFromYellowFeverArea;
	}
	public ArrayList<CntCombo> getStowawayOnBoard() {
		return stowawayOnBoard;
	}
	public void setStowawayOnBoard(ArrayList<CntCombo> stowawayOnBoard) {
		this.stowawayOnBoard = stowawayOnBoard;
	}
	public ArrayList<CntCombo> getExportCargoReady() {
		return exportCargoReady;
	}
	public void setExportCargoReady(ArrayList<CntCombo> exportCargoReady) {
		this.exportCargoReady = exportCargoReady;
	}
	public ArrayList<CntCombo> getDoubleBankingRequired() {
		return doubleBankingRequired;
	}
	public void setDoubleBankingRequired(ArrayList<CntCombo> doubleBankingRequired) {
		this.doubleBankingRequired = doubleBankingRequired;
	}
	public ArrayList<CntCombo> getLighterageOperationRequired() {
		return lighterageOperationRequired;
	}
	public void setLighterageOperationRequired(
			ArrayList<CntCombo> lighterageOperationRequired) {
		this.lighterageOperationRequired = lighterageOperationRequired;
	}
	public ArrayList<CntCombo> getFloatingCraneRequired() {
		return floatingCraneRequired;
	}
	public void setFloatingCraneRequired(ArrayList<CntCombo> floatingCraneRequired) {
		this.floatingCraneRequired = floatingCraneRequired;
	}
	public ArrayList<CntCombo> getShoreCraneRequired() {
		return shoreCraneRequired;
	}
	public void setShoreCraneRequired(ArrayList<CntCombo> shoreCraneRequired) {
		this.shoreCraneRequired = shoreCraneRequired;
	}
	public ArrayList<CntCombo> getFreshWaterRequired() {
		return freshWaterRequired;
	}
	public void setFreshWaterRequired(ArrayList<CntCombo> freshWaterRequired) {
		this.freshWaterRequired = freshWaterRequired;
	}
	public ArrayList<CntCombo> getGasFreeCertAttached() {
		return gasFreeCertAttached;
	}
	public void setGasFreeCertAttached(ArrayList<CntCombo> gasFreeCertAttached) {
		this.gasFreeCertAttached = gasFreeCertAttached;
	}
	public ArrayList<CntCombo> getPortChargesAfterSailing() {
		return portChargesAfterSailing;
	}
	public void setPortChargesAfterSailing(
			ArrayList<CntCombo> portChargesAfterSailing) {
		this.portChargesAfterSailing = portChargesAfterSailing;
	}
	public ArrayList<CntCombo> getRadarOperational() {
		return radarOperational;
	}
	public void setRadarOperational(ArrayList<CntCombo> radarOperational) {
		this.radarOperational = radarOperational;
	}
	public ArrayList<CntCombo> getAisOperational() {
		return aisOperational;
	}
	public void setAisOperational(ArrayList<CntCombo> aisOperational) {
		this.aisOperational = aisOperational;
	}
	public ArrayList<CntCombo> getGyroOperational() {
		return gyroOperational;
	}
	public void setGyroOperational(ArrayList<CntCombo> gyroOperational) {
		this.gyroOperational = gyroOperational;
	}
	public ArrayList<CntCombo> getCombinationLaddar() {
		return combinationLaddar;
	}
	public void setCombinationLaddar(ArrayList<CntCombo> combinationLaddar) {
		this.combinationLaddar = combinationLaddar;
	}
	public ArrayList<CntCombo> getAnchorSeaworthy() {
		return anchorSeaworthy;
	}
	public void setAnchorSeaworthy(ArrayList<CntCombo> anchorSeaworthy) {
		this.anchorSeaworthy = anchorSeaworthy;
	}
	public ArrayList<CntCombo> getHealthClearance() {
		return healthClearance;
	}
	public void setHealthClearance(ArrayList<CntCombo> healthClearance) {
		this.healthClearance = healthClearance;
	}
	
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getVesselMetWithAcc() {
		return vesselMetWithAcc;
	}
	public void setVesselMetWithAcc(ArrayList<CntCombo> vesselMetWithAcc) {
		this.vesselMetWithAcc = vesselMetWithAcc;
	}
	public ArrayList<CntCombo> getImpExpTrnsFlg() {
		return impExpTrnsFlg;
	}
	public void setImpExpTrnsFlg(ArrayList<CntCombo> impExpTrnsFlg) {
		this.impExpTrnsFlg = impExpTrnsFlg;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public CargoSummeryDetailsDtlEBean getBean() {
		return bean;
	}
	public void setBean(CargoSummeryDetailsDtlEBean bean) {
		this.bean = bean;
	}
	public BermanApplicationDODEBean getBermanDODBean() {
		return bermanDODBean;
	}
	public void setBermanDODBean(BermanApplicationDODEBean bermanDODBean) {
		this.bermanDODBean = bermanDODBean;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForCargoDOD")) 
		{
			return validateDOD(request, response, actn, "edit");
		}
		
		
		return null;
	}
	private Object validateDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		
		boolean found = false,nan;
		
		if (actn != null)
		{
			bermanDODBean = ((BermanApplicationDODAction) actn).getBermanDODBean();
		}		
		if (bermanDODBean.getCargo_desc() == null || bermanDODBean.getCargo_desc().equals("") || bermanDODBean.getCargo_desc().length() <= 0) 
		{
			addFieldError("bermanDODBean.cargo_desc","Cargo Description is required");
			found = true;
		}
			
		nan=false;
		/*if( bermanDODBean.getCargo_tonnage().isEmpty() == false || bermanDODBean.getCargo_tonnage().length() > 0)
		{
			 Iff 'cargo_tonnage' is not an empty Field... 
			try
			{					
				Double.parseDouble(bermanDODBean.getCargo_tonnage());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bermanDODBean.cargo_tonnage","Cargo Tonnage should be numeric.");
				found = true;			
			}
		}*/
		//'Cargo Tonnage' Field Validation Starts	
        if( bermanDODBean.getCargo_tonnage() != null && bermanDODBean.getCargo_tonnage().trim().length() > 0  )
		{
        	try {
				Long var = Long.parseLong(bermanDODBean.getCargo_tonnage());
				if(var < 0)
				{
					addFieldError("bermanDODBean.cargo_tonnage", "Please enter a positive value for Cargo Tonnage");
					found = true;
					tonnage_Flag = false;
				}
				else if(bermanDODBean.getCargo_tonnage().length() > 8)
				{
					addFieldError("bermanDODBean.cargo_tonnage", "Please enter maximum 8 digits for Numeric value");
					found = true;
					tonnage_Flag = false;
				}
        	}
			catch(Exception e){	
	        try {
				Double expDouble = Double.parseDouble(bermanDODBean.getCargo_tonnage());
				if(expDouble < 0.0)
				{
					addFieldError("bermanDODBean.cargo_tonnage", "Please enter a positive value for Crago Tonnage");
					found = true;
					tonnage_Flag = false;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = bermanDODBean.getCargo_tonnage().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
			        if (matcher.matches()) {
		            System.out.println("Matched");
			        } 
			        else {
		            System.out.println("Not Matched");
		            
		            addFieldError("bermanDODBean.cargo_tonnage","Please enter in \"xxxxxxxx.xxx\" Format for Decimal value");
					found = true;				
					tonnage_Flag = false;
		        	}
				}
				}catch(NumberFormatException ex)
				{
					addFieldError("bermanDODBean.cargo_tonnage", "Please enter a Numeric value for Cargo Tonnage");
					found = true;
					tonnage_Flag = false;
				}
			}
        	//Cargo Summary

/*        	if(tonnage_Flag) {
        		if(Long.parseLong(bean.getTot_car_tonn()) < Long.parseLong(bermanDODBean.getCargo_tonnage())) {
    				addFieldError("bermanDODBean.cargo_tonnage", "Cargo Tonnage should be equal to or less than Total Cargo Tonnage;");
    				found = true;
    			}
        		Integer tot_car_tonn = Integer.parseInt(bean.getTot_car_tonn());
            	Integer cargo_tonnage = 0;//Integer.parseInt(bermanDODBean.getCargo_tonnage());
            	if (bermanHdrEBean.getCargoSummeryDetails() != null) {
            		ArrayList cargoSummeryDetails = (ArrayList) bermanHdrEBean.getCargoSummeryDetails();
            		ArrayList cargoDodList = (ArrayList) bean.getCargoDOD();
            		for(int i=0; i<bean.getCargoDOD().size(); i++) {
            		 cargo_tonnage = cargo_tonnage + Integer.parseInt(bermanDODBean.getCargo_tonnage());
            		}
            	}
            	
            	if(cargo_tonnage > tot_car_tonn) {
            		addFieldError("bermanDODBean.cargo_tonnage", "Cargo Tonnage should be equal to or less than Total Cargo Tonnage;");
    				found = true;
            	}
        	}
 */
		}
         //'Cargo Tonnage' Field validation ends 	  
		
		
		if (found)
		{	
			
				ControllerUtil.setPageName(request, DOD_PAGE_NAME);		
			
			try {
				
				String gridIds[]={"CARGO_DOD_GRID"};
				String ebeanClassName[]={BermanApplicationDODEBean.class.getName()};
				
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
		bean = (CargoSummeryDetailsDtlEBean) ControllerUtil.multiEntryOpenDofD(request,
				CargoSummeryDetailsDtlEBean.class.getName(), bean, actn, "CARGOSUMMERY_GRID",
				"CARGO_DOD_GRID");
		((BermanApplicationDODAction) actn).setBean(bean);

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);

		if (bean.getCargoDOD() != null) 
		{
			ArrayList sub_list = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(bean.getCargoDOD()
							.toArray(), BermanApplicationDODEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"CARGO_DOD_GRID",bean.getCargoDOD().toArray(),BermanApplicationDODEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("CARGO_DOD_GRID", request,
					sub_list, actn);// M.E. ************************
		}
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForCargoDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForCargoDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bermanDODBean = ((BermanApplicationDODAction) actn).getBermanDODBean();
		
		ControllerUtil.multiEntryAddEdit(actn, bermanDODBean,"CARGO_DOD_GRID", request,
				null,null,null,null);// M.E.
		
		
		((BermanApplicationDODAction) actn).setBermanDODBean(null);
		ControllerUtil.setActiveTag(request, "1");

		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		return "edit";
	}

	/*********************************************************************
	*
	* Method Name:			onGridClickCargoDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Container DOD page
	*
	********************************************************************/

	public String onGridClickCargoDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((BermanApplicationDODAction) actn).getBermanDODBean(), "CARGO_DOD_GRID", "bean",
				"bermanDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		
		return "edit";// ME
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteCargoDOD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conatiner DOD page
	*
	********************************************************************/

	
	public String onGridDeleteCargoDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, BermanApplicationDODEBean.class, "CARGO_DOD_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteCargoDOD(pkValArry);
		}
		if(ret==null){
			ArrayList al = new ArrayList();
			al.add("Cargo Summary DOD Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Cargo Summary DOD Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			ArrayList al = new ArrayList();
			al.add("Cannot Delete Cargo Summary DOD");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		ControllerUtil.setActiveTag(request, "1");
//		return ControllerUtil.multiEntryGetForward(request);
		return "edit";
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

		ControllerUtil.multiEntryCloseDofD("CARGOSUMMERY_GRID", "CARGO_DOD_GRID",
				CargoSummeryDetailsDtlEBean.class.getName(), BermanApplicationDODEBean.class.getName(),
				"cargoDOD", request);
		return "parent";
	}
	
	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 27-APR-2012 Author Name: Ranjan Ghosh
	 * Inputs Params: javax.servlet.http.HttpServletRequest,javax.servlet.http.
	 * HttpServletResponse,Object Outputs: java.lang.String Purpose: Show
	 * records in show page
	 * 
	 ********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String[] param = {
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getUser_id(),
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getSelectedZoneID() };
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request, null, ret,
					BermanApplicationHdrEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

}
