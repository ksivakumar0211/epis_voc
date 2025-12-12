package controller.containerOperations.transaction.coprar;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.coprar.CoprarDtlEBean;
import model.containerOperations.transaction.coprar.CoprarEBean;
import model.containerOperations.transaction.coprar.CoprarVcnVWEBean;
import model.containerOperations.transaction.coprar.ICoprarSBeanGeneric;




import model.portOperation.transaction.gateIn.GateInModeOfOperationViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CoprarAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String ADD_PAGE_NAME="ContainerOperations.Transaction.Coprar.Add";
	private static final String EDIT_PAGE_NAME="ContainerOperations.Transaction.Coprar.Edit";
	private static final String SHOW_PAGE_NAME="ContainerOperations.Transaction.Coprar.Show";
	private static final String VIEW_PAGE_NAME="ContainerOperations.Transaction.Coprar.View";
	private static final String XML_UPLOAD_PAGE_NAME="ContainerOperations.Transaction.Coprar.XMLUpload";

	ICoprarSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> statusFlagDesc;
	
	
	private CoprarEBean bean;
	private CoprarDtlEBean coprarDtlEBean;
	public CoprarEBean getBean() {
		return bean;
	}

	public void setBean(CoprarEBean bean) {
		this.bean = bean;
	}

	public CoprarDtlEBean getCoprarDtlEBean() {
		return coprarDtlEBean;
	}

	public void setCoprarDtlEBean(CoprarDtlEBean coprarDtlEBean) {
		this.coprarDtlEBean = coprarDtlEBean;
	}

	
	
	
	
	

	public CoprarAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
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
	
	public String populateDropDown() {
		statusFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		 
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICoprarSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CoprarSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICoprarSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(new String[]{obArry[0]});

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CoprarEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		CoprarEBean coprarEBean = new CoprarEBean();
		
		return ControllerUtil.multiEntrySetForward(request, "add");
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		if (actn != null) {
			bean = ((CoprarAction) actn).getBean();			
		}
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		//coprar detail
		ArrayList coprarDtlEBeanList = ControllerUtil.multiEntryCollectAll("coprarDtlEBeanList_grid_id",request);// M.E. ************************
		bean.setCoprarDtlEBeanList(coprarDtlEBeanList);
		
		

		/********************************
		 * MULTI ENTRY END
		 ********************************/
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };				

		ControllerUtil.setAuditInfo(request, bean);

		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());
		
        Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Adv Container List Added Successfully");
			
			ControllerUtil.multiEntryClean(request);
			((CoprarAction) actn).setBean(null);
			
			return show(request,response,actn);			
		} 
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);

			ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			return "add"; // Forward name
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-MAY-2012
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
		
		CoprarEBean ret = (CoprarEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
		if (actn != null)
		{
			((CoprarAction) actn).setBean(ret);
			
			
		}
		
		/* Detail Part - Record Fetching Start. */
		
		ArrayList coprarItemDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getCoprarDtlEBeanList().toArray(), CoprarDtlEBean.class.getName());
	
		
		
		
		ret.setCoprarDtlEBeanList(null);
		
		
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"coprarDtlEBeanList_grid_id",coprarItemDtlList,CoprarDtlEBean.class.getName());			
			
		}
		ControllerUtil.multiEntryArrangeAll("coprarDtlEBeanList_grid_id", request, coprarItemDtlList,actn);// M.E. ************************
		
		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Status will be either any of the following
		 * 
		 * P -> Pending
		 * A -> Approved
		 * R -> Rejected
		 * 
		 * */
		if(ret.getStatus_flag().equals("S")) 
		{
			
			ControllerUtil.enableViewMode(request);				
		}
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-MAY-2012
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
			bean = ((CoprarAction) actn).getBean();
		}		
		
		objLocalRemote.getByPK(new String[]{bean.getCoprar_document_number().split(",")[0],bean.getCoprar_amendment_number().split(",")[0]});
		
		CoprarEBean oldBean = (CoprarEBean) objLocalRemote.getByPK(new String[]{bean.getCoprar_document_number().split(",")[0],bean.getCoprar_amendment_number().split(",")[0]});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		oldBean.setCoprar_document_number(bean.getCoprar_document_number().split(",")[0]);
		oldBean.setCoprar_amendment_number(bean.getCoprar_amendment_number().split(",")[0]);
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());
		
		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setCreated_by(bean.getCreated_by());
		oldBean.setCreated_on(bean.getCreated_on());
		
		
		/********************************
		 * MULTI ENTRY START
		 *********************************/
		
		
		ArrayList coprarDtlEBeanList = ControllerUtil.multiEntryCollectAll("coprarDtlEBeanList_grid_id",request);// M.E. ************************
		bean.setCoprarDtlEBeanList(coprarDtlEBeanList);

		
		

		/********************************
		 * MULTI ENTRY END
		 *********************************/			

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Adv. Container List Modified Successfully");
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
	* Date of Creation:		21-MAY-2012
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
	* Date of Creation:		21-MAY-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.equals("onOkClickForGoodsArrivalPortCargoDtlOnAddPage"))
		{
			ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Add Page");
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.equals("onOkClickForGoodsArrivalPortContainerDtlOnAddPage"))
		{
			ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Add Page");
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
	* Method Name:			validateAddEdit
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Arrived Goods.   
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		if (actn != null)
		{
			bean = ((CoprarAction) actn).getBean();
		}
		if (bean != null) {/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Agent Name' Field validation Starts */
			/*if (bean.getAgent_nm() == null || bean.getAgent_nm().length() <= 0) {
				addFieldError("bean.agent_nm","Agent Name is required.");
				found = true;
			}*/
			
		}
		
		
		if (found)
		{	
			try {
//				showForAdd(request, response);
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

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForGoodsArrivalPortCargoDtlOnAddPage
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Bank Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForCoprarDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForCoprarDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForGoodsArrivalPortCargoDtlOnEditPage
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Bank Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForCoprarDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForCoprarDtl(request,response,actn);
		return ret;
		
	}
	

	
	/*********************************************************************
	*
	* Method Name:			onOkClickForGoodsArrivalPortCargoDtl
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForGoodsArrivalPortCargoDtlOnAddPage() and onOkClickForGoodsArrivalPortCargoDtlOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForCoprarDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		coprarDtlEBean = ((CoprarAction) actn).getCoprarDtlEBean();
				
		ControllerUtil.multiEntryAddEdit(actn,coprarDtlEBean,"coprarDtlEBeanList_grid_id",request,
				CoprarDtlEBean.class.getName(),null,null,null);
		
		((CoprarAction) actn).setCoprarDtlEBean(null);
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		
		return ControllerUtil.multiEntryGetForward(request);
		
		
		
		
	}
	
	
	

	
	/*********************************************************************
	*
	* Method Name:			onGridClickForGoodsArrivalPortCargoDtlOnAddPage
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForCoprarDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForCoprarDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForGoodsArrivalPortCargoDtlOnEditPage
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForCoprarDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForCoprarDtl(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForGoodsArrivalPortCargoDtl
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForCoprarDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((CoprarAction)actn).getCoprarDtlEBean(), "coprarDtlEBeanList_grid_id", "bean", "coprarDtlEBean", request);

		ControllerUtil.setActiveTag(request, "1");
		
	
		ControllerUtil.setPageName(request,VIEW_PAGE_NAME );
		
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
	return null;
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		05-JUN-2012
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
		ControllerUtil.setPageName(request, XML_UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		05-JUN-2012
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
			bean = ((CoprarAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
			//Procedure Call Complete
			
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((CoprarAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('AdvContainerList')}");
				cs.execute();
				conn.close();
				
					
				return new String[] { "success",""};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}// End of Method.
	//XML Upload ends

	
	/*********************************************************************
	*
	* Method Name:			lookupVcn
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Operation lookup table/view.
	*
	********************************************************************/
	
	public String lookupVcn(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVcnDetails(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CoprarVcnVWEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
		//
		String columns = "vcn,imo_no,vessel_code,voyge_number,terminal_op_dock_code,agent_code,tot_no_of_cont,statusFlagDesc";
		
		String[] columnsName = columns.split(",");
		String[] columnsValue = new String[columnsName.length];
		
		int size = columnsValue.length;
		for(int i = 0; i < size; i++){
			columnsValue[i] = request.getParameter(columnsName[i]+ "_rs");
			if(columnsValue[i] == null){
				columnsValue[i] = "";
			}
		}
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(columnsName, columnsValue);

		if (ret != null) {
			 //
			ControllerUtil.setShowPageGridData(request,null,ret,CoprarEBean.class.getName());
		}
		
		//
		ControllerUtil.setPageName(request, "Rsm.Transaction.PCS IFTDGN Header.Show");
		
		return "show"; 

	}
	
}
