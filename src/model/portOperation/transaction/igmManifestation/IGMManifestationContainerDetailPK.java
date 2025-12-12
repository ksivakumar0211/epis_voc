package model.portOperation.transaction.igmManifestation;

import java.io.Serializable;

import javax.persistence.Id;

import model.portOperation.transaction.igm.IGMContainerDetailPK;

public class IGMManifestationContainerDetailPK implements Serializable{
	private String chpoi03_document_number;
	private String chpoi03_amendment_number;
	@Id private String chpoi03_cont_srl_no;
	
	public IGMManifestationContainerDetailPK(){super();}
	
	public IGMManifestationContainerDetailPK(String chpoi03_document_number, String chpoi03_amendment_number, String chpoi03_cont_srl_no) {
		super();
		this.chpoi03_amendment_number = chpoi03_amendment_number;
		this.chpoi03_document_number = chpoi03_document_number;
		this.chpoi03_cont_srl_no = chpoi03_cont_srl_no;
	}
	
	public int hashCode() {
        return (int) chpoi03_document_number.hashCode() + chpoi03_amendment_number.hashCode()+chpoi03_cont_srl_no.hashCode();
    }
	
	 public boolean equals(Object obj) {
	        
	    	if (obj == null) return false;
	        if (obj == this) return true;
	        if (!(obj instanceof IGMManifestationContainerDetailPK)) return false;
	        IGMManifestationContainerDetailPK pk = (IGMManifestationContainerDetailPK) obj;
	        return pk.chpoi03_amendment_number.equals(chpoi03_amendment_number) && pk.chpoi03_document_number.equals(chpoi03_document_number) && pk.chpoi03_cont_srl_no.equalsIgnoreCase(chpoi03_cont_srl_no);
	    }
	
	public String getChpoi03_document_number() {
		return chpoi03_document_number;
	}
	public void setChpoi03_document_number(String chpoi03_document_number) {
		this.chpoi03_document_number = chpoi03_document_number;
	}
	public String getChpoi03_amendment_number() {
		return chpoi03_amendment_number;
	}
	public void setChpoi03_amendment_number(String chpoi03_amendment_number) {
		this.chpoi03_amendment_number = chpoi03_amendment_number;
	}
	public String getChpoi03_cont_srl_no() {
		return chpoi03_cont_srl_no;
	}
	public void setChpoi03_cont_srl_no(String chpoi03_cont_srl_no) {
		this.chpoi03_cont_srl_no = chpoi03_cont_srl_no;
	}


}
