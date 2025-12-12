package controller.containerOperations.transaction.rentalCharge;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.transaction.assessment.AssessmentDetailEBean;
import model.containerOperations.transaction.assessment.AssessmentHeaderEBean;
import model.containerOperations.transaction.rentalCharge.IRentalChargeSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.containerOperations.util.SelectOptions;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RentalChargeAction extends CommonActionHandler {

	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;
	IRentalChargeSBeanGeneric objLocalRemote = null;
	private AssessmentHeaderEBean bean;
	private AssessmentDetailEBean dtlBean;
	private boolean flag = false;

	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> yesNoList;

	public ArrayList<CntCombo> getYesNoList() {
		return yesNoList;
	}

	public void setYesNoList(ArrayList<CntCombo> yesNoList) {
		this.yesNoList = yesNoList;
	}

	public IRentalChargeSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IRentalChargeSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public RentalChargeAction() {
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

	private IRentalChargeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentalChargeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentalChargeSBeanGeneric) obj;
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
				"ContainerOperations.Transaction.Rental Charge.Show");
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
				"ContainerOperations.Master.Rental Charges.Add");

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
			bean = ((RentalChargeAction) actn).getBean();
		}

		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request, "Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((RentalChargeAction) actn).setBean(null);

		ControllerUtil.setPageName(request,
				"ContainerOperations.Transaction.Rental Charge.Add");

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

		String pk = (String) request.getParameter("pk");
		String pkArr[] = pk.split(",");

		AssessmentHeaderEBean ret = (AssessmentHeaderEBean) objLocalRemote
				.getHeaderByPK(pkArr[1]);
		List<AssessmentDetailEBean> dtlList = new ArrayList<AssessmentDetailEBean>();
		dtlList.addAll(ret.getAssessmentDetailEBeans());
		for (AssessmentDetailEBean dtl : dtlList) {

			if (dtl.getCfs_no().equals(pkArr[0])) {
				((RentalChargeAction) actn).setDtlBean(dtl);
			}

		}

		if (actn != null) {
			((RentalChargeAction) actn).setBean(ret);

		}
		ControllerUtil.setPageName(request,
				"ContainerOperations.Transaction.Rental Charge.View");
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
			dtlBean = ((RentalChargeAction) actn).getDtlBean();
			String arr[]=dtlBean.getTransaction_type_id().split(",");
			dtlBean.setTransaction_type_id(arr[0]);
		}

		AssessmentDetailEBean oldBean = (AssessmentDetailEBean) objLocalRemote
				.getDetailByPK(dtlBean.getCfs_no());
		ControllerUtil.refheshAuditInfo(request, dtlBean, oldBean);

		Object ret = objLocalRemote.edit(dtlBean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Rental Charge Modified Successfully");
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

		if (actn != null) {
			bean = ((RentalChargeAction) actn).getBean();
		}

		if (bean != null) {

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
						"ContainerOperations.Transaction.Rental Charge.Edit");
				if (pageName.equals("add"))
					ControllerUtil
							.setPageName(request,
									"ContainerOperations.Transaction.Rental Charge.Add");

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
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String cfs_no = ControllerUtil.getFieldValueFrmFilteredSearch("cfs_no",
				request);
		String assessment_no = ControllerUtil.getFieldValueFrmFilteredSearch(
				"assessment_no", request);
		String transaction_type_id = ControllerUtil
				.getFieldValueFrmFilteredSearch("transaction_type_id", request);
		String container_length_in_foot = ControllerUtil
				.getFieldValueFrmFilteredSearch("container_length_in_foot",
						request);
		String service_charge = ControllerUtil.getFieldValueFrmFilteredSearch(
				"service_charge", request);
		String currency = ControllerUtil.getFieldValueFrmFilteredSearch(
				"currency", request);
		String service_consumed_date_s = ControllerUtil
				.getFieldValueFrmFilteredSearch("service_consumed_date_s",
						request);
		String service_consumed = ControllerUtil
				.getFieldValueFrmFilteredSearch("service_consumed", request);

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = { cfs_no, assessment_no, transaction_type_id,
				container_length_in_foot, service_charge, currency,
				service_consumed_date_s, service_consumed,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID() };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					AssessmentDetailEBean.class.getName());
		}
		ControllerUtil.setPageName(request,
				"Container Operations.Transaction.Rental Charge.Show");
		return "show"; // Forward name

	}
}
