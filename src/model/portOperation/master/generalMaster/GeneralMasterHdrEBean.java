/*********************************************************************
*
* File Name:				GeneralMasterHdrEBean.java
* Date of Creation:		    16-MAY-2012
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
package model.portOperation.master.generalMaster;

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
@Table(name="PO_M_TABHDR_PCS") 
public class GeneralMasterHdrEBean implements IAuditEBean, Serializable {
	
	  private static final long serialVersionUID = 1L;
	
	  @Id private String tabtype;
	  private String tab_name;
	  private String del_flag;
	 
	  private String created_by;
	  
	  @Temporal(TemporalType.TIMESTAMP) private Date created_on;
	  
	  private String modified_by;
	  
	  @Temporal(TemporalType.TIMESTAMP) private Date modified_on;

	  @Transient String delFlagDesc;
	  
   /* ******************************************************* *
    * Mapping for GeneralMasterDtlEBean Starts Here           *
    * ******************************************************* */
	  @OneToMany(mappedBy="generalMasterHdr",cascade=CascadeType.ALL)
	  private List<GeneralMasterDtlEBean> generalMasterDtl;	  
	  
	  public List<GeneralMasterDtlEBean> getGeneralMasterDtl() {
		return generalMasterDtl;
	  }

	  public void setGeneralMasterDtl(List<GeneralMasterDtlEBean> generalMasterDtl) {
		this.generalMasterDtl = generalMasterDtl;
	  }
   /* ******************************************************** *
    * Mapping for GeneralMasterDtlEBean Starts Here            *
    * ******************************************************** */
	
	  
    // Getters Setters start

	public String getTabtype() {
			return tabtype;
	}
	  
	public void setTabtype(String tabtype) {
		this.tabtype = tabtype;
	}

	public String getTab_name() {
		return tab_name;
	}

	public void setTab_name(String tab_name) {
		this.tab_name = tab_name;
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
	
	public String getDelFlagDesc() {
		if (this.del_flag != null) {
			if (this.del_flag.equals("Y"))
				return "No";
			else if (this.del_flag.equals("N"))
				return "Yes";
			else
				return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	  
	// Getters Setters End	  

}
