/*********************************************************************
*
* File Name:				CHLPDesignationVWEBean.java
* Date of Creation:		    02-JUL-2012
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
package model.chlp.master.designation;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmetRoleEBean;

@Entity
@Table(name="CHLP_DESG_VW")
public class CHLPDesignationVWEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7984466155737169040L;
	
	@Id private String designation_id; //PK
	private String designation_name;
	private String short_desg;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "designation_id")
	@Transient private BerthWiseGangAllotmetRoleEBean designationForCurrent;	
	
	/**
	 * @return the designation_id
	 */
	public String getDesignation_id() {
		return designation_id;
	}
	/**
	 * @param designation_id the designation_id to set
	 */
	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	}
	/**
	 * @return the designation_name
	 */
	public String getDesignation_name() {
		return designation_name;
	}
	/**
	 * @param designation_name the designation_name to set
	 */
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}
	/**
	 * @return the short_desg
	 */
	public String getShort_desg() {
		return short_desg;
	}
	/**
	 * @param short_desg the short_desg to set
	 */
	public void setShort_desg(String short_desg) {
		this.short_desg = short_desg;
	}

	public BerthWiseGangAllotmetRoleEBean getDesignationForCurrent() {
		return designationForCurrent;
	}

	public void setDesignationForCurrent(
			BerthWiseGangAllotmetRoleEBean designationForCurrent) {
		this.designationForCurrent = designationForCurrent;
	}
	
}
