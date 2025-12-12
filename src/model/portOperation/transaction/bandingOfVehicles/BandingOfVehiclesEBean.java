package model.portOperation.transaction.bandingOfVehicles;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;



@Entity
@Table(name="PO_T_BANDING")
public class BandingOfVehiclesEBean  implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;		
	
	@Id private String banding_id;  		//PK			
	
	private String banding_type; 
	@Transient
	private String bandingTypeDesc;
	
	private String banned_person_nm; 
	private String bannded_person_id_type; 	
	private String bannded_person_id; 
	private String banned_vech_no; 
	private String banned_vech_engine_no; 	
	private String banned_vech_chassis_no; 	
	
	@Temporal(TemporalType.DATE)
	private Date banned_from_dt;
	@Transient String banned_from_dt_s; 
	
	@Temporal(TemporalType.DATE)
	private Date banned_to_dt;
	@Transient String banned_to_dt_s; 
	
	private String banded_by; 
	private String banding_remarks; 
	private String banned_revoked_by; 	
	private String dis_banding_remarks; 
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/****************Date Field - String TypeCast**************************/
	
	public String getBanned_from_dt_s() {
		return ModelUtil.dateYYYYToString(this.banned_from_dt);		
	}

	public void setBanned_from_dt_s(String banned_from_dt_s) {
		this.banned_from_dt=ModelUtil.stringToDateYYYY(banned_from_dt_s);	
		this.banned_from_dt_s = banned_from_dt_s;
	}
	public String getBanned_to_dt_s() {
		return ModelUtil.dateYYYYToString(this.banned_to_dt);		
	}

	public void setBanned_to_dt_s(String banned_to_dt_s) {
		this.banned_to_dt=ModelUtil.stringToDateYYYY(banned_to_dt_s);	
		this.banned_to_dt_s = banned_to_dt_s;
	}
	/****************End of Date Field - String TypeCast**************************/
	
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/
	public String getBandingTypeDesc() {
		if(this.banding_type != null)
		{
			if(this.banding_type.equals("P"))
				return "Person";
			else 
				if(this.banding_type.equals("V"))
					return "Vehicle";
				else 
					if(this.banding_type.equals("S"))
						return "--Select--";
				else
					return "...";
		}
		return bandingTypeDesc;
	}

	public void setBandingTypeDesc(String bandingTypeDesc) {
		this.bandingTypeDesc = bandingTypeDesc;
	}
	
	
	/* *****************************************
	 * Drop Down List End
	 * *****************************************/
	
	
	
	//Get-set methods for db fields.
	
	public String getBanding_id() {
		return banding_id;
	}
	public void setBanding_id(String banding_id) {
		this.banding_id = banding_id;
	}
	public String getBanding_type() {
		return banding_type;
	}
	public void setBanding_type(String banding_type) {
		this.banding_type = banding_type;
	}
	public String getBanned_person_nm() {
		return banned_person_nm;
	}
	public void setBanned_person_nm(String banned_person_nm) {
		this.banned_person_nm = banned_person_nm;
	}
	public String getBannded_person_id_type() {
		return bannded_person_id_type;
	}
	public void setBannded_person_id_type(String bannded_person_id_type) {
		this.bannded_person_id_type = bannded_person_id_type;
	}
	public String getBannded_person_id() {
		return bannded_person_id;
	}
	public void setBannded_person_id(String bannded_person_id) {
		this.bannded_person_id = bannded_person_id;
	}
	public String getBanned_vech_no() {
		return banned_vech_no;
	}
	public void setBanned_vech_no(String banned_vech_no) {
		this.banned_vech_no = banned_vech_no;
	}
	public String getBanned_vech_engine_no() {
		return banned_vech_engine_no;
	}
	public void setBanned_vech_engine_no(String banned_vech_engine_no) {
		this.banned_vech_engine_no = banned_vech_engine_no;
	}
	public String getBanned_vech_chassis_no() {
		return banned_vech_chassis_no;
	}
	public void setBanned_vech_chassis_no(String banned_vech_chassis_no) {
		this.banned_vech_chassis_no = banned_vech_chassis_no;
	}
	public Date getBanned_from_dt() {
		return banned_from_dt;
	}
	public void setBanned_from_dt(Date banned_from_dt) {
		this.banned_from_dt = banned_from_dt;
	}
	public Date getBanned_to_dt() {
		return banned_to_dt;
	}
	public void setBanned_to_dt(Date banned_to_dt) {
		this.banned_to_dt = banned_to_dt;
	}
	public String getBanded_by() {
		return banded_by;
	}
	public void setBanded_by(String banded_by) {
		this.banded_by = banded_by;
	}
	public String getBanding_remarks() {
		return banding_remarks;
	}
	public void setBanding_remarks(String banding_remarks) {
		this.banding_remarks = banding_remarks;
	}
	public String getBanned_revoked_by() {
		return banned_revoked_by;
	}
	public void setBanned_revoked_by(String banned_revoked_by) {
		this.banned_revoked_by = banned_revoked_by;
	}
	public String getDis_banding_remarks() {
		return dis_banding_remarks;
	}
	public void setDis_banding_remarks(String dis_banding_remarks) {
		this.dis_banding_remarks = dis_banding_remarks;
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
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	

}
