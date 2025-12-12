package model.student;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import model.employee.EmployeeEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(ClassPK.class)
@Table(name="TEST_CLASS")
public class ClassEBean  implements IAuditEBean,Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
    private String student_id;
	@Id
    private String class_id;
	private String class_desc,remark;
	
    @ManyToOne
	@JoinColumns({@JoinColumn(name="student_id",referencedColumnName="student_no",insertable=false, updatable=false)
		        })
	private StudentEBean student;
	
   	@OneToMany(mappedBy="classebean",cascade=CascadeType.ALL)
    private List<SubjectEBean> subjects;
    
	public String getCreated_by() {return null;	}
	public void setCreated_by(String created_by) {}
	public String getModified_by() {return null;}
	public void setModified_by(String modified_by) {}
	public Date getCreated_on() {return null;}
	public void setCreated_on(Date created_on) {}
	public Date getModified_on() {return null;}
	public void setModified_on(Date modified_on) {}
	
	public String getStudent_id() {
		return student_id;
	}
	public void setStudent_id(String student_id) {
		this.student_id = student_id;
	}
	public String getClass_id() {
		return class_id;
	}
	public void setClass_id(String class_id) {
		this.class_id = class_id;
	}
	
	
	public List<SubjectEBean> getSubjects() {
		return subjects;
	}
	public void setSubjects(List<SubjectEBean> subjects) {
		this.subjects = subjects;
	}
	public StudentEBean getStudent() {
		return student;
	}
	public void setStudent(StudentEBean student) {
		this.student = student;
	}
	public String getClass_desc() {
		return class_desc;
	}
	public void setClass_desc(String class_desc) {
		this.class_desc = class_desc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}

}
