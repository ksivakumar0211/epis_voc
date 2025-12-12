package model.portOperation.transaction.tollChargeEntryScreen;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PERMIT_NO_VW128")
public class PermitNoView128EBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String permit_card_number; 
	private String applicant_name;
	
	
	public String getPermit_card_number() {
		return permit_card_number;
	}
	public void setPermit_card_number(String permit_card_number) {
		this.permit_card_number = permit_card_number;
	}
	public String getApplicant_name() {
		return applicant_name;
	}
	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}
	
	
}
