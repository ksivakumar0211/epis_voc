/*********************************************************************
*
* File Name:				PortInfoViewEBean.java
* Date of Creation:		    25-MAY-2012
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

package model.portOperation.common;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "PO_VSINFO_VW")
public class PortInfoViewEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id 
	private String imo_number;
	
	private String vessel_no; 
	private String calinv_vcn; 
	private String vessel_name; 
	private String party_cd;
	private String call_sign;
	private String voyage_number;
	
	
	public String getImo_number() {
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getCall_sign() {
		return call_sign;
	}
	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}
	public String getVoyage_number() {
		return voyage_number;
	}
	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}
}
