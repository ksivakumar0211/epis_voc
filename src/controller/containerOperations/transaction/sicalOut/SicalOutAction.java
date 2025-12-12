package controller.containerOperations.transaction.sicalOut;

import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.sicalIn.SicalInEBean;
import model.containerOperations.transaction.sicalOut.ISicalOutSBeanGeneric;
import model.containerOperations.transaction.sicalOut.SicalOutEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SicalOutAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	ISicalOutSBeanGeneric objLocalRemote = null;
	private SicalOutEBean bean;
	
	private static final String  ADD_PAGE_NAME="Container Operation.Transaction.Sical Out.Add";
	private static final String  SHOW_PAGE_NAME="Container Operation.Transaction.Sical Out.Show";
	private static final String  EDIT_PAGE_NAME="Container Operation.Transaction.Sical Out.Edit";
	
	public SicalOutAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.master.cargo.ICargoSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISicalOutSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SicalOutSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISicalOutSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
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
		boolean found = false;
		String vTask = (String) request.getParameter("task");
		
		if(vTask.equals("uploadSave"))
		{
			if (actn != null) {
				bean = ((SicalOutAction) actn).getBean();
				
				
				if (bean == null) 
				{
					addFieldError("bean.path","File Name is Required.");
					found = true;
				}
				else if(!bean.getPathFileName().endsWith("cto"))
				{
					addFieldError("bean.path","Please Upload .cto File Only");
					found = true;
				}
				
			}
			
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			if (found)
			{	
				return (Object) new Object[] { "add", getFieldErrors() };
			} 
			else
			{
				return null;
			}
		}
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((SicalOutAction) actn).getBean();
		}
		
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request, ((String[])ret)[2]+" Container Data Added Successfully");
			ControllerUtil.setPageErrorMessage(request,((String[])ret)[1]);
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME); 
		} 
		else 
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME); 
			return "add";
		}
		
		((SicalOutAction) actn).setBean(null);
		return "add";
//		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(null);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,SicalOutEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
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

		String transactionDate =  ControllerUtil.getFieldValueFrmFilteredSearch("tran_date_s",request);
		String containerNo =  ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		String containerSize =  ControllerUtil.getFieldValueFrmFilteredSearch("container_size",request);
		String loadingStatus =  ControllerUtil.getFieldValueFrmFilteredSearch("loading_status",request);		
		String outDateTime =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_out_date_time_s",request);
		String landingDateTime =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_landing_date_time_s",request);
		String voyage =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_voyage_no",request);
		String vesselName =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_vessel_name",request);
		String lineCode =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_line_code",request);
		String lineName =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_line_name",request);
		
		String[] obArry = {transactionDate,containerNo,containerSize,loadingStatus,outDateTime,landingDateTime,voyage,vesselName,lineCode,lineName};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,SicalOutEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		SicalOutEBean ret = (SicalOutEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((SicalOutAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	public SicalOutEBean getBean() {
		return bean;
	}

	public void setBean(SicalOutEBean bean) {
		this.bean = bean;
	}
}
