package model.employee;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class EmployeeSBean
 */
@Stateless
//@TransactionManagement(TransactionManagementType.BEAN) // For transaction Management  
public class EmployeeSBean implements EmployeeSBeanRemote, EmployeeSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	// For transaction Management  
   // @Resource
   // private UserTransaction userTransaction;
    

	public EmployeeSBean() {
	}

	public String getMessage() {
		return "zzz";
	}

	public Object add(Object obj) {

		EmployeeEBean emp = (EmployeeEBean) obj;
		try {
			String s = ModelUtil.getTablePK("EMP_ID");
			emp.setEmp_id(s);

			if (emp.getBiodataFileName() != null) {
				try {
					ModelUtil.storeUploadedFile(emp.getBiodataFileName(),
							emp.getBiodata(), s,"proj.server.fileupload.dir","#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				emp.setBiodata_server_path(emp.getBiodataFileName());
			}
			if (emp.getBrit_certFileName() != null) {
				try {

					ModelUtil.storeUploadedFile(emp.getBrit_certFileName(),
							emp.getBrit_cert(), s,"proj.server.fileupload.dir","#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				emp.setBrit_cert_file(emp.getBrit_certFileName());
			}
//			emp.setDept_no("qqq1234");
//			EmpDeptEBean ed = new EmpDeptEBean();
//			ed.setDept_no("qqq_dept_no");
//			ed.setDept_name("qqq_dept_name");
//			ed.setCreated_by("Test");
//			ed.setCreated_on(new Date());
//			emp.setEmpDepartment(ed);
			em.persist(emp);
			em.flush();

			return new String[] { "success", s};
     } catch (Exception e) {
		e.printStackTrace();
		return new String[] { "err", e.getMessage() };
     }
     
     // TRANSACTION EXAMPLE: Start
     // This is only applicable for those sessionbean for which 
     // @TransactionManagement(TransactionManagementType.BEAN) is set.
     
     // 1) write  @TransactionManagement(TransactionManagementType.BEAN)in class lavel
     // 2) create @Resource private UserTransaction userTransaction; autside any method scope
     // 3) follow the following code where transaction management is required 
     // 4) PLEASE NOTE: you have to use EntityManager inside a transaction even if 
           // transaction management is not required 
           // example: userTransaction.begin();em.persist(emp);em.flush();userTransaction.commit();
         
     
     
     // Transaction Management Example
     //-------------------------------
     /*
		userTransaction.begin();
		String s = "";
		try{
			for(int k=0;k<5;k++){
		      if(k==3)
				  System.out.println(5/0);
			    EmployeeEBean newBean = new EmployeeEBean();
				
				s = ModelUtil.getTablePK("EMP_ID");
				newBean.setEmp_id(s);
				newBean.setCreated_by(emp.getCreated_by());
				newBean.setCreated_on(emp.getCreated_on());
				em.persist(newBean);
			}
			userTransaction.commit();
	    }catch(Exception e){
	    	userTransaction.rollback();
	    	return null;
		}*/
	 // TRANSACTION EXAMPLE: End

}

	@Override
	public Object edit(Object obj) {
		EmployeeEBean emp = (EmployeeEBean) obj;
		try {

			// FOR File Upload only
			if (emp.getBiodata() != null) {
				try {
					if (emp.getBiodata_server_path() != null) {
						ModelUtil.removeUploadedFile(
								emp.getBiodata_server_path(), emp.getEmp_id(),"proj.server.fileupload.dir","#");
					}
					ModelUtil.storeUploadedFile(emp.getBiodataFileName(),
							emp.getBiodata(), emp.getEmp_id(),"proj.server.fileupload.dir","#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				emp.setBiodata_server_path(emp.getBiodataFileName());
			}

			// FOR File Upload only
			if (emp.getBrit_cert() != null) {
				try {
					if (emp.getBrit_cert_file() != null) {
						ModelUtil.removeUploadedFile(emp.getBrit_cert_file(),
								emp.getEmp_id(),"proj.server.fileupload.dir","#");
					}

					ModelUtil.storeUploadedFile(emp.getBrit_certFileName(),
							emp.getBrit_cert(), emp.getEmp_id(),"proj.server.fileupload.dir","#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				emp.setBrit_cert_file(emp.getBrit_certFileName());
			}

			em.merge(emp);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;
	}

	@Override
	public Object delete(Object obj) {
		return null;
	}

	@Override
	public Object show(Object obj) {

		String user = (String) obj;

		Query query = em
				.createQuery("SELECT e FROM EmployeeEBean e where e.created_by=?1 "
						+ "ORDER BY e.created_on DESC");
		query.setParameter(1, user);
		ArrayList<Object> xxx = (ArrayList<Object>) query.getResultList();

		
		

//		ArrayList<Hashtable<String, String>> yyy = ModelUtil.prepareShowResult(
//				xxx, EmployeeEBean.class.getName());
//		return yyy;
		return xxx;
	}

	@Override
	public Object getByPK(Object obj) {

		EmployeeEBean employeeEBean = new EmployeeEBean();
		employeeEBean = em.find(EmployeeEBean.class, (String) obj);
		
		ModelUtil.loadData(employeeEBean.getDependents());
		ModelUtil.loadData(employeeEBean.getSkils());
		
		// FOR File upload only
		String uploadedFileName = employeeEBean.getBiodata_server_path();// only
																			// file
																			// name,not
																			// including
																			// path
		String empId = employeeEBean.getEmp_id();

		if (uploadedFileName != null) {
			try {
				employeeEBean.setBiodata(ModelUtil.getUploadFile(
						uploadedFileName, empId,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		// FOR File upload only
		uploadedFileName = employeeEBean.getBrit_cert_file();// only file
																// name,not
																// including
																// path
		empId = employeeEBean.getEmp_id();

		if (uploadedFileName != null) {
			try {
				employeeEBean.setBrit_cert(ModelUtil.getUploadFile(
						uploadedFileName, empId,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		
		
		
// You can also manualy read data using following technique	
		
//		Query query2 = em
//				.createQuery("SELECT ed FROM EmployeeDependentEBean ed where emp_id=?1");
//		query2.setParameter(1, employeeEBean.getEmp_id());
//		ArrayList<EmployeeDependentEBean> www = (ArrayList<EmployeeDependentEBean>) query2
//				.getResultList();
//		employeeEBean.setDependents(www);
//
//		Query query = em
//				.createQuery("SELECT s FROM EmpSkilEBean s where emp_id=?1");
//		query.setParameter(1, employeeEBean.getEmp_id());
//		ArrayList<EmpSkilEBean> xxx = (ArrayList<EmpSkilEBean>) query
//				.getResultList();
//		employeeEBean.setSkils(xxx);
		
		return employeeEBean;

	}

	@Override
	public Object getDependentByPK(Object obj) {
		String[] arr = (String[]) obj;
		EmployeeDependentEBean empDepEBean = new EmployeeDependentEBean();
		empDepEBean = em.find(EmployeeDependentEBean.class, new EmpDependentPK(
				arr[0], arr[1]));
		return empDepEBean;

	}

	public Object getSkilByPK(Object obj) {
		String[] arr = (String[]) obj;
		EmpSkilEBean empSkilEBean = new EmpSkilEBean();
		empSkilEBean = em.find(EmpSkilEBean.class,
				new EmpSkilPK(arr[0], arr[1]));
		return empSkilEBean;

	}

	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery("SELECT e FROM EmployeeEBean e where e.created_by=?1 and e.created_on >=?2 "
						+ "ORDER BY e.created_on DESC");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

//		ArrayList<Hashtable<String, String>> showResultList = ModelUtil
//				.prepareShowResult(resultList, EmployeeEBean.class.getName());
//		return showResultList;
		return resultList;
	}

	@Override
	public Object getDeptList(Object obj) {
		EmpDeptEBean empDeptEBean = new EmpDeptEBean();
		Query query = em
				.createQuery("SELECT ed FROM EmpDeptEBean ed where ed.del_flag=?1 "
						+ "ORDER BY ed.dept_name");
		query.setParameter(1, "N");

		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

//		ArrayList<Hashtable<String, String>> showResultList = ModelUtil
//				.prepareShowResult(resultList, EmpDeptEBean.class.getName());
//		return showResultList;
		return resultList;
	}

	@Override
	public Object addDependent(Object obj) {
		EmployeeDependentEBean empDepndnt = (EmployeeDependentEBean) obj;
		try {
			String s = ModelUtil.getTablePK("EMP_DEPT_ID");
			empDepndnt.setEmp_dep_id(s); // to set auto generated pk for
											// emp_dept_id
			em.persist(empDepndnt);
			em.flush();

			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}

	}

	public Object addSkil(Object obj) {
		EmpSkilEBean empSkil = (EmpSkilEBean) obj;
		try {
			String s = ModelUtil.getTablePK("EMP_SKIL_ID");
			empSkil.setEmp_skil_id(s); // to set auto generated pk for
										// emp_dept_id
			em.persist(empSkil);
			em.flush();

			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}

	}

	public Object editSkil(Object obj) {

		try {
			em.merge((EmpSkilEBean) obj);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;
	}

	@Override
	public Object editDependent(Object obj) {

		try {
			em.merge((EmployeeDependentEBean) obj);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;
	}

	public Object showDependent(Object obj) {

		String empID = (String) obj;
		Query query = em
				.createQuery("SELECT ed FROM EmployeeDependentEBean ed where ed.emp_id=?1 "
						+ "ORDER BY ed.name");
		query.setParameter(1, empID);

		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

//		ArrayList<Hashtable<String, String>> showResultList = ModelUtil
//				.prepareShowResult(resultList,
//						EmployeeDependentEBean.class.getName());
//		return showResultList;
		return resultList;

	}

	public Object showSkil(Object obj) {

		String empID = (String) obj;
		Query query = em
				.createQuery("SELECT s FROM EmpSkilEBean s where s.emp_id=?1 "
						+ "ORDER BY s.skil");
		query.setParameter(1, empID);

		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

//		ArrayList<Hashtable<String, String>> showResultList = ModelUtil
//				.prepareShowResult(resultList, EmpSkilEBean.class.getName());
//		return showResultList;
		return resultList;

	}

	@Override
	public Object deleteSkil(Object obj) {

		String[] arr = (String[]) obj;
		EmpSkilEBean empSkilEBean = new EmpSkilEBean();
		try {
			empSkilEBean = em.find(EmpSkilEBean.class, new EmpSkilPK(arr[0],
					arr[1]));
			em.remove(empSkilEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;

	}

}
