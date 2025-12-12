package model.railwayOperation.transaction.rakeDeparture;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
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
@Table(name="RO_TH_RAKE_DEPARTURE")
public class RakeDepartureHdrEBean  implements IAuditEBean, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String departure_rake_no; 
	private String rake_no; 
	private String gate_pass_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date departure_date; 
	@Transient private String departure_date_s;
	
	private String agent_cd; 
	@Transient private String agentName;
	
	private String remark; 
	private String created_by; 
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	// Wagon Departure Detail
	@OneToMany(mappedBy="rakeDepartureHeader",cascade=CascadeType.ALL)
    private List<RakeDepartureDetailEBean> rakeDepartureDetail;
		
	// Wagon Departure Detail
	@OneToMany(mappedBy="rakeDepartureHeader",cascade=CascadeType.ALL)
    private List<RakeDepartureVesselDetailEBean> vesselDetail;	
	
	// Mapping Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	
	// Maping End
	
	public String getDeparture_rake_no() {
		return departure_rake_no;
	}
	public void setDeparture_rake_no(String departure_rake_no) {
		this.departure_rake_no = departure_rake_no;
	}
	public String getRake_no() {
		return rake_no;
	}
	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}
	public String getGate_pass_no() {
		return gate_pass_no;
	}
	public void setGate_pass_no(String gate_pass_no) {
		this.gate_pass_no = gate_pass_no;
	}
	public Date getDeparture_date() {
		return departure_date;
	}
	public void setDeparture_date(Date departure_date) {
		this.departure_date = departure_date;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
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
	public String getDeparture_date_s() {
		departure_date_s=ModelUtil.dateTimeYYYYToString(this.departure_date);
		return departure_date_s;
	}
	public void setDeparture_date_s(String departure_date_s) {
		this.departure_date_s = departure_date_s;
		this.departure_date=ModelUtil.stringToDateTimeYYYY(this.departure_date_s);
	}
	
	public List<RakeDepartureVesselDetailEBean> getVesselDetail() {
		return vesselDetail;
	}
	public void setVesselDetail(List<RakeDepartureVesselDetailEBean> vesselDetail) {
		this.vesselDetail = vesselDetail;
	}
	public List<RakeDepartureDetailEBean> getRakeDepartureDetail() {
		return rakeDepartureDetail;
	}
	public void setRakeDepartureDetail(
			List<RakeDepartureDetailEBean> rakeDepartureDetail) {
		this.rakeDepartureDetail = rakeDepartureDetail;
	}
	public String getAgentName() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public AgentRegistrationEBean getAgent() {
		return agent;
	}
	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	

	
}
