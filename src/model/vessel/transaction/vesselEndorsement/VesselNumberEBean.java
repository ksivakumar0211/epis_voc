package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@Table(name="VS_T_VESSEL_NUMBER")
public class VesselNumberEBean implements IAuditEBean, Serializable{
	
	private static final long serialVersionUID = 1L;	
	@Id private String calinv_vcn;    
	private String vessel_no;   
	private String voyage_number;   
	private String party_cd;   
	private String flg_sail_out;    
	private String del_flag;    
	private String created_by;   
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;    
	private String modified_by;    
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;    
	private String flag_vsl_allow_without_asst;   
	private String cancel_flag ;   
	private String allow_remarks;   
	private String cancel_remarks;    
	private String cancel_dt;    
	private String zone_id;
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
	public String getVoyage_number() {
		return voyage_number;
	}
	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getFlg_sail_out() {
		return flg_sail_out;
	}
	public void setFlg_sail_out(String flg_sail_out) {
		this.flg_sail_out = flg_sail_out;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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
	public String getFlag_vsl_allow_without_asst() {
		return flag_vsl_allow_without_asst;
	}
	public void setFlag_vsl_allow_without_asst(String flag_vsl_allow_without_asst) {
		this.flag_vsl_allow_without_asst = flag_vsl_allow_without_asst;
	}
	public String getCancel_flag() {
		return cancel_flag;
	}
	public void setCancel_flag(String cancel_flag) {
		this.cancel_flag = cancel_flag;
	}
	public String getAllow_remarks() {
		return allow_remarks;
	}
	public void setAllow_remarks(String allow_remarks) {
		this.allow_remarks = allow_remarks;
	}
	public String getCancel_remarks() {
		return cancel_remarks;
	}
	public void setCancel_remarks(String cancel_remarks) {
		this.cancel_remarks = cancel_remarks;
	}
	public String getCancel_dt() {
		return cancel_dt;
	}
	public void setCancel_dt(String cancel_dt) {
		this.cancel_dt = cancel_dt;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}    

	
	

}
