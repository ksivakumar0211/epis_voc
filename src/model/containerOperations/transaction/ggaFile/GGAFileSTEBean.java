package model.containerOperations.transaction.ggaFile;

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
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name = "CT_T_GGA_ST")
public class GGAFileSTEBean implements  Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String gga_srl_no;
	
	@Temporal(TemporalType.DATE)
	private Date tran_date; 
	@Transient private String tran_date_s;
	
	private String container_no;
	private String container_size;
	private String loading_status;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_in_date_time;
	@Transient private String gate_in_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_in_date_time;
	@Transient private String sical_in_date_time_s;
	
	private String party_cd;
	@Transient private String party_name;
	
	private String sical_line_code;
	private String sical_line_name;
	
	private String terminal_operator;
	private String imp_exp_trns;
	private String foreign_coastal_flag; 
	private String in_port_status; 
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;

	public String getGga_srl_no() {
		return gga_srl_no;
	}

	public void setGga_srl_no(String gga_srl_no) {
		this.gga_srl_no = gga_srl_no;
	}

	public Date getTran_date() {
		return tran_date;
	}

	public void setTran_date(Date tran_date) {
		this.tran_date = tran_date;
	}

	public String getTran_date_s() {
		tran_date_s=ModelUtil.dateYYYYToString(this.tran_date);
		return tran_date_s;
	}

	public void setTran_date_s(String tran_date_s) {
		this.tran_date_s = tran_date_s;
		this.tran_date=ModelUtil.stringToDateYYYY(tran_date_s);
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getContainer_size() {
		return container_size;
	}

	public void setContainer_size(String container_size) {
		this.container_size = container_size;
	}

	public String getLoading_status() {
		return loading_status;
	}

	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}

	public Date getGate_in_date_time() {
		return gate_in_date_time;
	}

	public void setGate_in_date_time(Date gate_in_date_time) {
		this.gate_in_date_time = gate_in_date_time;
	}

	public String getGate_in_date_time_s() {
		gate_in_date_time_s=ModelUtil.dateTimeYYYYToString(this.gate_in_date_time);
		return gate_in_date_time_s;
	}

	public void setGate_in_date_time_s(String gate_in_date_time_s) {
		this.gate_in_date_time_s = gate_in_date_time_s;
		this.gate_in_date_time=ModelUtil.stringToDateTimeYYYY(gate_in_date_time_s);
	}

	public Date getSical_in_date_time() {
		return sical_in_date_time;
	}

	public void setSical_in_date_time(Date sical_in_date_time) {
		this.sical_in_date_time = sical_in_date_time;
	}

	public String getSical_in_date_time_s() {
		sical_in_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_in_date_time);
		return sical_in_date_time_s;
	}

	public void setSical_in_date_time_s(String sical_in_date_time_s) {
		this.sical_in_date_time_s = sical_in_date_time_s;
		this.sical_in_date_time=ModelUtil.stringToDateTimeYYYY(sical_in_date_time_s);
	}

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getParty_name() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return party_name;
	}

	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}

	public String getSical_line_code() {
		return sical_line_code;
	}

	public void setSical_line_code(String sical_line_code) {
		this.sical_line_code = sical_line_code;
	}

	public String getSical_line_name() {
		return sical_line_name;
	}

	public void setSical_line_name(String sical_line_name) {
		this.sical_line_name = sical_line_name;
	}

	public String getTerminal_operator() {
		return terminal_operator;
	}

	public void setTerminal_operator(String terminal_operator) {
		this.terminal_operator = terminal_operator;
	}

	public String getImp_exp_trns() {
		return imp_exp_trns;
	}

	public void setImp_exp_trns(String imp_exp_trns) {
		this.imp_exp_trns = imp_exp_trns;
	}

	public String getForeign_coastal_flag() {
		return foreign_coastal_flag;
	}

	public void setForeign_coastal_flag(String foreign_coastal_flag) {
		this.foreign_coastal_flag = foreign_coastal_flag;
	}

	public String getIn_port_status() {
		return in_port_status;
	}

	public void setIn_port_status(String in_port_status) {
		this.in_port_status = in_port_status;
	}

	public AgentRegistrationEBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	
}
