package model.cargoOperation.transaction.igmEgmClosure;

import java.io.Serializable;


public class IgmEgmViewPK  implements Serializable  {
	
	/**
	 * 
	 */
	
	private static final long serialVersionUID = 1L;
	String ia_ea_no,cargo_cd;
	
	public IgmEgmViewPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public IgmEgmViewPK(String ia_ea_no, String cargo_cd) 
	{
		super();
		this.ia_ea_no = ia_ea_no;		
		this.cargo_cd = cargo_cd;		
	}
	
	public int hashCode() {
        return (int) ia_ea_no.hashCode() + cargo_cd.hashCode() ;
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof IgmEgmViewPK)) return false;
        IgmEgmViewPK pk = (IgmEgmViewPK) obj;
        return pk.ia_ea_no.equals(ia_ea_no) && pk.cargo_cd.equals(cargo_cd) ; 
        		
    }
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	
}
