package model.equipment.transaction.equipmentHireEndorsement;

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

import model.util.ModelUtil;


@Entity
@Table(name="EQ_ENDORSEMENT_VALUE_VW")
public class EndorsementValueViewEBean implements Serializable{
	
  private static final long serialVersionUID = 1L;
	
	@Id
	private String cfs_no;
	
	private String eq_hire_assm_id,agent_cd,vcn,assess_amt,assess_ser_tax,assess_tds,vessel_name,vessel_no;
	
	private String act_amt,act_ser_tax,act_less_tds,refund_amt,assess_unit_val,act_unit_val,agent_cat,status;
	
	@Transient
	private String refund_amt_abs;
	
	@Transient
	private String assessTotalAmt;
	
	@Transient
	private String actTotalAmt;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cfs_date;
	
	@Transient
	String cfs_date_s;
	
	public String getEq_hire_assm_id() {
		return eq_hire_assm_id;
	}

	public void setEq_hire_assm_id(String eq_hire_assm_id) {
		this.eq_hire_assm_id = eq_hire_assm_id;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getAssess_amt() {
		return assess_amt;
	}

	public void setAssess_amt(String assess_amt) {
		this.assess_amt = assess_amt;
	}

	public String getAssess_ser_tax() {
		return assess_ser_tax;
	}

	public void setAssess_ser_tax(String assess_ser_tax) {
		this.assess_ser_tax = assess_ser_tax;
	}

	public String getAssess_tds() {
		return assess_tds;
	}

	public void setAssess_tds(String assess_tds) {
		this.assess_tds = assess_tds;
	}

	public String getAct_amt() {
		return act_amt;
	}

	public void setAct_amt(String act_amt) {
		this.act_amt = act_amt;
	}

	public String getAct_ser_tax() {
		return act_ser_tax;
	}

	public void setAct_ser_tax(String act_ser_tax) {
		this.act_ser_tax = act_ser_tax;
	}

	
	public String getAct_less_tds() {
		return act_less_tds;
	}

	public void setAct_less_tds(String act_less_tds) {
		this.act_less_tds = act_less_tds;
	}

	public String getRefund_amt() {
		return refund_amt;
	}

	public void setRefund_amt(String refund_amt) {
		this.refund_amt = refund_amt;
	}

	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getRefund_amt_abs() {
		return refund_amt_abs;
	}

	public void setRefund_amt_abs(String refund_amt_abs) {
		this.refund_amt_abs = refund_amt_abs;
	}

	public String getAssessTotalAmt() {
//		if(this.assess_amt != null && this.assess_ser_tax != null)
//		{
//			return String.valueOf((Double.parseDouble(this.assess_amt) + Double.parseDouble(this.assess_ser_tax)));
//		}
		return assessTotalAmt;
	}

	public void setAssessTotalAmt(String assessTotalAmt) {
		this.assessTotalAmt = assessTotalAmt;
	}

	public String getActTotalAmt() {
//		if(this.act_amt != null && this.act_ser_tax != null)
//		{
//		  return String.valueOf((Double.parseDouble(this.act_amt) + Double.parseDouble(this.act_ser_tax)));
//		}
		return actTotalAmt;
	}

	public void setActTotalAmt(String actTotalAmt) {
		this.actTotalAmt = actTotalAmt;
	}

	public String getAssess_unit_val() {
		return assess_unit_val;
	}

	public void setAssess_unit_val(String assess_unit_val) {
		this.assess_unit_val = assess_unit_val;
	}

	public String getAct_unit_val() {
		return act_unit_val;
	}

	public void setAct_unit_val(String act_unit_val) {
		this.act_unit_val = act_unit_val;
	}

	public String getAgent_cat() {
		return agent_cat;
	}

	public void setAgent_cat(String agent_cat) {
		this.agent_cat = agent_cat;
	}

	public Date getCfs_date() {
		return cfs_date;
	}

	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}

	public String getCfs_date_s() {
		return ModelUtil.dateTimeToString(this.cfs_date);	
	}

	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date_s = cfs_date_s;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}	
	
	
	
}
