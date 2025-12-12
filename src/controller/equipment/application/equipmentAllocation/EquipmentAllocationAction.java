package controller.equipment.application.equipmentAllocation;

import java.io.BufferedReader;
import java.io.FileReader;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.application.equipmentAllocation.EquipmentAllocationXMLToMLOVEBean;
import model.equipment.application.equipmentAllocation.IResourceEquipmentAllocationSBeanGeneric;
import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

import org.apache.wink.client.ClientResponse;
import org.apache.wink.client.Resource;
import org.apache.wink.client.RestClient;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class EquipmentAllocationAction extends CommonActionHandler  {
	
	private static final long serialVersionUID = 1L;
	IResourceEquipmentAllocationSBeanGeneric objLocalRemote = null;
	private ResourceIndentEquipmentDetailEBean bean;
	private boolean allocEqEditflag = false;
	private ResourceEquipmentAllocationDOFDEBean resourceEquipmentAllocationDOFDEBean;
	private final String EDIT_PAGE = "Equipment.Transaction.Equipment Allocation.Edit";
	

	public EquipmentAllocationAction() {
		super();		
		objLocalRemote = getSBean();	
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipmentAllocation.IResourceEquipmentAllocationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IResourceEquipmentAllocationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ResourceEquipmentAllocationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IResourceEquipmentAllocationSBeanGeneric) obj;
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
	* Date of Creation:		23-MAY-2012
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
	
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentAllocationOnEditPage"))
		{
			return validateEquipmentAllocationDOFDForEdit(request, response, atn, "edit");
		}
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateEquipmentAllocationDOFDForEdit
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateEquipmentAllocationDOFDForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		if (actn != null)
		{
			bean = ((EquipmentAllocationAction) actn).getBean();
			resourceEquipmentAllocationDOFDEBean = ((EquipmentAllocationAction) actn).getResourceEquipmentAllocationDOFDEBean();
			
		}
		
		ArrayList resourceEquipmentAllocationDOFDList = ControllerUtil.multiEntryCollectAll("equipmentAllocation_grid_id",request);// M.E. ************************

		if (resourceEquipmentAllocationDOFDEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'Equipment Type' Field validation Starts */
			if (resourceEquipmentAllocationDOFDEBean.getEquipTypeDesc() == null || resourceEquipmentAllocationDOFDEBean.getEquipTypeDesc().length() <= 0) {
				addFieldError("resourceEquipmentAllocationDOFDEBean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */	
			
			/* 'Locatione' Field validation Starts */
			if (resourceEquipmentAllocationDOFDEBean.getLocation_cd() == null || resourceEquipmentAllocationDOFDEBean.getLocation_cd().length() <= 0) {
				addFieldError("resourceEquipmentAllocationDOFDEBean.location_cd","Location is required.");
				found = true;
			}
            /* 'Location' Field validation Ends */	
			
			
			/* 'Start Time' Field validation Starts */
			if (resourceEquipmentAllocationDOFDEBean.getStart_time() == null ) {
				addFieldError("resourceEquipmentAllocationDOFDEBean.start_time_s","Start Time is required.");
				found = true;
			}
            /* 'Start Time ' Field validation Ends */	
			
			/* 'End Time' Field validation Starts */
			if (resourceEquipmentAllocationDOFDEBean.getEnd_time() == null ) {
				addFieldError("resourceEquipmentAllocationDOFDEBean.end_time_s","End Time is required.");
				found = true;
			}
			
			
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */	
			
			/* Date Field validation Starts */
			
			if ((resourceEquipmentAllocationDOFDEBean.getStart_time() != null ) && (resourceEquipmentAllocationDOFDEBean.getEnd_time() != null )) {
				if (resourceEquipmentAllocationDOFDEBean.getEnd_time().before(resourceEquipmentAllocationDOFDEBean.getStart_time()) ){
					addFieldError("resourceEquipmentAllocationDOFDEBean.end_time_s","End Time should not be before Start Time.");
					found = true;
			    }
			}
			
			if (resourceEquipmentAllocationDOFDEBean.getStart_time() != null) {
				if (resourceEquipmentAllocationDOFDEBean.getStart_time().before(new Date())){
					addFieldError("resourceEquipmentAllocationDOFDEBean.start_time_s","Start Time must be future date.");
					found = true;
			    }
			}
			
			if (resourceEquipmentAllocationDOFDEBean.getEnd_time() != null) {
				if (resourceEquipmentAllocationDOFDEBean.getEnd_time().before(new Date()) ){
					addFieldError("resourceEquipmentAllocationDOFDEBean.end_time_s","End Time must be future date.");
					found = true;
			    }
			}
			
			/* Date Field validation End */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"equipmentAllocation_grid_id"};
			String[] ebeanClassName={ResourceEquipmentAllocationDOFDEBean.class.getName()};
			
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
	* Date of Creation:		22-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentEquipmentDetailEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Allocation.Show");
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-May-2012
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
		
		/* Achintya Start - 25092012*/
//		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.multiEntryCleanForMultiEntryLookup(request);// M.E. ************************
		/* Achintya End - 25092012*/
		
		ResourceIndentEquipmentDetailEBean ret = (ResourceIndentEquipmentDetailEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		ArrayList resourceEquipmentAllocationDOFDList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getResourceEquipmentAllocationDOFD().toArray(), ResourceEquipmentAllocationDOFDEBean.class.getName());
		
		ret.setResourceEquipmentAllocationDOFD(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"equipmentAllocation_grid_id",resourceEquipmentAllocationDOFDList,ResourceEquipmentAllocationDOFDEBean.class.getName());
			((EquipmentAllocationAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("equipmentAllocation_grid_id", request, resourceEquipmentAllocationDOFDList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		22-May-2012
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
			bean = ((EquipmentAllocationAction) actn).getBean();
		}	
		
		ResourceIndentEquipmentDetailEBean oldBean = (ResourceIndentEquipmentDetailEBean) objLocalRemote.getByPK(new String[] {bean.getResource_indent_id(),bean.getEquip_srl_no()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Allocation DOFD
		
		ArrayList resourceEquipmentAllocationDOFDList = ControllerUtil.multiEntryCollectAll("equipmentAllocation_grid_id",request);// M.E. ************************
		bean.setResourceEquipmentAllocationDOFD(resourceEquipmentAllocationDOFDList);
		
		if(resourceEquipmentAllocationDOFDList.size()< 1)
		{		
			ControllerUtil.setPageErrorMessage(request, "Atleast One Equipment Must Be Allocated");
			return "edit";
		}
		
		// Object ret[]={"success",""};

		 Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Allocated Successfully");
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
	* Method Name:			lookupEquipmentDesc
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupEquipmentDesc(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentDetailsLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupLocationDesc
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Location Description .
	*
	********************************************************************/
	
	public String lookupLocationDesc(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateLocationDetailsLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentAllocationOnEditPage
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentAllocationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForEquipmentAllocation(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentAllocation
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForEquipmentAllocationOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForEquipmentAllocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null)
		{
		  bean = ((EquipmentAllocationAction) actn).getBean();
		}
		boolean flag = false;
		resourceEquipmentAllocationDOFDEBean = ((EquipmentAllocationAction) actn).getResourceEquipmentAllocationDOFDEBean();
	    ArrayList resourceEquipmentAllocationDOFDList = ControllerUtil.multiEntryCollectAll("equipmentAllocation_grid_id",request);// M.E. ************************
		
	    // Validation Start
	    if(resourceEquipmentAllocationDOFDList != null)
			{	
				for(int srl = 0;srl < resourceEquipmentAllocationDOFDList.size();srl++)
				{					
					ResourceEquipmentAllocationDOFDEBean tempResourceEquipmentAllocationDOFDEBean = (ResourceEquipmentAllocationDOFDEBean)resourceEquipmentAllocationDOFDList.get(srl);
					
					if(resourceEquipmentAllocationDOFDEBean.getEquip_type_cd().equals(tempResourceEquipmentAllocationDOFDEBean.getEquip_type_cd()) 
							&& resourceEquipmentAllocationDOFDEBean.getEquip_no().equals(tempResourceEquipmentAllocationDOFDEBean.getEquip_no()))
					{	
						if(allocEqEditflag != true)
						{
							flag = true;
							break;
						}
						allocEqEditflag = false;
					}
				}// end of for loop.
			}
	    
		if ((resourceEquipmentAllocationDOFDList.size()+1)>Integer.parseInt(bean.getNo_of_equip_req()) ) {
			ArrayList al = new ArrayList();
			al.add("No of Equipment Allocate can not more than requested No of equipment");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
			String[] gridIds={"equipmentAllocation_grid_id"};
			String[] ebeanClassName={ResourceEquipmentAllocationDOFDEBean.class.getName()};		
			
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.			
			// Validation End
		}else if(flag){
			ArrayList al = new ArrayList();
			al.add("This Equipment is already Allocated");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
			String[] gridIds={"equipmentAllocation_grid_id"};
			String[] ebeanClassName={ResourceEquipmentAllocationDOFDEBean.class.getName()};		
			
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.	
			
		}else{
		
		ControllerUtil.multiEntryAddEdit(actn,resourceEquipmentAllocationDOFDEBean,"equipmentAllocation_grid_id",request,
				ResourceEquipmentAllocationDOFDEBean.class.getName(),null,null,null);// M.E.
		
		((EquipmentAllocationAction) actn).setResourceEquipmentAllocationDOFDEBean(null);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentAllocationOnEditPage
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentAllocationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForEquipmentAllocation(request,response,actn);
	
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentAllocation
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForEquipmentDetailsOnEditPage() method for Edit page.
	*
	********************************************************************/
	
	
	public String onGridClickForEquipmentAllocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((EquipmentAllocationAction)actn).getResourceEquipmentAllocationDOFDEBean(), "equipmentAllocation_grid_id", "bean", "resourceEquipmentAllocationDOFDEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");	
		
		String[] gridIds={"equipmentAllocation_grid_id"};
		String[] ebeanClassName={ResourceEquipmentAllocationDOFDEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			allocEqEditflag = true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForEquipmentAllocation
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Equipment Allocation Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForEquipmentAllocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ResourceEquipmentAllocationDOFDEBean.class, "equipmentAllocation_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "ResourceEquipmentAllocationDOFDEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Equipment Allocation Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Equipment Allocation Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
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
		String equip_srl_no= request.getParameter("equip_srl_no_rs");		
		String no_of_equip_req= request.getParameter("no_of_equip_req_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String vsName = request.getParameter("vesselName_rs");
		String start_time_s= request.getParameter("start_time_s_rs");
		String end_time_s= request.getParameter("end_time_s_rs");
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String userId = sesInfo.getUserInfo().getUser_id();
				
		if(resource_indent_id == null)
		{
			resource_indent_id="";
		}
		if(equip_srl_no == null)
		{
			equip_srl_no="";
		}
		
		if(no_of_equip_req == null)
		{
			no_of_equip_req="";
		}
		
		if(equipTypeDesc == null)
		{
			equipTypeDesc="";
		}
		
		if(vsName == null)
		{
			vsName="";
		}
		
		if(start_time_s == null)
		{
			start_time_s="";
		}
		
		if(end_time_s == null)
		{
			end_time_s="";
		}
		
		String[] obArry = {
				resource_indent_id,
				equip_srl_no,
				no_of_equip_req,
				equipTypeDesc,
				vsName,
				start_time_s,
				end_time_s
			//	userId
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentEquipmentDetailEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Allocation.Show");
		
		return "show"; // Forward name

	}

	public ResourceIndentEquipmentDetailEBean getBean() {
		return bean;
	}

	public void setBean(ResourceIndentEquipmentDetailEBean bean) {
		this.bean = bean;
	}

	public ResourceEquipmentAllocationDOFDEBean getResourceEquipmentAllocationDOFDEBean() {
		return resourceEquipmentAllocationDOFDEBean;
	}

	public void setResourceEquipmentAllocationDOFDEBean(
			ResourceEquipmentAllocationDOFDEBean resourceEquipmentAllocationDOFDEBean) {
		this.resourceEquipmentAllocationDOFDEBean = resourceEquipmentAllocationDOFDEBean;
	}

	public boolean isAllocEqEditflag() {
		return allocEqEditflag;
	}

	public void setAllocEqEditflag(boolean allocEqEditflag) {
		this.allocEqEditflag = allocEqEditflag;
	}	
	
	/* Achintya Start - 24092012 */
	/*********************************************************************
	*
	* Method Name:			multiLookupEquipmentType
	* Date of Creation:		24-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the XML data in Multi-lookup table.
	*
	********************************************************************/
	
	public String multiLookupEquipmentType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String equipType = null;
		String startDateTime = null ;
		String endDateTime = null;
		String locationCd = null;
		String equipSubType = null;
		
		/* Achintya-Start  - Grid Display */
		String startDateTimeForDisp = null ;
		String endDateTimeForDisp = null;
		/* Achintya-End  - Grid Display */
		
		Object ob = ControllerUtil.adjustMultiEntryLookup("lookup_equipmentType", new String[]{"equi_type_desc","equipment_no","equipment_type","startTime_s","endTime_s","locationdesc","locationCd"},
				EquipmentAllocationXMLToMLOVEBean.class, actn, "equipmentAllocation_grid_id", request);
		
		Object[] obArry = (Object[])ob;
		boolean openLookup = (Boolean)obArry[0];
		
		if(openLookup)
		{	
			String paramLists = (String) request.getParameter("paramLists");
			
			String paramArray[] = paramLists.split(",");
			
			/* Necessary Field for Web Services as per Subhajit Da. - Start */
			equipType = paramArray[0];System.out.println("equipType :"+equipType);
			startDateTime = startDateTimeForDisp = paramArray[1];
			endDateTime = endDateTimeForDisp = paramArray[2];
			locationCd = paramArray[3];System.out.println("locationCd :"+locationCd);
			String locationDesc=paramArray[4];System.out.println("locationDesc :"+locationDesc);
			equipSubType = paramArray[5];System.out.println("equipSubType :"+equipSubType);
			
			
			
//			if(equipType.equalsIgnoreCase("W/C")||equipType.equalsIgnoreCase("M.CRANE"))
//			{
//				equipType="C";
//			}
//			else if(equipType.equalsIgnoreCase("M.CRANE"))
//			{
//				equipType="M";
//			}
//			else if(equipType.equalsIgnoreCase("FLT"))
//			{
//				equipType="F";
//			}
//			else if(equipType.equalsIgnoreCase("TLT"))
//			{
//				equipType="T";
//			}
		/// for Start Date-----------------------------------------------------------------	
			System.out.println("startTime :"+ startDateTime);
			Date startdate=null;
			// DateFormat formatterYYYYMMDD = new SimpleDateFormat("yyyyMMdd HHmmss");
			SimpleDateFormat sdfSource = new SimpleDateFormat("dd-MM-yy HH:mm");
			 SimpleDateFormat sdfdestination = new SimpleDateFormat("yyyyMMdd HHmmss");
			try {
				startdate = sdfSource.parse(startDateTime);
			} catch (ParseException e) {
			}
			
			System.out.println("123456");
			 String date=sdfdestination.format(startdate);
			 System.out.println("equipType :"+ date);
		//---------------------------end-------------------------------	  
			 
			/// for End Date-----------------------------------------------------------------	
				System.out.println("startTime :"+ startDateTime);
				Date enddate=null;
				// DateFormat formatterYYYYMMDD = new SimpleDateFormat("yyyyMMdd HHmmss");
				SimpleDateFormat sdfSource1 = new SimpleDateFormat("dd-MM-yy HH:mm");
				 SimpleDateFormat sdfdestination1 = new SimpleDateFormat("yyyyMMdd HHmmss");
				try {
					enddate = sdfSource1.parse(endDateTime);
				} catch (ParseException e) {
				}
				
				System.out.println("123456");
				 String date1=sdfdestination1.format(enddate);
				 System.out.println("equipType :"+ date1);
			//---------------------------end-------------------------------	  
				 
			 
			System.out.println("equipType :"+ equipType);
			System.out.println("startTime :"+ startDateTime);
			System.out.println("endTime :"+ endDateTime);
			System.out.println("locationCd :"+ locationCd);
			String startDate= date.substring(0, 8); System.out.println("startDate :"+ startDate);
			String endDate=date1.substring(0, 8);System.out.println("endDate :"+ endDate);
			String startTime=date.substring(9); System.out.println("startTime :"+ startTime);
			String endTime=date1.substring(9); System.out.println("endTime :"+ endTime);
			Object[] param={equipType,startDate,endDate,locationCd,startTime,endTime,equipSubType};
			
			/* Necessary Field for Web Services as per Subhajit Da. - End */
			
			/* *************************************************************************** */
			
			
			@SuppressWarnings("rawtypes")
			ArrayList equipmentList = ControllerUtil.multiEntryCollectAll("equipmentAllocation_grid_id",request);// M.E. ************************
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentTypeMultiLookup(equipmentList,param);
			
			
			for(int ctr = 0; ret!=null && ctr < ret.size(); ctr++)// repair by Subhajit for 404 error//null checking
			{
				EquipmentAllocationXMLToMLOVEBean equipmentAllocationXMLToMLOVEBean = (EquipmentAllocationXMLToMLOVEBean)ret.get(ctr);
				
				equipmentAllocationXMLToMLOVEBean.setStartTime_s(startDateTimeForDisp);
				equipmentAllocationXMLToMLOVEBean.setEndTime_s(endDateTimeForDisp);
				equipmentAllocationXMLToMLOVEBean.setLocationdesc(locationDesc);
				equipmentAllocationXMLToMLOVEBean.setLocationCd(locationCd);
				
			}
			
			ControllerUtil.setLookupResult(request, response, ret, EquipmentAllocationXMLToMLOVEBean.class.getName());
			return "mlookup";
		} else {
			
			@SuppressWarnings("rawtypes")
			ArrayList resultList = (ArrayList)obArry[1];
			  
			for(int ctr = 0; ctr < resultList.size(); ctr++)
			{
				EquipmentAllocationXMLToMLOVEBean equipmentAllocationXMLToMLOVEBean = (EquipmentAllocationXMLToMLOVEBean)resultList.get(ctr);
				
				ResourceEquipmentAllocationDOFDEBean resourceEquipmentAllocationDOFDEBean = new ResourceEquipmentAllocationDOFDEBean();
				
				/* Field Value Sets from XML - Start */
				resourceEquipmentAllocationDOFDEBean.setEquip_type_cd(equipmentAllocationXMLToMLOVEBean.getEquipment_type());
				resourceEquipmentAllocationDOFDEBean.setEquipTypeDesc(equipmentAllocationXMLToMLOVEBean.getEqui_type_desc());
				resourceEquipmentAllocationDOFDEBean.setEquip_no(equipmentAllocationXMLToMLOVEBean.getEquipment_no());
				/* Field Value Sets from XML - End */
				
				
				resourceEquipmentAllocationDOFDEBean.setStart_time_s(equipmentAllocationXMLToMLOVEBean.getStartTime_s());
				resourceEquipmentAllocationDOFDEBean.setEnd_time_s(equipmentAllocationXMLToMLOVEBean.getEndTime_s());
				
    			resourceEquipmentAllocationDOFDEBean.setLocation_cd_desc(equipmentAllocationXMLToMLOVEBean.getLocationdesc());
    			resourceEquipmentAllocationDOFDEBean.setLocation_cd(equipmentAllocationXMLToMLOVEBean.getLocationCd());
				
				
				ControllerUtil.multiEntryAddEdit(actn,resourceEquipmentAllocationDOFDEBean,"equipmentAllocation_grid_id",request,
						ResourceEquipmentAllocationDOFDEBean.class.getName(),null,null,null);// M.E.
				
				Thread.sleep(50);	
			}// End of For Loop
		}
//		Thread.sleep(1000);	
		String[] gridIds={"equipmentAllocation_grid_id"};
		String[] ebeanClassName={ResourceEquipmentAllocationDOFDEBean.class.getName()};
				
		ControllerUtil.setPageName(request, EDIT_PAGE);	  
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}// End of MultiEntry Lookup.
	/* Achintya End - 24092012*/
	
	
	
	  public String connect(String urlRequest)
			    throws Exception
			  {
			    String csvFile = "D:\\TC_Project\\tptServices1.csv";
			    String responseXml = "";
			    Resource resource = null;
			    Properties props = new Properties();
			    int lineNumber = 0;
			    int tokenNumber = 0;
			    String line = "";
			    BufferedReader br = new BufferedReader(new FileReader(csvFile));
			    String URL = "";
			    List paramArr = new ArrayList();

			    StringTokenizer st = null;
			    while ((line = br.readLine()) != null) {
			      lineNumber++;
			      System.out.println("****************************************************************************************************************************************");
			      System.out.println("#################################################### Line to be Processed is :: " + line + " ##############################################");
			      System.out.println("****************************************************************************************************************************************");
			      st = new StringTokenizer(line, ",");
			      ArrayList tokenArr = new ArrayList();
			      while (st.hasMoreTokens()) {
			        tokenNumber++;
			        String str = st.nextToken();
			        tokenArr.add(str);

			        System.out.print(str + "  ");
			      }

			      if (!tokenArr.isEmpty()) {
			        String serviceNumber = (String)tokenArr.get(0);
			        String selectedContxt = (String)tokenArr.get(1);
			        int paramSize = tokenArr.size() - 2;
			        for (int paramCnt = 2; paramCnt < tokenArr.size(); paramCnt++) {
			          paramArr.add((String)tokenArr.get(paramCnt));
			        }

			        URL = "http://10.1.8.178:8003/sap/bc/" + selectedContxt + "?sap-client=";

			        String paramUrl = "180/type=m/startdate=" + (String)paramArr.get(0) + "/enddate=" + (String)paramArr.get(1);
			        for (int cnt = 1; cnt <= paramArr.size(); cnt++);
			        System.out.println("Created URL is :: " + URL);

			        RestClient restClient = new RestClient();
			        resource = restClient.resource(URL.trim() + URLEncoder.encode(paramUrl, "UTF-8"));
			        System.out.println("11resource : " + resource);
			        resource.header("Proxy-Connection", new String[] { "Keep-Alive" });
			        resource.contentType("text/plain");
			        resource.accept(new String[] { "application/xml" });
			        ClientResponse response = resource.get();
			        responseXml = (String)response.getEntity(String.class);
			        System.out.println("Response : " + responseXml);
			      }

			    }

			    return responseXml;
			  }
}
