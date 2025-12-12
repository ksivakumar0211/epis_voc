package model.student;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import model.util.IAuditEBean;

@Entity
@IdClass(SubjectPK.class)
@Table(name="TEST_SUB")
public class SubjectEBean   implements IAuditEBean,Serializable {

	private static final long serialVersionUID = 1L;
	@Id private String student_no;
	@Id private String class_no;
	@Id private String subject_id;
	private String subject_name;
	
    @ManyToOne
	@JoinColumns({@JoinColumn(name="student_no",referencedColumnName="student_id",insertable=false, updatable=false),
		          @JoinColumn(name="class_no",referencedColumnName="class_id",insertable=false, updatable=false)
		        })
	private ClassEBean classebean;
	
	public String getCreated_by() {return null;	}
	public void setCreated_by(String created_by) {}
	public String getModified_by() {return null;}
	public void setModified_by(String modified_by) {}
	public Date getCreated_on() {return null;}
	public void setCreated_on(Date created_on) {}
	public Date getModified_on() {return null;}
	public void setModified_on(Date modified_on) {}
	
	
	public ClassEBean getClassebean() {
		return classebean;
	}
	public void setClassebean(ClassEBean classebean) {
		this.classebean = classebean;
	}
	public String getStudent_no() {
		return student_no;
	}
	public void setStudent_no(String student_no) {
		this.student_no = student_no;
	}
	public String getClass_no() {
		return class_no;
	}
	public void setClass_no(String class_no) {
		this.class_no = class_no;
	}
	public String getSubject_id() {
		return subject_id;
	}
	public void setSubject_id(String subject_id) {
		this.subject_id = subject_id;
	}
	public String getSubject_name() {
		return subject_name;
	}
	public void setSubject_name(String subject_name) {
		this.subject_name = subject_name;
	}

}
