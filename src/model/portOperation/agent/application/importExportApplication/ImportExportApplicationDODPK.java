package model.portOperation.agent.application.importExportApplication;

import java.io.Serializable;

public class ImportExportApplicationDODPK implements Serializable 
{
private static final long serialVersionUID = 1L;
	
	private String ia_ea_no; 
	private String ia_ea_amend_srl_no; 
	private String container_srl_no; 
	private String item_no;
	
	public ImportExportApplicationDODPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public ImportExportApplicationDODPK(String ia_ea_no,
			String ia_ea_amend_srl_no, String container_srl_no, String item_no) {
		super();
		this.ia_ea_no = ia_ea_no;
		this.ia_ea_amend_srl_no = ia_ea_amend_srl_no;
		this.container_srl_no = container_srl_no;
		this.item_no = item_no;
	}
	
	public int hashCode() {
        return (int) ia_ea_no.hashCode() + ia_ea_amend_srl_no.hashCode() + container_srl_no.hashCode() + item_no.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ImportExportApplicationDODPK)) return false;
        ImportExportApplicationDODPK pk = (ImportExportApplicationDODPK) obj;
        
        return pk.ia_ea_no.equals(ia_ea_no) && pk.ia_ea_amend_srl_no.equals(ia_ea_amend_srl_no) 
        		&& pk.container_srl_no.equals(container_srl_no) && pk.item_no.equals(item_no);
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
	public String getContainer_srl_no() {
		return container_srl_no;
	}
	public void setContainer_srl_no(String container_srl_no) {
		this.container_srl_no = container_srl_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	
}
