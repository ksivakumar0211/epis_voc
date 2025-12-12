package model.vessel.common;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "VS_M_VSLSERVICE_VW")
public class VslServiceViewEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private String service_cd;
	
	private String service_type_cd;
	private String service_type_desc;
	private String service_desc;
	private String flag_two;
	private String pcs_vsl_service_type_cd;
	private String pcs_service_cd;
	private String pkey;
	
	public String getService_cd() {
		return service_cd;
	}
	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}
	public String getService_type_cd() {
		return service_type_cd;
	}
	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}
	public String getService_type_desc() {
		return service_type_desc;
	}
	public void setService_type_desc(String service_type_desc) {
		this.service_type_desc = service_type_desc;
	}
	public String getService_desc() {
		return service_desc;
	}
	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}
	public String getFlag_two() {
		return flag_two;
	}
	public void setFlag_two(String flag_two) {
		this.flag_two = flag_two;
	}
	public String getPcs_vsl_service_type_cd() {
		return pcs_vsl_service_type_cd;
	}
	public void setPcs_vsl_service_type_cd(String pcs_vsl_service_type_cd) {
		this.pcs_vsl_service_type_cd = pcs_vsl_service_type_cd;
	}
	public String getPcs_service_cd() {
		return pcs_service_cd;
	}
	public void setPcs_service_cd(String pcs_service_cd) {
		this.pcs_service_cd = pcs_service_cd;
	}
	public String getPkey() {
		return pkey;
	}
	public void setPkey(String pkey) {
		this.pkey = pkey;
	}
	

}
