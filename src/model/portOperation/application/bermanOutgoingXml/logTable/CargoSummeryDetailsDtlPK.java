package model.portOperation.application.bermanOutgoingXml.logTable;

import java.io.Serializable;

public class CargoSummeryDetailsDtlPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String berman_document_number; //PK
	private String berman_ammendment_number; //PK
	private String car_sum_number; //PK
	
public CargoSummeryDetailsDtlPK() {super();}
	
	public CargoSummeryDetailsDtlPK(String car_sum_number,String berman_document_number, String berman_ammendment_number) {
		super();
		this.berman_document_number = berman_document_number;
		this.berman_ammendment_number = berman_ammendment_number;
		this.car_sum_number = car_sum_number;
		
	}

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
	public String getcar_sum_number() {
		return car_sum_number;
	}
	public void setcar_sum_number(String car_sum_number) {
		this.car_sum_number = car_sum_number;
	}
	
	public int hashCode() {
        return (int) berman_document_number.hashCode() + berman_ammendment_number.hashCode() + car_sum_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoSummeryDetailsDtlPK)) return false;
        CargoSummeryDetailsDtlPK pk = (CargoSummeryDetailsDtlPK) obj;
        return pk.berman_document_number.equals(berman_document_number) && pk.berman_ammendment_number.equals(berman_ammendment_number) && pk.car_sum_number.equals(car_sum_number);
    }
	
}
