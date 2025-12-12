/*********************************************************************
*
* File Name:				GateInViewEBean.java
* Date of Creation:		    03-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database..  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.transaction.gateIn;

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
@Table(name="PO_T_GATE_IN_TR_VW")
public class GateInViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String gate_in_document_no; // PK.
	
	private String gate_id;
	
	private String gate_in_person;
	private String purpose_of_visit;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_in_time;
	// NON - DB Field
	@Transient
	String gate_in_time_s;
	
	private String operation;
	private String status_flag;
	
	public String getGate_in_document_no() {
		return gate_in_document_no;
	}
	public void setGate_in_document_no(String gate_in_document_no) {
		this.gate_in_document_no = gate_in_document_no;
	}
	public String getGate_id() {
		return gate_id;
	}
	public void setGate_id(String gate_id) {
		this.gate_id = gate_id;
	}
	public String getGate_in_person() {
		return gate_in_person;
	}
	public void setGate_in_person(String gate_in_person) {
		this.gate_in_person = gate_in_person;
	}
	public String getPurpose_of_visit() {
		return purpose_of_visit;
	}
	public void setPurpose_of_visit(String purpose_of_visit) {
		this.purpose_of_visit = purpose_of_visit;
	}
	public Date getGate_in_time() {
		return gate_in_time;
	}
	public void setGate_in_time(Date gate_in_time) {
		this.gate_in_time = gate_in_time;
	}
	public String getGate_in_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.gate_in_time);
//		return gate_in_time_s;
	}
	public void setGate_in_time_s(String gate_in_time_s) {
		this.gate_in_time = ModelUtil.stringToDateTime(gate_in_time_s);
		this.gate_in_time_s = gate_in_time_s;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
}
