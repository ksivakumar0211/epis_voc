package controller.railwayOperation.transaction.placementForLoading;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyEquipmentDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;

import model.railwayOperation.master.line.LineEBean;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.sideType.SideEBean;
import model.railwayOperation.master.wagonType.WagonTypeEBean;
import model.railwayOperation.transaction.placementForLoading.IPlacementForLoadingSBeanGeneric;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingDetailEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;


import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;

import controller.common.pageControl.CntCombo;
import controller.portOperation.transaction.cargoOccupancy.CargoOccupancyAction;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PlacementForLoadingAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;

	IPlacementForLoadingSBeanGeneric objLocalRemote = null;
	private PlacementForLoadingEBean bean;
	private PlacementForLoadingDetailEBean detailBean;
	private ArrayList<CntCombo> insideOutFlagDesc;
	private ArrayList<CntCombo> cargoContFlagDesc;
	private ArrayList<CntCombo> contSize1Desc;
	private ArrayList<CntCombo> contSize2Desc;
	private ArrayList<CntCombo> releaseFlagDesc;
	private ArrayList<CntCombo> manMecFlagDesc;
	private ArrayList<CntCombo> cont1loadEmpFlagDesc;
	private ArrayList<CntCombo> cont2loadEmpFlagDesc;
	
	private static int slno=0;
	
	public PlacementForLoadingAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		
		insideOutFlagDesc = new ArrayList<CntCombo>();
		cargoContFlagDesc = new ArrayList<CntCombo>();
		contSize1Desc = new ArrayList<CntCombo>();
		contSize2Desc = new ArrayList<CntCombo>();
		releaseFlagDesc = new ArrayList<CntCombo>();
		manMecFlagDesc = new ArrayList<CntCombo>();
		cont1loadEmpFlagDesc = new ArrayList<CntCombo>();
		cont2loadEmpFlagDesc = new ArrayList<CntCombo>(); 
		
		insideOutFlagDesc.add(new CntCombo("I", "Inside"));
		insideOutFlagDesc.add(new CntCombo("O", "Outside"));
		
		cargoContFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoContFlagDesc.add(new CntCombo("T", "Container"));
		
		contSize1Desc.add(new CntCombo("T", "20 Feet"));
		contSize1Desc.add(new CntCombo("F", "40 Feet"));
		contSize1Desc.add(new CntCombo("G", "Above 40 Feet"));
		
		contSize2Desc.add(new CntCombo("T", "20 Feet"));
		contSize2Desc.add(new CntCombo("F", "40 Feet"));
		contSize2Desc.add(new CntCombo("G", "Above 40 Feet"));
		
		releaseFlagDesc.add(new CntCombo("Y", "Yes"));
		releaseFlagDesc.add(new CntCombo("N", "No"));
		
		
		cont1loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		cont1loadEmpFlagDesc.add(new CntCombo("E", "Empty"));
		
		cont2loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		cont2loadEmpFlagDesc.add(new CntCombo("E", "Empty"));
		
		manMecFlagDesc.add(new CntCombo("MEC", "Mechanical"));
		manMecFlagDesc.add(new CntCombo("MAN", "Manual"));
		return null;
	}

	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.igm.IIGMSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPlacementForLoadingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PlacementForLoadingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPlacementForLoadingSBeanGeneric) obj;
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
		
	/*	String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,IGMHeaderEBean.class.getName());*/
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Show");
		return "show";
		
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Hashtable<String,String>> readExcel(String fileName){

		try {
		     
		    List<Hashtable<String,String>> list = new ArrayList<Hashtable<String,String>>();
			
			FileInputStream file = new FileInputStream(new File(fileName));
		    HSSFWorkbook workbook = new HSSFWorkbook(file);
		    HSSFSheet sheet = workbook.getSheetAt(0);
		    
		    List<String> headings = null; 
		     
		    //Iterate through each rows from first sheetList
		    Iterator<HSSFRow > rowIterator = sheet.rowIterator();
		    while(rowIterator.hasNext()) {
		    	
		    	
	        	List<String> data = new ArrayList<String>();
		    	
		    	HSSFRow  row = rowIterator.next();
		        
		    	for(short i=0;i<row.getLastCellNum();i++){
		    		HSSFCell cell = row.getCell(i);
		    		if(cell==null)data.add("");
		    		else{
			            switch(cell.getCellType()) {
		                case HSSFCell.CELL_TYPE_BOOLEAN:
		                    data.add(cell.getBooleanCellValue() + "");
		                    break;
		                case HSSFCell.CELL_TYPE_NUMERIC:
		                	data.add(cell.getNumericCellValue() + "");
		                    break;
		                case HSSFCell.CELL_TYPE_STRING:
		                	data.add(cell.getRichStringCellValue() + "");
		                    break;
		                default:
		                	data.add("");
			            }
		    		}
		    	}
		        if(headings==null)headings = data;
		        else{
		        	
		         	Hashtable<String,String> hrow = new Hashtable<String,String>();
		        	for(int i=0;i<headings.size();i++){
		        		hrow.put(headings.get(i), data.get(i));
		        	}
		        	list.add(hrow);
		        }
		        	
		    }
		    file.close();
		    return list;
		}
		catch(Exception e){e.printStackTrace();return null;}
	}
	
	
	public String upload(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		bean = ((PlacementForLoadingAction)actn).getBean();
		List<Hashtable<String,String>> list = readExcel(bean.getFile_path());
		
		ArrayList<PlacementForLoadingDetailEBean> dtlList = new  ArrayList<PlacementForLoadingDetailEBean>();
		for(Hashtable<String,String> hrow: list){
			PlacementForLoadingDetailEBean dtl = new PlacementForLoadingDetailEBean();
			dtl.setWagon_no(hrow.get("WAGON_NO"));
			dtl.setOr_cd(hrow.get("OR_CD"));
			dtl.setWagon_type_cd(hrow.get("WAGON_TYPE_CD"));
			dtl.setLoad_emp_flag(hrow.get("LOAD_EMP_FLAG"));
			dtl.setSeal_flag(hrow.get("SEAL_FLAG"));
			dtl.setCont_no1(hrow.get("CONT_NO1"));
			dtl.setCont_no2(hrow.get("CONT_NO2"));
			dtl.setCont_size1(hrow.get("CONT_SIZE1"));
			dtl.setCont_size2(hrow.get("CONT_SIZE2"));
			dtl.setCont1_load_empty_flag(hrow.get("CONT1_LOAD_EMPTY_FLAG"));
			dtl.setCont2_load_empty_flag(hrow.get("CONT2_LOAD_EMPTY_FLAG"));
			dtl.setCargo_type_cd(hrow.get("CARGO_TYPE_CD"));
			dtl.setCargo_cd(hrow.get("CARGO_CD"));
			dtl.setCargo_quantity(  (new Double((hrow.get("CARGO_QUANTITY"))).intValue()+"" ));
			dtl.setPlace_date_s(hrow.get("PLACE_DATE").replaceAll("[.]", "-"));
			dtl.setRelease_date_s(hrow.get("RELEASE_DATE").replaceAll("[.]", "-"));
			dtl.setCommence_work_date_s(hrow.get("COMMENCE_WORK_DATE").replaceAll("[.]", "-"));
			dtl.setFinish_work_date_s(hrow.get("FINISH_WORK_DATE").replaceAll("[.]", "-"));
			
			dtlList.add(dtl);
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setShowPageGridData(request, "detailGrid",dtlList,PlacementForLoadingDetailEBean.class.getName());

		ControllerUtil.multiEntryArrangeAll("detailGrid", request, dtlList,actn);

		return "add";
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String rake_no = request.getParameter("rake_no_rs");
		String side_cd = request.getParameter("side_cd_rs");
		String line_cd = request.getParameter("line_cd_rs");
		String total_cargo_qty = request.getParameter("total_cargo_qty_rs");
		
		if(rake_no == null)
		{
			rake_no = "";
		}
		if(side_cd == null)
		{
			side_cd = "";
		}
		if(line_cd == null)
		{
			line_cd = "";
		}
		if(total_cargo_qty == null)
		{
			total_cargo_qty = "";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				rake_no,
				side_cd,
				line_cd,
				total_cargo_qty,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PlacementForLoadingEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Show");
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		this.slno=0; 
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Add");		
		request.getSession().setAttribute("FORWARD", "add");
		return ControllerUtil.multiEntrySetForward(request, "add"); 
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		PlacementForLoadingEBean ret = (PlacementForLoadingEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((PlacementForLoadingAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDetailList().toArray(), PlacementForLoadingDetailEBean.class.getName());
		
		for(int i=0;i<detailList.size();i++)
		{
			PlacementForLoadingDetailEBean detail=(PlacementForLoadingDetailEBean) detailList.get(i);
			detail.setSrl_no(String.valueOf(i+1));
			
		}
		
		ret.setDetailList(null);
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "detailGrid",detailList,PlacementForLoadingDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("detailGrid", request, detailList,actn);
		
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Edit");
		request.getSession().setAttribute("FORWARD", "edit");
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	//Look Ups Starts
	/*********************************************************************
	*
	* Method Name:			lookUpRakeNumber
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpRakeNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRakeNumber(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, RakeGenerationHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSide
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpSide(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpSide(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, SideEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLine
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLine(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLine(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LineEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWagonNo
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpWagonNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpWagonNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WagonDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOM
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOM(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOM(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	//LookUps Ends
	
	//Detail starts
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		13-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Add");
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		13-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
	//	String pageName = (String) request.getParameter("pageName");
		ControllerUtil.setBeanAttributeInRequest(request, "detailBean");
		detailBean = ((PlacementForLoadingAction) actn).getDetailBean();
		
		slno=slno+1;
		detailBean.setSrl_no(String.valueOf(slno));
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"detailGrid",request,
				PlacementForLoadingDetailEBean.class.getName(),null,null,null);// M.E.
		
		((PlacementForLoadingAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
		//return pageName;//ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetail
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on CargoList page
	*
	********************************************************************/
	public String onGridClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		
		ControllerUtil.multiEntryGet(actn, ((PlacementForLoadingAction)actn).getDetailBean(), "detailGrid", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		//return ControllerUtil.multiEntryGetForward(request);
		return (String)request.getSession().getAttribute("FORWARD");
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDetail
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Edit");
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Cargo Edit Page
	*
	********************************************************************/	
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntryDelete(actn, PlacementForLoadingDetailEBean.class, "detailGrid", "bean", request);//M.E.
	ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Edit");
	
	String strPKs = (String) request.getParameter("pk");
	StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
	String[] pkValArry = new String[stPkValues.countTokens() + 1];
	Object ret = null;
	
	if(pkValArry.length > 1)
	{
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
					
		pkValArry[i] = "PlacementForLoadingDetailEBean";
		
		ret = objLocalRemote.deleteDetail(pkValArry);
	}
	
	if (ret == null || ((String[])ret)[0].equals("success"))
	{
		ArrayList al = new ArrayList();
		al.add("Placement For Loading Detail Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		
	} 
	else
	{
		ArrayList al = new ArrayList();
		al.add("Cannot Delete Placement For Loading Detail");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
	}
	
	ControllerUtil.setActiveTag(request, "1");
	
	
	return ControllerUtil.multiEntryGetForward(request);
	}
	
	//Detail Ends
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((PlacementForLoadingAction)actn).getBean();
		ControllerUtil.setAuditInfo(request, bean);
		
		//Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		
		ArrayList<PlacementForLoadingDetailEBean> modifiedDtlList = new ArrayList<PlacementForLoadingDetailEBean>();
		ArrayList<PlacementForLoadingDetailEBean> all =ControllerUtil.multiEntryCollectAll("detailGrid",request);
		
		for(PlacementForLoadingDetailEBean placementForLoadingDetailEBean : all)
		{
			if(placementForLoadingDetailEBean.getCargo_cont_flag().equals("C"))
			{
				placementForLoadingDetailEBean.setCont_no1(null);
				placementForLoadingDetailEBean.setCont_no2(null);
				placementForLoadingDetailEBean.setCont_size1(null);
				placementForLoadingDetailEBean.setCont_size2(null);
				placementForLoadingDetailEBean.setCont1_load_empty_flag(null);
				placementForLoadingDetailEBean.setCont2_load_empty_flag(null);
			}
			
			if(placementForLoadingDetailEBean.getCargo_cont_flag().equals("T"))
			{
				   if(placementForLoadingDetailEBean.getCont_no1().equals(null) || placementForLoadingDetailEBean.getCont_no1().equals(""))
				   {
					   placementForLoadingDetailEBean.setCont_size1(null);
					   placementForLoadingDetailEBean.setCont1_load_empty_flag(null);  
				   }
				   
				   if(placementForLoadingDetailEBean.getCont_no2().equals(null) || placementForLoadingDetailEBean.getCont_no2().equals(""))
				   {
					   placementForLoadingDetailEBean.setCont_size2(null);
					   placementForLoadingDetailEBean.setCont2_load_empty_flag(null);  
				   }
				   
			}
			
			modifiedDtlList.add(placementForLoadingDetailEBean);
		}
		
		
		bean.setDetailList(modifiedDtlList);
		
		Object ret = null;
		ret = objLocalRemote.add(bean);
		
		if (ret == null)
		{
			((PlacementForLoadingAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Placement for Loading done Successfully ");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error");
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Show");
		return show(request,response,actn);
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
		ArrayList<PlacementForLoadingDetailEBean> detailList = ControllerUtil.multiEntryCollectAll("detailGrid",request);
		
		if (actn != null)
		{
			bean = ((PlacementForLoadingAction) actn).getBean();
		}	
		
		String pk = bean.getRake_no()+","+bean.getSide_cd();
		
		
	//	PlacementForLoadingEBean oldBean = (PlacementForLoadingEBean) objLocalRemote.getByPK(bean.getRake_no());
		PlacementForLoadingEBean oldBean = (PlacementForLoadingEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		// Cargo Details
		// M.E. ************************
		
		//Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		 
		 
		 ArrayList<PlacementForLoadingDetailEBean> modifiedDtlList = new ArrayList<PlacementForLoadingDetailEBean>();
		 for(PlacementForLoadingDetailEBean placementForLoadingDetailEBean : detailList)
			{
				if(placementForLoadingDetailEBean.getCargo_cont_flag().equals("C"))
				{
					placementForLoadingDetailEBean.setCont_no1(null);
					placementForLoadingDetailEBean.setCont_no2(null);
					placementForLoadingDetailEBean.setCont_size1(null);
					placementForLoadingDetailEBean.setCont_size2(null);
					placementForLoadingDetailEBean.setCont1_load_empty_flag(null);
					placementForLoadingDetailEBean.setCont2_load_empty_flag(null);
				}
				
				if(placementForLoadingDetailEBean.getCargo_cont_flag().equals("T"))
				{
					   if(placementForLoadingDetailEBean.getCont_no1().equals(null) || placementForLoadingDetailEBean.getCont_no1().equals(""))
					   {
						   placementForLoadingDetailEBean.setCont_size1(null);
						   placementForLoadingDetailEBean.setCont1_load_empty_flag(null);  
					   }
					   
					   if(placementForLoadingDetailEBean.getCont_no2().equals(null) || placementForLoadingDetailEBean.getCont_no2().equals(""))
					   {
						   placementForLoadingDetailEBean.setCont_size2(null);
						   placementForLoadingDetailEBean.setCont2_load_empty_flag(null);  
					   }
					   
				}
				
				modifiedDtlList.add(placementForLoadingDetailEBean);
			}
		 
		 
		bean.setDetailList(modifiedDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Placement For Loading Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-JULY-2012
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
		
		Object ret = objLocalRemote.delete(strPKs);
		if(ret==null){
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			slno=slno-1;
			detailBean.setSrl_no(String.valueOf(slno));
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			slno=slno-1;
			detailBean.setSrl_no(String.valueOf(slno));
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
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
		// TODO Auto-generated method stub

		String vTask = (String) request.getParameter("task");
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Add");
			return validateAddEdit(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddDetail")) {
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Add");
			return validateDetailAdd(request, response, actn,"add");
		}
		
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Edit");
			return validateAddEdit(request, response, actn,"edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditDetail")) {
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.Placement For Loading.Edit");
			return validateDetailAdd(request, response, actn,"edit");
		}		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateCargoAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateDetailAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn,String pageName) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean=((PlacementForLoadingAction) actn).getBean();
			detailBean = ((PlacementForLoadingAction) actn).getDetailBean();
		}
		
		if(detailBean.getWagon_no()==null || detailBean.getWagon_no().trim().length() <= 0 )
		{
			addFieldError("detailBean.wagon_no", "Wagon No is required");
			found = true;
		}
		
		if(detailBean.getWagon_type_cd()==null || detailBean.getWagon_type_cd().length() <= 0)
		{
			addFieldError("detailBean.wagon_type_cd", "Wagon type is required");
			found = true;
		}
		
		if(detailBean.getPlace_date_s()==null || detailBean.getPlace_date_s().length() <= 0)
		{
			addFieldError("detailBean.place_date_s", "Placement Date is required");
			found = true;
		}
		
		String chkFldErrMsg = null;


		chkFldErrMsg = ValidateUtil.chkFld(detailBean.getCargo_quantity(),"Cargo Quantity","PF#7,3");
		if (chkFldErrMsg != null) {				
			addFieldError("detailBean.cargo_quantity",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "1");
			try {
				String gridIds[]={"detailGrid"};
				String ebeanClassName[]={PlacementForLoadingDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//ControllerUtil.setActiveTag(request, "1");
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
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean = ((PlacementForLoadingAction) actn).getBean();
			
		}
		
		
		if(bean.getRake_no()==null || bean.getRake_no().length() <= 0)
		{
			addFieldError("bean.rake_no", "Rake Number is required");
			found = true;
		}
		if(bean.getSide_cd()==null || bean.getSide_cd().length() <= 0)
		{
			addFieldError("bean.side_cd", "Siding information is required");
			found = true;
		}
		
		
		
		if (found)
		{	
			try {
				String gridIds[]={"detailGrid"};
				String ebeanClassName[]={PlacementForLoadingDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWagonType
	* Date of Creation:		22-FeB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpWagonType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpWagonType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WagonTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpOwingRailway
	* Date of Creation:		22-FeB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpOwingRailway(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpOwingRailway(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, OwingRailwayEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	public IPlacementForLoadingSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}


	public void setObjLocalRemote(IPlacementForLoadingSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}


	public ArrayList<CntCombo> getInsideOutFlagDesc() {
		return insideOutFlagDesc;
	}


	public void setInsideOutFlagDesc(ArrayList<CntCombo> insideOutFlagDesc) {
		this.insideOutFlagDesc = insideOutFlagDesc;
	}


	public PlacementForLoadingEBean getBean() {
		return bean;
	}


	public void setBean(PlacementForLoadingEBean bean) {
		this.bean = bean;
	}


	public PlacementForLoadingDetailEBean getDetailBean() {
		return detailBean;
	}


	public void setDetailBean(PlacementForLoadingDetailEBean detailBean) {
		this.detailBean = detailBean;
	}


	public ArrayList<CntCombo> getCargoContFlagDesc() {
		return cargoContFlagDesc;
	}


	public void setCargoContFlagDesc(ArrayList<CntCombo> cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}


	public ArrayList<CntCombo> getContSize1Desc() {
		return contSize1Desc;
	}


	public void setContSize1Desc(ArrayList<CntCombo> contSize1Desc) {
		this.contSize1Desc = contSize1Desc;
	}


	public ArrayList<CntCombo> getContSize2Desc() {
		return contSize2Desc;
	}


	public void setContSize2Desc(ArrayList<CntCombo> contSize2Desc) {
		this.contSize2Desc = contSize2Desc;
	}


	public ArrayList<CntCombo> getReleaseFlagDesc() {
		return releaseFlagDesc;
	}


	public void setReleaseFlagDesc(ArrayList<CntCombo> releaseFlagDesc) {
		this.releaseFlagDesc = releaseFlagDesc;
	}


	public ArrayList<CntCombo> getManMecFlagDesc() {
		return manMecFlagDesc;
	}


	public void setManMecFlagDesc(ArrayList<CntCombo> manMecFlagDesc) {
		this.manMecFlagDesc = manMecFlagDesc;
	}


	public ArrayList<CntCombo> getCont1loadEmpFlagDesc() {
		return cont1loadEmpFlagDesc;
	}


	public void setCont1loadEmpFlagDesc(ArrayList<CntCombo> cont1loadEmpFlagDesc) {
		this.cont1loadEmpFlagDesc = cont1loadEmpFlagDesc;
	}


	public ArrayList<CntCombo> getCont2loadEmpFlagDesc() {
		return cont2loadEmpFlagDesc;
	}


	public void setCont2loadEmpFlagDesc(ArrayList<CntCombo> cont2loadEmpFlagDesc) {
		this.cont2loadEmpFlagDesc = cont2loadEmpFlagDesc;
	}
	
	
}
