package model.student;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import model.employee.EmpSkilEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="TEST_STUDENT")
public class StudentEBean implements IAuditEBean,Serializable {
	
	@Id
	String student_no;
	String student_name, student_address;
	
	@OneToMany(mappedBy="student",cascade=CascadeType.ALL)
    private List<ClassEBean> classes;
	
	
	
	
	public String getStudent_no() {
		return student_no;
	}
	public void setStudent_no(String student_no) {
		this.student_no = student_no;
	}
	public String getStudent_name() {
		return student_name;
	}
	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}
	public String getStudent_address() {
		return student_address;
	}
	public void setStudent_address(String student_address) {
		this.student_address = student_address;
	}
	
	
	public List<ClassEBean> getClasses() {
		return classes;
	}
	public void setClasses(List<ClassEBean> classes) {
		this.classes = classes;
	}
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		
	}

}
