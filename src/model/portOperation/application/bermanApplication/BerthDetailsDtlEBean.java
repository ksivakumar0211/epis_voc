package model.portOperation.application.bermanApplication;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.vessel.master.location.LocationEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(BerthDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_BERTH_PCS")
public class BerthDetailsDtlEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	private String berth_number;// PK
	@Id
	private String berman_document_number;// PK
	@Id
	private String berman_ammendment_number;// PK
	
	private String berth;				//new field added on 28.11.2012 by Prosenjit. 

	private String location_cd;	
	@Transient private String location_name;
	
	@Transient private String manualBerthCode;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location_cd", insertable = false, updatable = false)	
	private LocationEBean location;
	

	
	private String side;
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

	public String getBerth_number() {
		return berth_number;
	}

	public void setBerth_number(String berth_number) {
		this.berth_number = berth_number;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getSide() {
		return side;
	}

	public void setSide(String side) {
		this.side = side;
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
	
	public String getLocation_name() {
		if(this.location != null)
			return this.location.getLocation_name();
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}

	public LocationEBean getLocation() {
		return location;
	}

	public void setLocation(LocationEBean location) {
		this.location = location;
	}

	public String getBerth() {
		return berth;
	}

	public void setBerth(String berth) {
		this.berth = berth;
	}

	public String getManualBerthCode() {
		return manualBerthCode;
	}

	public void setManualBerthCode(String manualBerthCode) {
		this.manualBerthCode = manualBerthCode;
	}
	
	

	

}
