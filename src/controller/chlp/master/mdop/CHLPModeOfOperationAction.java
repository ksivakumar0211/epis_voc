package controller.chlp.master.mdop;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.chlp.master.mdop.ICHLPModeOfOperationSBeanGeneric;
import model.portOperation.transaction.igmManifestation.IGMManifestationCargoDetailEBean;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHLPModeOfOperationAction extends CommonActionHandler{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ICHLPModeOfOperationSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> actDeactFlagDesc;
	private CHLPModeOfOperationEBean bean;
	private final String ADD_PAGE = "CHD-Call Point Operation.Master.Mode Of Operation.Add";
	private final String EDIT_PAGE = "CHD-Call Point Operation.Master.Mode Of Operation.Edit";
	private final String VIEW_PAGE = "CHD-Call Point Operation.Master.Mode Of Operation.View";
	private final String SHOW_PAGE = "CHD-Call Point Operation.Master.Mode Of Operation.Show";

	/**
	 * 
	 */
	public CHLPModeOfOperationAction() {
		// TODO Auto-generated constructor stub
		super();
		populateDropDown();
		objLocalRemote = getSBean();		
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();

		actDeactFlagDesc.add(new CntCombo("N", "No"));
		actDeactFlagDesc.add(new CntCombo("Y", "Yes"));

		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				mmodel.chlp.master.spop.ICHLPSpecialOperationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPModeOfOperationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPModeOfOperationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPModeOfOperationSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-JUN-2012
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
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry[0]);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPModeOfOperationEBean.class.getName());
		}
		ControllerUtil.setPageName(request,SHOW_PAGE );
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE);

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() };


		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);

		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPModeOfOperationEBean.class.getName());

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CHLPModeOfOperationAction) actn).getBean();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };				

		ControllerUtil.setAuditInfo(request, bean);

		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());
		
		Object ret = objLocalRemote.add(bean);
		if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Mode Of Operation Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((CHLPModeOfOperationAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);
		showForAdd(request, response);
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");

		CHLPModeOfOperationEBean ret = (CHLPModeOfOperationEBean) objLocalRemote.getByPK(strPK);

		if (actn != null)
		{
			((CHLPModeOfOperationAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		if(ret.getAct_deact_flag() != null){
			if(ret.getAct_deact_flag().equals("Y"))
			{
				ControllerUtil.setPageName(request, VIEW_PAGE);
				ControllerUtil.enableViewMode(request);				
			}
		}
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		08-JUN-2012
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
			bean = ((CHLPModeOfOperationAction) actn).getBean();
		}
		CHLPModeOfOperationEBean oldBean = (CHLPModeOfOperationEBean) objLocalRemote.getByPK(bean.getMode_of_operation_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		Object ret = objLocalRemote.edit(bean);

		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Mode Of Operation Modified Successfully");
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
	* Method Name:			filteredShow
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String mode_of_operation = request.getParameter("mode_of_operation_rs");
		String actDeactFlagDesc = request.getParameter("actDeactFlagDesc_rs");
		
		if(mode_of_operation == null)
		{
			mode_of_operation = "";
		}
		if(actDeactFlagDesc == null)
		{
			actDeactFlagDesc = "";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				mode_of_operation,
				actDeactFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPModeOfOperationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return "show"; // Forward name

	}
	
	public ICHLPModeOfOperationSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ICHLPModeOfOperationSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getActDeactFlagDesc() {
		return actDeactFlagDesc;
	}

	public void setActDeactFlagDesc(ArrayList<CntCombo> actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
	}

	public CHLPModeOfOperationEBean getBean() {
		return bean;
	}

	public void setBean(CHLPModeOfOperationEBean bean) {
		this.bean = bean;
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

}
