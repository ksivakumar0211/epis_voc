package model.portOperation.transaction.changeOfCargoOwnership;

import java.io.Serializable;
import java.util.Date;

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
import model.portOperation.transaction.cargoChargeAssessmentEntry.PartyViewEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_CARGO_OWNERSHIP_CHANGE") 
public class ChangeOfCargoOwnershipEBean implements IAuditEBean, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String ownership_change_id; //PK
	
	private String ia_ea_no;
	private String item_no;
	
	private String purpose;
	@Transient private String purpose_desc;
	//@Transient private String application_type;
	
/*	public String getApplication_type() {
		return application_type;
	}

	public void setApplication_type(String application_type) {
		this.application_type = application_type;
	}*/

	public String getPurpose_desc() {
		if(this.purpose != null)
		{
			if(this.purpose.equals("I"))
				return "Import";
			 else 
				 if(this.purpose.equals("E"))
						return "Export";
				else
					if(this.purpose.equals("T"))
						return "Transhipment";
				else
					return "...";
		}
		
		return purpose_desc;
	}

	public void setPurpose_desc(String purpose_desc) {
		this.purpose_desc = purpose_desc;
	}

	@Temporal(TemporalType.DATE)
	private Date change_date;
	@Transient private String change_date_s;
	
	private String frm_agent_cd;
	@Transient private String fromAgent;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "frm_agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegViewFromAgent;
	
	private String to_agent_cd;
	@Transient private String toAgent;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegViewToAgent;

	
	private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	private String line_no;
	private String sub_line_no;
	private String sb_no;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient private String sb_date_s;
	
	private String ownership_change_closure;
	private String ownership_change_activity;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String zone_id;

	
	
	
	public String getOwnership_change_id() {
		return ownership_change_id;
	}

	public void setOwnership_change_id(String ownership_change_id) {
		this.ownership_change_id = ownership_change_id;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public Date getChange_date() {
		return change_date;
	}

	public void setChange_date(Date change_date) {
		this.change_date = change_date;
	}

	public String getChange_date_s() {
		change_date_s=ModelUtil.dateToString(this.change_date);
		return change_date_s;
	}

	public void setChange_date_s(String change_date_s) {
		this.change_date_s = change_date_s;
		this.change_date=ModelUtil.stringToDate(change_date_s);
	}

	public String getFrm_agent_cd() {
		return frm_agent_cd;
	}

	public void setFrm_agent_cd(String frm_agent_cd) {
		this.frm_agent_cd = frm_agent_cd;
	}

	public String getTo_agent_cd() {
		return to_agent_cd;
	}

	public void setTo_agent_cd(String to_agent_cd) {
		this.to_agent_cd = to_agent_cd;
	}

	public String getIgm_no() {
		return igm_no;
	}

	
	public String getFromAgent() {
		if (this.agentRegViewFromAgent != null)
		{
			return this.agentRegViewFromAgent.getAgent_nm();
		}
		return fromAgent;
	}

	public void setFromAgent(String fromAgent) {
		this.fromAgent = fromAgent;
	}

	public AgentRegistrationEBean getAgentRegViewFromAgent() {
		return agentRegViewFromAgent;
	}

	public void setAgentRegViewFromAgent(
			AgentRegistrationEBean agentRegViewFromAgent) {
		this.agentRegViewFromAgent = agentRegViewFromAgent;
	}

	public String getToAgent() {
		if (this.agentRegViewToAgent != null)
		{
			return this.agentRegViewToAgent.getAgent_nm();
		}
		return toAgent;
	}

	public void setToAgent(String toAgent) {
		this.toAgent = toAgent;
	}

	public AgentRegistrationEBean getAgentRegViewToAgent() {
		return agentRegViewToAgent;
	}

	public void setAgentRegViewToAgent(AgentRegistrationEBean agentRegViewToAgent) {
		this.agentRegViewToAgent = agentRegViewToAgent;
	}

	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}

	public Date getIgm_date() {
		return igm_date;
	}

	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}

	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateToString(this.igm_date);
		return igm_date_s;
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDate(igm_date_s);
	}

	public String getLine_no() {
		return line_no;
	}

	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}

	public String getSub_line_no() {
		return sub_line_no;
	}

	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}

	public String getSb_no() {
		return sb_no;
	}

	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}

	public Date getSb_date() {
		return sb_date;
	}

	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}

	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateToString(this.sb_date);
		return sb_date_s;
	}

	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDate(sb_date_s);
	}

	public String getOwnership_change_closure() {
		return ownership_change_closure;
	}

	public void setOwnership_change_closure(String ownership_change_closure) {
		this.ownership_change_closure = ownership_change_closure;
	}

	public String getOwnership_change_activity() {
		return ownership_change_activity;
	}

	public void setOwnership_change_activity(String ownership_change_activity) {
		this.ownership_change_activity = ownership_change_activity;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	
}
