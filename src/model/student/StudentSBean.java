package model.student;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class StudentSBean
 */
@Stateless
public class StudentSBean implements StudentSBeanRemote, StudentSBeanLocal {
	
	
	@PersistenceContext
	EntityManager em;

    public StudentSBean() {
    }


	public Object showForAdd(Object obj) {
		return null;
	}

	public Object getDeptList(Object obj) {
//		EmpDeptEBean empDeptEBean = new EmpDeptEBean();
//		Query query = em
//				.createQuery("SELECT ed FROM EmployeeDependentPoolEBean ed ");
//
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		ArrayList<Hashtable<String, String>> showResultList = ModelUtil
//				.prepareShowResult(resultList, EmployeeDependentPoolEBean.class.getName());
//		return showResultList;
		return null;
	}

	

	public Object add(Object obj) {
		
		StudentEBean student = (StudentEBean) obj;
		

		
		try{
			String s = ModelUtil.getTablePK("STD_ID");
			student.setStudent_no(s);

			if(student.getClasses()!=null){
				ArrayList al = (ArrayList)student.getClasses();
				for(int x = 0;al !=null && x<al.size();x++){
					ClassEBean classes = (ClassEBean)al.get(x);
					String ss = ModelUtil.getTablePK("STD_CLASS_ID");
					classes.setStudent_id(s);
					classes.setClass_id(ss);
					
					
					ArrayList al2 = (ArrayList)classes.getSubjects();
					for(int y = 0;al2 !=null && y<al2.size();y++){
						SubjectEBean subjectEBean = (SubjectEBean)al2.get(y);
						String vv = ModelUtil.getTablePK("STD_SUB_ID");
						
						subjectEBean.setSubject_id(vv);
						subjectEBean.setStudent_no(s);
						subjectEBean.setClass_no(ss);
						
					}
					
				}
			}
			em.persist(student);
			em.flush();

			return new String[] { "success", s};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	public Object show(Object obj) {
		String user = (String) obj;

		Query query = em
				.createQuery("SELECT e FROM StudentEBean e order by e.student_no desc");
		ArrayList<Object> xxx = (ArrayList<Object>) query.getResultList();
		

//		ArrayList<Hashtable<String, String>> yyy = ModelUtil.prepareShowResult(
//				xxx, StudentEBean.class.getName());
		return xxx;
	}

	public Object getByPK(Object obj) {
		
	    StudentEBean studentEBean= em.find(StudentEBean.class, (String) obj);
		
		ModelUtil.loadData(studentEBean.getClasses());
		
		for(int x=0;studentEBean.getClasses() !=null && x<studentEBean.getClasses().size();x++){
			ModelUtil.loadData(((ClassEBean)studentEBean.getClasses().get(x)).getSubjects());	
		}
		return studentEBean;

	}
	
	public Object editSave(Object obj) {
		StudentEBean student = (StudentEBean) obj;
		
		try{
			
			String s = student.getStudent_no();
			
			ArrayList al = (ArrayList)student.getClasses();
			for(int x = 0;al !=null && x<al.size();x++){
				
				ClassEBean classEBean = (ClassEBean)al.get(x);
				if(classEBean.getClass_id()==null || classEBean.getClass_id().equals("")){
					String ss = ModelUtil.getTablePK("STD_CLASS_ID");
					classEBean.setStudent_id(s);
					classEBean.setClass_id(ss);
					
					
					if(classEBean.getSubjects()!=null){
						ArrayList al2 = (ArrayList)classEBean.getSubjects();
						for(int y = 0;al2 !=null && y<al2.size();y++){
							SubjectEBean subjectEBean = (SubjectEBean)al2.get(y);
							
							String vv = ModelUtil.getTablePK("STD_SUB_ID");
							
							subjectEBean.setSubject_id(vv);
							subjectEBean.setStudent_no(s);
							subjectEBean.setClass_no(ss);
							
						}
					}
					
					
					
				}else{
					ArrayList al2 = (ArrayList)classEBean.getSubjects();
					for(int y = 0;al2 !=null && y<al2.size();y++){
						SubjectEBean subjectEBean = (SubjectEBean)al2.get(y);
							
						if(subjectEBean.getSubject_id()==null || subjectEBean.getSubject_id().equals("")){	
							String vv = ModelUtil.getTablePK("STD_SUB_ID");
							
							subjectEBean.setSubject_id(vv);
							subjectEBean.setStudent_no(s);
							subjectEBean.setClass_no(classEBean.getClass_id());
						}
							
					}
				}
				
			}
			em.merge(student);
			em.flush();

			return new String[] { "success", s};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	public Object edit(Object obj) {
		
		StudentEBean studentEBean= em.find(StudentEBean.class, (String) obj);
		
		ModelUtil.loadData(studentEBean.getClasses());
		ModelUtil.loadData(studentEBean.getClasses());
		
		for(int x=0;studentEBean.getClasses() !=null && x<studentEBean.getClasses().size();x++){
			ModelUtil.loadData(((ClassEBean)studentEBean.getClasses().get(x)).getSubjects());	
		}
		return studentEBean;
	}

	public Object delete(Object obj) {

		try {
			if(((String[])obj).length==1){
				StudentEBean studentEBean = em.find(StudentEBean.class, ((String[])obj)[0]);
				if(studentEBean!=null)
				  em.remove(studentEBean);
			}else if(((String[])obj).length==2){
  				ClassEBean classEBean = em.find(ClassEBean.class,new ClassPK(
  						                        ((String[])obj)[0],((String[])obj)[1])
	                                            );
  				if(classEBean!=null)
  					em.remove(classEBean);
			}
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}

	}


	@Override
	public Object deleteSubject(Object obj) {
		try {
			// PK STD_ID,CLASS_ID,SUB_ID
			SubjectEBean classEBean = em.find(SubjectEBean.class,new SubjectPK(
					                           ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2])
            			                                   );
			if(classEBean!=null)
			  em.remove(classEBean);
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}


	@Override
	public Object filteredShow(Object obj) {
		
		String[] ob = (String[])obj;
		
		String studentNo = (String)ob[0];
		String studentName = (String)ob[1];
		String studentAddress = (String)ob[2];

		studentNo += "%";
		studentName += "%";
		studentAddress += "%";

		Query query = em
				.createQuery("SELECT e FROM StudentEBean e "
						+ " WHERE e.student_no LIKE ?1 "
						+ " AND e.student_name LIKE ?2 "
						+ " AND e.student_address LIKE ?3 "
						+ " order by e.student_no desc");
		
		query.setParameter(1, studentNo);
		query.setParameter(2, studentName);
		query.setParameter(3, studentAddress);
		
		ArrayList<Object> xxx = (ArrayList<Object>) query.getResultList();
		
		return xxx;
	}



	

/*
 * 	// for testing 
		EmployeeEBean employeeEBeanx = new EmployeeEBean();
		employeeEBeanx.setEmp_id("A1");
		employeeEBeanx.setName("Anjan Name");
		employeeEBeanx.setCreated_by("Anjan user");
		employeeEBeanx.setCreated_on(new Date());
		
		
		// E1D1
		ArrayList alDep = new ArrayList();
		
		if(true){
			EmployeeDependentEBean  employeeDependentEBeanx = new EmployeeDependentEBean();
			employeeDependentEBeanx.setEmp_id("A1");
			employeeDependentEBeanx.setEmp_dep_id("A1D1");
			employeeDependentEBeanx.setName("Anjan Dep Name");
			employeeDependentEBeanx.setCreated_by("Anjan user");
			employeeDependentEBeanx.setCreated_on(new Date());
			
			ArrayList alDepFrnd = new ArrayList();
					
				StudentFriendEBean studentFriendEBeanx= new StudentFriendEBean();
				studentFriendEBeanx.setEmp_id("A1");
				studentFriendEBeanx.setEmp_dep_id("A1D1");
				studentFriendEBeanx.setFrnd_id("A1D1F1");
				studentFriendEBeanx.setFrnd_name("Anjan Dep1 Frnd1");
				
				StudentFriendEBean studentFriendEBeany= new StudentFriendEBean();
				studentFriendEBeany.setEmp_id("A1");
				studentFriendEBeany.setEmp_dep_id("A1D1");
				studentFriendEBeany.setFrnd_id("A1D1F2");
				studentFriendEBeany.setFrnd_name("Anjan Dep1 Frnd2");
			
			alDepFrnd.add(studentFriendEBeanx);
			alDepFrnd.add(studentFriendEBeany);
			employeeDependentEBeanx.setFriend(alDepFrnd);
			
			
			ArrayList alDepHob = new ArrayList();
			
			StudentHobbyEBean studentHobbyEBeanx=new StudentHobbyEBean();
			studentHobbyEBeanx.setEmp_id("A1");
			studentHobbyEBeanx.setEmp_dep_id("A1D1");
			studentHobbyEBeanx.setHobby_id("A1D1H1");
			studentHobbyEBeanx.setHobby_name("A Ftbl");
			
			
			StudentHobbyEBean studentHobbyEBeany=new StudentHobbyEBean();
			studentHobbyEBeany.setEmp_id("A1");
			studentHobbyEBeany.setEmp_dep_id("A1D1");
			studentHobbyEBeany.setHobby_id("A1D1H2");
			studentHobbyEBeany.setHobby_name("A Crcket");
			
			alDepHob.add(studentHobbyEBeanx);
			alDepHob.add(studentHobbyEBeany);
			
			employeeDependentEBeanx.setHobby(alDepHob);
			employeeDependentEBeanx.setFriend(alDepFrnd);
			employeeDependentEBeanx.setHobby(alDepHob);
			alDep.add(employeeDependentEBeanx);
		}
		if(true){
			EmployeeDependentEBean  employeeDependentEBeanx = new EmployeeDependentEBean();
			employeeDependentEBeanx.setEmp_id("A1");
			employeeDependentEBeanx.setEmp_dep_id("A1D2");
			employeeDependentEBeanx.setName("Anjan Dep Name2");
			employeeDependentEBeanx.setCreated_by("Anjan user");
			employeeDependentEBeanx.setCreated_on(new Date());
			
			ArrayList alDepFrnd = new ArrayList();
					
				StudentFriendEBean studentFriendEBeanx= new StudentFriendEBean();
				studentFriendEBeanx.setEmp_id("A1");
				studentFriendEBeanx.setEmp_dep_id("A1D2");
				studentFriendEBeanx.setFrnd_id("A1D2F1");
				studentFriendEBeanx.setFrnd_name("Anjan Dep2 Frnd1");
				
				StudentFriendEBean studentFriendEBeany= new StudentFriendEBean();
				studentFriendEBeany.setEmp_id("A1");
				studentFriendEBeany.setEmp_dep_id("A1D2");
				studentFriendEBeany.setFrnd_id("A1D2F2");
				studentFriendEBeany.setFrnd_name("Anjan Dep2 Frnd2");
			
			alDepFrnd.add(studentFriendEBeanx);
			alDepFrnd.add(studentFriendEBeany);
			employeeDependentEBeanx.setFriend(alDepFrnd);
			
			
			ArrayList alDepHob = new ArrayList();
			
			StudentHobbyEBean studentHobbyEBeanx=new StudentHobbyEBean();
			studentHobbyEBeanx.setEmp_id("A1");
			studentHobbyEBeanx.setEmp_dep_id("A1D2");
			studentHobbyEBeanx.setHobby_id("A1D2H1");
			studentHobbyEBeanx.setHobby_name("A Ftbl");
			
			
			StudentHobbyEBean studentHobbyEBeany=new StudentHobbyEBean();
			studentHobbyEBeany.setEmp_id("A1");
			studentHobbyEBeany.setEmp_dep_id("A1D2");
			studentHobbyEBeany.setHobby_id("A1D2H2");
			studentHobbyEBeany.setHobby_name("A Crcket");
			
			alDepHob.add(studentHobbyEBeanx);
			alDepHob.add(studentHobbyEBeany);
			
			employeeDependentEBeanx.setHobby(alDepHob);
			employeeDependentEBeanx.setFriend(alDepFrnd);
			employeeDependentEBeanx.setHobby(alDepHob);
			alDep.add(employeeDependentEBeanx);
		}
		employeeEBeanx.setDependents(alDep);
		//em.persist(employeeEBeanx);
		//em.flush();
		//  for testing end
 * */


}
