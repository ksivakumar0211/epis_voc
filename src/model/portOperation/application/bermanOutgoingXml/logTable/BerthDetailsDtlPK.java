package model.portOperation.application.bermanOutgoingXml.logTable;

import java.io.Serializable;

public class BerthDetailsDtlPK implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private String berth_number;//PK
	private String berman_document_number;//PK
	private String berman_ammendment_number;//PK
	
	
	public BerthDetailsDtlPK(String berth_number,String berman_document_number,String berman_ammendment_number) {
		super();
		this.berman_document_number = berman_document_number;
		this.berman_ammendment_number = berman_ammendment_number;
		this.berth_number = berth_number;
		
	}

	public BerthDetailsDtlPK() {super();}
	
			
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
	
		
	public String getBerth_number() {
		return berth_number;
	}

	public void setBerth_number(String berth_number) {
		this.berth_number = berth_number;
	}

	public int hashCode() {
        return (int) berman_document_number.hashCode() + berman_ammendment_number.hashCode() + berth_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof BerthDetailsDtlPK)) return false;
        BerthDetailsDtlPK pk = (BerthDetailsDtlPK) obj;
        return pk.berth_number.equals(berth_number) && pk.berman_document_number.equals(berman_document_number) && pk.berman_ammendment_number.equals(berman_ammendment_number);
    }


}
