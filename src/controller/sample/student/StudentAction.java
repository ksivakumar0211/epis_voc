package controller.sample.student;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.employee.EmployeeDependentEBean;
import model.student.ClassEBean;
import model.student.IStudentSBeanGeneric;
import model.student.StudentEBean;
import model.student.SubjectEBean;
import model.util.ModelUtil;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class StudentAction extends CommonActionHandler{

	private static final long serialVersionUID = 2191344865294699997L;
	IStudentSBeanGeneric objLocalRemote = null;

	private StudentEBean bean;
	
	public StudentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	private IStudentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("StudentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IStudentSBeanGeneric) obj;
	}
	private void populateDropDown() {
		
	}

	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		return null;
	}

	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		return null;
	}
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String user = sesInfo.getUserInfo().getUser_id();
//
//		ArrayList ret = (ArrayList) objLocalRemote.show(user);
//
//		if (ret != null) {
//			//ControllerUtil.setShowPageGridData(request, ret);
//			ControllerUtil.setShowPageGridData(request,null,ret,StudentEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Sample.Student.Show");
		return "show"; // Forward name

	}
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		String student_no= request.getParameter("student_no");
		String student_name= request.getParameter("student_name");
		String student_address= request.getParameter("student_address");
		
		String[] obArry = {
				student_no,
				student_name,
				student_address
				  };
	
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			//ControllerUtil.setShowPageGridData(request, ret);
			ControllerUtil.setShowPageGridData(request,null,ret,StudentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Sample.Student.Show");
		return "show"; // Forward name

	}

	// Add link clicked on menu
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "Sample.Student.Add");
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}

	// When finally add page is submitted
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((StudentAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		ArrayList all =ControllerUtil.multiEntryCollectAll("class_grid_id",request);// M.E. ************************
		bean.setClasses(all);// M.E. ************************

		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Student Added Successfully");
			al.add("Emp Id= "+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Add Employee Added");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, "Sample.Student.Add");
		((StudentAction) actn).setBean(null);
		return "add"; // Forward name
	}

	// When edit page opens
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		

		ControllerUtil.multiEntryClean(request);// M.E. ************************
	
		StudentEBean ret =  (StudentEBean)objLocalRemote.getByPK(pkValArry[0]);
		

		if (actn != null) {
			((StudentAction) actn).setBean(ret);
		}
		ArrayList class_list = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getClasses().toArray(), ClassEBean.class.getName());
		for(int x=0;x<class_list.size();x++){
			ClassEBean classEBean = (ClassEBean)class_list.get(x);
			ArrayList subjectList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(classEBean.getSubjects().toArray(), SubjectEBean.class.getName());
			classEBean.setSubjects(subjectList);
		}
		
		ret.setClasses(null);
		if (ret != null) {
//			ArrayList al =ModelUtil.prepareShowResult(class_list,ClassEBean.class.getName());
//			ControllerUtil.setShowPageGridData(request, al,"class_grid_id");
			
			ControllerUtil.setShowPageGridData(request,"class_grid_id",class_list,ClassEBean.class.getName());			
			
		}
		ControllerUtil.multiEntryArrangeAll("class_grid_id", request, class_list,actn);// M.E. ************************
		ControllerUtil.setPageName(request, "Sample.Student.Edit");
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}


	
	// When finally edit page is submitted
	public String editSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ArrayList all =ControllerUtil.multiEntryCollectAll("class_grid_id",request);// M.E. ************************

		
		if (actn != null) {
			bean = ((StudentAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		bean.setClasses(all);
		
		Object ret = objLocalRemote.editSave(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Employee Modified Successfully");
			al.add("Emp Id= "+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			ArrayList al = new ArrayList();
			al.add("Cannot Edit Employee Added");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
     	ControllerUtil.multiEntryClean(request);// M.E. ************************
		ArrayList class_list = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(bean.getClasses().toArray(), ClassEBean.class.getName());
		
//		ArrayList al =ModelUtil.prepareShowResult(class_list,ClassEBean.class.getName());
//		ControllerUtil.setShowPageGridData(request, al,"class_grid_id");
		
		ControllerUtil.setShowPageGridData(request,"class_grid_id",class_list,ClassEBean.class.getName());

		
		ControllerUtil.multiEntryArrangeAll("class_grid_id", request, bean.getClasses(),actn);// M.E. ************************
		ControllerUtil.setPageName(request, "Sample.Student.Edit");
		return "edit"; // Forward name
	}
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.delete(pkValArry);
		}
		
		if (((String[])ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Student Deleted Successfully");
			//al.add("Emp Id= "+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Student");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		return show(request,response,actn);
	}
	
	// ******************************************************************************************************
	// ------------------------------------- FOR DETAIL ENTRY - START ---------------------------------------
	// ******************************************************************************************************
	
	private ClassEBean selectedDetailClassBean;// M.E. ************************
	
	// OK button clicked on Add Page
	public String okClickForDependentOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "Sample.Student.Add");
		String ret = okClickForDependent(request,response,actn);
		return ret;
		
	}
	// OK button clicked on Edit Page
	public String okClickForDependentOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Sample.Student.Edit");
		String ret = okClickForDependent(request,response,actn);
		return ret;
		
	}
	
	private String okClickForDependent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		StudentEBean seb = ((StudentAction) actn).getBean();
		
		selectedDetailClassBean = ((StudentAction) actn).getSelectedDetailClassBean();
		ControllerUtil.multiEntryAddEdit(actn,selectedDetailClassBean,"class_grid_id",request,
				ClassEBean.class.getName(),"subjects",null,null);// M.E.
		
		((StudentAction) actn).setSelectedDetailClassBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	// When data selected from grid  on page
	public String onGridClickForDependent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((StudentAction)actn).getSelectedDetailClassBean(), "class_grid_id", "bean", "selectedDetailClassBean", request);//AB:ME
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}

	// When DELETE icon clicked from grid on page
	public String onGridDeleteClickForDependent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ClassEBean.class, "class_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.delete(pkValArry);
		}
		if(ret==null){
			ArrayList al = new ArrayList();
			al.add("Class Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Class Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Class");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}

	// When MLOV Opens OR Data selected from MLOV
	public String onMultiLookupClickForDependent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			
	  boolean openLookup = ControllerUtil.adjustMultiEntryForLookupClick("lookup_dep", new String[]{"name","gender"}, EmployeeDependentEBean.class, actn, "class_grid_id", request);
	  if(openLookup){
		  ArrayList ret = (ArrayList) objLocalRemote.getDeptList(null);
		 // ControllerUtil.setLookupResult(request, response, ret);
		  return "mlookup";
	  }
	  else{
		 // return ControllerUtil.getForward(request); // M.E.
		  return ControllerUtil.multiEntryGetForward(request);
	  }
	}
	
	
	// ******************************************************************************************************
	// ------------------------------------- FOR DETAIL ENTRY - END -----------------------------------------
	// ******************************************************************************************************
	
	// ******************************************************************************************************
	// ------------------------------------- FOR DETAIL OF DETAIL ENTRY - START -----------------------------------------
	// ******************************************************************************************************
	// NOTE: for DofD you need separate action "for example StudentDofDAction" 
	//       and in that action you need all methods that is mentioned in
	//       inside this class inside "FOR DETAIL ENTRY - START" and "FOR DETAIL ENTRY - END"
	//       and also 2 methods named openDofD() and closeDofD(); 
	
	
	
	// Parent settings after coming from child link: 
	// This method name should be same as the method name which is called when done button clicked on DofD page   
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		Object ob=ControllerUtil.multiEntryGatherDofD("class_grid_id",request);
		
		Object[] obArr=(Object[])ob;
		ArrayList classList=(ArrayList)obArr[1];
		StudentEBean  studentEBean = ((StudentAction)obArr[0]).getBean();
		studentEBean.setClasses(classList);
		
		((StudentAction)actn).setBean(studentEBean);
		
		
		
		ControllerUtil.multiEntryArrangeAll("class_grid_id", request, classList,actn);
		
//		ArrayList al =ModelUtil.prepareShowResult(classList,ClassEBean.class.getName());
//		ControllerUtil.setShowPageGridData(request, al,"class_grid_id");
		
		ControllerUtil.setShowPageGridData(request,"class_grid_id",classList,ClassEBean.class.getName());
		
		
		String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
		if(forwdName!=null && forwdName.equals("add"))
			ControllerUtil.setPageName(request, "Sample.Student.Add");
		else if(forwdName!=null && forwdName.equals("edit"))
			ControllerUtil.setPageName(request, "Sample.Student.Edit");
		return forwdName;//M.E.

	}
	
	// ******************************************************************************************************
	// ------------------------------------- FOR DETAIL OF DETAIL ENTRY - END -----------------------------------------
	// ******************************************************************************************************

	
	
	public StudentEBean getBean() {
		return bean;
	}

	public void setBean(StudentEBean bean) {
		this.bean = bean;
	}

	public ClassEBean getSelectedDetailClassBean() {
		return selectedDetailClassBean;
	}

	public void setSelectedDetailClassBean(ClassEBean selectedDetailClassBean) {
		this.selectedDetailClassBean = selectedDetailClassBean;
	}

	

}
