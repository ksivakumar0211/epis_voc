package model.agent.master.vesselProfile;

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
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(InsuranceSTPK.class)
@Table(name="VS_TD_VESPRO_INSURANCE_DTL_ST")
public class InsurenceSTEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String insurance_number;
	@Id private String vespro_document_number;
	@Id private String vespro_amendment_number;
	private String name_of_pi_club;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pi_insurance_valid_upto;
	@Transient private String pi_insurance_valid_upto_s;
	
	private String local_correspondent_pi_club;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String record_type;
	private String record_number;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="vespro_document_number",referencedColumnName="vespro_document_number",insertable=false, updatable=false),
				 	@JoinColumn(name="vespro_amendment_number",referencedColumnName="vespro_amendment_number",insertable=false, updatable=false)
				  }
				)
	private VesselProfileEBean vesselProfileHeader;
	
	public String getInsurance_number() {
		return insurance_number;
	}
	public void setInsurance_number(String insurance_number) {
		this.insurance_number = insurance_number;
	}
	public String getVespro_document_number() {
		return vespro_document_number;
	}
	public void setVespro_document_number(String vespro_document_number) {
		this.vespro_document_number = vespro_document_number;
	}
	public String getVespro_amendment_number() {
		return vespro_amendment_number;
	}
	public void setVespro_amendment_number(String vespro_amendment_number) {
		this.vespro_amendment_number = vespro_amendment_number;
	}
	public String getName_of_pi_club() {
		return name_of_pi_club;
	}
	public void setName_of_pi_club(String name_of_pi_club) {
		this.name_of_pi_club = name_of_pi_club;
	}
	public Date getPi_insurance_valid_upto() {
		return pi_insurance_valid_upto;
	}
	public void setPi_insurance_valid_upto(Date pi_insurance_valid_upto) {
		this.pi_insurance_valid_upto = pi_insurance_valid_upto;
	}
	public String getPi_insurance_valid_upto_s() {
		pi_insurance_valid_upto_s=ModelUtil.dateTimeYYYYToString(this.pi_insurance_valid_upto);
		return pi_insurance_valid_upto_s;
	}
	public void setPi_insurance_valid_upto_s(String pi_insurance_valid_upto_s) {
		this.pi_insurance_valid_upto=ModelUtil.stringToDateTimeYYYY(pi_insurance_valid_upto_s);
		this.pi_insurance_valid_upto_s = pi_insurance_valid_upto_s;
	}
	public String getLocal_correspondent_pi_club() {
		return local_correspondent_pi_club;
	}
	public void setLocal_correspondent_pi_club(String local_correspondent_pi_club) {
		this.local_correspondent_pi_club = local_correspondent_pi_club;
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
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
	public VesselProfileEBean getVesselProfileHeader() {
		return vesselProfileHeader;
	}
	public void setVesselProfileHeader(VesselProfileEBean vesselProfileHeader) {
		this.vesselProfileHeader = vesselProfileHeader;
	}
}
