/*********************************************************************
*
* File Name:				ServiceEBean.java
* Date of Creation:		    23-APR-2012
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

package model.vessel.master.uomclass;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@Table(name="VS_M_UOMCLASS") 

public class UOMClassEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String uom_class_cd; // PK
	
	private String uom_class_desc;
	private String pcs_uom_class_cd;
	private String pcs_uom_class_desc;
	private String del_flag;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_class_cd")
	@Transient private UOMEBean uomEBean;
	
	@OneToMany(mappedBy="uomClassEBean1",cascade=CascadeType.ALL)
	private List<UOMEBean> uomEBean1;
	
	
	public List<UOMEBean> getUomEBean1() {
		return uomEBean1;
	}

	public void setUomEBean1(List<UOMEBean> uomEBean1) {
		this.uomEBean1 = uomEBean1;
	}

	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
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


	@Transient
	private String delFlagDesc;
	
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

	public String getUom_class_cd() {
		return uom_class_cd;
	}

	public void setUom_class_cd(String uom_class_cd) {
		this.uom_class_cd = uom_class_cd;
	}

	public String getUom_class_desc() {
		return uom_class_desc;
	}

	public void setUom_class_desc(String uom_class_desc) {
		this.uom_class_desc = uom_class_desc;
	}

	public String getPcs_uom_class_cd() {
		return pcs_uom_class_cd;
	}

	public void setPcs_uom_class_cd(String pcs_uom_class_cd) {
		this.pcs_uom_class_cd = pcs_uom_class_cd;
	}

	public String getPcs_uom_class_desc() {
		return pcs_uom_class_desc;
	}

	public void setPcs_uom_class_desc(String pcs_uom_class_desc) {
		this.pcs_uom_class_desc = pcs_uom_class_desc;
	}
	
	
	
}
