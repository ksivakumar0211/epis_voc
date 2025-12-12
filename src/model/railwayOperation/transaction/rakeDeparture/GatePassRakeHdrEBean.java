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

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingDetailEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="RO_TH_REQ_GATE_PASS_RAKE")
public class GatePassRakeHdrEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_pass_no; 

	private String agent_cd; 
	@Transient private String agent;
	//For Unit Of Measurement(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	//For Unit Of Measurement(ends)
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_pass_sub_date; 
	@Transient private String gate_pass_sub_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_pass_accp_date;
	@Transient private String gate_pass_accp_date_s;
	
	private String remarks;
	private String del_flag;
	private String gate_in_gate_out_pass_flag;
	private String no_of_wagon;
	private String ia_ea_no;
	
	
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String available_wagon_no;
	
	@OneToMany(mappedBy="gatePassReq",cascade=CascadeType.ALL)
    private List<GatePassRakeEBean> detailList;

	public List<GatePassRakeEBean> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<GatePassRakeEBean> detailList) {
		this.detailList = detailList;
	}
	public String getGate_pass_no() {
		return gate_pass_no;
	}
	public void setGate_pass_no(String gate_pass_no) {
		this.gate_pass_no = gate_pass_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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
	public String getAgent() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	public String getGate_pass_sub_date_s() {
		gate_pass_sub_date_s=ModelUtil.dateTimeYYYYToString(this.gate_pass_sub_date);
		return gate_pass_sub_date_s;
	}
	public void setGate_pass_sub_date_s(String gate_pass_sub_date_s) {
		this.gate_pass_sub_date_s = gate_pass_sub_date_s;
		this.gate_pass_sub_date=ModelUtil.stringToDateTimeYYYY(gate_pass_sub_date_s);
	}
	public String getGate_pass_accp_date_s() {
		gate_pass_accp_date_s=ModelUtil.dateTimeYYYYToString(this.gate_pass_accp_date);
		return gate_pass_accp_date_s;
	}
	public void setGate_pass_accp_date_s(String gate_pass_accp_date_s) {
		this.gate_pass_accp_date_s = gate_pass_accp_date_s;
		this.gate_pass_accp_date=ModelUtil.stringToDateTimeYYYY(gate_pass_accp_date_s);
	}
	public Date getGate_pass_sub_date() {
		return gate_pass_sub_date;
	}
	public void setGate_pass_sub_date(Date gate_pass_sub_date) {
		this.gate_pass_sub_date = gate_pass_sub_date;
	}
	public Date getGate_pass_accp_date() {
		return gate_pass_accp_date;
	}
	public void setGate_pass_accp_date(Date gate_pass_accp_date) {
		this.gate_pass_accp_date = gate_pass_accp_date;
	}
	public String getGate_in_gate_out_pass_flag() {
		return gate_in_gate_out_pass_flag;
	}
	public void setGate_in_gate_out_pass_flag(String gate_in_gate_out_pass_flag) {
		this.gate_in_gate_out_pass_flag = gate_in_gate_out_pass_flag;
	}
	public String getNo_of_wagon() {
		return no_of_wagon;
	}
	public void setNo_of_wagon(String no_of_wagon) {
		this.no_of_wagon = no_of_wagon;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getAvailable_wagon_no() {
		return available_wagon_no;
	}
	public void setAvailable_wagon_no(String available_wagon_no) {
		this.available_wagon_no = available_wagon_no;
	}
	
	
	
	
	
}
