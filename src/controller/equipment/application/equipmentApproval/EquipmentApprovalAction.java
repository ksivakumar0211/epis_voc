package controller.equipment.application.equipmentApproval;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.equipment.application.equipmentRequisition.IResourceRequisitionSBeanGeneric;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.util.ModelUtil;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class EquipmentApprovalAction extends CommonActionHandler  {
	
	private static final long serialVersionUID = 1L;
	IResourceRequisitionSBeanGeneric objLocalRemote = null;
	private ResourceIndentHeaderEBean bean;
	private ResourceIndentEquipmentDetailEBean resIndEquipDetailEBean;
	private ArrayList<CntCombo> approvalRejectionFlag;     // Generate Combo for Import Export Flag	
	private ArrayList<CntCombo> chargebleFlag;     // Generate Combo for chargeble Flag	
	private ArrayList<CntCombo> basisOfRequmDescFlag;
	private final String EDIT_PAGE = "Equipment.Transaction.Equipment Approval.Edit";
	

	public EquipmentApprovalAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {		
		approvalRejectionFlag = new ArrayList<CntCombo>();
		approvalRejectionFlag.add(new CntCombo("A", "APPROVE"));
		approvalRejectionFlag.add(new CntCombo("R", "REJECT"));
		
		chargebleFlag = new ArrayList<CntCombo>();
		chargebleFlag.add(new CntCombo("Y", "Yes"));
		chargebleFlag.add(new CntCombo("N", "No"));
		
		basisOfRequmDescFlag = new ArrayList<CntCombo>();
		basisOfRequmDescFlag.add(new CntCombo("S", "Shift"));
		basisOfRequmDescFlag.add(new CntCombo("H", "Hours"));
		basisOfRequmDescFlag.add(new CntCombo("T", "Tonnes Per Hoist"));
				
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipmentRequisition.IResourceRequisitionSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IResourceRequisitionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ResourceIndentEquipmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IResourceRequisitionSBeanGeneric) obj;
	}
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		21-MAY-2012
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
		
		String vTask = (String) request.getParameter("task");	
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}				
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Equipment Approval or Rejection.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((EquipmentApprovalAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Rejection Reason ' Field validation Starts */
			if ((bean.getRejection_reason() == null || bean.getRejection_reason().length() <= 0) && (bean.getStatus().equals("R"))) {
				addFieldError("bean.rejection_reason","Rejection Reason is required.");
				found = true;
			}
		  }
			/* 'Rejection Reason ' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		if (found)
		{		
			String[] gridIds={"equipmentApproval_grid_id"};
			String[] ebeanClassName={ResourceIndentEquipmentDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
			
			if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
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
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.showEquipmentApproval();
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentHeaderEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Approval.Show");
		return "show"; // Forward name

	}	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-May-2012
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
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ResourceIndentHeaderEBean ret = (ResourceIndentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		ArrayList equipmentRequisitionDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getResourceIndentDeatil().toArray(), ResourceIndentEquipmentDetailEBean.class.getName());
		
		ret.setResourceIndentDeatil(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"equipmentApproval_grid_id",equipmentRequisitionDetailList,ResourceIndentEquipmentDetailEBean.class.getName());
			((EquipmentApprovalAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("equipmentApproval_grid_id", request, equipmentRequisitionDetailList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);	
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-May-2012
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
			bean = ((EquipmentApprovalAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getResource_indent_id();
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		bean.setApproved_reject_by(user);
		bean.setApproved_reject_on(new Date());
		
		ResourceIndentHeaderEBean oldBean = (ResourceIndentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Indent Detail
		
		ArrayList equipmentRequisitionDetailList = ControllerUtil.multiEntryCollectAll("equipmentApproval_grid_id",request);// M.E. ************************
		bean.setResourceIndentDeatil(equipmentRequisitionDetailList);

		Object ret = objLocalRemote.edit(bean);
		String status = "";
		if(bean.getStatus().equals("R"))
		{
			status = "Rejected";
		}else{
			status = "Approved";		
		}
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Requisition " + status + " Successfully");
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
	* Method Name:			onGridClickForEquipmentApprovalOnEditPage
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentApprovalOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForEquipmentRequisition(request,response,actn);
	
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentRequisition
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForEquipmentApprovalOnEditPage() method for Edit page.
	*
	********************************************************************/
	
	
	public String onGridClickForEquipmentRequisition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((EquipmentApprovalAction)actn).getResIndEquipDetailEBean(), "equipmentApproval_grid_id", "bean", "resIndEquipDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String resourceIndentId = ((EquipmentApprovalAction)actn).getResIndEquipDetailEBean().getResource_indent_id();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = resourceIndentId;	
		
		if((resourceIndentId != null && resourceIndentId.length() > 0))
		 {
			ResourceIndentHeaderEBean ret = (ResourceIndentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"equipmentApproval_grid_id"};
		String[] ebeanClassName={ResourceIndentEquipmentDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		07-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String resource_indent_id= request.getParameter("resource_indent_id_rs");
		String resource_indent_date_s= request.getParameter("resource_indent_date_s_rs");
		String vesselName= request.getParameter("vessel_name_rs");		
		String sa_agent_name= request.getParameter("sa_agent_name_rs");
		String stevedor_agent_name= request.getParameter("stevedor_agent_name_rs");		
		String statusDesc= request.getParameter("statusDesc_rs");
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String userId = sesInfo.getUserInfo().getUser_id();
				
		if(resource_indent_id == null)
		{
			resource_indent_id="";
		}
		if(resource_indent_date_s == null)
		{
			resource_indent_date_s="";
		}
		
		if(vesselName == null)
		{
			vesselName="";
		}
		
		if(sa_agent_name == null)
		{
			sa_agent_name="";
		}
		
		if(stevedor_agent_name == null)
		{
			stevedor_agent_name="";
		}
		
		if(statusDesc == null)
		{
			statusDesc="";
		}
		
		String[] obArry = {
				resource_indent_id,
				resource_indent_date_s,
				vesselName,
				sa_agent_name,
				stevedor_agent_name,
				statusDesc
			//	userId
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShowEquipmentApproval(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Approval.Show");
		
		return "show"; // Forward name

	}
	
	public IResourceRequisitionSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IResourceRequisitionSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ResourceIndentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(ResourceIndentHeaderEBean bean) {
		this.bean = bean;
	}

	public ResourceIndentEquipmentDetailEBean getResIndEquipDetailEBean() {
		return resIndEquipDetailEBean;
	}

	public void setResIndEquipDetailEBean(
			ResourceIndentEquipmentDetailEBean resIndEquipDetailEBean) {
		this.resIndEquipDetailEBean = resIndEquipDetailEBean;
	}	

	public ArrayList<CntCombo> getApprovalRejectionFlag() {
		return approvalRejectionFlag;
	}

	public void setApprovalRejectionFlag(ArrayList<CntCombo> approvalRejectionFlag) {
		this.approvalRejectionFlag = approvalRejectionFlag;
	}
	
	public ArrayList<CntCombo> getChargebleFlag() {
		return chargebleFlag;
	}

	public void setChargebleFlag(ArrayList<CntCombo> chargebleFlag) {
		this.chargebleFlag = chargebleFlag;
	}

	public ArrayList<CntCombo> getBasisOfRequmDescFlag() {
		return basisOfRequmDescFlag;
	}

	public void setBasisOfRequmDescFlag(ArrayList<CntCombo> basisOfRequmDescFlag) {
		this.basisOfRequmDescFlag = basisOfRequmDescFlag;
	}
	
	
}
