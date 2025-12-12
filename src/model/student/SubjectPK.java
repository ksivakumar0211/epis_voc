package model.student;

import java.io.Serializable;

import javax.persistence.Id;

public class SubjectPK   implements Serializable {

	private static final long serialVersionUID = -8942851920367071060L;
	private String student_no;
	private String class_no;
	private String subject_id;
	
	public SubjectPK() {super();}

	public SubjectPK(String student_id, String class_id, String subject_id) {
		super();
		this.student_no = student_id;
		this.class_no = class_id;
		this.subject_id = subject_id;
	}

	public int hashCode() {
        return (int) class_no.hashCode() + student_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof SubjectPK)) return false;
        SubjectPK pk = (SubjectPK) obj;
        return pk.class_no.equals(class_no) && pk.student_no.equals(student_no);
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
	
}
