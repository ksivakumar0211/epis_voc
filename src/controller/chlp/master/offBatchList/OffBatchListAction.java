/*********************************************************************
*
* File  Name:				OffBatchListAction.java 
* Date of Creation:		    23-JUL-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Off Batch List Page's request 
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

package controller.chlp.master.offBatchList;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.GsonBuilder;


import model.chlp.master.designation.CHLPDesignationVWEBean;
import model.chlp.master.offBatchList.IOffBatchListSBeanGeneric;
import model.chlp.master.offBatchList.OffBatchListSTEBean;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class OffBatchListAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IOffBatchListSBeanGeneric objLocalRemote = null;
	private OffBatchListSTEBean bean;
	
	private static final String SHOW_PAGE_NAME 	= "CHD-Call Point Operation.Master.Off Batch List.Execute";
	
	public OffBatchListAction() {
		super();		
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IAdvanceLevyChargeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IOffBatchListSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("OffBatchListSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IOffBatchListSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		23-JUL-2013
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
	* Date of Creation:		23-JUL-2013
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
	* Method Name:			showUpdate
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show and Update records in show/update page
	*
	********************************************************************/
	
	public String showUpdate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
				
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "showUpdate"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDesignation
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Designation lookup table/view.
	*
	********************************************************************/
	
	public String lookupDesignation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateDesignationLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CHLPDesignationVWEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateBatchListGrid
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Designation lookup table/view.
	*
	********************************************************************/
	
	public String populateBatchListGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateBatchListGrid(request.getParameter("designation_id"));
		
		request.setAttribute("AjaxData", new GsonBuilder().serializeNulls().create().toJson(ret));
		return "ajaxReturn"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
				
		Object[] obArry =  new Object[3];
		for(int ctr = 0; ctr < 3; ctr++)obArry[ctr] = new OffBatchListSTEBean(request.getParameter("designation_id_"+ctr),request.getParameter("shift_id_"+ctr),request.getParameter("saturday_batch_"+ctr),request.getParameter("sunday_batch_"+ctr),request.getParameter("monday_batch_"+ctr),request.getParameter("tuesday_batch_"+ctr),request.getParameter("wednesday_batch_"+ctr),request.getParameter("thursday_batch_"+ctr),request.getParameter("friday_batch_"+ctr));
		request.setAttribute("AjaxData", ((String[])objLocalRemote.edit(obArry))[0]);		
		return "ajaxReturn";
	}

	public OffBatchListSTEBean getBean() {
		return bean;
	}

	public void setBean(OffBatchListSTEBean bean) {
		this.bean = bean;
	}
	

	/*********************************************************************
	*
	* Method Name:			employeeStatus
	* Date of Creation:		01-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Employee Status lookup.
	*
	********************************************************************/
	
	public String lookupEmployeeStatus(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateEmployeeStatus(request.getParameter("designation_id"));
		
		request.setAttribute("AjaxData", new GsonBuilder().serializeNulls().create().toJson(ret));
		return "ajaxReturn"; // Forward name
	}
}
