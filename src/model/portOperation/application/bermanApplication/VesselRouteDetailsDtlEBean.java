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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.vessel.master.port.PortEBean;

@Entity
@IdClass(VesselRouteDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_ROUTE_PCS")
public class VesselRouteDetailsDtlEBean implements Serializable,IAuditEBean {

	private static final long serialVersionUID = 1L;
	
	@Id
	private String berman_document_number; //PK
	@Id
	private String berman_ammendment_number; //PK
	@Id
	private String route_number; //PK
	
	private String vcn;
	private String act_visit_seq_no;
	
	private String port_code;
	@Transient private String pcs_port_cd_port_code;
	@Transient private String port_nm_port_code;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_code", insertable = false, updatable = false)	
	private PortEBean portBean_port_code;
	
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
	
	/*Getter Setters for the header tabs start*/
	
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
	public String getRoute_number() {
		return route_number;
	}
	public void setRoute_number(String route_number) {
		this.route_number = route_number;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getAct_visit_seq_no() {
		return act_visit_seq_no;
	}
	public void setAct_visit_seq_no(String act_visit_seq_no) {
		this.act_visit_seq_no = act_visit_seq_no;
	}
	public String getPort_code() {
		return port_code;
	}
	public void setPort_code(String port_code) {
		this.port_code = port_code;
	}
	/*Getter Setters for the header tabs end*/
	
	
	
	

	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	
	//Methods for IAuditBean
	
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
	public String getPcs_port_cd_port_code() {
		if(this.portBean_port_code != null)
			return this.portBean_port_code.getPcs_port_cd();
		return pcs_port_cd_port_code;
	}
	public void setPcs_port_cd_port_code(String pcs_port_cd_port_code) {
		this.pcs_port_cd_port_code = pcs_port_cd_port_code;
	}
	public String getPort_nm_port_code() {
		if(this.portBean_port_code != null)
			return this.portBean_port_code.getPort_nm();
		return port_nm_port_code;
	}
	public void setPort_nm_port_code(String port_nm_port_code) {
		this.port_nm_port_code = port_nm_port_code;
	}
	public PortEBean getPortBean_port_code() {
		return portBean_port_code;
	}
	public void setPortBean_port_code(PortEBean portBean_port_code) {
		this.portBean_port_code = portBean_port_code;
	}
	
	
}
