package model.equipment.transaction.equipmentHireEndorsement;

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
import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name = "EQ_TH_ENDORSE_HIRE")
public class EndorseHireHeaderEBean  implements Serializable, IAuditEBean{
	private static final long serialVersionUID = 1L;
	
	@Id
	private String endorse_no;
	
	private String agent_cd,remarks,authorized_by,income_code,zone_id,assessed_tot_amt,assessed_tot_ser_tax,assessed_tot_tds;
	private String actual_tot_amt,actual_tot_ser_tax,actual_tot_tds,tot_refund_amt,agent_category,vcn;
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date endorse_date;
	
	@Transient
	String endorse_date_s;
	
	@Transient
	String agentName;
	
	@Transient
	String tot_refund_amt_abs;
	
	@Transient
	String dummy;
	
	// Added on 29th JULY 2013
	@Transient private String vessel_name;
	@Transient private String vessel_no;
	
	
	@OneToMany(mappedBy="endorseHireHeader",cascade=CascadeType.ALL)
    private List<EndorseHireDetailEBean> endorseHireDetail;
	
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", referencedColumnName="party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	
	//LOV for VCN  Added on 29th JULY 2013
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="vcn",referencedColumnName="calinv_vcn",insertable=false, updatable=false)	
	private EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean;

	public String getEndorse_no() {
		return endorse_no;
	}

	public void setEndorse_no(String endorse_no) {
		this.endorse_no = endorse_no;
	}

//	public String getVcn() {
//		return vcn;
//	}
//
//	public void setVcn(String vcn) {
//		this.vcn = vcn;
//	}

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

	public String getAuthorized_by() {
		return authorized_by;
	}

	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
	}

	public String getIncome_code() {
		return income_code;
	}

	public void setIncome_code(String income_code) {
		this.income_code = income_code;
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

	public Date getEndorse_date() {
		return endorse_date;
	}

	public void setEndorse_date(Date endorse_date) {
		this.endorse_date = endorse_date;
	}

	public String getEndorse_date_s() {
		return ModelUtil.dateTimeToString(this.endorse_date);
	}

	public void setEndorse_date_s(String endorse_date_s) {
		this.endorse_date = ModelUtil.stringToDateTime(endorse_date_s);		
	}

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	
	public String getAgentName() {
		if(this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public List<EndorseHireDetailEBean> getEndorseHireDetail() {
		return endorseHireDetail;
	}

	public void setEndorseHireDetail(List<EndorseHireDetailEBean> endorseHireDetail) {
		this.endorseHireDetail = endorseHireDetail;
	}

	public String getAssessed_tot_amt() {
		return assessed_tot_amt;
	}

	public void setAssessed_tot_amt(String assessed_tot_amt) {
		this.assessed_tot_amt = assessed_tot_amt;
	}

	public String getAssessed_tot_ser_tax() {
		return assessed_tot_ser_tax;
	}

	public void setAssessed_tot_ser_tax(String assessed_tot_ser_tax) {
		this.assessed_tot_ser_tax = assessed_tot_ser_tax;
	}

	public String getAssessed_tot_tds() {
		return assessed_tot_tds;
	}

	public void setAssessed_tot_tds(String assessed_tot_tds) {
		this.assessed_tot_tds = assessed_tot_tds;
	}

	public String getActual_tot_amt() {
		return actual_tot_amt;
	}

	public void setActual_tot_amt(String actual_tot_amt) {
		this.actual_tot_amt = actual_tot_amt;
	}

	public String getActual_tot_ser_tax() {
		return actual_tot_ser_tax;
	}

	public void setActual_tot_ser_tax(String actual_tot_ser_tax) {
		this.actual_tot_ser_tax = actual_tot_ser_tax;
	}

	public String getActual_tot_tds() {
		return actual_tot_tds;
	}

	public void setActual_tot_tds(String actual_tot_tds) {
		this.actual_tot_tds = actual_tot_tds;
	}

	public String getTot_refund_amt() {
		return tot_refund_amt;
	}

	public void setTot_refund_amt(String tot_refund_amt) {
		this.tot_refund_amt = tot_refund_amt;
	}

	public String getTot_refund_amt_abs() {
		if(this.tot_refund_amt != null)
		{
			return String.valueOf(Math.abs(Float.parseFloat((this.tot_refund_amt))));
		}
		return tot_refund_amt_abs;
	}

	public void setTot_refund_amt_abs(String tot_refund_amt_abs) {
		this.tot_refund_amt_abs = tot_refund_amt_abs;
	}

	public String getDummy() {
		return "yes";
	}

	public void setDummy(String dummy) {
		this.dummy = "yes";
	}

	public String getAgent_category() {
		return agent_category;
	}

	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getVessel_name() {
		if(this.equipmentVcnIndentVWEBean != null)
		{
			return this.equipmentVcnIndentVWEBean.getVessel_name();
		}
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getVessel_no() {
		if(this.equipmentVcnIndentVWEBean != null)
		{
			return this.equipmentVcnIndentVWEBean.getVessel_no();
		}
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public EquipmentVcnIndentVWEBean getEquipmentVcnIndentVWEBean() {
		return equipmentVcnIndentVWEBean;
	}

	public void setEquipmentVcnIndentVWEBean(
			EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean) {
		this.equipmentVcnIndentVWEBean = equipmentVcnIndentVWEBean;
	}
	
	
	
}
