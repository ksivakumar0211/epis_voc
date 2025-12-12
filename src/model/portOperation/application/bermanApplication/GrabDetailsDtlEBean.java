package model.portOperation.application.bermanApplication;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(GrabDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_GRAB_PCS")
public class GrabDetailsDtlEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	private String berman_document_number;// PK
	@Id
	private String berman_ammendment_number;// PK
	@Id
	private String grab_number;// PK

	private String record_number;
	private String grab_capacity;
	private String record_type;

	public String getRecord_type() {
		return record_type;
	}

	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}

	@ManyToOne
	@JoinColumns({
			@JoinColumn(name = "berman_document_number", referencedColumnName = "berman_document_number", insertable = false, updatable = false),
			@JoinColumn(name = "berman_ammendment_number", referencedColumnName = "berman_ammendment_number", insertable = false, updatable = false) })
	private BermanApplicationHdrEBean bermanApplicationHdr;

	/* Getter Setters for the header tabs start */

	public BermanApplicationHdrEBean getBermanApplicationHdr() {
		return bermanApplicationHdr;
	}

	public void setBermanApplicationHdr(
			BermanApplicationHdrEBean bermanApplicationHdr) {
		this.bermanApplicationHdr = bermanApplicationHdr;
	}

	public String getBerman_document_number() {
		return berman_document_number;
	}

	public void setBerman_document_number(String berman_document_number) {
		this.berman_document_number = berman_document_number;
	}

	public String getBerman_ammendment_number() {
		return berman_ammendment_number;
	}

	public void setBerman_ammendment_number(String berman_ammendment_number) {
		this.berman_ammendment_number = berman_ammendment_number;
	}

	public String getGrab_number() {
		return grab_number;
	}

	public void setGrab_number(String grab_number) {
		this.grab_number = grab_number;
	}

	public String getRecord_number() {
		return record_number;
	}

	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}

	public String getGrab_capacity() {
		return grab_capacity;
	}

	public void setGrab_capacity(String grab_capacity) {
		this.grab_capacity = grab_capacity;
	}

	/* Getter Setters for the header tabs end */

	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	

	// Methods for IAuditBean

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	

}
