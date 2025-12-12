package model.equipment.transaction.equipmentHireEndorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(EndorseHireDetailPK.class)
@Table(name = "EQ_TD_ENDORSE_HIRE")
public class EndorseHireDetailEBean implements Serializable, IAuditEBean{
	
	private static final long serialVersionUID = 1L;

	@Id private String endorse_no;
	@Id private String eq_hire_assm_id;
	
	private String cfs_no,ass_unit_value,ass_amount,ass_st,ass_tds,act_unit_value,act_amount,act_st;
	private String act_tds,refund_amt,endorsed,remarks,vcn;
	
	/* Achintya Start - 10102012 
	 * Reason: For EDI, as instructed by Subhajit Saha */
	private String payment_mode;
	/* Achintya End - 10102012 */
	
	@Transient
	private String vessel_no,vessel_name;//added by jayanta
	
	@Transient
	private String assessTotalAmt;
	
	@Transient
	private String actTotalAmt;
	
	@Transient
	private String assess_unit_val;
	
	@Transient
	private String act_unit_val;
	
	@Transient
	String cfs_date_s;

	
    String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)	
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
//	@Temporal(TemporalType.TIMESTAMP)
//	private Date refund_date;
//	
//	@Transient
//	String refund_date_s;
	
	@Transient
	private String oldEqHireAssmId; // hold old data if any
	
	@Transient
	private String 	refund_amt_abs;
	
	@Transient
	String paymentRealizeFlag;
	
	/* Rittwika Start */
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", referencedColumnName="calinv_vcn", insertable = false, updatable = false)
	private EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean;
	/* Rittwika End*/
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cfs_no", referencedColumnName="cfs_no", insertable = false, updatable = false)
	private EndorsementValueViewEBean endorsementValueViewEBean;
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="endorse_no",referencedColumnName="endorse_no",insertable=false, updatable=false)})
	private EndorseHireHeaderEBean endorseHireHeader;

	public String getEndorse_no() {
		return endorse_no;
	}

	public void setEndorse_no(String endorse_no) {
		this.endorse_no = endorse_no;
	}

	public String getEq_hire_assm_id() {
		return eq_hire_assm_id;
	}

	public void setEq_hire_assm_id(String eq_hire_assm_id) {
		this.eq_hire_assm_id = eq_hire_assm_id;
	}

	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public String getAss_unit_value() {
		return ass_unit_value;
	}

	public void setAss_unit_value(String ass_unit_value) {
		this.ass_unit_value = ass_unit_value;
	}

	public String getAss_amount() {
		return ass_amount;
	}

	public void setAss_amount(String ass_amount) {
		this.ass_amount = ass_amount;
	}

	public String getAss_st() {
		return ass_st;
	}

	public void setAss_st(String ass_st) {
		this.ass_st = ass_st;
	}

	public String getAss_tds() {
		return ass_tds;
	}

	public void setAss_tds(String ass_tds) {
		this.ass_tds = ass_tds;
	}

	public String getAct_unit_value() {
		return act_unit_value;
	}

	public void setAct_unit_value(String act_unit_value) {
		this.act_unit_value = act_unit_value;
	}

	public String getAct_amount() {
		return act_amount;
	}

	public void setAct_amount(String act_amount) {
		this.act_amount = act_amount;
	}

	public String getAct_st() {
		return act_st;
	}

	public void setAct_st(String act_st) {
		this.act_st = act_st;
	}

	public String getAct_tds() {
		return act_tds;
	}

	public void setAct_tds(String act_tds) {
		this.act_tds = act_tds;
	}

	public String getRefund_amt() {
		return refund_amt;
	}

	public void setRefund_amt(String refund_amt) {
		this.refund_amt = refund_amt;
	}

//	public String getRefund_no() {
//		return refund_no;
//	}
//
//	public void setRefund_no(String refund_no) {
//		this.refund_no = refund_no;
//	}

	public String getEndorsed() {
		return endorsed;
	}

	public void setEndorsed(String endorsed) {
		this.endorsed = endorsed;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

//	public Date getRefund_date() {
//		return refund_date;
//	}
//
//	public void setRefund_date(Date refund_date) {
//		this.refund_date = refund_date;
//	}
//
//	public String getRefund_date_s() {
//		return ModelUtil.dateTimeToString(this.refund_date);
//	}
//
//	public void setRefund_date_s(String refund_date_s) {
//		this.refund_date = ModelUtil.stringToDateTime(refund_date_s);		
//	}

	public EndorseHireHeaderEBean getEndorseHireHeader() {
		return endorseHireHeader;
	}

	public void setEndorseHireHeader(EndorseHireHeaderEBean endorseHireHeader) {
		this.endorseHireHeader = endorseHireHeader;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}


	public String getOldEqHireAssmId() {
		return oldEqHireAssmId;
	}

	public void setOldEqHireAssmId(String oldEqHireAssmId) {
		this.oldEqHireAssmId = oldEqHireAssmId;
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

	public EquipmentVcnIndentVWEBean getEquipmentVcnIndentVWEBean() {
		return equipmentVcnIndentVWEBean;
	}

	public void setEquipmentVcnIndentVWEBean(
			EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean) {
		this.equipmentVcnIndentVWEBean = equipmentVcnIndentVWEBean;
	}

	public String getPayment_mode() {
		return payment_mode;
	}

	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}

	public String getRefund_amt_abs() {
		if(this.refund_amt != null)
		{
			return String.valueOf(Math.abs(Float.parseFloat((this.refund_amt))));
		}
		return refund_amt_abs;
	}

	public void setRefund_amt_abs(String refund_amt_abs) {
		this.refund_amt_abs = refund_amt_abs;
	}
	
	public String getAssessTotalAmt() {
		if(this.ass_amount != null && this.ass_st != null)
		{
			return String.valueOf((Double.parseDouble(this.ass_amount) + Double.parseDouble(this.ass_st)));
		}
		return assessTotalAmt;
	}

	public void setAssessTotalAmt(String assessTotalAmt) {
		this.assessTotalAmt = assessTotalAmt;
	}

	public String getActTotalAmt() {
		if(this.act_amount != null && this.act_st != null)
		{
		  return String.valueOf((Double.parseDouble(this.act_amount) + Double.parseDouble(this.act_st)));
		}
		return actTotalAmt;
	}

	public void setActTotalAmt(String actTotalAmt) {
		this.actTotalAmt = actTotalAmt;
	}

	public String getAssess_unit_val() {
		if(this.endorsementValueViewEBean != null)
		{
			return this.endorsementValueViewEBean.getAssess_unit_val();
		}
		return assess_unit_val;
	}

	public void setAssess_unit_val(String assess_unit_val) {
		this.assess_unit_val = assess_unit_val;
	}

	public String getAct_unit_val() {
		if(this.endorsementValueViewEBean != null)
		{
			return this.endorsementValueViewEBean.getAct_unit_val();
		}
		return act_unit_val;
	}

	public void setAct_unit_val(String act_unit_val) {
		this.act_unit_val = act_unit_val;
	}

	public EndorsementValueViewEBean getEndorsementValueViewEBean() {
		return endorsementValueViewEBean;
	}

	public void setEndorsementValueViewEBean(
			EndorsementValueViewEBean endorsementValueViewEBean) {
		this.endorsementValueViewEBean = endorsementValueViewEBean;
	}

	public String getCfs_date_s() {
		return cfs_date_s;
	}

	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date_s = cfs_date_s;
	}

	public String getPaymentRealizeFlag() {
		return paymentRealizeFlag;
	}

	public void setPaymentRealizeFlag(String paymentRealizeFlag) {
		this.paymentRealizeFlag = paymentRealizeFlag;
	}	
	
	
	
}
