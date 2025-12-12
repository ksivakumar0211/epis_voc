package model.portOperation.transaction.calinv;

import java.io.Serializable;

public class CALINVPk implements Serializable{

	
	private static final long serialVersionUID = 1L;
	private String calinv_vcn;
	private String  calinv_amendment_number;
	
	public CALINVPk()
	{
		super();
		
	}
	public CALINVPk(String calinv_vcn,String  calinv_amendment_number)
	{
		super();
		this.calinv_vcn=calinv_vcn;
		this.calinv_amendment_number=calinv_amendment_number;
		
	}
	
	public int hashCode() {
        return (int) calinv_vcn.hashCode() + calinv_amendment_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CALINVPk)) return false;
        CALINVPk pk = (CALINVPk) obj;
        return pk.calinv_vcn.equals(calinv_vcn) && pk.calinv_amendment_number.equals(calinv_amendment_number) ; 
        		
    }
	
	
	
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getCalinv_amendment_number() {
		return calinv_amendment_number;
	}
	public void setCalinv_amendment_number(String calinv_amendment_number) {
		this.calinv_amendment_number = calinv_amendment_number;
	}
	


}
