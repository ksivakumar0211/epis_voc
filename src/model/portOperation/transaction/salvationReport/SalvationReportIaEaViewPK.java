package model.portOperation.transaction.salvationReport;

import java.io.Serializable;

public class SalvationReportIaEaViewPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String vcn, ia_ea_no;
	
	public SalvationReportIaEaViewPK() {
		super();
	}

	public SalvationReportIaEaViewPK(String vcn, String ia_ea_no) {
		super();
		this.vcn = vcn;		
		this.ia_ea_no = ia_ea_no;		
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	
	public int hashCode() {
        return (int) vcn.hashCode() + ia_ea_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof SalvationReportPK))
        	return false;
        
        SalvationReportIaEaViewPK pk = (SalvationReportIaEaViewPK) obj;
        return pk.vcn.equals(vcn) && pk.ia_ea_no.equals(ia_ea_no);
    }

}
