package controller.railwayOperation.transaction.railReceipt;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.railwayStation.RailwayStationEBean;
import model.railwayOperation.master.wagonType.WagonTypeEBean;
import model.railwayOperation.transaction.railReceipt.IRailReceiptSBeanGeneric;
import model.railwayOperation.transaction.railReceipt.RailReceiptEBean;
import model.railwayOperation.transaction.railReceipt.WagonEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.railwayOperation.transaction.rakeGeneration.RakeGenerationAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RailReceiptAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	IRailReceiptSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Railway Operation.Transaction.Rail Receipt.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Rail Receipt.Edit";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Rail Receipt.Show";
	private static final String VIEW_PAGE_NAME="Railway Operation.Transaction.Rail Receipt.View";
	
	private ArrayList<CntCombo> foreignLocalFlagDesc;
	private ArrayList<CntCombo> cargoContFlagDesc;
	private ArrayList<CntCombo> loadEmptyFlagDesc;
	private ArrayList<CntCombo> wagonArrFlagDesc;
	private ArrayList<CntCombo> cont1LoadEmptyFlagDesc;
	private ArrayList<CntCombo> cont2LoadEmptyFlagDesc;
	private ArrayList<CntCombo> contSize1Desc;
	private ArrayList<CntCombo> contSize2Desc;
	private static int  sl_no=0;
private RailReceiptEBean bean;
	
	public RailReceiptAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	public ArrayList<CntCombo> getCont1LoadEmptyFlagDesc() {
		return cont1LoadEmptyFlagDesc;
	}

	public void setCont1LoadEmptyFlagDesc(ArrayList<CntCombo> cont1LoadEmptyFlagDesc) {
		this.cont1LoadEmptyFlagDesc = cont1LoadEmptyFlagDesc;
	}

	public ArrayList<CntCombo> getCont2LoadEmptyFlagDesc() {
		return cont2LoadEmptyFlagDesc;
	}

	public void setCont2LoadEmptyFlagDesc(ArrayList<CntCombo> cont2LoadEmptyFlagDesc) {
		this.cont2LoadEmptyFlagDesc = cont2LoadEmptyFlagDesc;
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


	private WagonEBean wagonBean;
	
	

	public WagonEBean getWagonBean() {
		return wagonBean;
	}

	public void setWagonBean(WagonEBean wagonBean) {
		this.wagonBean = wagonBean;
	}
	
	public RailReceiptEBean getBean() {
		return bean;
	}

	public void setBean(RailReceiptEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getForeignLocalFlagDesc() {
		return foreignLocalFlagDesc;
	}

	public void setForeignLocalFlagDesc(ArrayList<CntCombo> foreignLocalFlagDesc) {
		this.foreignLocalFlagDesc = foreignLocalFlagDesc;
	}

	public ArrayList<CntCombo> getCargoContFlagDesc() {
		return cargoContFlagDesc;
	}

	public void setCargoContFlagDesc(ArrayList<CntCombo> cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}

	public ArrayList<CntCombo> getLoadEmptyFlagDesc() {
		return loadEmptyFlagDesc;
	}

	public void setLoadEmptyFlagDesc(ArrayList<CntCombo> loadEmptyFlagDesc) {
		this.loadEmptyFlagDesc = loadEmptyFlagDesc;
	}

	public ArrayList<CntCombo> getWagonArrFlagDesc() {
		return wagonArrFlagDesc;
	}

	public void setWagonArrFlagDesc(ArrayList<CntCombo> wagonArrFlagDesc) {
		this.wagonArrFlagDesc = wagonArrFlagDesc;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		foreignLocalFlagDesc = new ArrayList<CntCombo>();
		cargoContFlagDesc = new ArrayList<CntCombo>();
		loadEmptyFlagDesc = new ArrayList<CntCombo>();
		wagonArrFlagDesc = new ArrayList<CntCombo>();
		contSize1Desc = new ArrayList<CntCombo>();
		contSize2Desc = new ArrayList<CntCombo>();
		cont1LoadEmptyFlagDesc = new ArrayList<CntCombo>();
		cont2LoadEmptyFlagDesc = new ArrayList<CntCombo>();
		
		foreignLocalFlagDesc.add(new CntCombo("F", "Foreign"));
		foreignLocalFlagDesc.add(new CntCombo("L", "Local"));
		
		cargoContFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoContFlagDesc.add(new CntCombo("T", "Container"));
		
		loadEmptyFlagDesc.add(new CntCombo("L", "Load"));
		loadEmptyFlagDesc.add(new CntCombo("E", "Empty"));
		
		wagonArrFlagDesc.add(new CntCombo("Y", "Yes"));
		wagonArrFlagDesc.add(new CntCombo("N", "No"));
		
		cont1LoadEmptyFlagDesc.add(new CntCombo("L", "Load"));
		cont1LoadEmptyFlagDesc.add(new CntCombo("E", "Empty"));
		
		cont2LoadEmptyFlagDesc.add(new CntCombo("L", "Load"));
		cont2LoadEmptyFlagDesc.add(new CntCombo("E", "Empty"));
		
		contSize1Desc.add(new CntCombo("T", "20 Feet"));
		contSize1Desc.add(new CntCombo("F","40 Feet"));
		contSize1Desc.add(new CntCombo("G","Above 40 Feet"));
		
		contSize2Desc.add(new CntCombo("T", "20 Feet"));
		contSize2Desc.add(new CntCombo("F","40 Feet"));
		contSize2Desc.add(new CntCombo("G","Above 40 Feet"));
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRailReceiptSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RailReceiptSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRailReceiptSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		24-AUG-2012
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
	* Date of Creation:		24-AUG-2012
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

//		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
//		return validateAddEdit(request, response, actn, "add");
//		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		//if (vTask != null && vTask.equals("onOkClickAddWagon"))
			if (vTask != null && vTask.equals("onOkClickForWagonOnAddPage"))
			
			
		{
		return validateRailReceiptForAddEdit(request, response, actn, "add");
		}
	
		/* ADD PAGE :: DETAIL VALIDATION ENDS */
		
				/* *****************************
				 * EDIT PAGE VALIDATION Starts *
				 * *****************************/
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
		return validateAddEdit(request, response, actn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForWagonOnEditPage"))
		{
		return validateRailReceiptForAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		
		return null;
		}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;
		boolean wrongFormat =false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((RailReceiptAction) actn).getBean();
		}

		if (bean != null) 
		{
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Rail Receipt Number ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRr_no(),"Rail Receipt Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.rr_no",chkFldErrMsg);
				found = true;
			}
			/* 'Rail Receipt Number ' Field validation Ends */
			
			/* 'Rail Receipt Date ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRr_dt(),"Rail Receipt Date","MD",null,null); 
			if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.rr_dt_s",chkFldErrMsg);
					found = true;
					}
			/* 'Rail Receipt Date ' Field validation Ends */
			
			/* 'Rail Receipt Receive Date ' Field validation Starts */
		
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRr_recv_dt(),"Rail Receipt Receive Date","MD",null,null); 
			if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.rr_recv_dt_s",chkFldErrMsg);
					found = true;
					}
			/* 'Rail Receipt Receive Date ' Field validation Ends */
			
			/* 'Agent Code ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_cd(),"Agent Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.agent_cd",chkFldErrMsg);
				found = true;
			}
			/* 'Agent Code ' Field validation Ends */
			
			/* 'Rake Number ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRake_no(),"Rake No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.rake_no",chkFldErrMsg);
				found = true;
			}
			/* 'Rake Number ' Field validation Ends */
			
			
			
			
			notInRange=wrongFormat=false;
			 nan =false;
			
			/* 'Freight Amount ' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFreight_amt(),"Freight Amount","PF#11,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.freight_amt",chkFldErrMsg);
				found = true;
			}
			/* 'Freight Amount ' Field validation Ends */
			
			/* 'Surcharge ' Field validation Ends */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSurcharge(),"Surcharge","PF#11,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.surcharge",chkFldErrMsg);
				found = true;
			}
			/* 'Surcharge' Field validation Ends */
			
			/* 'Other Charge ' Field validation Ends */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOther_charge(),"Other Charge","PF#11,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.other_charge",chkFldErrMsg);
				found = true;
			}
			/* 'Other Charge' Field validation Ends */
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
			
			
			//************************************************
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		/* ~~~~~~~~~~~~~~~~~~~~~
		 * Detail Validations :: 
		 * ~~~~~~~~~~~~~~~~~~~~~
		 * The following parts Validates that atleast one record exists for each detail,
		 * When the User Wants to Submit the record Permanently...
		 * ------------------------------------------------------------------------------*/
		if(bean.getAgent_cd()!= null)
		{				
			try {
				@SuppressWarnings("rawtypes")
				ArrayList WagonList = ControllerUtil.multiEntryCollectAll("wagon_grid_id",request);// M.E. ************************
				
				
				if(WagonList.size() <= 0) /* Detail Validations */
				{
					if(bean.getAgent_cd() == null || bean.getAgent_cd().length() <= 0)
					{
						ControllerUtil.setActiveTag(request, "0");
					}
					else
					{
					   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Wagon Detail ");
										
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
             
		if (found)
		{		
			String[] gridIds={"wagon_grid_id"};
			String[] ebeanClassName={WagonEBean.class.getName()};
			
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
	* Method Name:			validateRailReceiptForAddEdit
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateRailReceiptForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean=((RailReceiptAction) actn).getBean();
			wagonBean = ((RailReceiptAction) actn).getWagonBean();
		}

		if (wagonBean != null)
		{
			
			chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getWagon_no(),"Wagon Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("wagonBean.wagon_no",chkFldErrMsg);
				found = true;
			}
			
		/*	chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getOr_cd(),"Owing Railway Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("wagonBean.or_cd",chkFldErrMsg);
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getWagon_type(),"Wagon Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("wagonBean.wagon_type",chkFldErrMsg);
				found = true;
			}
		
			chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getChargeable_wt(),"Chargeable Weight","MPF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("wagonBean.chargeable_wt",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getCargo_cont_flag(),"Cargo/Container","M");
			if (chkFldErrMsg != null) {				
				addFieldError("wagonBean.cargo_cont_flag",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getTare_wt(),"Tare Weight","PF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("wagonBean.tare_wt",chkFldErrMsg);
				found = true;
			}
			
						
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"wagon_grid_id"};
			String[] ebeanClassName={WagonEBean.class.getName()};
			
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
	* Method Name:			show
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		24-AUG-2012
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
		String[] pkValArry = strPKs.split(",");
		
		Object ret = null;
			ret = objLocalRemote.delete(pkValArry);
		if (ret==null)
		{				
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
		}
		else {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot delete record");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
		}		
		
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		String rrNo= request.getParameter("rr_no_rs");
		String rrDt_s= request.getParameter("rr_dt_s_rs");
		String rrRecvDt_s= request.getParameter("rr_recv_dt_s_rs");
//		String handleAgent= request.getParameter("handle_agent_cd_rs");
		String agent= request.getParameter("agent_cd_rs");
		String total_chargeable_wt = request.getParameter("total_chargeable_wt_rs");
		
		if(rrNo ==null)
			rrNo="";
		if(rrDt_s ==null)
			rrDt_s="";
		if(rrRecvDt_s ==null)
			rrRecvDt_s="";
//		if(handleAgent ==null)
//			handleAgent="";
		if(agent ==null)
			agent="";
		if(total_chargeable_wt == null)
		{
			total_chargeable_wt = "";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				rrNo,
				rrDt_s,
				rrRecvDt_s,
//				handleAgent,
				agent,
				total_chargeable_wt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,RailReceiptEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		this.sl_no=0;
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		String headerInfo=request.getParameter("hdr").replaceAll("bean.", "");
		String detailInfo=request.getParameter("dtl");
		
		System.out.println("Header Info is......."+headerInfo);
		System.out.println("Detail Info is......."+detailInfo);
		
		Gson gson = new GsonBuilder().serializeNulls().create();
		RailReceiptEBean r = gson.fromJson(headerInfo, RailReceiptEBean.class);
		//System.out.println(r.getAgentName());
		ControllerUtil.setAuditInfo(request, r);
		
		Type listType = new TypeToken<ArrayList<WagonEBean>>() {
        }.getType();
        
        ArrayList<WagonEBean> railReceiptList = new Gson().fromJson(detailInfo, listType);

        r.setWagonEBean(railReceiptList);
		
        //System.out.println(railReceiptList.get(0).getWagon_no());
        r.setRr_dt(new java.util.Date());
        r.setRr_recv_dt(new java.util.Date());
        
        objLocalRemote.add(r);
        
		request.setAttribute("AjaxData", "Record Saved Successfully");
		
		if(headerInfo!=null)return "ajaxReturn";
		
		
		/*if (actn != null) {
			bean = ((RailReceiptAction) actn).getBean();
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		//Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		
		// Wagon Detail
		
		@SuppressWarnings("rawtypes")
		ArrayList<WagonEBean> railReceiptList = ControllerUtil.multiEntryCollectAll("wagon_grid_id",request);// M.E. ************************
		bean.setWagonEBean(railReceiptList);
		
		Object ret = null;
		ret = objLocalRemote.add(bean);*/
		
		Object ret = null;
		
		if (ret == null)
		{
			((RailReceiptAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Rail Receipt Added Successfully ");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error");
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
}



	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}

		RailReceiptEBean ret = (RailReceiptEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		if (actn != null)
			((RailReceiptAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tab
		ArrayList<WagonEBean> detail = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getWagonEBean().toArray(), WagonEBean.class.getName());
		ret.setWagonEBean(null);

		if(ret != null)
		{
			int count=0;
			for(WagonEBean web:detail)
			{
				web.setSl_no(String.valueOf(++count));
			}
			
			ControllerUtil.setShowPageGridData(request, "wagon_grid_id",detail,WagonEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("wagon_grid_id", request, detail,actn);
	
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		24-AUG-2012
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
			bean = ((RailReceiptAction) actn).getBean();
		}
		RailReceiptEBean oldBean = (RailReceiptEBean) objLocalRemote.getByPK(new String[]{bean.getRr_no(),bean.getSrl_no()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		///Added for ZONE-Id
		ControllerUtil.setAuditInfo(request, bean);
	
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);		
		///End
		 
		// Rail Receipt Details
		
		ArrayList railReceiptList = ControllerUtil.multiEntryCollectAll("wagon_grid_id",request);// M.E. ************************
		bean.setWagonEBean(railReceiptList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Rail Receipt Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForWagonOnAddPage
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForWagonOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForWagon(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForWagonOnEditPage
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForWagonOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForWagon(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForWagon
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForWagon(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setBeanAttributeInRequest(request, "wagonBean");
		
		wagonBean = ((RailReceiptAction) actn).getWagonBean();
		bean=((RailReceiptAction) actn).getBean();
		
				////making wagon no:starts////
		
					/*String wagonNo=wagonBean.getWagon_no();
					String wagonType=wagonBean.getWagon_type();
					String or=wagonBean.getOr_cd();
					
					String pkWagonNo=wagonNo+"-"+or+"-"+wagonType;
					
					wagonBean.setWagon_no(pkWagonNo);*/
					
					////making wagon no:ends////
		
		this.sl_no=this.sl_no+1;
		wagonBean.setSl_no(String.valueOf(this.sl_no));
		ControllerUtil.multiEntryAddEdit(actn,wagonBean,"wagon_grid_id",request,
				WagonEBean.class.getName(),null,null,null);// M.E.
		
		((RailReceiptAction) actn).setWagonBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForWagonOnEditPage
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForWagonOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForWagon(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForWagonOnAddPage
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForWagonOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForWagon(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForWagon
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForWagon(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((RailReceiptAction)actn).getWagonBean(), "wagon_grid_id", "bean", "wagonBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		WagonEBean wagonDtl = ((RailReceiptAction)actn).getWagonBean();
		String[] gridIds=null;
		String[] ebeanClassName= null;
			//{RailReceiptEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			if(ControllerUtil.multiEntryGetForward(request).equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
			else
			{
				if(ControllerUtil.multiEntryGetForward(request).equals("edit"))
				{
					ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				}
				else
				{
					ControllerUtil.enableViewMode(request);
					ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				}
			}
			String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_wagon_grid_id");
			if(lpk != null ){
				this.makeDisablePK(request);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
			
		////Splitting wagon no:starts////
			
			/*String wagonNo=wagonDtl.getWagon_no();
			String[] array=wagonNo.split("-");
			wagonDtl.setWagon_no(array[0]);*/
			
		////Splitting wagon no:ends////
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		
		ControllerUtil.multiEntryDelete(actn, WagonEBean.class, "wagon_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		ret = objLocalRemote.deleteWagon(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		String gridIds[]={"wagon_grid_id"};
		String ebeanClassName[]={WagonEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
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
	/*********************************************************************
	*
	* Method Name:			enableApprovalMode
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/
	
	private void makeDisablePK(HttpServletRequest request) {
		request.setAttribute("_DISABLE_WAGON", "true");
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOwingRailway
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupOwingRailway(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{

		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupOwingRailway(null);
		if (ret != null)
		try {

			ControllerUtil.setLookupResult(request, response, ret, OwingRailwayEBean.class.getName());
			} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{

		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookUPAgent(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	 {
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPAgent(new String[]{"agent",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupWagonType
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupWagonType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{

		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupWagonType(null);
		
		Gson gson = new GsonBuilder().serializeNulls().create();
		//System.out.println( gson.toJson(ret) );
		
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WagonTypeEBean.class.getName());
			System.out.println( gson.toJson(objLocalRemote.lookupWagonType(null)) );
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	

	/*********************************************************************
	*
	* Method Name:			lookupStation
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupStation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{

		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupStation(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, RailwayStationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookUPFromStation(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	 {
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPFromStation(new String[]{"fromStation",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	
	}
	
	public String lookUPToStation(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	 {
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPToStation(new String[]{"toStation",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpConsignor
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpConsignor(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpConsignor(null);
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
	* Method Name:			lookUpConsignee
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpConsignee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpConsignee(null);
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
	* Method Name:			lookUpCargoCode
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoCode(null); 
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
	* Method Name:			lookUpCargoType
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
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
	* Method Name:			lookUpRakeNo
	* Date of Creation:		04-03-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				to Return Rake Number
	*
	********************************************************************/
	
	public String lookUpRakeNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRakeNo(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, RakeGenerationHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	
	
	public static int getSl_no() {
		return sl_no;
	}

	public static void setSl_no(int sl_no) {
		RailReceiptAction.sl_no = sl_no;
	}
	
	
	
	
	
	public String getLOV(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		System.out.println("getLOV: " + request.getParameter("NAME") + ":" + request.getParameter("PARAM"));
		request.setAttribute("AjaxData", objLocalRemote.getLOV( request.getParameter("NAME"), request.getParameter("PARAM")));
		return "ajaxReturn";
	}
		
	
	
	
	
}