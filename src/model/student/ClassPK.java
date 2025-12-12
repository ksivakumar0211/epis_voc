package model.student;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Id;
import javax.persistence.OneToMany;

public class ClassPK  implements Serializable {


    private String student_id;

    private String class_id;
    



	public ClassPK() {super();}

	public ClassPK(String student_id, String class_id) {
		super();
		this.student_id = student_id;
		this.class_id = class_id;
	}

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
	public int hashCode() {
        return (int) class_id.hashCode() + student_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ClassPK)) return false;
        ClassPK pk = (ClassPK) obj;
        return pk.class_id.equals(class_id) && pk.student_id.equals(student_id);
    }


}
