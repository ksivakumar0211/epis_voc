package model.portOperation.application.bermanApplication;
import java.io.Serializable;

import javax.persistence.Id;

public class ContainerSummeryDetailsDtlPK implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private String berman_document_number;//PK
	private String berman_ammendment_number;//PK
	private String cont_number;//PK
	
	public ContainerSummeryDetailsDtlPK(String cont_number,String berman_document_number, String berman_ammendment_number) {
		super();
		this.berman_document_number = berman_document_number;
		this.berman_ammendment_number = berman_ammendment_number;
		this.cont_number = cont_number;
		
	}

	public ContainerSummeryDetailsDtlPK() {super();}
	
			
	public String getBerman_document_number() {
		return berman_document_number;
	}

	public void setBerman_document_number(String berman_document_number) {
		this.berman_document_number = berman_document_number;
	}

	public String getBerman_ammendment_number() {
		return berman_ammendment_number;
	}

	public void setBerman_ammendment_number(String berman_ammendment_number) {
		this.berman_ammendment_number = berman_ammendment_number;
	}
	
		
	public String getcont_number() {
		return cont_number;
	}

	public void setcont_number(String cont_number) {
		this.cont_number = cont_number;
	}

	public int hashCode() {
        return (int) berman_document_number.hashCode() + berman_ammendment_number.hashCode() + cont_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ContainerSummeryDetailsDtlPK)) return false;
        ContainerSummeryDetailsDtlPK pk = (ContainerSummeryDetailsDtlPK) obj;
        return pk.berman_document_number.equals(berman_document_number) && pk.berman_ammendment_number.equals(berman_ammendment_number) && pk.cont_number.equals(cont_number);
    }



}
