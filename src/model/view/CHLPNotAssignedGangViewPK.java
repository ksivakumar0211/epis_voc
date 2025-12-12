package model.view;

import java.io.Serializable;

public class CHLPNotAssignedGangViewPK implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String indent_code; 
	private String gang_number;
	
	public CHLPNotAssignedGangViewPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CHLPNotAssignedGangViewPK(String indent_code, String gang_number) {
		super();
		this.indent_code = indent_code;
		this.gang_number = gang_number;
	}
	
	public int hashCode() {
        return (int) indent_code.hashCode() + gang_number.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof CHLPNotAssignedGangViewPK)) 
        	return false;
        if (obj == null) 
        	return false;
        CHLPNotAssignedGangViewPK pk = (CHLPNotAssignedGangViewPK) obj;
        return pk.indent_code.equals(indent_code) && pk.gang_number.equals(gang_number);
    }

	
	
	public String getIndent_code() {
		return indent_code;
	}

	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}

	public String getGang_number() {
		return gang_number;
	}

	public void setGang_number(String gang_number) {
		this.gang_number = gang_number;
	} 

}
