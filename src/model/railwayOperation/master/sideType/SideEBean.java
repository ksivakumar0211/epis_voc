/*********************************************************************
*
* File Name:				SideEBean.java
* Date of Creation:		    20-JUL-2012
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

package model.railwayOperation.master.sideType;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.railwayOperation.master.sideType.SideTypeEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingEBean;
import model.railwayOperation.transaction.placementForUnloading.PlacementForUnloadingHdrEBean;
import model.util.IAuditEBean;


@Entity
@Table(name="RO_M_SIDE") 

public class SideEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String side_cd; // PK
	
	private String side_type_cd;
	private String side_desc;
	private String flg_loc;
	private String flg_del;
		
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumn(name = "side_type_cd", insertable = false, updatable = false)
	private SideTypeEBean sidetypeEBean;
	
//	@OneToOne
//	@JoinColumn(name = "side_cd", insertable = false, updatable = false)
//	@Transient private PlacementForLoadingEBean placementForLoadingEBean;
	
	/*@OneToOne
	@JoinColumn(name = "side_cd", insertable = false, updatable = false)
	@Transient private PlacementForUnloadingHdrEBean placementForUnloadingHdrEBean;*/

	public SideTypeEBean getSidetypeEBean() {
		return sidetypeEBean;
	}

	public void setSidetypeEBean(SideTypeEBean sidetypeEBean) {
		this.sidetypeEBean = sidetypeEBean;
	}
	
	public String getSide_cd() {
		return side_cd;
	}
	public void setSide_cd(String side_cd) {
		this.side_cd = side_cd;
	}
	public String getSide_type_cd() {
		return side_type_cd;
	}
	public void setSide_type_cd(String side_type_cd) {
		this.side_type_cd = side_type_cd;
	}
	public String getSide_desc() {
		return side_desc;
	}
	public void setSide_desc(String side_desc) {
		this.side_desc = side_desc;
	}
	public String getFlg_loc() {
		return flg_loc;
	}
	public void setFlg_loc(String flg_loc) {
		this.flg_loc = flg_loc;
	}
	public String getFlg_del() {
		return flg_del;
	}
	public void setFlg_del(String flg_del) {
		this.flg_del = flg_del;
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
	@Transient
	private String side_type_desc;
	public String getSide_type_desc() {
		return side_type_desc;
	}

	public void setSide_type_desc(String side_type_desc) {
		this.side_type_desc = side_type_desc;
	}
	
	@Transient
	private String flgLocDesc;
	
	public String getFlgLocDesc() {
		if(this.flg_loc != null)
		{
			if(this.flg_loc.equals("I"))
				return "Inside";
			else 
				if(this.flg_loc.equals("O"))
					return "Outside";
				else return flgLocDesc;
		}
		return flgLocDesc;
	}

	public void setFlgLocDesc(String flgLocDesc) {
		this.flgLocDesc = flgLocDesc;
	}
	
	@Transient
	private String flgDelDesc;

	public String getFlgDelDesc() {
		if(this.flg_del != null)
			{
				if(this.flg_del.equals("Y"))
					return "Yes";
				else 
					if(this.flg_del.equals("N"))
						return "No";
					else return flgDelDesc;
			}
		return flgDelDesc;
	}

	public void setFlgDelDesc(String flgDelDesc) {
		this.flgDelDesc = flgDelDesc;
	}

//	public PlacementForLoadingEBean getPlacementForLoadingEBean() {
//		return placementForLoadingEBean;
//	}
//
//	public void setPlacementForLoadingEBean(
//			PlacementForLoadingEBean placementForLoadingEBean) {
//		this.placementForLoadingEBean = placementForLoadingEBean;
//	}

/*	public PlacementForUnloadingHdrEBean getPlacementForUnloadingHdrEBean() {
		return placementForUnloadingHdrEBean;
	}

	public void setPlacementForUnloadingHdrEBean(
			PlacementForUnloadingHdrEBean placementForUnloadingHdrEBean) {
		this.placementForUnloadingHdrEBean = placementForUnloadingHdrEBean;
	}*/
	
	
	
}
	