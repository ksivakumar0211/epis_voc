package controller.cargoOperation.transaction.rentalOccupancy;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.cargoOccupancyRentalArea.CargoOccupancyRentalAreaAllotOrderVwEBean;
import model.cargoOperation.transaction.rentDemandNtGen.PartyAllotOrderDemVw;
import model.cargoOperation.transaction.rentalOccupancy.GroundMastVwEBean;
import model.cargoOperation.transaction.rentalOccupancy.IRentalOccupancySBeanGeneric;
import model.cargoOperation.transaction.rentalOccupancy.RentalOccupancyDetEBean;
import model.cargoOperation.transaction.rentalOccupancy.RentalOccupancyHdrEBean;
import model.cargoOperation.transaction.transDemandNtGen.PartDemVwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RentalOccupancyAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;

	private static final String ADD_PAGE_NAME ="Cargo Operation.Transaction.Warehouse/T-Shed Occupancy.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Warehouse/T-Shed Occupancy.Edit";
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Warehouse/T-Shed Occupancy.Show";
	
	
	IRentalOccupancySBeanGeneric objLocalRemote = null;
	RentalOccupancyHdrEBean bean;
	RentalOccupancyDetEBean detailBean;
	
	private ArrayList<CntCombo> sideDesc;
	private ArrayList<CntCombo> unitsDesc;
	
	public RentalOccupancyAction(){
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRentalOccupancySBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentalOccupancySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return (IRentalOccupancySBeanGeneric) obj;
	}	
	
	/********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		
		sideDesc = new ArrayList<CntCombo>();
		unitsDesc = new ArrayList<CntCombo>();
		
		sideDesc.add(new CntCombo("B", "Both"));
		sideDesc.add(new CntCombo("A", "Admission"));
		sideDesc.add(new CntCombo("D", "Delivery"));
		
			
		unitsDesc.add(new CntCombo("1", "One"));
		unitsDesc.add(new CntCombo("2", "Two"));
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
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddDetail")) 
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateDetail(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditDetail")) 
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateDetail(request, response, actn, "edit");
		}
		
		return null;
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
			bean = ((RentalOccupancyAction) actn).getBean();
		}
		if(bean.getAllotment_no()==null || bean.getAllotment_no().length() <= 0)
		{
			addFieldError("bean.allotment_no", "Allotment Number is required");
			found = true;
		}
//		if(bean.getOccupancy_date_s()==null || bean.getOccupancy_date_s().length()<=0)
//		{
//			addFieldError("bean.occupancy_date_s", "Occupancy Date is required");
//			found = true;
//		}else if(bean.getOccupancy_date_s() != null && bean.getOccupancy_date().after(new Date()) ) {
//			addFieldError("bean.occupancy_date_s","Occupancy Date should not be After the System Date.");
//			found = true;
//		}
		
		ArrayList<RentalOccupancyDetEBean> detailList = ControllerUtil.multiEntryCollectAll("detailGrid", request);
		if(detailList.size() == 0)
		{
			try {
				ControllerUtil.setPageErrorMessage(request, "Error:No Detail Record Found");
				found = true;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
			
		
		if (found)
		{	
			try {
				
				String gridIds[]={"detailGrid"};
				String ebeanClassName[]={RentalOccupancyDetEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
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
	* Method Name:			validateDetail
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
	
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((RentalOccupancyAction) actn).getBean();
			detailBean = ((RentalOccupancyAction) actn).getDetailBean();
		}
// NOW MULTIPLE RECORDS WILL BE ENTERED INTO DETAIL, ONLY ONE DETAIL RECORD ENTRY RELATED CODE IS BLOCKED	
//			ArrayList<RentalOccupancyDetEBean> detailList = ControllerUtil.multiEntryCollectAll("detailGrid", request);
//			String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_detailGrid");
//			
//			if(detailList.size() < 1 || (detailList.size()==1 && !lpk.equals("null")))
//			{
			
			
		
				if(detailBean.getOccupancy_date_s()==null || detailBean.getOccupancy_date_s().length()<=0)
				{
					addFieldError("detailBean.occupancy_date_s", "Occupancy Date is required");
					found = true;
				}else if(detailBean.getOccupancy_date_s() != null && detailBean.getOccupancy_date().after(new Date()) ) {
					addFieldError("detailBean.occupancy_date_s","Occupancy Date should not be After the System Date.");
					found = true;
				}else
				{
					Date occDate=detailBean.getOccupancy_date();
					String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_detailGrid");
					if (lpk.equals("null")) 
					{
						ArrayList<RentalOccupancyDetEBean> detailList = ControllerUtil.multiEntryCollectAll("detailGrid", request);
						for (int i = 0; detailList != null	&& i < detailList.size(); i++) {
							RentalOccupancyDetEBean d = (RentalOccupancyDetEBean) detailList.get(i);
							if (d.getOccupancy_date().equals(occDate)) {
								addFieldError("detailBean.occupancy_date_s",
										"Occupancy Date Already Given.");
								found = true;
							}
						}
					}
				}
			
				if (detailBean.getWarehouse_location() == null || detailBean.getWarehouse_location().equals("") || detailBean.getWarehouse_location().length() <= 0) 
				{
					addFieldError("detailBean.warehouse_location","Ware House Location is required");
					found = true;
				}
				
				if (detailBean.getBay_from() == null || detailBean.getBay_from().equals("") || detailBean.getBay_from().length() <= 0) 
				{
					addFieldError("detailBean.bay_from","Bay From is required");
					found = true;
				}else{
					if(detailBean.getBay_from() != null || detailBean.getBay_from().length() != 0){
						try{
							Integer recordNo = Integer.parseInt(detailBean.getBay_from().toString());
							if(recordNo < 0)
							{
								addFieldError("detailBean.bay_from", "Please Enter a positive Bay From");
								found = true;
							}
							else
							{
								String okFlag=objLocalRemote.checkBayFrom(new Object[]{bean.getAllotment_no(),detailBean.getBay_from()}).toString();
								if(okFlag.equals("0"))
								{
									addFieldError("detailBean.bay_from","Bay From is Not In Range");
									found = true;
								}
							}
							
						}catch(Exception ex)
						{
							addFieldError("detailBean.bay_from", "Bay From is a Numeric Field");
							found = true;
						}
					}
					
				}
				
				if (detailBean.getBay_to() == null || detailBean.getBay_to().equals("") || detailBean.getBay_to().length() <= 0) 
				{
					addFieldError("detailBean.bay_to","Bay To is required");
					found = true;
				}else{
					if(detailBean.getBay_to() != null || detailBean.getBay_to().length() != 0){
						try{
							Integer recordNo = Integer.parseInt(detailBean.getBay_to().toString());
							if(recordNo < 0)
							{
								addFieldError("detailBean.bay_to", "Please Enter a positive Bay To");
								found = true;
							}
							else
							{
								String okFlag=objLocalRemote.checkBayTo(new Object[]{bean.getAllotment_no(),detailBean.getBay_to()}).toString();
								if(okFlag.equals("0"))
								{
									addFieldError("detailBean.bay_to","Bay To is Not In Range");
									found = true;
								}
							}
						}catch(Exception ex)
						{
							addFieldError("detailBean.bay_to", "Bay To is a Numeric Field");
							found = true;
						}
					}
				}
				
			if (detailBean.getBay_to() != null && !detailBean.getBay_to().equals("") && detailBean.getBay_to().length() != 0 && detailBean.getBay_from() != null && !detailBean.getBay_from().equals("") && detailBean.getBay_from().length() != 0) 
			{
				if(Integer.parseInt(detailBean.getBay_to()) < Integer.parseInt(detailBean.getBay_from()))
				{
				 addFieldError("detailBean.bay_to","Bay To should be greater than or equal to Bay From");
				 found = true;
				}
				
			}
			ControllerUtil.setActiveTag(request, "1");
			if (found)
			{
				try {
					String gridIds[]={"detailGrid"};
					String ebeanClassName[]={RentalOccupancyDetEBean.class.getName()};
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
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
//		else
//		{
//			try {
//				String gridIds[]={"detailGrid"};
//				String ebeanClassName[]={RentalOccupancyDetEBean.class.getName()};
//				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			try {
//				ControllerUtil.setPageErrorMessage(request, "Error:One One Detail is Permitted");
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			detailBean.setBay_from(null);
//			detailBean.setBay_to(null);
//			detailBean.setWarehouse_location_desc(null);
//			
//			return (Object) new Object[] { pageName, getFieldErrors() };
//		}
//	}
	
	public String show(HttpServletRequest request, HttpServletResponse response, Object actn){
		return "show";
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response ,Object actn){
		String occupancy_date = request.getParameter("occupancy_date_s_rs");
		String allotment_no = request.getParameter("allotment_no_rs");
		String total_area = request.getParameter("total_area_rs");
		
		if(occupancy_date == null){
			occupancy_date = "";
		}
		if(allotment_no == null){
			allotment_no = "";
		}
		if(total_area == null){
			total_area = "";
		}
		
		SessionInfo sessionInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {occupancy_date,allotment_no,total_area,sessionInfo.getUserInfo().getUser_id(),sessionInfo.getUserInfo().getSelectedZoneID()};
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList)objLocalRemote.filteredShow(obArry);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,RentalOccupancyHdrEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/***********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	************************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		ControllerUtil.multiEntryClean(request);
		
//		bean=new RentalOccupancyHdrEBean();
//		bean.setOccupancy_date(new Date());
		
		request.getSession().setAttribute("_RENTAL_OCCU_INVISIBLE",false);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); 
	}

	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		if(actn != null){
			bean = ((RentalOccupancyAction)actn).getBean(); // Getting the EBean .
		}
		Date occuDate=bean.getOccupancy_date();
		
		bean.setZone_id(ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID());
		ControllerUtil.setAuditInfo(request, bean); // Setting the created_by and created_on in the EBean
		
		@SuppressWarnings("unchecked")
		ArrayList<RentalOccupancyDetEBean> detailList = ControllerUtil.multiEntryCollectAll("detailGrid", request);
		bean.setDetailList(detailList);
		
		Object ret = objLocalRemote.add(bean);
		if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request, "Rental Occupancy added successfully:"+((Object[]) ret)[1]);
		}else{
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		//Lines added to retain the detail value after submitting data 
//		ControllerUtil.setShowPageGridData(request,"detailGrid",detailList,RentalOccupancyDetEBean.class.getName());
//		ControllerUtil.multiEntryArrangeAll("detailGrid", request,detailList,actn);
		//Lines added to retain the detail value after submitting data 
		((RentalOccupancyAction)actn).setBean(null);
		((RentalOccupancyAction)actn).setDetailBean(null);
		bean=new RentalOccupancyHdrEBean();
		bean.setOccupancy_date(occuDate);
		ControllerUtil.multiEntryClean(request);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add");
		
//		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
//		return ControllerUtil.multiEntrySetForward(request, "show");
	}
	
	//Detail Grid Methods Start
	
	public String okClickAddDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForDetail(request,response,actn);
		return ret;
	}
	
	public String okClickForDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
	
		request.getSession().setAttribute("_RENTAL_OCCU_INVISIBLE",true);
		detailBean = ((RentalOccupancyAction)actn).getDetailBean();
		if(detailBean.getSide().equals("A")){
			detailBean.setUnits("1");
		}
		detailBean = (RentalOccupancyDetEBean)objLocalRemote.calculateArea(detailBean);
		ControllerUtil.multiEntryAddEdit(actn, detailBean, "detailGrid", request, RentalOccupancyDetEBean.class.getName(), null, null, null); //To generate a detail rowId and setShowPageGridData
		
		String warehouseDesc=detailBean.getWarehouse_location_desc();
		String unitLength=detailBean.getUnit_length();
		String unitBreath=detailBean.getUnit_breadth();
		String wareHouuse=detailBean.getWarehouse_location();
		String bayFrom=detailBean.getBay_from();
		String bayTo=detailBean.getBay_to();
		String side=detailBean.getSide();
		String occDate=detailBean.getOccupancy_date_s();
		
		((RentalOccupancyAction)actn).setDetailBean(null);
		
		detailBean= new RentalOccupancyDetEBean();
		detailBean.setWarehouse_location_desc(warehouseDesc);
		detailBean.setWarehouse_location(wareHouuse);
		detailBean.setUnit_length(unitLength);
		detailBean.setUnit_breadth(unitBreath);
		detailBean.setBay_from(bayFrom);
		detailBean.setBay_to(bayTo);
		detailBean.setSide(side);
		detailBean.setOccupancy_date_s(occDate);
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	public String onGridClickForDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		detailBean = ((RentalOccupancyAction)actn).getDetailBean();
		ControllerUtil.multiEntryGet(actn, detailBean, "detailGrid", "bean", "detailBean", request);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		ArrayList<RentalOccupancyDetEBean> detailList = ControllerUtil.multiEntryCollectAll("detailGrid", request);
		
		
		
		if (ControllerUtil.multiEntryGetForward(request).equals("edit") && detailList != null && detailList.size() ==1)
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Record.Alleast One Record is Required.");
			ControllerUtil.setPopupMessage(request, response, al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
			String gridIds[] = { "detailGrid" };
			String ebeanClassName[] = { RentalOccupancyDetEBean.class.getName() };
			ControllerUtil.multiEntryRefreshData(request, gridIds,ebeanClassName);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return ControllerUtil.multiEntryGetForward(request);
		}
		else
		{
			String strPKs = (String) request.getParameter("pk");
			ControllerUtil.multiEntryDelete(actn,RentalOccupancyDetEBean.class, "detailGrid", "bean",request);
			StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
			String[] pkValArry = new String[stPkValues.countTokens()+1];
			Object ret = null;
			if (pkValArry.length > 1) {
				int i = 0;
				while (stPkValues.hasMoreTokens())
					pkValArry[i++] = stPkValues.nextToken();
				
				detailList = ControllerUtil.multiEntryCollectAll("detailGrid", request);
				int totalArea=0;
				for(int x=0;detailList!= null && x<detailList.size();x++)
				{
					RentalOccupancyDetEBean d=(RentalOccupancyDetEBean) detailList.get(x);
					totalArea=totalArea+Integer.parseInt(d.getArea());
				}
				
				
				pkValArry[pkValArry.length-1]=String.valueOf(totalArea);
				
				ret = objLocalRemote.deleteDetail(pkValArry);
			}
			if (ret == null) {
				ArrayList al = new ArrayList();
				al.add("Record Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_SUCCESS);
			} else if (((String[]) ret)[0].equals("success")) {
				ArrayList al = new ArrayList();
				al.add("Record Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_SUCCESS);

			} else {
				ArrayList al = new ArrayList();
				al.add("Cannot Delete Record");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_ERROR);
			}
			String gridIds[] = { "detailGrid" };
			String ebeanClassName[] = { RentalOccupancyDetEBean.class.getName() };
			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);
			
			if(ControllerUtil.multiEntryGetForward(request).equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			return ControllerUtil.multiEntryGetForward(request);
		}
		
		
	}
	//Detail Grid Methods end
	
	@SuppressWarnings( "rawtypes")
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		RentalOccupancyHdrEBean ret = (RentalOccupancyHdrEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((RentalOccupancyAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Conventional Tab
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDetailList().toArray(), RentalOccupancyDetEBean.class.getName());
		ret.setDetailList(null);

		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request,"detailGrid",detailList,RentalOccupancyDetEBean.class.getName());
		}
		detailBean=new RentalOccupancyDetEBean();
		if(detailList!= null && detailList.size() > 0)
		{
			RentalOccupancyDetEBean r=(RentalOccupancyDetEBean) detailList.get(0);
			
			String warehouseDesc=r.getWarehouse_location_desc();
			String unitLength=r.getUnit_length();
			String unitBreath=r.getUnit_breadth();
			String wareHouuse=r.getWarehouse_location();
			
			detailBean.setWarehouse_location_desc(warehouseDesc);
			detailBean.setWarehouse_location(wareHouuse);
			detailBean.setUnit_length(unitLength);
			detailBean.setUnit_breadth(unitBreath);
			
			((RentalOccupancyAction)actn).setDetailBean(detailBean);
		}
		
		ControllerUtil.multiEntryArrangeAll("detailGrid", request,detailList,actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDetail
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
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
	* Method Name:			editSave
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings("rawtypes")
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList detail =ControllerUtil.multiEntryCollectAll("detailGrid",request);
		if (actn != null) {
			bean = ((RentalOccupancyAction) actn).getBean();
		}
		bean.setZone_id(ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID());
		RentalOccupancyHdrEBean oldBean = (RentalOccupancyHdrEBean) objLocalRemote.getByPK(bean.getOccupancy_id());
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		bean.setDetailList(detail);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			
			ControllerUtil.setPageSuccessMessage(request,"Rental Occupancy Modified Successfully ");
			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		String strPK = (String) request.getParameter("pk");
	
		Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Rental Occupancy Record Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
	
		return show(request,response,actn);

	}
	
	public IRentalOccupancySBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IRentalOccupancySBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public RentalOccupancyHdrEBean getBean() {
		return bean;
	}

	public void setBean(RentalOccupancyHdrEBean bean) {
		this.bean = bean;
	}

	public RentalOccupancyDetEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(RentalOccupancyDetEBean detailBean) {
		this.detailBean = detailBean;
	}

	public ArrayList<CntCombo> getSideDesc() {
		return sideDesc;
	}

	public void setSideDesc(ArrayList<CntCombo> sideDesc) {
		this.sideDesc = sideDesc;
	}

	public ArrayList<CntCombo> getUnitsDesc() {
		return unitsDesc;
	}

	public void setUnitsDesc(ArrayList<CntCombo> unitsDesc) {
		this.unitsDesc = unitsDesc;
	}
		
	@SuppressWarnings("unchecked")
	public String lookupAllotmentNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sessionInfo = ControllerUtil.getSessionInfo(request);
		
		String param = request.getParameter("paramLists");
		param+=","+sessionInfo.getUserInfo().getSelectedZoneID();
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAllotmentNo(param);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyRentalAreaAllotOrderVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	@SuppressWarnings("unchecked")
	public String lookupAllotmentNoForReport(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sessionInfo = ControllerUtil.getSessionInfo(request);
		
		String param = request.getParameter("paramLists");
		param+=","+sessionInfo.getUserInfo().getSelectedZoneID();
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAllotmentNoForReport(sessionInfo.getUserInfo().getSelectedZoneID());
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PartyAllotOrderDemVw.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	
	@SuppressWarnings("unchecked")
	public String lookupAllotmentNoForReportTransitBasis(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sessionInfo = ControllerUtil.getSessionInfo(request);
		
		String param = request.getParameter("paramLists");
		param+=","+sessionInfo.getUserInfo().getSelectedZoneID();
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAllotmentNoForReportTransitBasis(sessionInfo.getUserInfo().getSelectedZoneID());
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PartDemVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookupAutoAllotmentNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sessionInfo = ControllerUtil.getSessionInfo(request);
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoAllotmentNo(new String[]{"allot","%"+request.getParameter("term")+"%",
																												//"allotDate",request.getParameter("bean.occupancy_date_s"),
																												"zoneId",sessionInfo.getUserInfo().getSelectedZoneID()}));
		return "ajaxReturn";
	}
	@SuppressWarnings("unchecked")
	public String lookupWareHouse(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String param = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupWareHouse(param);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GroundMastVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	
}
