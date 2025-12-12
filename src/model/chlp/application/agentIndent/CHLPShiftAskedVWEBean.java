/*********************************************************************
*
* File Name:				CHLPShiftAskedVWEBean.java
* Date of Creation:		    25-JUN-2012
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
package model.chlp.application.agentIndent;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CHLP_SHIFT_ASKED_VW")
public class CHLPShiftAskedVWEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -651167674596657127L;
	private String srlno;
	@Id
	private String shift_id;
	private String shift_name;

	/**
	 * @return the srlno
	 */
	public String getSrlno() {
		return srlno;
	}
	/**
	 * @param srlno the srlno to set
	 */
	public void setSrlno(String srlno) {
		this.srlno = srlno;
	}
	/**
	 * @return the shift_id
	 */
	public String getShift_id() {
		return shift_id;
	}
	/**
	 * @param shift_id the shift_id to set
	 */
	public void setShift_id(String shift_id) {
		this.shift_id = shift_id;
	}
	/**
	 * @return the shift_name
	 */
	public String getShift_name() {
		return shift_name;
	}
	/**
	 * @param shift_name the shift_name to set
	 */
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}	

}
