package model.vessel.transaction.backLoading;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@Table(name="VS_T_BACK_LOADING")
public class BackLoadingEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String sl_no;    
	private String vcn;   
	private String imp_exp_trns_flg;    
	private String pcs_cargo_cd;    
	private String tot_car_tonn;   
	private String sv_agent_cd;    
	private String origin_country_cd;   
	private String trans_port_cd;   
	private String cargo_dest;    
	private String created_by;   
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;    
	private String modified_by;    
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String zone_id;
	private String party_cd;
	
	
	@Transient
	private String sv_agent_name,pcs_cargo_desc,agent_nm,origin_Country_nm,trans_port_nm,cargo_dest_nm,vessel_no,vessel_name,mv_mt_flag,imp_exp_trns_flgDesc;
	
	
	public String getImp_exp_trns_flgDesc() {
		if(this.imp_exp_trns_flg != null)
		{
			if(this.imp_exp_trns_flg.equals("I"))
				return "Import";
			else 
				if(this.imp_exp_trns_flg.equals("E"))
					return "Export";
				else
					if(this.imp_exp_trns_flg.equals("T"))
						return "Transhipment";
					else
					    return "...";
		}
		
		return imp_exp_trns_flgDesc;
	}
	public void setImp_exp_trns_flgDesc(String imp_exp_trns_flgDesc) {
		this.imp_exp_trns_flgDesc = imp_exp_trns_flgDesc;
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
	public String getMv_mt_flag() {
		return mv_mt_flag;
	}
	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}
	public String getCargo_dest_nm() {
		return cargo_dest_nm;
	}
	public void setCargo_dest_nm(String cargo_dest_nm) {
		this.cargo_dest_nm = cargo_dest_nm;
	}
	public String getOrigin_Country_nm() {
		return origin_Country_nm;
	}
	public void setOrigin_Country_nm(String origin_Country_nm) {
		this.origin_Country_nm = origin_Country_nm;
	}
	public String getTrans_port_nm() {
		return trans_port_nm;
	}
	public void setTrans_port_nm(String trans_port_nm) {
		this.trans_port_nm = trans_port_nm;
	}
	public String getSv_agent_name() {
		return sv_agent_name;
	}
	public void setSv_agent_name(String sv_agent_name) {
		this.sv_agent_name = sv_agent_name;
	}
	public String getPcs_cargo_desc() {
		return pcs_cargo_desc;
	}
	public void setPcs_cargo_desc(String pcs_cargo_desc) {
		this.pcs_cargo_desc = pcs_cargo_desc;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	
	
	
	public String getSl_no() {
		return sl_no;
	}
	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getImp_exp_trns_flg() {
		return imp_exp_trns_flg;
	}
	public void setImp_exp_trns_flg(String imp_exp_trns_flg) {
		this.imp_exp_trns_flg = imp_exp_trns_flg;
	}
	public String getPcs_cargo_cd() {
		return pcs_cargo_cd;
	}
	public void setPcs_cargo_cd(String pcs_cargo_cd) {
		this.pcs_cargo_cd = pcs_cargo_cd;
	}
	public String getTot_car_tonn() {
		return tot_car_tonn;
	}
	public void setTot_car_tonn(String tot_car_tonn) {
		this.tot_car_tonn = tot_car_tonn;
	}
	public String getSv_agent_cd() {
		return sv_agent_cd;
	}
	public void setSv_agent_cd(String sv_agent_cd) {
		this.sv_agent_cd = sv_agent_cd;
	}
	public String getOrigin_country_cd() {
		return origin_country_cd;
	}
	public void setOrigin_country_cd(String origin_country_cd) {
		this.origin_country_cd = origin_country_cd;
	}
	public String getTrans_port_cd() {
		return trans_port_cd;
	}
	public void setTrans_port_cd(String trans_port_cd) {
		this.trans_port_cd = trans_port_cd;
	}
	public String getCargo_dest() {
		return cargo_dest;
	}
	public void setCargo_dest(String cargo_dest) {
		this.cargo_dest = cargo_dest;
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
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}	

	
	
	

}
