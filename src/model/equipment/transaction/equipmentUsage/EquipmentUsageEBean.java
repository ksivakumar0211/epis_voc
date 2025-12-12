package model.equipment.transaction.equipmentUsage;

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
import model.equipment.transaction.equipmentHireCharges.EquipmentHireAssessmentDetailEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

@Entity
@IdClass(EquipmentUsagePK.class)
@Table(name="EQ_T_EQUIP_USAGE")
public class EquipmentUsageEBean  implements IAuditEBean,Serializable {
	
private static final long serialVersionUID = 1L;
	
	@Id	private String eq_hire_assm_id;
	@Id	private String hire_assm_srl_no; 
 //   @Id private String cfs_no;
	@Id private String usage_srl_no;
	
	private String cfs_no,shift,equip_type_cd,equip_no,location_cd,tran_type,idle_flag,reason_cd,remarks;
	private String tonnes_per_hoist,tons_handled,no_of_hoist,no_of_pack,no_of_hrs,no_of_shifts;
		
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="eq_hire_assm_id",referencedColumnName="eq_hire_assm_id",insertable=false, updatable=false),
		@JoinColumn(name="hire_assm_srl_no", referencedColumnName="hire_assm_srl_no", insertable=false, updatable=false)
	          })
	private EquipmentHireAssessmentDetailEBean hireAssessmentDetail;
	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="location_cd",referencedColumnName="location_cd", insertable=false,updatable=false)
	private LocationEBean locationEBean;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
		
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date from_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date to_time;	
	
    String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)	
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String shiftTypeDesc;
	
	@Transient
	String locationDesc;
	
	@Transient
	String tranTypeDesc;
	
	@Transient
	String from_time_s;
	
	@Transient
	String to_time_s;	
	
	@Transient
	String vesselNo;
	
	@Transient
	String agentName;
	
	@Transient
	String paymentRealizeFlag;	
	
	
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public String getUsage_srl_no() {
		return usage_srl_no;
	}
	public void setUsage_srl_no(String usage_srl_no) {
		this.usage_srl_no = usage_srl_no;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getEquip_type_cd() {
		return equip_type_cd;
	}
	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}
	public String getEquip_no() {
		return equip_no;
	}
	public void setEquip_no(String equip_no) {
		this.equip_no = equip_no;
	}
	public String getLocation_cd() {
		return location_cd;
	}
	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}
	public String getTran_type() {
		return tran_type;
	}
	public void setTran_type(String tran_type) {
		this.tran_type = tran_type;
	}
	public String getIdle_flag() {
		return idle_flag;
	}
	public void setIdle_flag(String idle_flag) {
		this.idle_flag = idle_flag;
	}
	public String getReason_cd() {
		return reason_cd;
	}
	public void setReason_cd(String reason_cd) {
		this.reason_cd = reason_cd;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getTonnes_per_hoist() {
		return tonnes_per_hoist;
	}
	public void setTonnes_per_hoist(String tonnes_per_hoist) {
		this.tonnes_per_hoist = tonnes_per_hoist;
	}
	public String getTons_handled() {
		return tons_handled;
	}
	public void setTons_handled(String tons_handled) {
		this.tons_handled = tons_handled;
	}
	public String getNo_of_hoist() {
		return no_of_hoist;
	}
	public void setNo_of_hoist(String no_of_hoist) {
		this.no_of_hoist = no_of_hoist;
	}
	public String getNo_of_pack() {
		return no_of_pack;
	}
	public void setNo_of_pack(String no_of_pack) {
		this.no_of_pack = no_of_pack;
	}
	public String getNo_of_hrs() {
		return no_of_hrs;
	}
	public void setNo_of_hrs(String no_of_hrs) {
		this.no_of_hrs = no_of_hrs;
	}
	public String getNo_of_shifts() {
		return no_of_shifts;
	}
	public void setNo_of_shifts(String no_of_shifts) {
		this.no_of_shifts = no_of_shifts;
	}
	public Date getFrom_time() {
		return from_time;
	}
	public void setFrom_time(Date from_time) {
		this.from_time = from_time;
	}
	public Date getTo_time() {
		return to_time;
	}
	public void setTo_time(Date to_time) {
		this.to_time = to_time;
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
	public String getShiftTypeDesc() {
		if(this.shift != null)
		{
			if(this.shift.equals("1"))
				return "1st Shift";
			else if(this.shift.equals("2"))
				return "2nd Shift";
			else if(this.shift.equals("3"))
				return "3rd Shift";
			else
				return "...";
		}
		return shiftTypeDesc;
	}
	public void setShiftTypeDesc(String shiftTypeDesc) {
		this.shiftTypeDesc = shiftTypeDesc;
	}
	public String getLocationDesc() {
		if(this.locationEBean!=null)
			this.locationDesc=locationEBean.getLocation_name();
		return locationDesc;
	}
	public void setLocationDesc(String locationDesc) {
		this.locationDesc = locationDesc;
	}
	public String getTranTypeDesc() {
		return tranTypeDesc;
	}
	public void setTranTypeDesc(String tranTypeDesc) {
		this.tranTypeDesc = tranTypeDesc;
	}
	public String getFrom_time_s() {
		return ModelUtil.dateTimeToString(this.from_time);		
	}
	public void setFrom_time_s(String from_time_s) {
		this.from_time = ModelUtil.stringToDateTime(from_time_s);		
	}
	public String getTo_time_s() {
		return ModelUtil.dateTimeToString(this.to_time);		
	}
	public void setTo_time_s(String to_time_s) {
		this.to_time = ModelUtil.stringToDateTime(to_time_s);		
	}
	
	public LocationEBean getLocationEBean() {
		return locationEBean;
	}
	public void setLocationEBean(LocationEBean locationEBean) {
		this.locationEBean = locationEBean;
	}
	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}
	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}
	public EquipmentHireAssessmentDetailEBean getHireAssessmentDetail() {
		return hireAssessmentDetail;
	}
	public void setHireAssessmentDetail(
			EquipmentHireAssessmentDetailEBean hireAssessmentDetail) {
		this.hireAssessmentDetail = hireAssessmentDetail;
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
	public String getPaymentRealizeFlag() {
		return paymentRealizeFlag;
	}
	public void setPaymentRealizeFlag(String paymentRealizeFlag) {
		this.paymentRealizeFlag = paymentRealizeFlag;
	}
	
    
}
