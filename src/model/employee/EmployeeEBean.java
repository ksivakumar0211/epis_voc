package model.employee;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.employee.EmployeeDependentEBean;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name="TEST_EMP")   
public class EmployeeEBean implements IAuditEBean,Serializable {

	
	private static final long serialVersionUID = 1L;
	
	
	@Transient private File biodata;				//The actual file:auto populated
	@Transient private String biodataContentType; 	//The content type of the file:auto populated
	@Transient private String biodataFileName; 		//The uploaded file name:auto populated
	private String biodata_server_path;				// to be stored in the table 
	
	@Transient private File brit_cert;				//The actual file:auto populated
	@Transient private String brit_certContentType; //The content type of the file:auto populated
	@Transient private String brit_certFileName; 	//The uploaded file name:auto populated
	private String brit_cert_file;					// to be stored in the table 

    
	@Id
	String emp_id;
	String name;
	String gender;
	String dept_no;
	
	Date dob;

	

	@OneToMany(mappedBy="employee",cascade=CascadeType.ALL)
    private List<EmployeeDependentEBean> dependents;

	
	@OneToMany(mappedBy="employee",cascade=CascadeType.ALL)
    private List<EmpSkilEBean> skils;	
	

	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="dept_no",insertable=false,updatable=false)
    private EmpDeptEBean empDepartment;
	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="emp_id",insertable=false,updatable=false)
    private EmpProjEBean empProj;


	String created_by;
	String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Temporal(TemporalType.DATE)
	Date modified_on;
	

	
	// FOR NON -DB Field
	@Transient
	String gender_desc;
	@Transient
	String dept_name;
	
	
	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getGender_desc() {
		if(this.gender!=null){
			if(this.gender.equals("M"))
			  return "Male";
			else if(this.gender.equals("F"))
				return "Female";
			else
				return "Others";
		}
		
		return "...";
	}

	public void setGender_desc(String gender_desc) {
		this.gender_desc = gender_desc;
	}

	public String getDept_no() {
		return dept_no;
	}

	public void setDept_no(String dept_no) {
		this.dept_no = dept_no;
	}

	public String getDept_name() {
		if(this.empDepartment!=null)
			return this.empDepartment.getDept_name(); 
		return dept_name;
	}

	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
	}

	
	public List<EmpSkilEBean> getSkils() {
		return skils;
	}
	public void setSkils(List<EmpSkilEBean> skils) {
		this.skils = skils;
	}
	public void setSkil(EmpSkilEBean skil) {
		skils=new ArrayList<EmpSkilEBean>();
		this.skils.add(skil);
	}
	public void addSkil(EmpSkilEBean skil) {
		if(skils==null)skils=new ArrayList<EmpSkilEBean>();
		this.skils.add(skil);
	}
	
	
	public List<EmployeeDependentEBean> getDependents() {
		return dependents;
	}
	public void setDependents(List<EmployeeDependentEBean> dependents) {
		this.dependents = dependents;
	}
	public void setDependent(EmployeeDependentEBean dependent) {
		 dependents=new ArrayList();
		this.dependents.add(dependent);
	}
	public void addDependent(EmployeeDependentEBean dependent) {
		if(dependents==null) dependents=new ArrayList();
		this.dependents.add(dependent);
	}
	public EmpDeptEBean getEmpDepartment() {
		return empDepartment;
	}

	public void setEmpDepartment(EmpDeptEBean empDepartment) {
		this.empDepartment = empDepartment;
	}

	public File getBiodata() {
		return biodata;
	}

	public void setBiodata(File biodata) {
		this.biodata = biodata;
	}
//	public String getBiodata_s() {
//		return biodata;
//	}
//
//	public void setBiodata(String biodata) {
//		//this.biodata = biodata;
//	}

	public String getBiodataContentType() {
		return biodataContentType;
	}

	public void setBiodataContentType(String biodataContentType) {
		this.biodataContentType = biodataContentType;
	}

	public String getBiodataFileName() {
		return biodataFileName;
	}

	public void setBiodataFileName(String biodataFileName) {
		this.biodataFileName = biodataFileName;
	}

	public String getBiodata_server_path() {
		return biodata_server_path;
	}

	public void setBiodata_server_path(String biodata_server_path) {
		this.biodata_server_path = biodata_server_path;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getDob_s() {
		return ModelUtil.dateTimeToString(this.dob);
		//return dob_s;
	}

	public void setDob_s(String dob_s) {
		this.dob=ModelUtil.stringToDateTime(dob_s);
		//this.dob_s = dob_s;
	}

	public String getBrit_cert_file() {
		return brit_cert_file;
	}

	public void setBrit_cert_file(String brit_cert_file) {
		this.brit_cert_file = brit_cert_file;
	}

	public File getBrit_cert() {
		return brit_cert;
	}

	public void setBrit_cert(File brit_cert) {
		this.brit_cert = brit_cert;
	}

	public String getBrit_certContentType() {
		return brit_certContentType;
	}

	public void setBrit_certContentType(String brit_certContentType) {
		this.brit_certContentType = brit_certContentType;
	}

	public String getBrit_certFileName() {
		return brit_certFileName;
	}

	public void setBrit_certFileName(String brit_certFileName) {
		this.brit_certFileName = brit_certFileName;
	}

	public EmpProjEBean getEmpProj() {
		return empProj;
	}

	public void setEmpProj(EmpProjEBean empProj) {
		this.empProj = empProj;
	}
	
}
