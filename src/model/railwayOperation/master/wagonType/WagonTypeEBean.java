/*********************************************************************
*
* File Name:				WagonTypeEBean.java
* Date of Creation:		    12-JUL-2012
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

package model.railwayOperation.master.wagonType;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.railwayOperation.master.wagonGroup.WagonGroupEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingDetailEBean;
import model.railwayOperation.transaction.placementForUnloading.PlacementForUnloadingDtlEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.IAuditEBean;

@Entity
@Table(name = "RO_M_WAGON_TYPE")
public class WagonTypeEBean implements IAuditEBean, Serializable {

	
	private static final long serialVersionUID = 1L;

	@Id private String wagon_type_cd; // PK
	
	private String wagon_type_desc;
	private String wagon_group;
	private String no_of_wheel;
	private String chargeable_wt;
	private String del_flag;
	
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	@OneToMany(mappedBy="wagonTypeEBean",cascade=CascadeType.ALL)
	private List<WagonTypeEBean> wagonTypeEBean;
	
	
	public List<WagonTypeEBean> getWagonTypeEBean() {
		return wagonTypeEBean;
	}
	public void setWagonTypeEBean(
			List<WagonTypeEBean> wagonTypeEBean) {
		this.wagonTypeEBean = wagonTypeEBean;
	}
	
	// Priyanka Starts:Mapping with Rake Generation For Wagon Type //
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "wagon_type_cd")
	@Transient private WagonDetailEBean wagonDetailEBean;
			
	// Priyanka Ends:Mapping with Rake Generation For Wagon Type //
			

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "wagon_type_cd")
	@Transient private PlacementForLoadingDetailEBean placementForLoadingDetailEBean;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "wagon_type_cd")
	@Transient private PlacementForUnloadingDtlEBean placementForUnloadingDtlEBean;
	
	
	// Priyanka Starts:Mapping with Wagon Group //
		
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "wagon_group", insertable = false, updatable = false)
	private WagonGroupEBean group;
	
	@Transient private String wagonGroupDesc;
	
	// Priyanka Starts:Mapping with Wagon Group //
	
	public String getWagon_type_cd() {
		return wagon_type_cd;
	}
	public void setWagon_type_cd(String wagon_type_cd) {
		this.wagon_type_cd = wagon_type_cd;
	}
	public String getWagon_type_desc() {
		return wagon_type_desc;
	}
	public void setWagon_type_desc(String wagon_type_desc) {
		this.wagon_type_desc = wagon_type_desc;
	}
	public String getWagon_group() {
		return wagon_group;
	}
	public void setWagon_group(String wagon_group) {
		this.wagon_group = wagon_group;
	}
	public String getNo_of_wheel() {
		return no_of_wheel;
	}
	public void setNo_of_wheel(String no_of_wheel) {
		this.no_of_wheel = no_of_wheel;
	}
	public String getChargeable_wt() {
		return chargeable_wt;
	}
	public void setChargeable_wt(String chargeable_wt) {
		this.chargeable_wt = chargeable_wt;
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
	public WagonDetailEBean getWagonDetailEBean() {
		return wagonDetailEBean;
	}
	public void setWagonDetailEBean(WagonDetailEBean wagonDetailEBean) {
		this.wagonDetailEBean = wagonDetailEBean;
	}
	public WagonGroupEBean getGroup() {
		return group;
	}
	public void setGroup(WagonGroupEBean group) {
		this.group = group;
	}
	public String getWagonGroupDesc() {
		if(this.group != null)
			return this.group.getWagon_group_desc();
		return wagonGroupDesc;
	}
	public void setWagonGroupDesc(String wagonGroupDesc) {
		this.wagonGroupDesc = wagonGroupDesc;
	}
	public PlacementForLoadingDetailEBean getPlacementForLoadingDetailEBean() {
		return placementForLoadingDetailEBean;
	}
	public void setPlacementForLoadingDetailEBean(
			PlacementForLoadingDetailEBean placementForLoadingDetailEBean) {
		this.placementForLoadingDetailEBean = placementForLoadingDetailEBean;
	}
	public PlacementForUnloadingDtlEBean getPlacementForUnloadingDtlEBean() {
		return placementForUnloadingDtlEBean;
	}
	public void setPlacementForUnloadingDtlEBean(
			PlacementForUnloadingDtlEBean placementForUnloadingDtlEBean) {
		this.placementForUnloadingDtlEBean = placementForUnloadingDtlEBean;
	}
	
	
}
		