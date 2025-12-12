/*********************************************************************
*
* File Name:				RailwayStationEBean.java
* Date of Creation:		    10-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.railwayOperation.master.railwayStation;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name = "RO_M_STATION")
public class RailwayStationEBean implements IAuditEBean, Serializable {

	
	private static final long serialVersionUID = 1L;

	@Id private String stn_cd; // PK
	
	private String man_stn_cd;
	private String stn_name;
	private String ry_zone;
	private String del_flag;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	private String orDesc;
	@Transient
	private String delFlagDesc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ry_zone", insertable = false, updatable = false)
	private OwingRailwayEBean orEBean;
	
	@OneToMany(mappedBy="railwayStationEBean",cascade=CascadeType.ALL)
	private List<RailwayStationEBean> railwayStationEBean;
	
	
	public List<RailwayStationEBean> getRailwayStationEBean() {
		return railwayStationEBean;
	}
	public void setRailwayStationEBean(
			List<RailwayStationEBean> railwayStationEBean) {
		this.railwayStationEBean = railwayStationEBean;
	}
	// Priyanka Starts:Mapping with Rake Generation For Source Station //
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "stn_cd")
		@Transient private RakeGenerationHdrEBean rakeGenHdrEBean;
	
	// Priyanka Ends:Mapping with Rake Generation For Source Station //
	public String getStn_cd() {
		return stn_cd;
	}
	public void setStn_cd(String stn_cd) {
		this.stn_cd = stn_cd;
	}
	public String getMan_stn_cd() {
		return man_stn_cd;
	}
	public void setMan_stn_cd(String man_stn_cd) {
		this.man_stn_cd = man_stn_cd;
	}
	public String getStn_name() {
		return stn_name;
	}
	public void setStn_name(String stn_name) {
		this.stn_name = stn_name;
	}
	public String getRy_zone() {
		return ry_zone;
	}
	public void setRy_zone(String ry_zone) {
		this.ry_zone = ry_zone;
	}

	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public OwingRailwayEBean getOrEBean() {
		return orEBean;
	}
	public void setOrEBean(OwingRailwayEBean orEBean) {
		this.orEBean = orEBean;
	}
	public String getOrDesc() {
		if (this.orEBean != null)
		{
			return this.orEBean.getOr_desc();
		}
		return orDesc;
	}
	public void setOrDesc(String orDesc) {
		this.orDesc = orDesc;
	}
	public RakeGenerationHdrEBean getRakeGenHdrEBean() {
		return rakeGenHdrEBean;
	}
	public void setRakeGenHdrEBean(RakeGenerationHdrEBean rakeGenHdrEBean) {
		this.rakeGenHdrEBean = rakeGenHdrEBean;
	}
}
