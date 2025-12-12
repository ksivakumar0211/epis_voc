package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;

public class CargoChargeAssesmentCommDODPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String reqcoc_comm_no; 
	private String reqcoc_cargo_number; 
	private String reqcoc_document_number; 
	private String reqcoc_amendment_number;
	
	public CargoChargeAssesmentCommDODPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CargoChargeAssesmentCommDODPK(String reqcoc_comm_no,
			String reqcoc_cargo_number, String reqcoc_document_number, String reqcoc_amendment_number) {
		super();
		this.reqcoc_comm_no = reqcoc_comm_no;
		this.reqcoc_cargo_number = reqcoc_cargo_number;
		this.reqcoc_document_number = reqcoc_document_number;
		this.reqcoc_amendment_number = reqcoc_amendment_number;
	}
	
	public int hashCode() {
        return (int) reqcoc_comm_no.hashCode() + reqcoc_cargo_number.hashCode() + reqcoc_document_number.hashCode() + reqcoc_amendment_number.hashCode();
    }
	
	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoChargeAssesmentCommDODPK)) return false;
        CargoChargeAssesmentCommDODPK pk = (CargoChargeAssesmentCommDODPK) obj;
        
        return pk.reqcoc_comm_no.equals(reqcoc_comm_no) && pk.reqcoc_cargo_number.equals(reqcoc_cargo_number) 
        		&& pk.reqcoc_document_number.equals(reqcoc_document_number) && pk.reqcoc_amendment_number.equals(reqcoc_amendment_number);
    }

	
	public String getReqcoc_comm_no() {
		return reqcoc_comm_no;
	}

	public void setReqcoc_comm_no(String reqcoc_comm_no) {
		this.reqcoc_comm_no = reqcoc_comm_no;
	}

	public String getReqcoc_cargo_number() {
		return reqcoc_cargo_number;
	}

	public void setReqcoc_cargo_number(String reqcoc_cargo_number) {
		this.reqcoc_cargo_number = reqcoc_cargo_number;
	}

	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}

	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}

	public String getReqcoc_amendment_number() {
		return reqcoc_amendment_number;
	}

	public void setReqcoc_amendment_number(String reqcoc_amendment_number) {
		this.reqcoc_amendment_number = reqcoc_amendment_number;
	}

	
}
