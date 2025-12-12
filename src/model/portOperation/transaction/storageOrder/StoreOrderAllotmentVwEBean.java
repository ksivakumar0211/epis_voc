package model.portOperation.transaction.storageOrder;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_STORE_ORDER_ALLOTMENT_VW")
public class StoreOrderAllotmentVwEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String allotment_order_no;
	
	private String applicant_name;
	private String party_code;
	
	
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public String getApplicant_name() {
		return applicant_name;
	}
	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	

}
