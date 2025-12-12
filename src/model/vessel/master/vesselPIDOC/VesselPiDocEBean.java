package model.vessel.master.vesselPIDOC;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@Table(name="VS_M_PI_DOC") 
public class VesselPiDocEBean  implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String pi_cd;      
	private String pi_detail;  
	private String del_flag;            
	private String created_by;          
	@Temporal(TemporalType.TIMESTAMP)
	private Date  created_on;
	
	  public String getPi_cd() {
		return pi_cd;
	}
	public void setPi_cd(String pi_cd) {
		this.pi_cd = pi_cd;
	}
	public String getPi_detail() {
		return pi_detail;
	}
	public void setPi_detail(String pi_detail) {
		this.pi_detail = pi_detail;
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
	private String modified_by;        
	@Temporal(TemporalType.TIMESTAMP)
	private Date  modified_on;  

}
