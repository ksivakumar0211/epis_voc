package controller.cargoOperation.transaction.revokingOfVehicle;


import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.banningOfVehicle.BanningOfVehicleEBean;
import model.cargoOperation.transaction.revokingOfVehicle.IRevokingOfVehicleSBeanGeneric;
import model.util.SessionInfo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RevokingOfVehicleAction extends CommonActionHandler{
 
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Revoking Of Vehicle.Edit";	
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Revoking Of Vehicle.Show";
	private static final long serialVersionUID = 1L;
	
	IRevokingOfVehicleSBeanGeneric objLocalRemote = null;
	
	private BanningOfVehicleEBean bean;

	public BanningOfVehicleEBean getBean() {
		return bean;
	}

	public void setBean(BanningOfVehicleEBean bean) {
		this.bean = bean;
	}
	
	private ArrayList<CntCombo> bandTypeDesc;

	public ArrayList<CntCombo> getBandTypeDesc() {
		return bandTypeDesc;
	}

	public void setBandTypeDesc(ArrayList<CntCombo> bandTypeDesc) {
		this.bandTypeDesc = bandTypeDesc;
	}
	
	// Default Constructor
				public RevokingOfVehicleAction() {
				super();
				populateDropDown();
					objLocalRemote = getSBean();
				}
	
			/*********************************************************************
			*
			* Method Name:			populateDropDown
			* Date of Creation:		09-FEB-2013
			* Author Name:			Data Core India Pvt. Ltd.
			* Inputs Params:		N/A
			* Outputs:				java.lang.String
			* Purpose:				Populates the drop down list
			*
			********************************************************************/
			
			public String populateDropDown() {
				bandTypeDesc = new ArrayList<CntCombo>();
				
				bandTypeDesc.add(new CntCombo("B", "Banned Only"));	
				bandTypeDesc.add(new CntCombo("F", "Fine Only"));
				bandTypeDesc.add(new CntCombo("A", "Banned and Fine"));
				
				return null;
			}
	    
			
			/*********************************************************************
			*
			* Method Name:			getSBean
			* Date of Creation:		21-FEB-2013
			* Author Name:			Data Core India Pvt. Ltd.
			* Inputs Params:		N/A
			* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
			* Purpose:				To get the instance of the session bean
			*
			********************************************************************/
			
			private IRevokingOfVehicleSBeanGeneric getSBean() {
				Object obj = null;
				try {
					obj = ControllerUtil.getGenericSessionBean("RevokingOfVehicleSBean");
				} catch (Exception e) {
					e.printStackTrace();
				}
				return (IRevokingOfVehicleSBeanGeneric) obj;
			}
	
			/*********************************************************************
			*
			* Method Name:			show
			* Date of Creation:		21-FEB-2013
			* Author Name:			Data Core India Pvt. Ltd.
			* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
			* Outputs:				java.lang.String
			* Purpose:				Show records in show page
			*
			********************************************************************/
			
		        public String show(HttpServletRequest request,
					HttpServletResponse response, Object actn) throws Exception {
				
				/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
				String userID = sesInfo.getUserInfo().getUser_id();					  
				
				@SuppressWarnings("rawtypes")
				ArrayList ret = (ArrayList) objLocalRemote.show(userID);

				if (ret != null) {
					ControllerUtil.setShowPageGridData(request,null,ret,BanningOfVehicleEBean.class.getName());
				}*/
				
				ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
				return "show"; // Forward name
			    }
	
	
		        /*********************************************************************
		    	*
		    	* Method Name:			edit
		    	* Date of Creation:		21-FEB-2013
		    	* Author Name:			Data Core India Pvt. Ltd.
		    	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		    	* Outputs:				java.lang.String
		    	* Purpose:				To display the edit page.
		    	*
		    	********************************************************************/
		    	
		    	public String edit(HttpServletRequest request, HttpServletResponse response,
		    			Object actn) throws Exception {
		           
		    		String strPK = (String) request.getParameter("pk");
		    				
		    		BanningOfVehicleEBean ret = (BanningOfVehicleEBean) objLocalRemote.getByPK(strPK);
		    		
		    		if (actn != null)
		    		{
		    			((RevokingOfVehicleAction) actn).setBean(ret);			
		    		}
		    		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		    		
		    		return "edit";
		    	}
		    	
		    	
		    	/*********************************************************************
		    	*
		    	* Method Name:			editSave
		    	* Date of Creation:		21-FEB-2013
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
		    			bean = ((RevokingOfVehicleAction) actn).getBean();
		    			
		    		}
		    		BanningOfVehicleEBean oldBean = (BanningOfVehicleEBean) objLocalRemote.getByPK(bean.getDocno());
		    		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		    		
		    		Object ret = objLocalRemote.edit(bean);
		    		
		    		if (((String[])ret)[0].equals("success"))
		    		{
		    			ControllerUtil.setPageSuccessMessage(request,
		    					"Vehicle Revoking Modified Successfully");
		    		}
		    		else
		    		{		
		    			ControllerUtil.setPageErrorMessage(request, "Error: "
		    					+ ((Object[]) ret)[1]);
		    		}
		    		
		    		return show(request, response, actn);
		    	}
	
		    	/*********************************************************************
		    	*
		    	* Method Name:			execute
		    	* Date of Creation:		21-FEB-2013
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
		    	* Method Name:			filteredShow
		    	* Date of Creation:		14-FEB-2013
		    	* Author Name:			Data Core India Pvt. Ltd.
		    	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		    	* Outputs:				Object
		    	* Purpose:				To display the records based on Show Page Filtered Parameters.  
		    	*
		    	********************************************************************/
		    	
		    	
		    	public String filteredShow(HttpServletRequest request,
		    			HttpServletResponse response, Object actn) throws Exception {
		    		
		    		String vehicle_no =  ControllerUtil.getFieldValueFrmFilteredSearch("vehicle_no",request);
		    		String band_type =  ControllerUtil.getFieldValueFrmFilteredSearch("band_type",request);
		    		String band_to_revoke_on =  ControllerUtil.getFieldValueFrmFilteredSearch("band_to_revoke_on_s",request);
		    		String revoke_remark =  ControllerUtil.getFieldValueFrmFilteredSearch("revoke_remark",request);	
		    		//String agent_code =  ControllerUtil.getFieldValueFrmFilteredSearch("agentNm",request);
		    		//String no_of_times =  ControllerUtil.getFieldValueFrmFilteredSearch("no_of_times",request);
		    		
		    		
		    		
		    		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		    		String[] obArry = {
		    				vehicle_no,
		    				band_type,
		    				band_to_revoke_on,
		    				revoke_remark,
		    				//agent_code,
		    				//no_of_times,
		    				sesInfo.getUserInfo().getUser_id(),
		    				sesInfo.getUserInfo().getSelectedZoneID()
		    				  };
		    	
		    		@SuppressWarnings("rawtypes")
		    		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		    		if (ret != null) {
		    			ControllerUtil.setShowPageGridData(request,null,ret,BanningOfVehicleEBean.class.getName());
		    		}
		    		
		    		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		    		
		    		return "show"; // Forward name
		    	}
		    	
		    	
		    	
		    	/*********************************************************************
		    	*
		    	* Method Name:			formValidate
		    	* Date of Creation:		21-FEB-2013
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
		    		
		    		/* ************** Add Page ************** */
		    		/*if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		    		{
		    			return validateAdd(request, response, actn, "add");
		    		}*/
		    		/* ************** Edit Page ************** */
		    		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		    		{
		    			return validateEdit(request, response, actn, "edit");
		    		}
		    		
		    		return null;
		    	}
	
		    	/*********************************************************************
		    	*
		    	* Method Name:			validateEdit
		    	* Date of Creation:		21-FEB-2013
		    	* Author Name:			Data Core India Pvt. Ltd.
		    	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
		    	* Outputs:				Object
		    	* Purpose:				Validate the Add/Edit Page of Country.  
		    	*
		    	********************************************************************/
		    	
		    	@SuppressWarnings("unused")
				private Object validateEdit(HttpServletRequest request,
		    			HttpServletResponse response, Object actn, String pageName) {
		    		// TODO Auto-generated method stub
		    		
		    		boolean found = false;
		    		String chkFldErrMsg = null;
		    		
		    		if (actn != null)
		    		{
		    			bean = ((RevokingOfVehicleAction) actn).getBean();
		    		}
		    		
		    		//revoke_remark
		    		chkFldErrMsg = ValidateUtil.chkFld(bean.getRevoke_remark(),"Revoke Remark","M"); 
		    		if (chkFldErrMsg != null)
	    			{ 
	    				addFieldError("bean.revoke_remark",chkFldErrMsg);
	    				found = true;
	    			}
		    		
		    	    //band_revoke_by
		     		chkFldErrMsg = ValidateUtil.chkFld(bean.getBand_revoke_by(),"Revoked By","M"); 
		    		if (chkFldErrMsg != null)
		    		{ 
		    			addFieldError("bean.band_revoke_by",chkFldErrMsg);
		    			found = true;
		    		}
		    		
		    		//band_to_revoke_on_s
		    		chkFldErrMsg = ValidateUtil.chkFld(bean.getBand_to_revoke_on(),"Banned Revoked On","MD",null,null);
		    		if (chkFldErrMsg != null) 
		    		{
		    			addFieldError("bean.band_to_revoke_on_s",chkFldErrMsg);
		    			found = true;
		    		}
		    		
		    		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		    	        
		    		if (found)
		    		{	
		    			return (Object) new Object[] { pageName, getFieldErrors() };
		    		} 
		    		else
		    		{
		    			return null;
		    		}
		    		//return null;
		    	}
		    	
		    	
	    
		    	
		    	public String ajaxCall (HttpServletRequest request, HttpServletResponse response,
		    			Object actn) throws Exception
		    	{
		    		String vehicle = request.getParameter("vehicle");
		    		String result= (String) objLocalRemote.noOfTimes(vehicle);
		    		request.setAttribute("AjaxData",result);
		    		
		    		return "ajaxReturn";
		    	}	
		    	
		    	public String ajaxCall2 (HttpServletRequest request, HttpServletResponse response,
		    			Object actn) throws Exception
		    	{
		    		String vehicle = request.getParameter("vehicle");
		    		
		    		@SuppressWarnings("rawtypes")
		    		ArrayList result= (ArrayList) objLocalRemote.previousBandedFrom(vehicle);
		    		Gson gson = new GsonBuilder().serializeNulls().create();
		    		request.setAttribute("AjaxData",gson.toJson(result) );
		    		
		    		return "ajaxReturn";
		    	}	
	
	
	
	
	
	
	
}
