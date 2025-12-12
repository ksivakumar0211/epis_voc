package model.equipment.master.licenseRate;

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
@Table(name="PO_MH_VEHICLE_TYPE")
public class VehicleTypeEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String vehicle_type_cd;
	private String vehicle_type_desc,del_flag;
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	
	// For LOV in License Rate Master Start
	
	@Transient
	private String equip_type_cd;
	
	@Transient
	private String equip_type_desc;	
	
	// For LOV in License Rate Master End
	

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

	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public String getVehicle_type_cd() {
		return vehicle_type_cd;
	}

	public void setVehicle_type_cd(String vehicle_type_cd) {
		this.vehicle_type_cd = vehicle_type_cd;
	}

	public String getVehicle_type_desc() {
		return vehicle_type_desc;
	}

	public void setVehicle_type_desc(String vehicle_type_desc) {
		this.vehicle_type_desc = vehicle_type_desc;
	}

	// For LOV in License Rate Master Start
	
	public String getEquip_type_cd() {
		return vehicle_type_cd;
	}	

	public String getEquip_type_desc() {
		return vehicle_type_desc;
	}
    
	// For LOV in License Rate Master End
	
	

}
