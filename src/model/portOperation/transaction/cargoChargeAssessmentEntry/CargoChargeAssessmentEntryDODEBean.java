package model.portOperation.transaction.cargoChargeAssessmentEntry;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@IdClass(AssessDODPK.class)
@Table(name="PO_TDOFD_ASSESS_PAY_TR")
public class CargoChargeAssessmentEntryDODEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;

	@Id private String chrge_serial_no;
	@Id private String assess_dtl_serial;
	@Id private String assess_document_number;
	@Id private String reqcoc_document_number;
	@Id private String reqcoc_amendment_number;
	
	private String chrge_id;
	private String chrge_desc;
	private String chrge_amount;
	
	private String created_by;
	
	@Temporal(TemporalType.DATE)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.DATE)
	private Date modified_on;

	@ManyToOne
	@JoinColumns(
		{
		 @JoinColumn(name="assess_dtl_serial",referencedColumnName="assess_dtl_serial",insertable=false, updatable=false),
		 @JoinColumn(name="assess_document_number",referencedColumnName="assess_document_number",insertable=false, updatable=false),
		 @JoinColumn(name="reqcoc_document_number",referencedColumnName="reqcoc_document_number",insertable=false, updatable=false),
		 @JoinColumn(name="reqcoc_amendment_number",referencedColumnName="reqcoc_amendment_number",insertable=false, updatable=false)
		}
	)
	private CargoChargeAssessmentEntryDetailEBean cargoChargeAssEntDetail;
	
	public String getChrge_serial_no() {
		return chrge_serial_no;
	}

	public void setChrge_serial_no(String chrge_serial_no) {
		this.chrge_serial_no = chrge_serial_no;
	}

	public String getAssess_dtl_serial() {
		return assess_dtl_serial;
	}

	public void setAssess_dtl_serial(String assess_dtl_serial) {
		this.assess_dtl_serial = assess_dtl_serial;
	}

	public String getChrge_id() {
		return chrge_id;
	}

	public void setChrge_id(String chrge_id) {
		this.chrge_id = chrge_id;
	}

	public String getChrge_desc() {
		return chrge_desc;
	}

	public void setChrge_desc(String chrge_desc) {
		this.chrge_desc = chrge_desc;
	}

	public String getChrge_amount() {
		return chrge_amount;
	}

	public void setChrge_amount(String chrge_amount) {
		this.chrge_amount = chrge_amount;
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

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public CargoChargeAssessmentEntryDetailEBean getCargoChargeAssEntDetail() {
		return cargoChargeAssEntDetail;
	}

	public void setCargoChargeAssEntDetail(
			CargoChargeAssessmentEntryDetailEBean cargoChargeAssEntDetail) {
		this.cargoChargeAssEntDetail = cargoChargeAssEntDetail;
	}

	public String getAssess_document_number() {
		return assess_document_number;
	}

	public void setAssess_document_number(String assess_document_number) {
		this.assess_document_number = assess_document_number;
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
