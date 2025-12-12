package controller.equipment.application.applicationCancellation;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.application.equipmentRequisition.IResourceRequisitionSBeanGeneric;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ApplicationCancellationAction extends CommonActionHandler   {
	private static final long serialVersionUID = 1L;
	IResourceRequisitionSBeanGeneric objLocalRemote = null;
	private ResourceIndentHeaderEBean bean;
	private ResourceIndentEquipmentDetailEBean resIndEquipDetailEBean;
	private ArrayList<CntCombo> cancellationFlag;     // Generate Combo for Import Export Flag
	private String sysDate = ModelUtil.dateTimeToString(new Date());	
	private final String EDIT_PAGE = "Equipment.Application.Application Cancellation.Edit";
	

	public ApplicationCancellationAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {		
		cancellationFlag = new ArrayList<CntCombo>();
		cancellationFlag.add(new CntCombo("T", " Want to be Cancel"));		
				
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		24-May-2012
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
		
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		
		return null;
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		24-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.showEquipmentApplicationCancellation();
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentHeaderEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Equipment.Application.Application Cancellation.Show");
		return "show"; // Forward name

	}	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		24-May-2012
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
			
			ControllerUtil.setShowPageGridData(request,"equipmentCancellation_grid_id",equipmentRequisitionDetailList,ResourceIndentEquipmentDetailEBean.class.getName());
			((ApplicationCancellationAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("equipmentCancellation_grid_id", request, equipmentRequisitionDetailList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		if(pkValArry[1].equals("C") || pkValArry[1].equals("N") || pkValArry[1].equals("T"))
		{
		 ControllerUtil.enableViewMode(request);
		}
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		24-May-2012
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
			bean = ((ApplicationCancellationAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getResource_indent_id();
		//String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		//bean.setApproved_reject_by(user);
		bean.setCancel_date_by_agent(new Date());
		
		ResourceIndentHeaderEBean oldBean = (ResourceIndentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Indent Detail
		
		ArrayList equipmentRequisitionDetailList = ControllerUtil.multiEntryCollectAll("equipmentCancellation_grid_id",request);// M.E. ************************
		bean.setResourceIndentDeatil(equipmentRequisitionDetailList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Application Cancellation Successfully");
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
	* Method Name:			onGridClickForApplicationCancellationOnEditPage
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForApplicationCancellationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForApplicationCancellation(request,response,actn);
		
//		if(bean.getStatus().equals("C") || bean.getStatus().equals("N") || bean.getStatus().equals("T"))			
//		{
//			ControllerUtil.enableViewMode(request);
//		}
	
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForApplicationCancellation
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForApplicationCancellation() method for Edit page.
	*
	********************************************************************/
	
	
	public String onGridClickForApplicationCancellation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((ApplicationCancellationAction)actn).getResIndEquipDetailEBean(), "equipmentCancellation_grid_id", "bean", "resIndEquipDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String resourceIndentId = ((ApplicationCancellationAction)actn).getResIndEquipDetailEBean().getResource_indent_id();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = resourceIndentId;	
		
		if((resourceIndentId != null && resourceIndentId.length() > 0))
		 {
			ResourceIndentHeaderEBean ret = (ResourceIndentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"equipmentCancellation_grid_id"};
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
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId = sesInfo.getUserInfo().getUser_id();
				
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
				statusDesc,
				userId
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShowEquipmentApplicationCancellation(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Application.Application Cancellation.Show");
		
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

	public ArrayList<CntCombo> getCancellationFlag() {
		return cancellationFlag;
	}

	public void setCancellationFlag(ArrayList<CntCombo> cancellationFlag) {
		this.cancellationFlag = cancellationFlag;
	}	

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}	

}
