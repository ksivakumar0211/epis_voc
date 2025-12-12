package model.portOperation.transaction.gateOut;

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
@Table(name="PO_T_GATE_OUT_TR_VW")
public class GateOutViewEBean implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String gate_id;
	private String gate_out_person;
	private String purpose_of_visit;
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_out_time;
	private String operation;
	private String gate_out_document_no;
	private String status_flag;
	@Transient
	String gate_out_time_s;
	
	
	public String getGate_out_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.gate_out_time);
		
	}
	public void setGate_out_time_s(String gate_out_time_s) {
		this.gate_out_time = ModelUtil.stringToDateTime(gate_out_time_s);
	//	this.gate_in_time_s = gate_in_time_s;
		this.gate_out_time_s = gate_out_time_s;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getGate_id() {
		return gate_id;
	}
	public void setGate_id(String gate_id) {
		this.gate_id = gate_id;
	}
	public String getGate_out_person() {
		return gate_out_person;
	}
	public void setGate_out_person(String gate_out_person) {
		this.gate_out_person = gate_out_person;
	}
	public String getPurpose_of_visit() {
		return purpose_of_visit;
	}
	public void setPurpose_of_visit(String purpose_of_visit) {
		this.purpose_of_visit = purpose_of_visit;
	}
	public Date getGate_out_time() {
		return gate_out_time;
	}
	public void setGate_out_time(Date gate_out_time) {
		this.gate_out_time = gate_out_time;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public String getGate_out_document_no() {
		return gate_out_document_no;
	}
	public void setGate_out_document_no(String gate_out_document_no) {
		this.gate_out_document_no = gate_out_document_no;
	}


}
