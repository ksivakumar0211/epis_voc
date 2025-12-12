/*********************************************************************
*
* File Name:				PackageCodeEBean.java
* Date of Creation:		    02-MAY-2012
* Author Name:				Prosenjit Dutta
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

package model.portOperation.master.packageCode;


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
@Table(name="PO_M_PACKAGE_PCS") 

public class PackageCodeEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;	
	
	@Id	private String package_code; // PK		 
	
	private String cmb_srl_no;
	private String man_code;
	private String package_desc;
	private String pcs_package_code;
	
	private String del_flag;
	
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	public String getPackage_code() {
		return package_code;
	}

	public void setPackage_code(String package_code) {
		this.package_code = package_code;
	}

	public String getPackage_desc() {
		return package_desc;
	}

	public void setPackage_desc(String package_desc) {
		this.package_desc = package_desc;
	}
	
	public String getPcs_package_code() {
		return pcs_package_code;
	}

	public void setPcs_package_code(String pcs_package_code) {
		this.pcs_package_code = pcs_package_code;
	}
	
	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("Y"))
				return "Yes";
			else 
				if(this.del_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	
	public String getCmb_srl_no() {
		return cmb_srl_no;
	}
	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}
	public String getMan_code() {
		return man_code;
	}
	public void setMan_code(String man_code) {
		this.man_code = man_code;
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
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}