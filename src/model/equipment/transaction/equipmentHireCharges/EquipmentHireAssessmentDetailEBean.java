package model.equipment.transaction.equipmentHireCharges;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.transaction.equipmentUsage.EquipmentUsageEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(EquipmentHireAssessmentDetailPK.class)
@Table(name = "EQ_TD_EQUIP_HIRE_ASS")
public class EquipmentHireAssessmentDetailEBean implements Serializable, IAuditEBean{
	private static final long serialVersionUID = 1L;
	
	@Id	private String eq_hire_assm_id;
	@Id	private String hire_assm_srl_no;
	
	private String resource_indent_id,equip_srl_no,equip_type_cd,no_of_equip_req,tonnes_per_hoist,total_tonnes;
	private String no_of_hoist,packages,no_of_hours,no_of_shift,amt,service_tax_amt,less_tds_amt,per_penalty;
	private String penalty_amt,total_amt,income_code,free_days,rate_code,balance_Usage;
	
	@Temporal(TemporalType.DATE)
	private Date start_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_time;	
	
	String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)	
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	String equipTypeDesc;	
	
	@Transient
	String status;
	
	@Transient
	String start_time_s;
	
	@Transient
	String end_time_s;	
	
	@Transient
	String rateDesc;
	
	@Transient
	String uomDesc;
	
	@Transient
	String capacityFrom;
	
	@Transient
	String capacityTo;
	
	@Transient
	String actualUsage;
	
	/* Achintya Start - 25-OCT-2012 
	 * Reason: EDI Modification. 
	 * Task assigned by Subhajit Da (Subhajit Saha) */
	private String cfs_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cfs_date;	
	@Transient
	String cfs_date_s;
	/* Achintya End - 25-OCT-2012 */
	
	@Transient
	String vesselNo;
	
	@Transient
	String vesselName;
	
	@Transient
	String agentName;
	
	@Transient
	String paymentRealizeFlag;	
	
	/* Rittwika Start 16-10-2012*/
	
	private String rate_value;
	
	public String getRate_value() {
		return rate_value;
	}

	public void setRate_value(String rate_value) {
		this.rate_value = rate_value;
	}
	
	/* Rittwika End */
	
	
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="eq_hire_assm_id",referencedColumnName="eq_hire_assm_id",insertable=false, updatable=false)})
	private EquipmentHireAssessmentHeaderEBean hireAssessmentHeader;
	
	
	@OneToMany(mappedBy="hireAssessmentDetail",cascade=CascadeType.ALL)
    private List<EquipmentUsageEBean> equipmentUsage;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	

	public String getEq_hire_assm_id() {
		return eq_hire_assm_id;
	}

	public void setEq_hire_assm_id(String eq_hire_assm_id) {
		this.eq_hire_assm_id = eq_hire_assm_id;
	}

	public String getHire_assm_srl_no() {
		return hire_assm_srl_no;
	}

	public void setHire_assm_srl_no(String hire_assm_srl_no) {
		this.hire_assm_srl_no = hire_assm_srl_no;
	}

	public String getResource_indent_id() {
		return resource_indent_id;
	}

	public void setResource_indent_id(String resource_indent_id) {
		this.resource_indent_id = resource_indent_id;
	}

	public String getEquip_srl_no() {
		return equip_srl_no;
	}

	public void setEquip_srl_no(String equip_srl_no) {
		this.equip_srl_no = equip_srl_no;
	}

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public String getNo_of_equip_req() {
		return no_of_equip_req;
	}

	public void setNo_of_equip_req(String no_of_equip_req) {
		this.no_of_equip_req = no_of_equip_req;
	}

	public String getTonnes_per_hoist() {
		return tonnes_per_hoist;
	}

	public void setTonnes_per_hoist(String tonnes_per_hoist) {
		this.tonnes_per_hoist = tonnes_per_hoist;
	}

	public String getTotal_tonnes() {
		return total_tonnes;
	}

	public void setTotal_tonnes(String total_tonnes) {
		this.total_tonnes = total_tonnes;
	}

	public String getNo_of_hoist() {
		return no_of_hoist;
	}

	public void setNo_of_hoist(String no_of_hoist) {
		this.no_of_hoist = no_of_hoist;
	}

	public String getPackages() {
		return packages;
	}

	public void setPackages(String packages) {
		this.packages = packages;
	}

	public String getNo_of_hours() {
		return no_of_hours;
	}

	public void setNo_of_hours(String no_of_hours) {
		this.no_of_hours = no_of_hours;
	}

	public String getNo_of_shift() {
		return no_of_shift;
	}

	public void setNo_of_shift(String no_of_shift) {
		this.no_of_shift = no_of_shift;
	}

	public String getAmt() {
		return amt;
	}

	public void setAmt(String amt) {
		this.amt = amt;
	}

	public String getService_tax_amt() {
		return service_tax_amt;
	}

	public void setService_tax_amt(String service_tax_amt) {
		this.service_tax_amt = service_tax_amt;
	}

	public String getLess_tds_amt() {
		return less_tds_amt;
	}

	public void setLess_tds_amt(String less_tds_amt) {
		this.less_tds_amt = less_tds_amt;
	}

	public String getPer_penalty() {
		return per_penalty;
	}

	public void setPer_penalty(String per_penalty) {
		this.per_penalty = per_penalty;
	}

	public String getPenalty_amt() {
		return penalty_amt;
	}

	public void setPenalty_amt(String penalty_amt) {
		this.penalty_amt = penalty_amt;
	}

	public String getTotal_amt() {
		return total_amt;
	}

	public void setTotal_amt(String total_amt) {
		this.total_amt = total_amt;
	}

	public String getIncome_code() {
		return income_code;
	}

	public void setIncome_code(String income_code) {
		this.income_code = income_code;
	}

	public String getFree_days() {
		return free_days;
	}

	public void setFree_days(String free_days) {
		this.free_days = free_days;
	}

	public String getRate_code() {
		return rate_code;
	}

	public void setRate_code(String rate_code) {
		this.rate_code = rate_code;
	}

	public Date getStart_time() {
		return start_time;
	}

	public void setStart_time(Date start_time) {
		this.start_time = start_time;
	}

	public Date getEnd_time() {
		return end_time;
	}

	public void setEnd_time(Date end_time) {
		this.end_time = end_time;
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

	public String getEquipTypeDesc() {
		if(this.equipmentDetailsHeaderEBean != null)
		{
			return this.equipmentDetailsHeaderEBean.getEquip_type_desc();
		}
		return equipTypeDesc;
	}

	public void setEquipTypeDesc(String equipTypeDesc) {
		this.equipTypeDesc = equipTypeDesc;
	}

	public String getStart_time_s() {
		return ModelUtil.dateToString(this.start_time);		
	}

	public void setStart_time_s(String start_time_s) {		
		this.start_time = ModelUtil.stringToDate(start_time_s);
	}

	public String getEnd_time_s() {
		return ModelUtil.dateTimeToString(this.end_time);	
	}

	public void setEnd_time_s(String end_time_s) {		
		this.end_time = ModelUtil.stringToDateTime(end_time_s);
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}

	public EquipmentHireAssessmentHeaderEBean getHireAssessmentHeader() {
		return hireAssessmentHeader;
	}

	public void setHireAssessmentHeader(
			EquipmentHireAssessmentHeaderEBean hireAssessmentHeader) {
		this.hireAssessmentHeader = hireAssessmentHeader;
	}

	public String getRateDesc() {
		return rateDesc;
	}

	public void setRateDesc(String rateDesc) {
		this.rateDesc = rateDesc;
	}

	public String getUomDesc() {
		return uomDesc;
	}

	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}

	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public Date getCfs_date() {
		return cfs_date;
	}

	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}

	public String getCfs_date_s() {
		return ModelUtil.dateTimeToString(this.cfs_date);
//		return cfs_date_s;
	}

	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date_s = cfs_date_s;
		this.cfs_date = ModelUtil.stringToDateTime(cfs_date_s);
	}

	public String getCapacityFrom() {
		return capacityFrom;
	}

	public void setCapacityFrom(String capacityFrom) {
		this.capacityFrom = capacityFrom;
	}

	public String getCapacityTo() {
		return capacityTo;
	}

	public void setCapacityTo(String capacityTo) {
		this.capacityTo = capacityTo;
	}

	public List<EquipmentUsageEBean> getEquipmentUsage() {
		return equipmentUsage;
	}

	public void setEquipmentUsage(List<EquipmentUsageEBean> equipmentUsage) {
		this.equipmentUsage = equipmentUsage;
	}

	public String getVesselNo() {
		return vesselNo;
	}

	public void setVesselNo(String vesselNo) {
		this.vesselNo = vesselNo;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getBalance_Usage() {
		return balance_Usage;
	}

	public void setBalance_Usage(String balance_Usage) {
		this.balance_Usage = balance_Usage;
	}

	public String getActualUsage() {
		return actualUsage;
	}

	public void setActualUsage(String actualUsage) {
		this.actualUsage = actualUsage;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentRealizeFlag() {
		return paymentRealizeFlag;
	}

	public void setPaymentRealizeFlag(String paymentRealizeFlag) {
		this.paymentRealizeFlag = paymentRealizeFlag;
	}

	
}
