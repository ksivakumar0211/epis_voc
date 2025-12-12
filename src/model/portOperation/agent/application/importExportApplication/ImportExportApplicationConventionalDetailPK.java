package model.portOperation.agent.application.importExportApplication;

import java.io.Serializable;

public class ImportExportApplicationConventionalDetailPK implements Serializable 
{
private static final long serialVersionUID = 1L;
	
	private String ia_ea_no; 
	private String ia_ea_amend_srl_no; 
	private String item_no;
	
	
	public ImportExportApplicationConventionalDetailPK(String ia_ea_no,
			String ia_ea_amend_srl_no, String item_no) {
		super();
		this.ia_ea_no = ia_ea_no;
		this.ia_ea_amend_srl_no = ia_ea_amend_srl_no;
		this.item_no = item_no;
	}
	
	
	public ImportExportApplicationConventionalDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public int hashCode() {
        return (int) ia_ea_no.hashCode() + ia_ea_amend_srl_no.hashCode() + item_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ImportExportApplicationConventionalDetailPK)) return false;
        ImportExportApplicationConventionalDetailPK pk = (ImportExportApplicationConventionalDetailPK) obj;
        
        return pk.ia_ea_no.equals(ia_ea_no) && pk.ia_ea_amend_srl_no.equals(ia_ea_amend_srl_no) 
        		&& pk.item_no.equals(item_no);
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
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	} 
}
