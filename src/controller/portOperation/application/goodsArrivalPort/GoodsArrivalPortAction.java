package controller.portOperation.application.goodsArrivalPort;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.goodsArrivalPort.GoodsArrivalPortCargoDtlEBean;
import model.portOperation.application.goodsArrivalPort.GoodsArrivalPortContainerDtlEBean;
import model.portOperation.application.goodsArrivalPort.GoodsArrivalPortEBean;
import model.portOperation.application.goodsArrivalPort.IGoodsArrivalPortSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class GoodsArrivalPortAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IGoodsArrivalPortSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> statusFlagDesc;
	
	
	private GoodsArrivalPortEBean bean;
	private GoodsArrivalPortCargoDtlEBean goodsArrivalPortCargoDtlEBean;
	private GoodsArrivalPortContainerDtlEBean goodsArrivalPortContainerDtlEBean;
	
	
	
	

	public GoodsArrivalPortAction() {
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
	
	private IGoodsArrivalPortSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GoodsArrivalPortSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGoodsArrivalPortSBeanGeneric) obj;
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
			ControllerUtil.setShowPageGridData(request,null,ret,GoodsArrivalPortEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Show Page");
		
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
		
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Add Page");
		
		GoodsArrivalPortEBean agentRegistrationEBean = new GoodsArrivalPortEBean();
		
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
			bean = ((GoodsArrivalPortAction) actn).getBean();			
		}
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		//Conventional
		ArrayList goodsArrivalPortCargoDtlList = ControllerUtil.multiEntryCollectAll("goodsArrivalPortCargoDtl_grid_id",request);// M.E. ************************
		bean.setGoodsArrivalPortCargoDtlEBean(goodsArrivalPortCargoDtlList);
		
		//Container
		ArrayList goodsArrivalPortContainerDtllist = ControllerUtil.multiEntryCollectAll("goodsArrivalPortContainerDtl_grid_id",request);// M.E. ************************
		bean.setGoodsArrivalPortContainerDtlEBean(goodsArrivalPortContainerDtllist);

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
					"Agent Added Successfully "+((String[])ret)[1]);
			
			ControllerUtil.multiEntryClean(request);
			((GoodsArrivalPortAction) actn).setBean(null);
			
			return show(request,response,actn);			
		} 
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);

			ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Add Page");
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
		
		GoodsArrivalPortEBean ret = (GoodsArrivalPortEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
		if (actn != null)
		{
			((GoodsArrivalPortAction) actn).setBean(ret);
			
			
		}
		
		/* Detail Part - Record Fetching Start. */
		
		ArrayList goodsArrivalPortCargoDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getGoodsArrivalPortCargoDtlEBean().toArray(), GoodsArrivalPortCargoDtlEBean.class.getName());
		ArrayList goodsArrivalPortContainerDtllist = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getGoodsArrivalPortContainerDtlEBean().toArray(), GoodsArrivalPortContainerDtlEBean.class.getName());
		
		
		
		ret.setGoodsArrivalPortCargoDtlEBean(null);
		ret.setGoodsArrivalPortContainerDtlEBean(null);
		
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"goodsArrivalPortCargoDtl_grid_id",goodsArrivalPortCargoDtlList,GoodsArrivalPortCargoDtlEBean.class.getName());			
			ControllerUtil.setShowPageGridData(request,"goodsArrivalPortContainerDtl_grid_id",goodsArrivalPortContainerDtllist,GoodsArrivalPortContainerDtlEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("goodsArrivalPortCargoDtl_grid_id", request, goodsArrivalPortCargoDtlList,actn);// M.E. ************************
		ControllerUtil.multiEntryArrangeAll("goodsArrivalPortContainerDtl_grid_id", request, goodsArrivalPortContainerDtllist,actn);// M.E. ************************
		
		
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Edit Page");
		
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
			bean = ((GoodsArrivalPortAction) actn).getBean();
		}		
		
		objLocalRemote.getByPK(new String[]{bean.getPoche06_document_number().split(",")[0],bean.getPoche06_amendment_number().split(",")[0]});
		
		GoodsArrivalPortEBean oldBean = (GoodsArrivalPortEBean) objLocalRemote.getByPK(new String[]{bean.getPoche06_document_number().split(",")[0],bean.getPoche06_amendment_number().split(",")[0]});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		bean.setPoche06_document_number(bean.getPoche06_document_number().split(",")[0]);
		bean.setPoche06_amendment_number(bean.getPoche06_amendment_number().split(",")[0]);
		/********************************
		 * MULTI ENTRY START
		 *********************************/
		
		
		ArrayList goodsArrivalPortCargoDtlEBean = ControllerUtil.multiEntryCollectAll("goodsArrivalPortCargoDtl_grid_id",request);// M.E. ************************
		bean.setGoodsArrivalPortCargoDtlEBean(goodsArrivalPortCargoDtlEBean);

		
		ArrayList goodsArrivalPortContainerDtlEBean = ControllerUtil.multiEntryCollectAll("goodsArrivalPortContainerDtl_grid_id",request);// M.E. ************************
		bean.setGoodsArrivalPortContainerDtlEBean(goodsArrivalPortContainerDtlEBean);

		/********************************
		 * MULTI ENTRY END
		 *********************************/			

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Goods Arrival At Port Modified Successfully");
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
			bean = ((GoodsArrivalPortAction) actn).getBean();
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
	
	public String onOkClickForGoodsArrivalPortCargoDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Add Page");
		String ret = onOkClickForGoodsArrivalPortCargoDtl(request,response,actn);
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
	
	public String onOkClickForGoodsArrivalPortCargoDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Edit Page");
		String ret = onOkClickForGoodsArrivalPortCargoDtl(request,response,actn);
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
	
	private String onOkClickForGoodsArrivalPortCargoDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		goodsArrivalPortCargoDtlEBean = ((GoodsArrivalPortAction) actn).getGoodsArrivalPortCargoDtlEBean();
		
		String[] otherGridIds = {"goodsArrivalPortContainerDtl_grid_id",};
		
		String[] otherEBeans = {GoodsArrivalPortContainerDtlEBean.class.getName()};
		
		
		
		
		ControllerUtil.multiEntryAddEdit(actn,goodsArrivalPortCargoDtlEBean,"goodsArrivalPortCargoDtl_grid_id",request,
				GoodsArrivalPortCargoDtlEBean.class.getName(),null,otherGridIds,otherEBeans);
		
		((GoodsArrivalPortAction) actn).setGoodsArrivalPortCargoDtlEBean(null);
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		
		return ControllerUtil.multiEntryGetForward(request);
		
		
		
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForGoodsArrivalPortContainerDtlOnAddPage
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Container Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForGoodsArrivalPortContainerDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Add Page");
		String ret = onOkClickForGoodsArrivalPortContainerDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForGoodsArrivalPortContainerDtlOnEditPage
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Container Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForGoodsArrivalPortContainerDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Edit Page");
		String ret = onOkClickForGoodsArrivalPortContainerDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForGoodsArrivalPortContainerDtl
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForGoodsArrivalPortContainerDtlOnAddPage() and onOkClickForGoodsArrivalPortContainerDtlOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForGoodsArrivalPortContainerDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		goodsArrivalPortContainerDtlEBean = ((GoodsArrivalPortAction) actn).getGoodsArrivalPortContainerDtlEBean();
		
		String[] otherGridIds = {"goodsArrivalPortCargoDtl_grid_id",};
		String[] otherEBeans = {GoodsArrivalPortCargoDtlEBean.class.getName()};
			
		ControllerUtil.multiEntryAddEdit(actn,goodsArrivalPortContainerDtlEBean,"goodsArrivalPortContainerDtl_grid_id",request,
				GoodsArrivalPortContainerDtlEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
		
		((GoodsArrivalPortAction) actn).setGoodsArrivalPortContainerDtlEBean(null);
		
		ControllerUtil.setActiveTag(request, "2");
		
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
		
	public String onGridClickForGoodsArrivalPortCargoDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Add Page");
		
		return onGridClickForGoodsArrivalPortCargoDtl(request,response,actn);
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
		
	public String onGridClickForGoodsArrivalPortCargoDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Edit Page");
		
		return onGridClickForGoodsArrivalPortCargoDtl(request,response,actn);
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
		
	public String onGridClickForGoodsArrivalPortCargoDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((GoodsArrivalPortAction)actn).getGoodsArrivalPortCargoDtlEBean(), "goodsArrivalPortCargoDtl_grid_id", "bean", "goodsArrivalPortCargoDtlEBean", request);

		ControllerUtil.setActiveTag(request, "1");
		
	
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.View");
		//ControllerUtil.enableViewMode(request);
	
		
		String[] gridIds={"goodsArrivalPortContainerDtl_grid_id"};
		String[] ebeanClassName={GoodsArrivalPortContainerDtlEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForGoodsArrivalPortContainerDtlOnAddPage
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForGoodsArrivalPortContainerDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Add Page");
		
		return onGridClickForGoodsArrivalPortContainerDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForGoodsArrivalPortContainerDtlOnEditPage
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForGoodsArrivalPortContainerDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.Edit Page");
		
		return onGridClickForGoodsArrivalPortContainerDtl(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForGoodsArrivalPortContainerDtl
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForGoodsArrivalPortContainerDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((GoodsArrivalPortAction)actn).getGoodsArrivalPortContainerDtlEBean(), "goodsArrivalPortContainerDtl_grid_id", "bean", "goodsArrivalPortContainerDtlEBean", request);

		ControllerUtil.setActiveTag(request, "2");
		
	
		ControllerUtil.setPageName(request, "PortOperation.Application.Goods Arrival At Port.View");
		//ControllerUtil.enableViewMode(request);
	
		
		String[] gridIds={"goodsArrivalPortCargoDtl_grid_id"};
		String[] ebeanClassName={GoodsArrivalPortCargoDtlEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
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
	
	public GoodsArrivalPortEBean getBean() {
		return bean;
	}

	public void setBean(GoodsArrivalPortEBean bean) {
		this.bean = bean;
	}

	public GoodsArrivalPortContainerDtlEBean getGoodsArrivalPortContainerDtlEBean() {
		return goodsArrivalPortContainerDtlEBean;
	}

	public void setGoodsArrivalPortContainerDtlEBean(
			GoodsArrivalPortContainerDtlEBean goodsArrivalPortContainerDtlEBean) {
		this.goodsArrivalPortContainerDtlEBean = goodsArrivalPortContainerDtlEBean;
	}

	public GoodsArrivalPortCargoDtlEBean getGoodsArrivalPortCargoDtlEBean() {
		return goodsArrivalPortCargoDtlEBean;
	}

	public void setGoodsArrivalPortCargoDtlEBean(
			GoodsArrivalPortCargoDtlEBean goodsArrivalPortCargoDtlEBean) {
		this.goodsArrivalPortCargoDtlEBean = goodsArrivalPortCargoDtlEBean;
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
		ControllerUtil.setPageName(request, "portOperation.application.goodsArrivalAtPort.xmlUpload");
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
			bean = ((GoodsArrivalPortAction) actn).getBean();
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
		
		((GoodsArrivalPortAction) actn).setBean(null);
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
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('POCHE06')}");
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

}
