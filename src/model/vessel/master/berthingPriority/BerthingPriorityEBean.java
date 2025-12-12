package model.vessel.master.berthingPriority;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.vesselType.VesselTypeEBean;


@Entity
@Table(name="VS_M_BERTH_PRIORITY") 
public class BerthingPriorityEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String priority_cd; // PK
	
	private String location_cd;
	private String priority_no;
	private String vsl_type_cd;
	private String iw_ow_flag;
	private String del_flag;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	private String delFlagDesc;
	@Transient
	private String inwardOutwardDesc;
	@Transient
	private String vsl_type_name;
	@Transient
	private String location_name;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vsl_type_cd", insertable = false, updatable = false)
	private VesselTypeEBean vslTypeEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location_cd", insertable = false, updatable = false)
	private LocationEBean locEBean;
	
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

	public String getPriority_cd() {
		return priority_cd;
	}

	public void setPriority_cd(String priority_cd) {
		this.priority_cd = priority_cd;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getPriority_no() {
		return priority_no;
	}

	public void setPriority_no(String priority_no) {
		this.priority_no = priority_no;
	}

	public String getVsl_type_cd() {
		return vsl_type_cd;
	}

	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}

	public String getIw_ow_flag() {
		return iw_ow_flag;
	}

	public void setIw_ow_flag(String iw_ow_flag) {
		this.iw_ow_flag = iw_ow_flag;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getInwardOutwardDesc() {
		if(this.iw_ow_flag != null)
		{
			if(this.iw_ow_flag.equals("I"))
				return "Inward";
			else 
				if(this.iw_ow_flag.equals("O"))
					return "Outward";
				else
					return "...";
		}
		return inwardOutwardDesc;
	}
	

	public void setInwardOutwardDesc(String inwardOutwardDesc) {
		this.inwardOutwardDesc = inwardOutwardDesc;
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

	
	
	public String getVsl_type_name() {
		if (this.vslTypeEBean != null)
		{
			return this.vslTypeEBean.getVsl_type_name();
		}
		return vsl_type_name;
	}

	public void setVsl_type_name(String vsl_type_name) {
		this.vsl_type_name = vsl_type_name;
	}

	public String getLocation_name() {
		if (this.locEBean != null)
		{
			return this.locEBean.getLocation_name();
		}
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}

	public VesselTypeEBean getVslEBean() {
		return vslTypeEBean;
	}

	public void setVslEBean(VesselTypeEBean vslEBean) {
		this.vslTypeEBean = vslEBean;
	}

	public LocationEBean getLocEBean() {
		return locEBean;
	}

	public void setLocEBean(LocationEBean locEBean) {
		this.locEBean = locEBean;
	}

	public VesselTypeEBean getVslTypeEBean() {
		return vslTypeEBean;
	}

	public void setVslTypeEBean(VesselTypeEBean vslTypeEBean) {
		this.vslTypeEBean = vslTypeEBean;
	}
	

}
