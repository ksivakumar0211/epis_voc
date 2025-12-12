package controller.portOperation.transaction.cargoAllocation;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.store.StoreDetailEBean;
import model.portOperation.master.store.StoreHdrEBean;
import model.portOperation.transaction.cargoAllocation.CargoAllocationDummyEBean;
import model.portOperation.transaction.cargoAllocation.ICargoAllocationSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.bowType.BowTypeEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.vessel.master.bowType.BowTypeAction;

public class CargoAllocationAction  extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Allocation.Show";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Allocation";

	ICargoAllocationSBeanGeneric objLocalRemote = null;
	
	private CargoAllocationDummyEBean bean;
	
	public CargoAllocationAction() {
		super();
		
		objLocalRemote = getSBean();
		
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPermitAreaSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoAllocationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoAllocationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoAllocationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-JUN-2012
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
	* Date of Creation:		27-JUN-2012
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
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		String vcn =  ControllerUtil.getFieldValueFrmFilteredSearch("vcn",request);
		String vslNo =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
		String vslNm =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
		String cargo =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				vcn,
				vslNo,
				vslNm,
				cargo,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CargoAllocationDummyEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUN-2012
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
	* Method Name:			edit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("bean.cargo_cd");
		System.out.println("PK:....."+strPK);
		
		String wary = objLocalRemote.getStoreDetails("", request.getParameter("bean.cargo_cd"), request.getParameter("FromDate"), request.getParameter("ToDate"));
		request.setAttribute("StoreDetails", wary);
		
		ArrayList<StoreHdrEBean> retList = (ArrayList<StoreHdrEBean>) objLocalRemote.getByPK(strPK);
		request.getSession().setAttribute("totoalList",retList );
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	public String updatePlanned(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String rtn = objLocalRemote.insertPlan(
				request.getParameter("ia_ea_no"), 
				request.getParameter("item_no"), 
				request.getParameter("cargo_cd"), 
				request.getParameter("fromDate"), 
				request.getParameter("toDate"), 
				request.getParameter("data")
		); 
		request.setAttribute("AjaxData", rtn);
		return "ajaxReturn"; // Forward name

	}
	

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String[] strPK = request.getParameter("pk").split(",");
		
		bean = new CargoAllocationDummyEBean();
		bean.setVessel_no(strPK[0]);
		bean.setCargo_cd(strPK[1]);
		bean.setPurpose(strPK[2].substring(0, 1));
		bean.setIa_ea_no(strPK[3]);
		bean.setItem_no(strPK[4]);
		
		Object[] rtn = objLocalRemote.getCargoDetail(bean.getVessel_no(), bean.getCargo_cd(), bean.getPurpose());
		bean.setCargo(rtn[0].toString());
		bean.setArea(rtn[1].toString());
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "add";
	}

	public CargoAllocationDummyEBean getBean() {
		return bean;
	}

	public void setBean(CargoAllocationDummyEBean bean) {
		this.bean = bean;
	}
}
