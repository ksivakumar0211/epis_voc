/*********************************************************************
*
* File Name:				CHDDataSheetVCNViewEBean.java
* Date of Creation:		    02-AUG-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent view data maintained in a database.  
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

package model.chlp.transaction.chdDataSheet;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CHLP_VCN_DATA_SHEET_VW")
public class CHDDataSheetVCNViewEBean implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String calinv_vcn; 
	
	private String vessel_no;
	private String party_cd;
	private String agent_nm;
	private String calinv_amendment_number;
	private String vessel_name;
	private String status_foreign_coastal;
	
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getCalinv_amendment_number() {
		return calinv_amendment_number;
	}
	public void setCalinv_amendment_number(String calinv_amendment_number) {
		this.calinv_amendment_number = calinv_amendment_number;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}
	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}
}
