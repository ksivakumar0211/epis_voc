package model.portOperation.transaction.gateInOut;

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
@Table(name="PO_T_GATE_IN_OUT_TR_VW") 
public class GateInOutShowViewEBean implements Serializable  {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_inout_document_no;
	private String gate_name;
	private String gate_inout_flag;
	private String gate_in_person;
	private String gate_in_contact_no;
	private String purpose_of_visit;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_inout_time;
	@Transient String gate_inout_time_s; 
	
	private String status_flag;
	
	
	/**************** Date Field - String TypeCast start **************************/
	
	public String getGate_inout_time_s() {
			return ModelUtil.dateTimeYYYYToString(this.gate_inout_time);		
		} 
				
	public void setGate_inout_time_s(String gate_inout_time_s) {
			this.gate_inout_time_s = gate_inout_time_s;
			this.gate_inout_time = ModelUtil.stringToDateTimeYYYY(gate_inout_time_s);	
		}
	/**************** Date Field - String TypeCast end **************************/
	
	
	public String getGate_inout_document_no() {
		return gate_inout_document_no;
	}
	public void setGate_inout_document_no(String gate_inout_document_no) {
		this.gate_inout_document_no = gate_inout_document_no;
	}
	public String getGate_name() {
		return gate_name;
	}
	public void setGate_name(String gate_name) {
		this.gate_name = gate_name;
	}
	public String getGate_inout_flag() {
		return gate_inout_flag;
	}
	public void setGate_inout_flag(String gate_inout_flag) {
		this.gate_inout_flag = gate_inout_flag;
	}
	public String getGate_in_person() {
		return gate_in_person;
	}
	public void setGate_in_person(String gate_in_person) {
		this.gate_in_person = gate_in_person;
	}
	public String getGate_in_contact_no() {
		return gate_in_contact_no;
	}
	public void setGate_in_contact_no(String gate_in_contact_no) {
		this.gate_in_contact_no = gate_in_contact_no;
	}
	public String getPurpose_of_visit() {
		return purpose_of_visit;
	}
	public void setPurpose_of_visit(String purpose_of_visit) {
		this.purpose_of_visit = purpose_of_visit;
	}
	public Date getGate_inout_time() {
		return gate_inout_time;
	}
	public void setGate_inout_time(Date gate_inout_time) {
		this.gate_inout_time = gate_inout_time;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	
	
}
