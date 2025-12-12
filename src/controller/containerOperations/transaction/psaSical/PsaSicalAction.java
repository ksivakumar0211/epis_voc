package controller.containerOperations.transaction.psaSical;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.assessment.AssessmentDetailEBean;
import model.containerOperations.transaction.psaSical.AdvancedSicalContEBean;
import model.containerOperations.transaction.psaSical.IPsaSicalSBeanGeneric;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import controller.common.pageControl.CntCombo;
import controller.containerOperations.util.SelectOptions;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class PsaSicalAction extends CommonActionHandler{
	
	
	private static final long serialVersionUID = 1L;
	private ArrayList<CntCombo> containerLengthList;
	private ArrayList<CntCombo> activeYesNoList;
	IPsaSicalSBeanGeneric objLocalRemote = null;
	private AdvancedSicalContEBean bean;
	
	public PsaSicalAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		
		containerLengthList = SelectOptions.containerLengthList();
		activeYesNoList=SelectOptions.yesNoList();
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPsaSicalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PsaSicalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPsaSicalSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, "Container Operations.Transaction.PSA SICAL.Show");
		return "show";

	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		AdvancedSicalContEBean ret = (AdvancedSicalContEBean) objLocalRemote.getByPK(pkValArry);
		if (actn != null)
		{
			
			((PsaSicalAction) actn).setBean(ret);			
		}
		
		
	
		ControllerUtil.setPageName(request, "Container Operations.Transaction.PSA SICAL.View");
		return "edit";
		
		
		
	}
	
	


	public AdvancedSicalContEBean getBean() {
		return bean;
	}

	public void setBean(AdvancedSicalContEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	 * 
	 * Method Name: 			add 
	 * Date of Creation: 		27-SEPTEMBER-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:  		    javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String
	 * Purpose: 				To display the add page.
	 * 
	 ********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, "Container Operations.Transaction.PSA SICAL.Add");
		return "add";
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		27-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null) {
			bean = ((PsaSicalAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret=objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Assessment Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
		}
		
		ControllerUtil.setPageName(request, "Container Operations.Transaction.PSA SICAL.Show");
		return show(request,response,actn);
		
	}
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null) {
			bean = ((PsaSicalAction) actn).getBean();
		}
		
		String pkArr[]={bean.getContainer_no(),bean.getVcn()};
		
		AdvancedSicalContEBean oldBean = (AdvancedSicalContEBean) objLocalRemote.getByPK(pkArr);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"PSA SICAL Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
		
	}
	
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-SEPTEMBER-2012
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
	* Date of Creation:		27-SEPTEMBER-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForServiceAdd")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg=null;
		if (actn != null)
		{
			bean = ((PsaSicalAction) actn).getBean();
		}

		if (bean != null) {
			
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"VCN","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.vcn",chkFldErrMsg);
			found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getContainer_no(),"Container","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.container_no",chkFldErrMsg);
			found = true;
			}
			
		}
		if (found)
		{	
			try {
				
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "Container Operations.Transaction.PSA SICAL.Add");
			} catch (Exception e) {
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
	 * Method Name: 			lookupVCN
	 * Date of Creation:       27-SEPTEMBER-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for VCN.
	 * 
	 ********************************************************************/

	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getVCN((String) request.getParameter("paramLists"));
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	
	
	
	public String onGridDelete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		boolean isRental=false;
		ArrayList<AssessmentDetailEBean> detailGridRecords = ControllerUtil.multiEntryCollectAll("detailGrid",request);
		
		
		String otherGrid[]={"detailGrid"};
		String otherEbean[]={AssessmentDetailEBean.class.getName()};
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
				
		
		
		ArrayList al = new ArrayList();
		al.add("Service Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		
		
		ControllerUtil.setPageName(request, "Container Operations.Transaction.PSA SICAL.Add");
		return ControllerUtil.multiEntryGetForward(request);
	
}
		

	
	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/


	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		//container_no,container_length_in_foot,vcn,in_date_time_s,out_date_time_s
		
		
		
		
		String container_no= ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		String container_length_in_foot =ControllerUtil.getFieldValueFrmFilteredSearch("container_length_in_foot",request);
		String vcn=ControllerUtil.getFieldValueFrmFilteredSearch("vcn",request);
		String in_date_time_s= ControllerUtil.getFieldValueFrmFilteredSearch("in_date_time_s",request);
		String out_date_time_s= ControllerUtil.getFieldValueFrmFilteredSearch("out_date_time_s",request);

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				container_no,
				container_length_in_foot,
				vcn,
				in_date_time_s,
				out_date_time_s,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AdvancedSicalContEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Container Operations.Transaction.PSA SICAL.Show");
		return "show"; // Forward name

	}

	public ArrayList<CntCombo> getContainerLengthList() {
		return containerLengthList;
	}

	public void setContainerLengthList(ArrayList<CntCombo> containerLengthList) {
		this.containerLengthList = containerLengthList;
	}

	public ArrayList<CntCombo> getActiveYesNoList() {
		return activeYesNoList;
	}

	public void setActiveYesNoList(ArrayList<CntCombo> activeYesNoList) {
		this.activeYesNoList = activeYesNoList;
	}
	
	

}

