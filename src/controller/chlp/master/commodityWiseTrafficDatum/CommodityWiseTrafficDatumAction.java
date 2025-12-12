package controller.chlp.master.commodityWiseTrafficDatum;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.commodityWiseTrafficDatum.CommodityWiseTrafficDatumEBean;
import model.chlp.master.commodityWiseTrafficDatum.ICommodityWiseTrafficDatumSBeanGeneric;
import model.chlp.master.datum.CHLPCommodityDatumEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.SessionInfo;
import controller.chlp.master.datum.CHLPCommodityWiseDatumAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CommodityWiseTrafficDatumAction extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	ICommodityWiseTrafficDatumSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> actDeactFlagDesc;
	private ArrayList<CntCombo> operationTypeDesc;
	
    private CommodityWiseTrafficDatumEBean bean;
    
	private final String ADD_PAGE_NAME = "CHD-Call Point Operation.Master.Commodity Wise Traffic Datum.Add";
	private final String EDIT_PAGE_NAME = "CHD-Call Point Operation.Master.Commodity Wise Traffic Datum.Edit";
	private final String SHOW_PAGE_NAME = "CHD-Call Point Operation.Master.Commodity Wise Traffic Datum.Show";
	
	public ArrayList<CntCombo> getActDeactFlagDesc() {
		return actDeactFlagDesc;
	}
	public void setActDeactFlagDesc(ArrayList<CntCombo> actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
	}

	public ArrayList<CntCombo> getOperationTypeDesc() {
		return operationTypeDesc;
	}
	public void setOperationTypeDesc(ArrayList<CntCombo> operationTypeDesc) {
		this.operationTypeDesc = operationTypeDesc;
	}
	
	public CommodityWiseTrafficDatumEBean getBean() {
		return bean;
	}
	public void setBean(CommodityWiseTrafficDatumEBean bean) {
		this.bean = bean;
	}
	
	/**
	 * 
	 */
	public CommodityWiseTrafficDatumAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/	

	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();
		operationTypeDesc = new ArrayList<CntCombo>();
		
		actDeactFlagDesc.add(new CntCombo("N", "Yes"));
		actDeactFlagDesc.add(new CntCombo("Y", "No"));
		
		operationTypeDesc.add(new CntCombo("S", "Sling"));
		operationTypeDesc.add(new CntCombo("G", "Grab"));
		operationTypeDesc.add(new CntCombo("B", "Bulk"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				mmodel.chlp.master.datum.ICHLPCommodityDatumSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICommodityWiseTrafficDatumSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CommodityWiseTrafficDatumSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICommodityWiseTrafficDatumSBeanGeneric)obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-Sep-2012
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

		@SuppressWarnings("rawtypes" )
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry[0]);

		if (ret != null) {
			   ControllerUtil.setShowPageGridData(request,null,ret,CommodityWiseTrafficDatumEBean.class.getName());
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name				
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CommodityWiseTrafficDatumAction) actn).getBean();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };		

		ControllerUtil.setAuditInfo(request, bean);

		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());

		Object ret = objLocalRemote.add(bean);

		/*if (((String[])ret)[0].equals("duplicate"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"The specified Commoditywise Datum already exists : "+ ((Object[]) ret)[1]);
		} else*/ 
			
		if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Commodity Wise Traffic Datum Added Successfully");			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((CommodityWiseTrafficDatumAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		showForAdd(request, response);

		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		
		CommodityWiseTrafficDatumEBean ret = (CommodityWiseTrafficDatumEBean) objLocalRemote.getByPK(strPK);
				
		if (actn != null)
		{
			((CommodityWiseTrafficDatumAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";		
	}

	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if(actn != null){
			bean = ((CommodityWiseTrafficDatumAction) actn).getBean();
		}

		CommodityWiseTrafficDatumEBean oldBean = (CommodityWiseTrafficDatumEBean) objLocalRemote.getByPK(bean.getCommodity_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Commodity Wise Traffic Datum Modified Successfully");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}

		return show(request, response, actn);				
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupManCargoType
	 * Date of Creation:        03-Sep-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Manning Cargo Type.
	 * 
	 ********************************************************************/
	public String lookupManCargoType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateManCargoTypeLookup();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name.
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { 
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
				};

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CommodityWiseTrafficDatumEBean.class.getName());
		
		return "add"; // Forward name
	}	

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-Sep-2012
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
	* Date of Creation:		03-Sep-2012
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
	* Date of Creation:		03-Sep-2012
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
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((CommodityWiseTrafficDatumAction) actn).getBean();
		}
		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargoDesc(),"Type Of Cargo","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cargo_cd",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOperation_type(),"Operation Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.operation_type",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDatum(),"Datum","MPI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.datum",chkFldErrMsg);
				found = true;
			}
			
			/* ***************************************
			 * Mandatory Field Validation Ends
			 * *************************************** */
		}
		if (found)
		{
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}			
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	}

}
