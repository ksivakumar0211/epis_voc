package model.equipment.transaction.equipmentHireCharges;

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
@Table(name = "EQ_TH_EQUIP_HIRE_ASS")
public class EquipmentHireAssessmentHeaderEBean implements Serializable, IAuditEBean{
private static final long serialVersionUID = 1L;
	
	@Id
	private String eq_hire_assm_id;
	
	private String cfs_no,imp_exp_trans_flag,foreign_costal,resource_indent_id,vcn,agent_cd;
	private String equip_vehicle_flag,outside_port_Flag,grand_amt,authorized_by,zone_id;
		
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/* Achintya Start - 28092012 
	 * Reason: For EDI, as instructed by Subhajit Saha */
	private String payment_mode;
	/* Achintya End - 28092012 */
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cfs_date;
	
	@Transient
	String cfs_date_s;
	
	@Transient
	String agentName;
	
	@Transient
	String equipVehicleFlagDesc;
	
	@Transient
	String impExpTransFlagDesc;
	
	@Transient
	String foreignCostalFlagDesc;
	
	@Transient
	String outsidePortFlagFlagDesc;
	
	@Transient
	String agent_category;
	
	@Transient
	String dummy;
	/* Rittwika Starts */
	@Transient private String vessel_name;
	@Transient private String vessel_no;
	
	//LOV for VCN
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="vcn",referencedColumnName="calinv_vcn",insertable=false, updatable=false)	
	private EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean;
	/* Rittwika Ends*/
	
	public String getDummy() {
		return "yes";
	}

	public void setDummy(String dummy) {
		this.dummy = "yes";
	}
	
	@OneToMany(mappedBy="hireAssessmentHeader",cascade=CascadeType.ALL)
    private List<EquipmentHireAssessmentDetailEBean> hireAssessmentDetail;
	
	//LOV for Licence Id ( AGENT NAME)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", referencedColumnName="party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;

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

	public String getImp_exp_trans_flag() {
		return imp_exp_trans_flag;
	}

	public void setImp_exp_trans_flag(String imp_exp_trans_flag) {
		this.imp_exp_trans_flag = imp_exp_trans_flag;
	}

	public String getForeign_costal() {
		return foreign_costal;
	}

	public void setForeign_costal(String foreign_costal) {
		this.foreign_costal = foreign_costal;
	}

	public String getResource_indent_id() {
		return resource_indent_id;
	}

	public void setResource_indent_id(String resource_indent_id) {
		this.resource_indent_id = resource_indent_id;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getEquip_vehicle_flag() {
		return equip_vehicle_flag;
	}

	public void setEquip_vehicle_flag(String equip_vehicle_flag) {
		this.equip_vehicle_flag = equip_vehicle_flag;
	}

	public String getOutside_port_Flag() {
		return outside_port_Flag;
	}

	public void setOutside_port_Flag(String outside_port_Flag) {
		this.outside_port_Flag = outside_port_Flag;
	}

	public String getGrand_amt() {
		return grand_amt;
	}

	public void setGrand_amt(String grand_amt) {
		this.grand_amt = grand_amt;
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

	public Date getCfs_date() {
		return cfs_date;
	}

	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}

	public String getCfs_date_s() {
		return ModelUtil.dateTimeToString(this.created_on);		
	}

	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date = ModelUtil.stringToDateTime(cfs_date_s);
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

	public String getEquipVehicleFlagDesc() {
		if(this.equip_vehicle_flag != null)
		{
			if(this.equip_vehicle_flag.equals("E"))
				return "Equipment";
			else 
				if(this.equip_vehicle_flag.equals("V"))
					return "Vehicle";
				else
					return "...";
		}
		return equipVehicleFlagDesc;
	}

	public void setEquipVehicleFlagDesc(String equipVehicleFlagDesc) {
		this.equipVehicleFlagDesc = equipVehicleFlagDesc;
	}

	public String getImpExpTransFlagDesc() {
		if(this.imp_exp_trans_flag != null)
		{
			if(this.imp_exp_trans_flag.equals("I"))
				return "Import";
			else 
				if(this.imp_exp_trans_flag.equals("E"))
					return "Export";
				else 
					if(this.imp_exp_trans_flag.equals("T"))
						return "Transhipment";
				else
					return "...";
		}
		return impExpTransFlagDesc;
	}

	public void setImpExpTransFlagDesc(String impExpTransFlagDesc) {
		this.impExpTransFlagDesc = impExpTransFlagDesc;
	}

	public String getForeignCostalFlagDesc() {
		if(this.foreign_costal != null)
		{
			if(this.foreign_costal.equals("F"))
				return "Foreign";
			else 
				if(this.foreign_costal.equals("C"))
					return "Costal";
				else
					return "...";
		}
		return foreignCostalFlagDesc;
	}

	public void setForeignCostalFlagDesc(String foreignCostalFlagDesc) {
		this.foreignCostalFlagDesc = foreignCostalFlagDesc;
	}

	public String getOutsidePortFlagFlagDesc() {
		if(this.outside_port_Flag != null)
		{
			if(this.outside_port_Flag.equals("Y"))
				return "Yes";
			else 
				if(this.outside_port_Flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return outsidePortFlagFlagDesc;
	}

	public void setOutsidePortFlagFlagDesc(String outsidePortFlagFlagDesc) {
		this.outsidePortFlagFlagDesc = outsidePortFlagFlagDesc;
	}

	public List<EquipmentHireAssessmentDetailEBean> getHireAssessmentDetail() {
		return hireAssessmentDetail;
	}

	public void setHireAssessmentDetail(
			List<EquipmentHireAssessmentDetailEBean> hireAssessmentDetail) {
		this.hireAssessmentDetail = hireAssessmentDetail;
	}

	public String getAuthorized_by() {
		return authorized_by;
	}

	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
	}

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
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

	public String getPayment_mode() {
		return payment_mode;
	}

	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}

	public String getAgent_category() {
		return agent_category;
	}

	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	
	
}
