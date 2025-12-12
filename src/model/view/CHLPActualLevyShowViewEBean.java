package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.transaction.endorsement.EndorsementEBean;
import model.util.ModelUtil;

@Entity
@Table(name = "CHLP_ACTUAL_LEVY_E_VW")
public class CHLPActualLevyShowViewEBean implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String calinv_vcn; 
	private String vessel_no; 
	private String vessel_name; 
	private String shipping_agent;
	private String shipping_agent_nm;
	private String cargo_cd;
	private String cargo_cd_desc;
	@Id private String tran_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date tran_dt;
	@Transient private String tran_dt_s;
	
	private String hook_point;
	private String stevedore_agent;
	private String stevedore_agent_nm;
	
	private String type_of_indent;
	@Transient private String type_of_indent_desc;
	
	private String sp_operation;
	@Transient private String sp_operation_desc;
	
	private String activity_zone_desc;
	private String neture_of_cargo;
	private String op_area_code;
	private String qty;
	private String cnt_final_log;
	private String cnt_log;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "tran_no")
	@Transient private EndorsementEBean end;
	
	
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getShipping_agent() {
		return shipping_agent;
	}
	public void setShipping_agent(String shipping_agent) {
		this.shipping_agent = shipping_agent;
	}
	public String getShipping_agent_nm() {
		return shipping_agent_nm;
	}
	public void setShipping_agent_nm(String shipping_agent_nm) {
		this.shipping_agent_nm = shipping_agent_nm;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	public String getTran_no() {
		return tran_no;
	}
	public void setTran_no(String tran_no) {
		this.tran_no = tran_no;
	}
	public Date getTran_dt() {
		return tran_dt;
	}
	public void setTran_dt(Date tran_dt) {
		this.tran_dt = tran_dt;
	}
	public String getHook_point() {
		return hook_point;
	}
	public void setHook_point(String hook_point) {
		this.hook_point = hook_point;
	}
	public String getStevedore_agent() {
		return stevedore_agent;
	}
	public void setStevedore_agent(String stevedore_agent) {
		this.stevedore_agent = stevedore_agent;
	}
	public String getStevedore_agent_nm() {
		return stevedore_agent_nm;
	}
	public void setStevedore_agent_nm(String stevedore_agent_nm) {
		this.stevedore_agent_nm = stevedore_agent_nm;
	}
	public String getType_of_indent() {
		return type_of_indent;
	}
	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}
	public String getSp_operation() {
		return sp_operation;
	}
	public void setSp_operation(String sp_operation) {
		this.sp_operation = sp_operation;
	}
	public String getActivity_zone_desc() {
		return activity_zone_desc;
	}
	public void setActivity_zone_desc(String activity_zone_desc) {
		this.activity_zone_desc = activity_zone_desc;
	}
	public String getNeture_of_cargo() {
		return neture_of_cargo;
	}
	public void setNeture_of_cargo(String neture_of_cargo) {
		this.neture_of_cargo = neture_of_cargo;
	}
	public String getOp_area_code() {
		return op_area_code;
	}
	public void setOp_area_code(String op_area_code) {
		this.op_area_code = op_area_code;
	}
	public String getQty() {
		return qty;
	}
	public void setQty(String qty) {
		this.qty = qty;
	}
	public String getCnt_final_log() {
		return cnt_final_log;
	}
	public void setCnt_final_log(String cnt_final_log) {
		this.cnt_final_log = cnt_final_log;
	}
	public String getCnt_log() {
		return cnt_log;
	}
	public void setCnt_log(String cnt_log) {
		this.cnt_log = cnt_log;
	}
	public String getTran_dt_s() {
		tran_dt_s=ModelUtil.dateYYYYToString(this.tran_dt);
		return tran_dt_s;
	}
	public void setTran_dt_s(String tran_dt_s) {
		this.tran_dt_s = tran_dt_s;
		this.tran_dt=ModelUtil.stringToDateYYYY(tran_dt_s);
	}
	public EndorsementEBean getEnd() {
		return end;
	}
	public void setEnd(EndorsementEBean end) {
		this.end = end;
	}
	public String getSp_operation_desc() {
		if(this.sp_operation != null)
		{
			if(this.sp_operation.equals("N"))
				return "Normal Operation";
			if(this.sp_operation.equals("Y"))
				return "Special Operation";
		}
		return sp_operation_desc;
	}
	public void setSp_operation_desc(String sp_operation_desc) {
		this.sp_operation_desc = sp_operation_desc;
	}
	public String getType_of_indent_desc() {
		if(this.type_of_indent != null)
		{
			if(this.type_of_indent.equals("N"))
				return "Stevedore";
			if(this.type_of_indent.equals("S"))
				return "Shore";
		}
		return type_of_indent_desc;
	}
	public void setType_of_indent_desc(String type_of_indent_desc) {
		this.type_of_indent_desc = type_of_indent_desc;
	} 
}
