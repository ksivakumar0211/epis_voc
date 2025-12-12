package model.finance.transaction.reportGeneration;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="GN_TH_BILL_LOOKUP_VW")
public class ReportTypeViewEBean implements Serializable {
	
private static final long serialVersionUID = 1L;
	
	@Id private String type_cd; 		
	private String bill_type;
	
	public String getType_cd() {
		return type_cd;
	}
	public void setType_cd(String type_cd) {
		this.type_cd = type_cd;
	}
	public String getBill_type() {
		return bill_type;
	}
	public void setBill_type(String bill_type) {
		this.bill_type = bill_type;
	}   

}
