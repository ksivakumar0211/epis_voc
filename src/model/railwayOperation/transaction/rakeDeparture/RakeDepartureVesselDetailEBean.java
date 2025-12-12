package model.railwayOperation.transaction.rakeDeparture;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(RakeDepartureVesselDetailPK.class)
@Table(name="RO_TD_RAKE_DEPARTURE_VESSEL")
public class RakeDepartureVesselDetailEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String departure_rake_no; 
	@Id private String vessel_no; 
	private String vessel_name; 
	private String import_export_flag; 
	@Transient private String importExportFlagDesc; 
	
	private String agent_cd; 
	@Transient private String agentName; 
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

// Mapping for Agent name : starts //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	
// Mapping for Agent name : ends //
	
	@ManyToOne
	@JoinColumn(name="departure_rake_no",referencedColumnName="departure_rake_no",insertable=false, updatable=false)
	private RakeDepartureHdrEBean rakeDepartureHeader;
	
	
	public String getDeparture_rake_no() {
		return departure_rake_no;
	}

	public void setDeparture_rake_no(String departure_rake_no) {
		this.departure_rake_no = departure_rake_no;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getImport_export_flag() {
		return import_export_flag;
	}

	public void setImport_export_flag(String import_export_flag) {
		this.import_export_flag = import_export_flag;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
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

	public RakeDepartureHdrEBean getRakeDepartureHeader() {
		return rakeDepartureHeader;
	}

	public void setRakeDepartureHeader(RakeDepartureHdrEBean rakeDepartureHeader) {
		this.rakeDepartureHeader = rakeDepartureHeader;
	}

	public String getAgentName() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getImportExportFlagDesc() {
		if(this.import_export_flag != null)
		{
			if(this.import_export_flag.equals("I"))
				return "Import";
			else 
				if(this.import_export_flag.equals("E"))
					return "Export";
				else
					return "...";
		}
		return importExportFlagDesc;
	}

	public void setImportExportFlagDesc(String importExportFlagDesc) {
		this.importExportFlagDesc = importExportFlagDesc;
	}

	public AgentRegistrationEBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}

	
}
