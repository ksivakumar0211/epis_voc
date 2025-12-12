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

import model.util.IAuditEBean;

@Entity
@IdClass(GearSTPK.class)
@Table(name="VS_TD_VESPRO_GEAR_DTL_ST")
public class GearSTEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String gear_number;
	@Id private String vespro_document_number;
	@Id private String vespro_amendment_number;
	
	private String no_of_vessel_gears;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String record_number;
	private String record_type;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="vespro_document_number",referencedColumnName="vespro_document_number",insertable=false, updatable=false),
				 	@JoinColumn(name="vespro_amendment_number",referencedColumnName="vespro_amendment_number",insertable=false, updatable=false)
				  }
				)
	private VesselProfileSTEBean vesselProfileHeader;
	
	public String getGear_number() {
		return gear_number;
	}
	public void setGear_number(String gear_number) {
		this.gear_number = gear_number;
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
	public String getNo_of_vessel_gears() {
		return no_of_vessel_gears;
	}
	public void setNo_of_vessel_gears(String no_of_vessel_gears) {
		this.no_of_vessel_gears = no_of_vessel_gears;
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
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public VesselProfileSTEBean getVesselProfileHeader() {
		return vesselProfileHeader;
	}
	public void setVesselProfileHeader(VesselProfileSTEBean vesselProfileHeader) {
		this.vesselProfileHeader = vesselProfileHeader;
	}
	
}
