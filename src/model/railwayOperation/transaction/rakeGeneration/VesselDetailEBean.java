package model.railwayOperation.transaction.rakeGeneration;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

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

@Entity
@IdClass(VesselDetailPK.class)
@Table(name="RO_TD_RAKE_VESSEL_DETAIL")
public class VesselDetailEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String rake_no; 
	@Id private String srl_no; 

	private String vessel_no;
	private String vessel_name;
	private String agent_cd;
	
	private String import_export_flag;
	@Transient private String ImportExportFlagDesc; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	@Transient private String agentNm;
	
// Mapping for Agent name : starts //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
		private AgentRegistrationEBean agent;
		
// Mapping for Agent name : ends //
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="rake_no",referencedColumnName="rake_no",insertable=false, updatable=false)
				  }
				)
	private RakeGenerationHdrEBean rakeGenerationHdr;

	/*@NotFound(action=NotFoundAction.IGNORE)
	@ManyToOne(cascade=CascadeType.ALL)
    private RakeGenerationHdrEBean rakeGenerationHdrEBean;*/

	public String getRake_no() {
		return rake_no;
	}


	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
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


	public String getAgent_cd() {
		return agent_cd;
	}


	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}


	public String getImport_export_flag() {
		return import_export_flag;
	}


	public void setImport_export_flag(String import_export_flag) {
		this.import_export_flag = import_export_flag;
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
		return ImportExportFlagDesc;
	}


	public void setImportExportFlagDesc(String importExportFlagDesc) {
		ImportExportFlagDesc = importExportFlagDesc;
	}


	public Date getCreated_on() {
		return created_on;
	}


	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}


	public String getCreated_by() {
		return created_by;
	}


	public void setCreated_by(String created_by) {
		this.created_by = created_by;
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


	public RakeGenerationHdrEBean getRakeGenerationHdr() {
		return rakeGenerationHdr;
	}


	public void setRakeGenerationHdr(RakeGenerationHdrEBean rakeGenerationHdr) {
		this.rakeGenerationHdr = rakeGenerationHdr;
	}


	public String getAgentNm() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return agentNm;
	}


	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}


	public AgentRegistrationEBean getAgent() {
		return agent;
	}


	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}


	public String getSrl_no() {
		return srl_no;
	}


	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}


	/*public RakeGenerationHdrEBean getRakeGenerationHdrEBean() {
		return rakeGenerationHdrEBean;
	}


	public void setRakeGenerationHdrEBean(
			RakeGenerationHdrEBean rakeGenerationHdrEBean) {
		this.rakeGenerationHdrEBean = rakeGenerationHdrEBean;
	}
*/

	
}
