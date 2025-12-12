package controller.sample.student;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.student.ClassEBean;
import model.student.IStudentSBeanGeneric;
import model.student.SubjectEBean;
import model.util.ModelUtil;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class StudentDofDSubjectAction extends CommonActionHandler {

	private static final long serialVersionUID = 2191344865294699997L;
	IStudentSBeanGeneric objLocalRemote = null;

	private ClassEBean bean;
	private SubjectEBean selectedDetailSubjectBean;

	public StudentDofDSubjectAction() {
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

	public String openDofD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		bean = (ClassEBean) ControllerUtil.multiEntryOpenDofD(request,
				ClassEBean.class.getName(), bean, actn, "class_grid_id",
				"subject_grid_id");

		((StudentDofDSubjectAction) actn).setBean(bean);
		ControllerUtil.setPageName(request, "Sample.Student.Subject");

		if (bean.getSubjects() != null) {
//			ArrayList a = ModelUtil.prepareShowResult(bean.getSubjects()
//					.toArray(), SubjectEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"subject_grid_id",bean.getSubjects()
					.toArray(),SubjectEBean.class.getName());
			
			ArrayList sub_list = (ArrayList) ModelUtil
					.getArrayListFromPersistanceBag(bean.getSubjects()
							.toArray(), SubjectEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("subject_grid_id", request,
					sub_list, actn);// M.E. ************************

		}

		return "edit";

	}
	// OK button clicked on page
	public String okClickForSubject(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		selectedDetailSubjectBean = ((StudentDofDSubjectAction) actn)
				.getSelectedDetailSubjectBean();
		
		ControllerUtil.multiEntryAddEdit(actn, selectedDetailSubjectBean,
				"subject_grid_id", request,null,null,null,null);// M.E.
		((StudentDofDSubjectAction) actn).setSelectedDetailSubjectBean(null);
		ControllerUtil.setActiveTag(request, "1");

		ControllerUtil.setPageName(request, "Sample.Student.Subject");
		return "edit";
	}

	// Done Button Clicked
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryCloseDofD("class_grid_id", "subject_grid_id",
				ClassEBean.class.getName(), SubjectEBean.class.getName(),
				"subjects", request);
		return "parent";
	}

	// When data selected from grid on page
	public String onRowClickForSubject(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((StudentDofDSubjectAction) actn)
				.getSelectedDetailSubjectBean(), "subject_grid_id", "bean",
				"selectedDetailSubjectBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		return "edit";// AB:ME
	}

	// When DELETE icon clicked from grid on page
	public String onGridDeleteClickForSubject(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, SubjectEBean.class,
				"subject_grid_id", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			ret = objLocalRemote.deleteSubject(pkValArry);
		}
		if (ret == null) {
			ArrayList al = new ArrayList();
			al.add("Subject Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Subject Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {

			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Subject");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);

		}

		ControllerUtil.setActiveTag(request, "1");
		return "edit";
	}

	public ClassEBean getBean() {
		return bean;
	}

	public void setBean(ClassEBean bean) {
		this.bean = bean;
	}

	public SubjectEBean getSelectedDetailSubjectBean() {
		return selectedDetailSubjectBean;
	}

	public void setSelectedDetailSubjectBean(
			SubjectEBean selectedDetailSubjectBean) {
		this.selectedDetailSubjectBean = selectedDetailSubjectBean;
	}

}
