/*********************************************************************
*
* File  Name:				CHDDataSheetAction.java 
* Date of Creation:		    09-JUN-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process CHD Data Sheet Page's request 
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package controller.chlp.transaction.chdDataSheet;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.GsonBuilder;

import model.chlp.transaction.chdDataSheet.CHDDataSheetEBean;
import model.chlp.transaction.chdDataSheet.CHDDataSheetVCNViewEBean;
import model.chlp.transaction.chdDataSheet.ICHDDataSheetSBeanGeneric;
import model.vessel.master.location.LocationPositionEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHDDataSheetAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.CHD Data Sheet.Add";
	private static final String EDIT_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.CHD Data Sheet.Edit";	
	private static final String SHOW_PAGE_NAME 	= "CHD-Call Point Operation.Transaction.CHD Data Sheet.Show";
	

	ICHDDataSheetSBeanGeneric objLocalRemote = null;
	private CHDDataSheetEBean bean;
	private ArrayList<CntCombo> shiftDesc;
	
	public CHDDataSheetAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
				
		shiftDesc =  new ArrayList<CntCombo>();
		
		shiftDesc.add(new CntCombo("1", "I-SHIFT"));
		shiftDesc.add(new CntCombo("2", "II-SHIFT"));
		shiftDesc.add(new CntCombo("3", "III-SHIFT"));
		
		return null;
	}

	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		05-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ICHDDataSheetSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICHDDataSheetSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHDDataSheetSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHDDataSheetSBeanGeneric) obj;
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

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		09-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		09-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		

//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,UserEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		10-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		if (actn != null) {
//			bean = ((CHDDataSheetAction) actn).getBean();			
//		}
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList detailList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
//		bean.setLevyDetail(detailList);
//		ControllerUtil.setAuditInfo(request, bean);
//		
//		Object ret = objLocalRemote.add(bean);
//		
//		if (((String[])ret)[0].equals("success"))
//		{	
//			ControllerUtil.setPageSuccessMessage(request,
//					"CHD Data Sheet Added Successfully");
//		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);			
//		}
//		
//		((CHDDataSheetAction) actn).setBean(null);

		
		return show(request, response, actn);		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		10-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		10-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		System.out.println(request.getParameter("data"));
		
		String retn = (String)objLocalRemote.edit( request.getParameter("data") );
		request.setAttribute("AjaxData", retn);
		return "ajaxReturn"; // Forward name

		
//		if (actn != null)
//		{
//			bean = ((CHDDataSheetAction) actn).getBean();
//		}			
//		
//		AdvanceLevyChargeEBean oldBean = (AdvanceLevyChargeEBean) objLocalRemote.getByPK(bean.getTran_no());
//		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
//		
//		Object ret = objLocalRemote.edit(bean);
//		
//		if (((String[])ret)[0].equals("success"))
//		{
//			ControllerUtil.setPageSuccessMessage(request,
//					"CHD Data Sheet Modified Successfully");
//		}
//		else
//		{		
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
//		}
		
		//return show(request, response, actn);
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		10-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("tran_no,tran_dt_s,cargoDesc,qty_of_cargo,amt,cfs_no",request);
//	
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,AdvanceLevyChargeEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		10-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		Object[] user = {
//				sesInfo.getUserInfo().getUser_id(),
//				sesInfo.getUserInfo().getLastLoginDate() 
//						};
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
//		
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,AdvanceLevyChargeEBean.class.getName());
		
		return "add"; // Forward name
	}

	public CHDDataSheetEBean getBean() {
		return bean;
	}

	public void setBean(CHDDataSheetEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getShiftDesc() {
		return shiftDesc;
	}

	public void setShiftDesc(ArrayList<CntCombo> shiftDesc) {
		this.shiftDesc = shiftDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocation
	* Date of Creation:		02-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Location lookup table.
	*
	********************************************************************/
	
	public String lookupLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationPositionEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	

	/*********************************************************************
	*
	* Method Name:			lookupVCN
	* Date of Creation:		02-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the VCN lookup table.
	*
	********************************************************************/
	
	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVCNLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CHDDataSheetVCNViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDtlTblGrid
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Designation lookup table/view.
	*
	********************************************************************/
	
	public String populateDtlTblGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		//op_date_s: $("#op_date_s").val(),shift:$("#shift").val(),vcn:$("#vcn").val(),berth_code:$("#berth_code").val()
		
		String params = request.getParameter("op_date_s")+","+request.getParameter("shift")+","+request.getParameter("vcn")+","+request.getParameter("berth_code");
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateDetailGrid(params);
		
		request.setAttribute("AjaxData", new GsonBuilder().serializeNulls().create().toJson(ret));
		return "ajaxReturn"; // Forward name
	}
}// End of Action Class.
