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
import model.vessel.master.port.PortEBean;

@Entity
@IdClass(AccidentDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_ACC_PCS")
public class AccidentDetailsDtlEBean implements IAuditEBean, Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String berman_document_number;// PK
	@Id
	private String berman_ammendment_number;// PK
	@Id
	private String acc_number;// PK

	private String record_type;
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_and_time_of_accident;
	@Transient
	private String date_and_time_of_accident_s;
	private String details_of_accident;
	
	private String party_nm_res_for_wreckage_remo;	
	@Transient private String pcs_party_cd5;
	@Transient private String party_name5;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_nm_res_for_wreckage_remo", insertable = false, updatable = false)	
	private AgentRegistrationEBean agent5;
	
	private String port_code_vessel_last_inspect;
	@Transient private String pcs_port_cd_inspect;
	@Transient private String port_nm_inspect;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_code_vessel_last_inspect", insertable = false, updatable = false)	
	private PortEBean portBean_inspect;
	
	private String rec_no; 

	

	public Date getDate_and_time_of_accident() {
		return date_and_time_of_accident;
	}

	public void setDate_and_time_of_accident(Date date_and_time_of_accident) {
		this.date_and_time_of_accident = date_and_time_of_accident;
	}

	public String getDate_and_time_of_accident_s() {
		date_and_time_of_accident_s=ModelUtil.dateTimeYYYYToString(this.date_and_time_of_accident);
		return date_and_time_of_accident_s;
	}

	public void setDate_and_time_of_accident_s(String date_and_time_of_accident_s) {
		this.date_and_time_of_accident_s = date_and_time_of_accident_s;
		this.date_and_time_of_accident=ModelUtil.stringToDateTimeYYYY(date_and_time_of_accident_s);
	}

	public String getDetails_of_accident() {
		return details_of_accident;
	}

	public void setDetails_of_accident(String details_of_accident) {
		this.details_of_accident = details_of_accident;
	}

	public String getParty_nm_res_for_wreckage_remo() {
		return party_nm_res_for_wreckage_remo;
	}

	public void setParty_nm_res_for_wreckage_remo(
			String party_nm_res_for_wreckage_remo) {
		this.party_nm_res_for_wreckage_remo = party_nm_res_for_wreckage_remo;
	}

	public String getPort_code_vessel_last_inspect() {
		return port_code_vessel_last_inspect;
	}

	public void setPort_code_vessel_last_inspect(
			String port_code_vessel_last_inspect) {
		this.port_code_vessel_last_inspect = port_code_vessel_last_inspect;
	}

	public String getRec_no() {
		return rec_no;
	}

	public void setRec_no(String rec_no) {
		this.rec_no = rec_no;
	}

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

	public BermanApplicationHdrEBean getBermanApplicationHdr() {
		return bermanApplicationHdr;
	}

	public void setBermanApplicationHdr(
			BermanApplicationHdrEBean bermanApplicationHdr) {
		this.bermanApplicationHdr = bermanApplicationHdr;
	}

	/* Getter Setters for the header tabs start */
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

	public String getAcc_number() {
		return acc_number;
	}

	public void setAcc_number(String acc_number) {
		this.acc_number = acc_number;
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

	public String getPcs_party_cd5() {
		if(this.agent5 != null)
			return this.agent5.getPcs_party_cd();
		return pcs_party_cd5;
	}

	public void setPcs_party_cd5(String pcs_party_cd5) {
		this.pcs_party_cd5 = pcs_party_cd5;
	}

	public String getParty_name5() {
		if(this.agent5 != null)
			return this.agent5.getAgent_nm();
		return party_name5;
	}

	public void setParty_name5(String party_name5) {
		this.party_name5 = party_name5;
	}

	public AgentRegistrationEBean getAgent5() {
		return agent5;
	}

	public void setAgent5(AgentRegistrationEBean agent5) {
		this.agent5 = agent5;
	}

	public String getPcs_port_cd_inspect() {
		if(this.portBean_inspect != null)
			return this.portBean_inspect.getPcs_port_cd();
		return pcs_port_cd_inspect;
	}

	public void setPcs_port_cd_inspect(String pcs_port_cd_inspect) {
		this.pcs_port_cd_inspect = pcs_port_cd_inspect;
	}

	public String getPort_nm_inspect() {
		if(this.portBean_inspect != null)
			return this.portBean_inspect.getPort_nm();
		return port_nm_inspect;
	}

	public void setPort_nm_inspect(String port_nm_inspect) {
		this.port_nm_inspect = port_nm_inspect;
	}

	public PortEBean getPortBean_inspect() {
		return portBean_inspect;
	}

	public void setPortBean_inspect(PortEBean portBean_inspect) {
		this.portBean_inspect = portBean_inspect;
	}

	

	

	

}
