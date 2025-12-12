package controller.containerOperations.transaction.electricityService;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.assessment.AssessmentDetailEBean;
import model.containerOperations.transaction.assessment.AssessmentHeaderEBean;
import model.containerOperations.transaction.electricityService.IElectricityServiceSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.containerOperations.util.SelectOptions;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ElectricityServiceAction extends CommonActionHandler {

	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;
	IElectricityServiceSBeanGeneric objLocalRemote = null;
	private AssessmentHeaderEBean bean;
	private AssessmentDetailEBean dtlBean;
	private String isConsume;
	private boolean flag = false;

	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> yesNoList;

	public ArrayList<CntCombo> getYesNoList() {
		return yesNoList;
	}

	public void setYesNoList(ArrayList<CntCombo> yesNoList) {
		this.yesNoList = yesNoList;
	}

	public IElectricityServiceSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IElectricityServiceSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ElectricityServiceAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	 * 
	 * Method Name: populateDropDown Date of Creation: 30-AUGUST-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params: N/A Outputs:
	 * java.lang.String Purpose: Populates the drop down list
	 * 
	 ********************************************************************/

	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));

		yesNoList = SelectOptions.yesNoBlankList();
		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: getSBean Date of Creation: 30-AUGUST-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params: N/A Outputs:
	 * model.vessel.master.country.ICountrySBeanGeneric Purpose: To get the
	 * instance of the session bean
	 * 
	 ********************************************************************/

	private IElectricityServiceSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ElectricityServiceSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IElectricityServiceSBeanGeneric) obj;
	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 30-AUGUST-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Show records in show page
	 * 
	 ********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request,
				"ContainerOperations.Transaction.Electricity Service.Show");
		return "show"; // Forward name

	}

	/*********************************************************************
	 * 
	 * Method Name: add Date of Creation: 30-AUGUST-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To display the add page.
	 * 
	 ********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		showForAdd(request, response);
		ControllerUtil.setPageName(request,
				"ContainerOperations.Master.Electricity Services.Add");

		return "add";
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public AssessmentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(AssessmentHeaderEBean bean) {
		this.bean = bean;
	}

	public AssessmentDetailEBean getDtlBean() {
		return dtlBean;
	}

	public void setDtlBean(AssessmentDetailEBean dtlBean) {
		this.dtlBean = dtlBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: addSave Date of Creation: 30-AUGUST-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose: To
	 * add a record in DataBase.
	 * 
	 ********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ElectricityServiceAction) actn).getBean();
		}

		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request, "Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((ElectricityServiceAction) actn).setBean(null);

		ControllerUtil.setPageName(request,
				"ContainerOperations.Transaction.Electricity Service.Add");

		showForAdd(request, response);

		return "add"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 30-AUGUST-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To display the edit page.
	 * 
	 ********************************************************************/

	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		isConsume=null;
		String pk = (String) request.getParameter("pk");
		String pkArr[] = pk.split(",");

		AssessmentHeaderEBean ret = (AssessmentHeaderEBean) objLocalRemote
				.getHeaderByPK(pkArr[1]);
		List<AssessmentDetailEBean> dtlList = new ArrayList<AssessmentDetailEBean>();
		dtlList.addAll(ret.getAssessmentDetailEBeans());
		for (AssessmentDetailEBean dtl : dtlList) {

			if (dtl.getCfs_no().equals(pkArr[0])) {
				if(dtl.getService_consumed()!=null&&dtl.getService_consumed().equalsIgnoreCase("Yes"))
					((ElectricityServiceAction) actn).setIsConsume("Yes");
				
				if(dtl.getService_consumed()!=null&&dtl.getService_consumed().equalsIgnoreCase("No"))
					((ElectricityServiceAction) actn).setIsConsume("No");
				((ElectricityServiceAction) actn).setDtlBean(dtl);
				break;
			}

		}

		if (actn != null) {
			((ElectricityServiceAction) actn).setBean(ret);

		}
		ControllerUtil.setPageName(request,
				"ContainerOperations.Transaction.Electricity Service.Edit");
		return "edit";
	}

	/*********************************************************************
	 * 
	 * Method Name: editSave Date of Creation: 30-AUGUST-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose: To
	 * edit a record in DataBase.
	 * 
	 ********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			dtlBean = ((ElectricityServiceAction) actn).getDtlBean();
			String arr[]=dtlBean.getTransaction_type_id().split(",");
			dtlBean.setTransaction_type_id(arr[0]);
		}

		AssessmentDetailEBean oldBean = (AssessmentDetailEBean) objLocalRemote
				.getDetailByPK(dtlBean.getCfs_no());
		ControllerUtil.refheshAuditInfo(request, dtlBean, oldBean);
		isConsume = ((ElectricityServiceAction) actn).getIsConsume();
		

		try {
			if (dtlBean.getService_consumed() == null && isConsume.equalsIgnoreCase("Yes")) 
			{
				if(isConsume!=null&&isConsume.length()>0)
					dtlBean.setService_consumed(isConsume);
			ControllerUtil.setPageErrorMessage(request, "Service Already Consumed");
			ControllerUtil.setPageName(request,
					"ContainerOperations.Transaction.Electricity Service.Edit");
			
			return "edit";
			}
			if (dtlBean.getService_consumed() == null && isConsume.equalsIgnoreCase("No")) 
			{
				if(isConsume!=null&&isConsume.length()>0)
					dtlBean.setService_consumed(isConsume);
			ControllerUtil.setPageErrorMessage(request, "Service Already Rejected");
			ControllerUtil.setPageName(request,
					"ContainerOperations.Transaction.Electricity Service.Edit");
			return "edit";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		Object ret = objLocalRemote.edit(dtlBean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Electricity Service Modified Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		return show(request, response, actn);
	}

	/*********************************************************************
	 * 
	 * Method Name: execute Date of Creation: 30-AUGUST-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse Outputs: java.lang.String Purpose:
	 * executes when no task is specified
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
	 * Method Name: formValidate Date of Creation: 30-AUGUST-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub

		String vTask = (String) request.getParameter("task");

		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			return validateAddEdit(request, response, actn, "edit");
		}

		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: showForAdd Date of Creation: 30-AUGUST-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Show records in add page in this session by this User
	 * 
	 ********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		return "add"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: validateAddEdit Date of Creation: 04-May-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object,String Outputs: Object
	 * Purpose: Validate the Add/Edit Page of Country.
	 * 
	 ********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false;
		String chkFldErrMsg=null;
		if (actn != null) {
			bean = ((ElectricityServiceAction) actn).getBean();
			dtlBean = ((ElectricityServiceAction) actn).getDtlBean();
			isConsume = ((ElectricityServiceAction) actn).getIsConsume();
		}

		if (dtlBean != null) {
			
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getService_consumed_date(),"Consume Date","MDT$LECD",null,null);
					if (chkFldErrMsg != null) { addFieldError("dtlBean.service_consumed_date_s",chkFldErrMsg);
					found = true;
					}
					if(isConsume==null||isConsume.length()<=0)
					{
					chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getService_consumed(),"Is Service Consumed","M");
							if (chkFldErrMsg != null) {
							addFieldError("dtlBean.service_consumed",chkFldErrMsg);
							found = true;
							}
					}
			
		
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * ***************************************
			 */
			if (this.flag == false) {

			}
		}
		if (found) {
			try {
				showForAdd(request, response);

				ControllerUtil.setPageName(request,
						"ContainerOperations.Transaction.Electricity Service.Edit");
				if (pageName.equals("add"))
					ControllerUtil
							.setPageName(request,
									"ContainerOperations.Transaction.Electricity Service.Add");

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}
	}

	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
		 
		
		 
		 String cfs_no= ControllerUtil.getFieldValueFrmFilteredSearch("cfs_no",request);
		 String assessment_no= ControllerUtil.getFieldValueFrmFilteredSearch("assessment_no",request);
		 String transaction_type_id= ControllerUtil.getFieldValueFrmFilteredSearch("transaction_type_id",request);
		 String container_length_in_foot= ControllerUtil.getFieldValueFrmFilteredSearch("container_length_in_foot",request);
		 String service_charge= ControllerUtil.getFieldValueFrmFilteredSearch("service_charge",request);
		 String currency= ControllerUtil.getFieldValueFrmFilteredSearch("currency",request);
		 String hours= ControllerUtil.getFieldValueFrmFilteredSearch("hours",request);
		 String hours_consumed= ControllerUtil.getFieldValueFrmFilteredSearch("hours_consumed",request);
		 String service_consumed_date_s= ControllerUtil.getFieldValueFrmFilteredSearch("service_consumed_date_s",request);
		 String service_consumed= ControllerUtil.getFieldValueFrmFilteredSearch("service_consumed",request);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			String[] obArry = {
					cfs_no,
					assessment_no,
					transaction_type_id,
					container_length_in_foot,
					service_charge,
					currency,
					hours,
					hours_consumed,
					service_consumed_date_s,
					service_consumed,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };

			
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,AssessmentDetailEBean.class.getName());
			}
			ControllerUtil.setPageName(request,"ContainerOperations.Transaction.Electricity Service.Show");
			return "show"; // Forward name

		}

	public String getIsConsume() {
		return isConsume;
	}

	public void setIsConsume(String isConsume) {
		this.isConsume = isConsume;
	}

	
	

}
