package model.portOperation.application.bermanApplication;

import java.io.Serializable;

import javax.persistence.Id;

public class GrabDetailsDtlPK implements Serializable{

	private String berman_document_number;//PK
	private String berman_ammendment_number;//PK
	private String grab_number;//PK
	
	public GrabDetailsDtlPK(String grab_number,String berman_document_number, String berman_ammendment_number) {
		super();
		this.berman_document_number = berman_document_number;
		this.berman_ammendment_number = berman_ammendment_number;
		this.grab_number = grab_number;
		
	}

	public GrabDetailsDtlPK() {super();}
	
			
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
	
		
	public String getgrab_number() {
		return grab_number;
	}

	public void setgrab_number(String grab_number) {
		this.grab_number = grab_number;
	}

	public int hashCode() {
        return (int) berman_document_number.hashCode() + berman_ammendment_number.hashCode() + grab_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof GrabDetailsDtlPK)) return false;
        GrabDetailsDtlPK pk = (GrabDetailsDtlPK) obj;
        return pk.berman_document_number.equals(berman_document_number) && pk.berman_ammendment_number.equals(berman_ammendment_number) && pk.grab_number.equals(grab_number);
    }


}

