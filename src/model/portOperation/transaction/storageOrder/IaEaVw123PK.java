package model.portOperation.transaction.storageOrder;

import java.io.Serializable;


public class IaEaVw123PK implements Serializable { 

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ia_ea_no; 
	private String item_no;
	
	public IaEaVw123PK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public IaEaVw123PK(String ia_ea_no,String item_no) {
		super();
		this.ia_ea_no = ia_ea_no;
		this.item_no = item_no;
	}
	
	public int hashCode() {
        return (int) ia_ea_no.hashCode() + item_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof IaEaVw123PK)) return false;
        IaEaVw123PK pk = (IaEaVw123PK) obj;
        
        return pk.ia_ea_no.equals(ia_ea_no) && pk.item_no.equals(item_no);
    }
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	} 

}


