package model.equipment.transaction.refund;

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
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.transaction.servicePlan.ServicePlanDtlEBean;

@Entity
@Table(name="EQ_TH_REFUND")
public class RefundHdrEBean implements Serializable,IAuditEBean {
    private static final long serialVersionUID = 1L;
	@Id
	private String refund_no; 
	 @Temporal(TemporalType.TIMESTAMP)
	private Date refund_date; 
	@Transient
	private String refund_date_s; 
	
	private String endorse_no;
	 @Temporal(TemporalType.TIMESTAMP)
	private Date endorse_date;
	@Transient
	private String endorse_date_s; 
	
	private String agent_cd; 
	private String tot_refund_amt;
	private String tot_refund_ser_tax;
	private String remarks; 
	private String zone_id;
	
	 private String created_by;
	  @Temporal(TemporalType.TIMESTAMP)
	  private Date created_on;
	  private String modified_by;
	  @Temporal(TemporalType.TIMESTAMP)
	  private Date modified_on;
	  
	  
	  
	  	@Transient
		String agentName,total_service_tax;

		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "agent_cd", referencedColumnName="party_cd", insertable = false, updatable = false)
		private AgentRegistrationEBean agentRegistrationEBean;
		
		
		   
	    @OneToMany(mappedBy="refundHdrEBean",cascade=CascadeType.ALL)
		private List<RefundDtlEBean> refundDtlEBean;
	
	
	public String getRefund_no() {
		return refund_no;
	}
	public void setRefund_no(String refund_no) {
		this.refund_no = refund_no;
	}
	
	public String getEndorse_no() {
		return endorse_no;
	}
	public void setEndorse_no(String endorse_no) {
		this.endorse_no = endorse_no;
	}
	
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getTot_refund_amt() {
		return tot_refund_amt;
	}
	public void setTot_refund_amt(String tot_refund_amt) {
		this.tot_refund_amt = tot_refund_amt;
	}
	public String getTot_refund_ser_tax() {
		return tot_refund_ser_tax;
	}
	public void setTot_refund_ser_tax(String tot_refund_ser_tax) {
		this.tot_refund_ser_tax = tot_refund_ser_tax;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	public Date getRefund_date() {
		return refund_date;
	}
	public void setRefund_date(Date refund_date) {
		this.refund_date = refund_date;
	}
	public String getRefund_date_s() {
		refund_date_s=ModelUtil.dateTimeYYYYToString(this.refund_date);
		return refund_date_s;
	}
	public void setRefund_date_s(String refund_date_s) {
		this.refund_date=ModelUtil.stringToDateTimeYYYY(refund_date_s);
		this.refund_date_s = refund_date_s;
	}
	public Date getEndorse_date() {
		return endorse_date;
	}
	public void setEndorse_date(Date endorse_date) {
		this.endorse_date = endorse_date;
	}
	public String getEndorse_date_s() {
		endorse_date_s=ModelUtil.dateTimeYYYYToString(this.endorse_date);
		return endorse_date_s;
	}
	public void setEndorse_date_s(String endorse_date_s) {
		this.endorse_date=ModelUtil.stringToDateTimeYYYY(endorse_date_s);
		this.endorse_date_s = endorse_date_s;
	}
	public String getAgentName() {
		if(this.agentRegistrationEBean!=null)
			this.agentName=agentRegistrationEBean.getAgent_nm();
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	public List<RefundDtlEBean> getRefundDtlEBean() {
		return refundDtlEBean;
	}
	public void setRefundDtlEBean(List<RefundDtlEBean> refundDtlEBean) {
		this.refundDtlEBean = refundDtlEBean;
	}
	public String getTotal_service_tax() {
		return total_service_tax;
	}
	public void setTotal_service_tax(String total_service_tax) {
		this.total_service_tax = total_service_tax;
	}
	

	

}
