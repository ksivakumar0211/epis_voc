package model.portOperation.transaction.gatePass;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;

import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_GATE_PASS_TR_VW")
public class GatePassVWEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String gate_pass_document_number;
	private String gate_pass_holder;
	private String gate_pass_category;
	private String gate_pass_type;
	private String operation;
	private String gate_pass_area;
	
	private String gate_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_till;
	private String status_flag;
	@Transient
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Transient
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	@Transient
	private String statusFlagDesc,valid_from_s,valid_till_s,modified_by,created_by;
	
	
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusFlagDesc;
	}
	public String getGate_pass_document_number() {
		return gate_pass_document_number;
	}
	public void setGate_pass_document_number(String gate_pass_document_number) {
		this.gate_pass_document_number = gate_pass_document_number;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	
	public String getGate_pass_holder() {
		return gate_pass_holder;
	}
	public void setGate_pass_holder(String gate_pass_holder) {
		this.gate_pass_holder = gate_pass_holder;
	}
	
	public String getGate_pass_category() {
		return gate_pass_category;
	}
	public void setGate_pass_category(String gate_pass_category) {
		this.gate_pass_category = gate_pass_category;
	}
	
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation_code) {
		this.operation = operation_code;
	}
	
	
	
	public String getGate_no() {
		return gate_no;
	}
	public void setGate_no(String gate_no) {
		this.gate_no = gate_no;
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
	
	public String getValid_from_s() {
		return ModelUtil.dateTimeYYYYToString(this.valid_from);
		
	}
	public void setValid_from_s(String valid_from_s) {
		this.valid_from=ModelUtil.stringToDateTimeYYYY(valid_from_s);

	}
	public String getValid_till_s() {
		return ModelUtil.dateTimeYYYYToString(this.valid_till);
		 
	}
	public void setValid_till_s(String valid_till_s) {
		this.valid_till=ModelUtil.stringToDateTimeYYYY(valid_till_s);
		
	}

	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getGate_pass_type() {
		return gate_pass_type;
	}
	public void setGate_pass_type(String gate_pass_type) {
		this.gate_pass_type = gate_pass_type;
	}
	public String getGate_pass_area() {
		return gate_pass_area;
	}
	public void setGate_pass_area(String gate_pass_area) {
		this.gate_pass_area = gate_pass_area;
	}

}
