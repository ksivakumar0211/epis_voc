/*********************************************************************
*
* File Name:				SideTypeEBean.java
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
@Table(name="RO_M_SIDE_TYPE") 

public class SideTypeEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String side_type_cd; // PK
	
	
	private String side_type_desc;
	private String flg_del;
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@OneToMany(mappedBy="sidetypeEBean",cascade=CascadeType.ALL)
	private List<SideEBean> sideEBean;
	
	
	public List<SideEBean> getSideEBean() {
		return sideEBean;
	}
	public void setSideEBean(
			List<SideEBean> sideEBean) {
		this.sideEBean = sideEBean;
	}
	
	public String getSide_type_cd() {
		return side_type_cd;
	}
	public void setSide_type_cd(String side_type_cd) {
		this.side_type_cd = side_type_cd;
	}
	public String getSide_type_desc() {
		return side_type_desc;
	}
	public void setSide_type_desc(String side_type_desc) {
		this.side_type_desc = side_type_desc;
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
	private String flgDelDesc;
	
	public String getFlgDelDesc() {
		if(this.flg_del != null)
		{
			if(this.flg_del.equals("Y"))
				return "No";
			else 
				if(this.flg_del.equals("N"))
					return "Yes";
				else 
					return "...";
		}
		return flgDelDesc;
	}

	public void setFlgDelDesc(String flgDelDesc) {
		this.flgDelDesc = flgDelDesc;
	}
}