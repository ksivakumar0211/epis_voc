package model.vessel.transaction.agentConversion;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="VS_AGT_CONVT_VW")
public class AgentConvVwEBean implements Serializable {
	
private static final long serialVersionUID = 1L;

	@Id
	private String vsl_no;

	private String calinv_vcn;
	private String prev_agent_code;
	private String prev_agent_name; 
	private String  agent_code;
	private String agent_name;
	@Temporal(TemporalType.TIMESTAMP)
	private Date conv_date;
	@Transient
	private String conv_date_s;
	
	
	public String getVsl_no() {
		return vsl_no;
	}
	public void setVsl_no(String vsl_no) {
		this.vsl_no = vsl_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getPrev_agent_code() {
		return prev_agent_code;
	}
	public void setPrev_agent_code(String prev_agent_code) {
		this.prev_agent_code = prev_agent_code;
	}
	public String getPrev_agent_name() {
		return prev_agent_name;
	}
	public void setPrev_agent_name(String prev_agent_name) {
		this.prev_agent_name = prev_agent_name;
	}
	public String getAgent_code() {
		return agent_code;
	}
	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}
	public String getAgent_name() {
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public Date getConv_date() {
		return conv_date;
	}
	public void setConv_date(Date conv_date) {
		this.conv_date = conv_date;
	}
	public String getConv_date_s() {
		
		conv_date_s=ModelUtil.dateTimeYYYYToString(conv_date);
		return conv_date_s;
	}
	public void setConv_date_s(String conv_date_s) {
		this.conv_date_s = conv_date_s;
		this.conv_date=ModelUtil.stringToDateTimeYYYY(conv_date_s);
	}

}
