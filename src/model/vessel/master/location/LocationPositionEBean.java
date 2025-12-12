package model.vessel.master.location;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.master.department.CHLPDepartmentEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(LocationPositionPK.class)
@Table(name="VS_MD_LOC_POSITION") 
public class LocationPositionEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String location_cd; 
	@Id private String position_cd; 
	@Id private String department_cd;
	private String loc_cat_cd;
	private String position_name;
	private String del_flag;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	private String delFlagDesc;
	
	@Transient
	private String deptNm;
	
	// Priyanka Starts:Location with Location Position Mapping //
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="loc_cat_cd",referencedColumnName="loc_cat_cd",insertable=false, updatable=false),
				 	@JoinColumn(name="location_cd",referencedColumnName="location_cd",insertable=false, updatable=false)
				  }
				)
	private LocationEBean locationPositionDod;
	
	// Priyanka Ends:Location with Location Position Mapping //
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="department_cd",referencedColumnName="department_id",insertable=false, updatable=false)})
    private CHLPDepartmentEBean  departEBean;
	
	
//	// Ayan Start
//	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "location_cd")
//	@Transient private BerthWiseGangAllotmentHeader gangAllotment;
//	
//	// Ayan End
		
	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getPosition_cd() {
		return position_cd;
	}

	public void setPosition_cd(String position_cd) {
		this.position_cd = position_cd;
	}

	public String getPosition_name() {
		return position_name;
	}

	public void setPosition_name(String position_name) {
		this.position_name = position_name;
	}

	public String getDepartment_cd() {
		return department_cd;
	}

	public void setDepartment_cd(String department_cd) {
		this.department_cd = department_cd;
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
	
	/**
	 * @return the departEBean
	 */
	public CHLPDepartmentEBean getDepartEBean() {
		return departEBean;
	}

	/**
	 * @param departEBean the departEBean to set
	 */
	public void setDepartEBean(CHLPDepartmentEBean departEBean) {
		this.departEBean = departEBean;
	}

	public LocationEBean getLocationPositionDod() {
		return locationPositionDod;
	}

	public void setLocationPositionDod(LocationEBean locationPositionDod) {
		this.locationPositionDod = locationPositionDod;
	}

	public String getLoc_cat_cd() {
		return loc_cat_cd;
	}

	public void setLoc_cat_cd(String loc_cat_cd) {
		this.loc_cat_cd = loc_cat_cd;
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

	public String getDeptNm() {
		if(this.departEBean != null)
			return this.departEBean.getDepartment_name();
		return deptNm;
	}

	public void setDeptNm(String deptNm) {
		this.deptNm = deptNm;
	}

	
	/**
	 * @return the brthEBean
	 */
//	public CHLPDaywiseBerthPriorityEBean getBrthEBean() {
//		return brthEBean;
//	}

	/**
	 * @param brthEBean the brthEBean to set
	 */
//	public void setBrthEBean(CHLPDaywiseBerthPriorityEBean brthEBean) {
//		this.brthEBean = brthEBean;
//	}

}
