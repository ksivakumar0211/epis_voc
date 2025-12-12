package model.portOperation.transaction.gateInOut;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


@Entity
@Table(name="PO_GATE_IN_OUT_197") 
public class GateInoutPermitNoVwEBean  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String document_no;
	private String document_type;
	/* added by Soumita as the field is added into view */
	private String person_vehicle;
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_till;
	
	// Prosenjit start on 31.10.2012.
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "document_no")
	@Transient private GateInOutEBean gateInOutEBeanForPermit;
	
	public GateInOutEBean getGateInOutEBeanForPermit() {
		return gateInOutEBeanForPermit;
	}
	public void setGateInOutEBeanForPermit(GateInOutEBean gateInOutEBeanForPermit) {
		this.gateInOutEBeanForPermit = gateInOutEBeanForPermit;
	}
	
	// Prosenjit end on 31.10.2012.
	
	
	public String getDocument_no() {
		return document_no;
	}
	public void setDocument_no(String document_no) {
		this.document_no = document_no;
	}
	public String getDocument_type() {
		return document_type;
	}
	public void setDocument_type(String document_type) {
		this.document_type = document_type;
	}
	public String getPerson_vehicle() {
		return person_vehicle;
	}
	public void setPerson_vehicle(String person_vehicle) {
		this.person_vehicle = person_vehicle;
	}
	public Date getValid_from() {
		return valid_from;
	}
	public void setValid_from(Date valid_from) {
		this.valid_from = valid_from;
	}
	public Date getValid_till() {
		return valid_till;
	}
	public void setValid_till(Date valid_till) {
		this.valid_till = valid_till;
	}

	
}
