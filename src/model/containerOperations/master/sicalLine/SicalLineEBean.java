package model.containerOperations.master.sicalLine;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.transaction.containerDemandNote.ContainerDemandNoteHdrEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.util.IAuditEBean;
import model.view.CFSGenerationContainerDemandNoteViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
@Table(name="CT_M_SICAL_PORT_AGENT_MAPPING")
public class SicalLineEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String sical_line_code; // PK
	
	private String sical_line_name;	
	private String party_cd;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String party_name;// Added Later // Ayan
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	@Transient private String agentNm;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "sical_line_code")
	@Transient private ContainerDemandNoteHdrEBean contDemandNote;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "sical_line_code")
	@Transient private CFSGenerationContainerDemandNoteViewEBean contDemand;
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "sical_line_code")
	@Transient private ContainerGateInEBean gateIn;

	// Ayan End
	
	public String getSical_line_code() {
		return sical_line_code;
	}
	public void setSical_line_code(String sical_line_code) {
		this.sical_line_code = sical_line_code;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getSical_line_name() {
		return sical_line_name;
	}
	public void setSical_line_name(String sical_line_name) {
		this.sical_line_name = sical_line_name;
	}
	public AgentRegistrationEBean getAgent() {
		return agent;
	}
	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	public String getAgentNm() {
		if (this.agent != null)
		{
			return this.agent.getAgent_nm();
		}
		return agentNm;
	}
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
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
	public ContainerDemandNoteHdrEBean getContDemandNote() {
		return contDemandNote;
	}
	public void setContDemandNote(ContainerDemandNoteHdrEBean contDemandNote) {
		this.contDemandNote = contDemandNote;
	}
	public CFSGenerationContainerDemandNoteViewEBean getContDemand() {
		return contDemand;
	}
	public void setContDemand(CFSGenerationContainerDemandNoteViewEBean contDemand) {
		this.contDemand = contDemand;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public ContainerGateInEBean getGateIn() {
		return gateIn;
	}
	public void setGateIn(ContainerGateInEBean gateIn) {
		this.gateIn = gateIn;
	}
}
