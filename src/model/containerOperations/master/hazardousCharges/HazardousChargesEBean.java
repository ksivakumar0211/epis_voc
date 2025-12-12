/*********************************************************************
*
* File Name:				HazardousChargesEBean.java
* Date of Creation:		    27-SEP-2012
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


package model.containerOperations.master.hazardousCharges;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.persistence.CascadeType;
import model.util.IAuditEBean;

@Entity
@Table(name="CT_M_SOR_HAZARDOUS_CHARGES")

public class HazardousChargesEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String hazardous_id; // PK
	
	private String charge_for_handling;	
	private String charge_for_rent;
	
	private String 	del_flag ;
	
	private String handling_with_transhipment;
	
	
	public String getHandling_with_transhipment() {
		return handling_with_transhipment;
	}
	public void setHandling_with_transhipment(String handling_with_transhipment) {
		this.handling_with_transhipment = handling_with_transhipment;
	}
	@Transient
	private String delFlagDesc;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	public String getHazardous_id() {
		return hazardous_id;
	}
	public void setHazardous_id(String hazardous_id) {
		this.hazardous_id = hazardous_id;
	}
	public String getCharge_for_handling() {
		return charge_for_handling;
	}
	public void setCharge_for_handling(String charge_for_handling) {
		this.charge_for_handling = charge_for_handling;
	}
	public String getCharge_for_rent() {
		return charge_for_rent;
	}
	public void setCharge_for_rent(String charge_for_rent) {
		this.charge_for_rent = charge_for_rent;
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
	
	
	
	

}
