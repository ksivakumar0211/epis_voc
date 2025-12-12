package model.portOperation.application.bermanOutgoingXml.logTable;
import java.io.Serializable;

public class AccidentDetailsDtlPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String berman_document_number;//PK
	private String berman_ammendment_number;//PK
	private String acc_number;//PK
	
	
	public AccidentDetailsDtlPK(String acc_number,String berman_document_number,String berman_ammendment_number) {
		super();
		this.berman_document_number = berman_document_number;
		this.berman_ammendment_number = berman_ammendment_number;		
		this.acc_number = acc_number;		
	}

	public AccidentDetailsDtlPK() {super();}
	
			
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
	

	public String getacc_number() {
		return acc_number;
	}

	public void setacc_number(String acc_number) {
		this.acc_number = acc_number;
	}

	public int hashCode() {
        return (int) berman_document_number.hashCode() + berman_ammendment_number.hashCode() + acc_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof AccidentDetailsDtlPK)) return false;
        AccidentDetailsDtlPK pk = (AccidentDetailsDtlPK) obj;
        return pk.berman_document_number.equals(berman_document_number) && pk.berman_ammendment_number.equals(berman_ammendment_number) && pk.acc_number.equals(acc_number);
    }


}
