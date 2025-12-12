package model.portOperation.application.bermanOutgoingXml.logTable;
import java.io.Serializable;

import javax.persistence.Id;

public class ConsigneeDetailsDtlPK implements Serializable{
	private String berman_document_number;//PK
	private String berman_ammendment_number;//PK
	private String consignee_number;//PK
	
	public ConsigneeDetailsDtlPK(String consignee_number,String berman_document_number, String berman_ammendment_number) {
		super();
		this.berman_document_number = berman_document_number;
		this.berman_ammendment_number = berman_ammendment_number;
		this.consignee_number = consignee_number;
		
	}

	public ConsigneeDetailsDtlPK() {super();}
	
			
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
	
		
	public String getconsignee_number() {
		return consignee_number;
	}

	public void setconsignee_number(String consignee_number) {
		this.consignee_number = consignee_number;
	}

	public int hashCode() {
        return (int) berman_document_number.hashCode() + berman_ammendment_number.hashCode() + consignee_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ConsigneeDetailsDtlPK)) return false;
        ConsigneeDetailsDtlPK pk = (ConsigneeDetailsDtlPK) obj;
        return pk.berman_document_number.equals(berman_document_number) && pk.berman_ammendment_number.equals(berman_ammendment_number) && pk.consignee_number.equals(consignee_number);
    }


}
