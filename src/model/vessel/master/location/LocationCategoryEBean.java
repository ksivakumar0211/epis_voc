package model.vessel.master.location;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@Table(name="VS_M_LOCATION_CATEGORY") 
public class LocationCategoryEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String loc_cat_cd; // PK
	
	private String loc_cat_desc;
	private String del_flag;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	// Mapping For Detail:Location//
	
	@OneToMany(mappedBy="LocationCategoryHdr",cascade=CascadeType.ALL)
    private List<LocationEBean> location;
	
	// Mapping For Detail:Location//
	
	public String getLoc_cat_cd() {
		return loc_cat_cd;
	}
	public void setLoc_cat_cd(String loc_cat_cd) {
		this.loc_cat_cd = loc_cat_cd;
	}
	public String getLoc_cat_desc() {
		return loc_cat_desc;
	}
	public void setLoc_cat_desc(String loc_cat_desc) {
		this.loc_cat_desc = loc_cat_desc;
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
	public List<LocationEBean> getLocation() {
		return location;
	}
	public void setLocation(List<LocationEBean> location) {
		this.location = location;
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
}
