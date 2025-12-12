package model.portOperation.application.bermanOutgoingXml.logTable;

import java.io.Serializable;

public class BermanApplicationDODPK implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String car_dtl_number;
	private String car_sum_number;
	private String berman_document_number;
	private String berman_ammendment_number;
	
	public BermanApplicationDODPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public BermanApplicationDODPK(String car_dtl_number,String berman_document_number,String berman_ammendment_number,String car_sum_number) {
		super();
		this.car_dtl_number=car_dtl_number;
		this.car_sum_number=car_sum_number;
		this.berman_document_number=berman_document_number; 
		this.berman_ammendment_number=berman_ammendment_number;
	}
	
	public String getCar_dtl_number() {
		return car_dtl_number;
	}
	public void setCar_dtl_number(String car_dtl_number) {
		this.car_dtl_number = car_dtl_number;
	}
	public String getCar_sum_number() {
		return car_sum_number;
	}
	public void setCar_sum_number(String car_sum_number) {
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
	
	public int hashCode() {
        return (int) berman_document_number.hashCode() + berman_ammendment_number.hashCode() + car_sum_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof BermanApplicationDODPK)) return false;
        BermanApplicationDODPK pk = (BermanApplicationDODPK) obj;
        return pk.berman_document_number.equals(berman_document_number) && pk.berman_ammendment_number.equals(berman_ammendment_number) && pk.car_sum_number.equals(car_sum_number) && pk.car_dtl_number.equals(car_dtl_number);
    }

	

}
