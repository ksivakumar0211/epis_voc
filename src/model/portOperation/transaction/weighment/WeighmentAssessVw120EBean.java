package model.portOperation.transaction.weighment;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="WEIGHMENT_ASSESS_VW120")
public class WeighmentAssessVw120EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String assess_document_number; //PK.
	
	@Temporal(TemporalType.DATE)
	private Date assess_date;
	@Transient private String assess_date_s;
	
	public String getAssess_document_number() {
		return assess_document_number;
	}
	public void setAssess_document_number(String assess_document_number) {
		this.assess_document_number = assess_document_number;
	}
	public Date getAssess_date() {
		return assess_date;
	}
	public void setAssess_date(Date assess_date) {
		this.assess_date = assess_date;
	}
	public String getAssess_date_s() {
		assess_date_s=ModelUtil.dateToString(this.assess_date);
		return assess_date_s;
	}
	public void setAssess_date_s(String assess_date_s) {
		this.assess_date_s = assess_date_s;
		this.assess_date=ModelUtil.stringToDate(assess_date_s);
	}

}
