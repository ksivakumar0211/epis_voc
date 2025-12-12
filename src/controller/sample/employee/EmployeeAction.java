package controller.sample.employee;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.employee.EmpDeptEBean;
import model.employee.EmpSkilEBean;
import model.employee.EmployeeDependentEBean;
import model.employee.EmployeeEBean;
import model.employee.IEmployeeSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class EmployeeAction extends CommonActionHandler {


	private static final long serialVersionUID = 1L;
	IEmployeeSBeanGeneric objLocalRemote = null;

	public EmployeeAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	private IEmployeeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EmployeeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEmployeeSBeanGeneric) obj;

	}

	private ArrayList<CntCombo> genderList;
	private ArrayList<CntCombo> relationList;
	private EmployeeEBean bean;

	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		return "add";
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		String vTask = (String) request.getParameter("task");
		if (vTask != null && vTask.equals("addSave")) {
			return validateAdd(request, response, actn);
		}
		if (vTask != null && vTask.equals("editSave")) {
			return validateEdit(request, response, actn);
		}
		if (vTask != null && vTask.equals("addSaveDependent")) {
			return validateAddDependent(request, response, actn);
		}
		return null;
	}

	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		boolean errFound = false;
		if (actn != null)
			bean = ((EmployeeAction) actn).getBean();

		if (bean != null
				&& (bean.getEmp_id() == null || bean.getEmp_id().length() <= 0)) {
			addFieldError("bean.emp_id", "Emp ID is required");
			errFound = true;
		}
		if (bean != null
				&& (bean.getName() == null || bean.getName().length() <= 0)) {
			addFieldError("bean.name", "Name is required");
			errFound = true;
		}
		if (errFound)
			return (Object) new Object[] { "add", getFieldErrors() };
		else
			return null;
	}

	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		boolean errFound = false;
		if (actn != null)
			bean = ((EmployeeAction) actn).getBean();

		if (bean != null
				&& (bean.getEmp_id() == null || bean.getEmp_id().length() <= 0)) {
			addFieldError("bean.emp_id", "Emp ID is required");
			errFound = true;
		}
		if (bean != null
				&& (bean.getName() == null || bean.getName().length() <= 0)) {
			addFieldError("bean.name", "Name is required");
			errFound = true;
		}
		if (errFound)
			return (Object) new Object[] { "edit", getFieldErrors() };
		else
			return null;
	}

	private Object validateAddDependent(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		// your code should goes here

		return null;
	}

	// ++++++++++++++++++++++++++
	public Object ajaxCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		// your code should goes here
		String s1=request.getParameter("name");
		String s2=request.getParameter("address");
		
		String returnData= "111|||222|||333";
		
		ControllerUtil.setAjaxReturnData(request,response,returnData);
		return "ajaxReturn";
	}
	// ++++++++++++++++++++++++++
	
	
	public String viewCertificate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		System.out.println("FROM viewCertificate()");
		ControllerUtil.setPageName(request, "Sample.Employee.Show");
		return "show"; // Forward name

	}
	
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String user = sesInfo.getUserInfo().getUser_id();

		ArrayList ret = (ArrayList) objLocalRemote.show(user);

		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request, ret);
			ControllerUtil.setShowPageGridData(request,null,ret,EmployeeEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Sample.Employee.Show");
		return "show"; // Forward name

	}

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Sample.Employee..Add");
		return "add"; // Forward name

	}

	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.setPageName(request, "Sample.Employee.Report");
		return "emp_report"; // Forward name

	}
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((EmployeeAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			
			// Either show page message
			ControllerUtil.setPageSuccessMessage(request,
					"Employee Added Successfully");
			
			// or show popup message
			ArrayList al = new ArrayList();
			al.add("Employee Added Successfully");
			al.add("Emp Id= "+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {
			// Either show page message
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			
			// or show popup message
			ArrayList al = new ArrayList();
			al.add("Cannot Add Employee Added");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}

		showForAdd(request, response);

		((EmployeeAction) actn).setBean(null);
		return "add"; // Forward name

	}

	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() };

		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		if (ret != null)
			//ControllerUtil.setShowPageGridData(request, ret);
			ControllerUtil.setShowPageGridData(request,null,ret,EmployeeEBean.class.getName());
		return "add"; // Forward name

	}

	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();

		return editEmployee(request, response, actn, pkValArry[0]);

	}

	private String editEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn, String empid)
			throws Exception {

		EmployeeEBean ret = (EmployeeEBean) objLocalRemote.getByPK(empid);
	
		if (actn != null) {
			((EmployeeAction) actn).setBean(ret);
		}

		if (ret.getBiodata() != null) {
			ControllerUtil.setFileToDownload(ret.getBiodata(),
					ret.getBiodata_server_path(), ret.getEmp_id(), request);
		}
		if (ret.getBrit_cert() != null) {
			ControllerUtil.setFileToDownload(ret.getBrit_cert(),
					ret.getBrit_cert_file(), ret.getEmp_id(), request);
		}

		

	
	// *************************************************************
	// Approach 1
		
	// In case of One To Many mapping,that is if you fetch dependent data automatically
	// it normally returns PersistanceBag 
	// Use following method to get List from PersistentBag
		
    // ******************************************************************

		ArrayList depndntLst=(ArrayList)ControllerUtil.getArrayListFromPersistanceBag(ret.getDependents(),
				                                            EmployeeDependentEBean.class.getName());
		ret.setDependents(depndntLst);
	    if (depndntLst != null && depndntLst.size() > 0) {
	    	ControllerUtil.setShowPageGridData(request,null,depndntLst,depndntLst.get(0).getClass().getName());
		}	
	    
	    ret.setSkils(ControllerUtil.getArrayListFromPersistanceBag(ret.getSkils().toArray(), 
	    														   EmpSkilEBean.class.getName()));
	    ArrayList skilLst=(ArrayList)ret.getSkils();
		if (skilLst != null && skilLst.size() > 0) {
		 ControllerUtil.setShowPageGridData(request,"empSkilList",skilLst,skilLst.get(0).getClass().getName());
		}	
		
		
		

		
		// *************************************************************
		// Approach 2
			
		// In case of One To Many mapping,that is if you fetch dependent data automatically
		// it normally returns PersistanceBag 
		// Use following method to get List from PersistentBag
			
	    // ******************************************************************
		
//		Object[] objArr = (Object[]) ret.getDependents().toArray();
//		
//        if (objArr != null && objArr.length > 0) {
//			ArrayList al = ModelUtil.prepareShowResult(objArr, objArr[0]
//					.getClass().getName());
//			ControllerUtil.setShowPageGridData(request, al);
//		}
//
//		objArr = (Object[]) ret.getSkils().toArray();
//		
//		if (objArr != null && objArr.length > 0) {
//			ArrayList al = ModelUtil.prepareShowResult(objArr, objArr[0]
//					.getClass().getName());
//			ControllerUtil.setShowPageGridData(request, al, "empSkilList");
//		}

		
		ControllerUtil.setPageName(request, "Sample.Employee.Edit");
		//  use following line if you want to open edit page in non-Editable mode.
		//  Make sure you have included footer.jsp at the bottom of your targeted page

		//	ControllerUtil.enableViewMode(request);
		
		return "edit"; // Forward name

	}

	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((EmployeeAction) actn).getBean();
		}

		EmployeeEBean oldBean = (EmployeeEBean) objLocalRemote.getByPK(bean
				.getEmp_id());

		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		bean.setDependents(oldBean.getDependents());

		Object ret = objLocalRemote.edit(bean);
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		return show(request, response, actn);

	}

	private String showDependent(HttpServletRequest request,
			HttpServletResponse response, String empID) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.showDependent(empID);
		if (ret != null) {
			//ControllerUtil.setShowPageGridData(request, ret);
			ControllerUtil.setShowPageGridData(request,null,ret,EmpDeptEBean.class.getName());
		}
		return null; // Forward name

	}

	public String addDependent(HttpServletRequest request,
			HttpServletResponse response, Object obj) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}

		EmployeeEBean tmpBean = new EmployeeEBean();

		tmpBean.setEmp_id(pkValArry[0]);
		tmpBean.setName(pkValArry[1]);
		((EmployeeAction) obj).setBean(tmpBean);

		showDependent(request, response, pkValArry[0]);
		ControllerUtil.setPageName(request, "Sample.Employee.Add Dependent");
		return "addDependent";
	}

	public String addSaveDependent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		EmployeeDependentEBean employeeDependentEBean = new EmployeeDependentEBean();
		if (actn != null) {
			bean = ((EmployeeAction) actn).getBean();
		}
		Object[] dependentsArr = null;
		if (bean != null) {
			dependentsArr = (Object[]) bean.getDependents().toArray();
		}
		employeeDependentEBean = (EmployeeDependentEBean) dependentsArr[0];

		ControllerUtil.setAuditInfo(request, employeeDependentEBean);
		employeeDependentEBean.setEmp_id(bean.getEmp_id());// to set emp id
		Object ret = objLocalRemote.addDependent(employeeDependentEBean);
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Dependent Added Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		showDependent(request, response, employeeDependentEBean.getEmp_id());
		String empid = bean.getEmp_id();
		String empName = bean.getName();
		bean = new EmployeeEBean();
		bean.setEmp_id(empid);
		bean.setName(empName);
		((EmployeeAction) actn).setBean(bean);
		return "addDependent";
	}

	public String editDependent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}
		EmployeeEBean ret = (EmployeeEBean) objLocalRemote
				.getByPK(pkValArry[0]);
		if (actn != null) {
			Object[] obArr = ret.getDependents().toArray();
			bean = ret;
			if (obArr != null && obArr.length == 1) {
				bean.setDependent((EmployeeDependentEBean) ret.getDependents()
						.get(0));
			} else {
				for (int j = 0; j < obArr.length; j++) {
					EmployeeDependentEBean tmpBean = (EmployeeDependentEBean) obArr[j];
					if (tmpBean.getEmp_dep_id().equals(pkValArry[1])) {
						bean.setDependent(tmpBean);
						break;
					}
				}
			}
			((EmployeeAction) actn).setBean(bean);
		}

		ControllerUtil.setPageName(request, "Sample.Employee.Edit Dependent");
		return "editDependent"; // Forward name

	}

	public String editSaveDependent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((EmployeeAction) actn).getBean();
		}

		EmployeeDependentEBean currEmpDepEBean = (EmployeeDependentEBean) bean
				.getDependents().get(0);

		EmployeeDependentEBean oldEmpDepEBean = (EmployeeDependentEBean) objLocalRemote
				.getDependentByPK(new String[] { bean.getEmp_id(),
						currEmpDepEBean.getEmp_dep_id() });

		currEmpDepEBean.setEmp_id(bean.getEmp_id());
		ControllerUtil.refheshAuditInfo(request, currEmpDepEBean,
				oldEmpDepEBean);

		Object ret = objLocalRemote.editDependent(currEmpDepEBean);

		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Dependent Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		return editEmployee(request, response, actn, bean.getEmp_id());

	}

	private String showSkil(HttpServletRequest request,
			HttpServletResponse response, String empID) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.showSkil(empID);
		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request, ret,
//					"empSkilAdd_empSkilList");
			ControllerUtil.setShowPageGridData(request,null,ret,EmpSkilEBean.class.getName());
		}
		return null; // Forward name

	}

	public String addSkil(HttpServletRequest request,
			HttpServletResponse response, Object obj) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()){
			pkValArry[i++] = stPkValues.nextToken();
		}
		EmployeeEBean tmpBean = new EmployeeEBean();

		tmpBean.setEmp_id(pkValArry[0]);
		tmpBean.setName(pkValArry[1]);
		((EmployeeAction) obj).setBean(tmpBean);

		showSkil(request, response, pkValArry[0]);
		ControllerUtil.setPageName(request, "Sample.Employee.Add Skils");
		return "addSkil";
	}

	public String addSaveSkil(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		EmpSkilEBean empSkilEBean = new EmpSkilEBean();
		if (actn != null) {
			bean = ((EmployeeAction) actn).getBean();
		}
		Object[] qqq = null;
		if (bean != null) {
			qqq = (Object[]) bean.getSkils().toArray();
		}
		empSkilEBean = (EmpSkilEBean) qqq[0];

		ControllerUtil.setAuditInfo(request, empSkilEBean);
		empSkilEBean.setEmp_id(bean.getEmp_id());// to set emp id
		Object ret = objLocalRemote.addSkil(empSkilEBean);
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Skil Added Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		showSkil(request, response, empSkilEBean.getEmp_id());
		String empid = bean.getEmp_id();
		String empName = bean.getName();
		bean = new EmployeeEBean();
		bean.setEmp_id(empid);
		bean.setName(empName);
		((EmployeeAction) actn).setBean(bean);
		return "addSkil";
	}

	public String editSkil(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}

		EmployeeEBean ret = (EmployeeEBean) objLocalRemote
				.getByPK(pkValArry[0]);
		if (actn != null) {
			Object[] obArr = ret.getSkils().toArray();
			bean = ret;
			if (obArr != null && obArr.length == 1) {
				bean.setSkil((EmpSkilEBean) ret.getSkils().get(0));
			} else {
				for (int j = 0; j < obArr.length; j++) {
					EmpSkilEBean tmpBean = (EmpSkilEBean) obArr[j];
					if (tmpBean.getEmp_skil_id().equals(pkValArry[1])) {
						bean.setSkil(tmpBean);
						break;
					}

				}
			}
			((EmployeeAction) actn).setBean(bean);
		}

		ControllerUtil.setPageName(request, "Sample.Employee.Edit Skil");
		return "editSkil"; // Forward name

	}

	public String deleteSkil(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}

		Object ob = (Object) pkValArry;
		Object ret = objLocalRemote.deleteSkil(ob);
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Skil Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		return editEmployee(request, response, actn, pkValArry[0]);

	}

	public String editSaveSkil(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((EmployeeAction) actn).getBean();
		}

		EmpSkilEBean currEmpSkilEBean = (EmpSkilEBean) bean.getSkils().get(0);

		EmpSkilEBean oldEmpSkilEBean = (EmpSkilEBean) objLocalRemote
				.getSkilByPK(new String[] { bean.getEmp_id(),
						currEmpSkilEBean.getEmp_skil_id() });

		currEmpSkilEBean.setEmp_id(bean.getEmp_id());
		ControllerUtil.refheshAuditInfo(request, currEmpSkilEBean,
				oldEmpSkilEBean);

		Object ret = objLocalRemote.editSkil(currEmpSkilEBean);

		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Skil Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		return editEmployee(request, response, actn, bean.getEmp_id());

	}

	public String populateDropDown() {

		genderList = new ArrayList<CntCombo>();

		genderList.add(new CntCombo("M", "Male"));
		genderList.add(new CntCombo("F", "Female"));

		relationList = new ArrayList<CntCombo>();

		relationList.add(new CntCombo("FAT", "Father"));
		relationList.add(new CntCombo("MOT", "Mother"));
		relationList.add(new CntCombo("BRO", "Brother"));
		relationList.add(new CntCombo("SIS", "Sister"));
		relationList.add(new CntCombo("DTR", "Daughter"));
		relationList.add(new CntCombo("SON", "Son"));
		relationList.add(new CntCombo("WIF", "Wife"));

		return null;
	}

	public String lookupDept(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		// this paramLists contains the comma seperated paramLists value

		ArrayList ret = (ArrayList) objLocalRemote.getDeptList(null);
		if (ret != null)
			try {
				//ControllerUtil.setLookupResult(request, response, ret);
				ControllerUtil.setLookupResult(request, response, ret,EmpDeptEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	public EmployeeEBean getBean() {
		return bean;
	}

	public void setBean(EmployeeEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getGenderList() {
		return genderList;
	}

	public void setGenderList(ArrayList<CntCombo> genderList) {
		this.genderList = genderList;
	}

	public ArrayList<CntCombo> getRelationList() {
		return relationList;
	}

	public void setRelationList(ArrayList<CntCombo> relationList) {
		this.relationList = relationList;
	}


}
