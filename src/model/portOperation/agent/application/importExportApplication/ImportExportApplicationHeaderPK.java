package model.portOperation.agent.application.importExportApplication;

import java.io.Serializable;

public class ImportExportApplicationHeaderPK implements Serializable 
{
private static final long serialVersionUID = 1L;
	
	private String ia_ea_no; 
	private String ia_ea_amend_srl_no; 
	
	public ImportExportApplicationHeaderPK(String ia_ea_no,
			String ia_ea_amend_srl_no) {
		super();
		this.ia_ea_no = ia_ea_no;
		this.ia_ea_amend_srl_no = ia_ea_amend_srl_no;
	}

	public ImportExportApplicationHeaderPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int hashCode() {
        return (int) ia_ea_no.hashCode() + ia_ea_amend_srl_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ImportExportApplicationHeaderPK)) return false;
        ImportExportApplicationHeaderPK pk = (ImportExportApplicationHeaderPK) obj;
        
        return pk.ia_ea_no.equals(ia_ea_no) && pk.ia_ea_amend_srl_no.equals(ia_ea_amend_srl_no);
    }


	
	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getIa_ea_amend_srl_no() {
		return ia_ea_amend_srl_no;
	}

	public void setIa_ea_amend_srl_no(String ia_ea_amend_srl_no) {
		this.ia_ea_amend_srl_no = ia_ea_amend_srl_no;
	}
}
