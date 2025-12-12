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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(ConsigneeDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_CONSIGN_PCS")
public class ConsigneeDetailsDtlEBean implements IAuditEBean, Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	private String consignee_number;// PK	
	@Id
	private String berman_document_number;// PK
	@Id
	private String berman_ammendment_number;// PK
	

	private String cha_code;	
	@Transient private String pcs_party_cd3;
	@Transient private String party_name3;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cha_code", insertable = false, updatable = false)	
	private AgentRegistrationEBean agent3;
	
	private String ie_code;
	@Transient private String pcs_party_cd4;
	@Transient private String party_name4;	

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ie_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agent4;
	
	private String adv_charges_amt;
	private String receipt_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date receipt_date;
	@Transient
	private String receipt_date_s;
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

	public String getConsignee_number() {
		return consignee_number;
	}

	public void setConsignee_number(String consignee_number) {
		this.consignee_number = consignee_number;
	}

	public String getCha_code() {
		return cha_code;
	}

	public void setCha_code(String cha_code) {
		this.cha_code = cha_code;
	}

	public String getIe_code() {
		return ie_code;
	}

	public void setIe_code(String ie_code) {
		this.ie_code = ie_code;
	}

	public String getAdv_charges_amt() {
		return adv_charges_amt;
	}

	public void setAdv_charges_amt(String adv_charges_amt) {
		this.adv_charges_amt = adv_charges_amt;
	}

	public String getReceipt_no() {
		return receipt_no;
	}

	public void setReceipt_no(String receipt_no) {
		this.receipt_no = receipt_no;
	}

	

	/* Getter Setters for the header tabs End */

	

	public Date getReceipt_date() {
		return receipt_date;
	}

	public void setReceipt_date(Date receipt_date) {
		this.receipt_date = receipt_date;
	}

	public String getReceipt_date_s() {
		receipt_date_s=ModelUtil.dateTimeYYYYToString(this.receipt_date);
		return receipt_date_s;
	}

	public void setReceipt_date_s(String receipt_date_s) {
		this.receipt_date_s = receipt_date_s;
		this.receipt_date=ModelUtil.stringToDateTimeYYYY(receipt_date_s);
	}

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
	
	
	
	
	
	public String getPcs_party_cd3() {
		if(this.agent3 != null)
			return this.agent3.getPcs_party_cd();
		return pcs_party_cd3;
	}

	public void setPcs_party_cd3(String pcs_party_cd3) {
		this.pcs_party_cd3 = pcs_party_cd3;
	}

	public String getParty_name3() {
		if(this.agent3 != null)
			return this.agent3.getAgent_nm();
		return party_name3;
	}

	public void setParty_name3(String party_name3) {
		this.party_name3 = party_name3;
	}

	public String getPcs_party_cd4() {
		if(this.agent4 != null)
			return this.agent4.getPcs_party_cd();
		return pcs_party_cd4;
	}

	public void setPcs_party_cd4(String pcs_party_cd4) {
		this.pcs_party_cd4 = pcs_party_cd4;
	}

	public String getParty_name4() {
		if(this.agent4 != null)
			return this.agent4.getAgent_nm();
		return party_name4;
	}

	public void setParty_name4(String party_name4) {
		this.party_name4 = party_name4;
	}

	public AgentRegistrationEBean getAgent3() {
		return agent3;
	}

	public void setAgent3(AgentRegistrationEBean agent3) {
		this.agent3 = agent3;
	}

	public AgentRegistrationEBean getAgent4() {
		return agent4;
	}

	public void setAgent4(AgentRegistrationEBean agent4) {
		this.agent4 = agent4;
	}

	

}
