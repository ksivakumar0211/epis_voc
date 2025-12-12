/*********************************************************************
*
* File Name:				GateInPartyViewEBean.java
* Date of Creation:		    04-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database..  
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


package model.portOperation.transaction.gateIn;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.gateInOut.GateInOutEBean;

@Entity
@Table(name="PO_T_PARTY_1VW")
public class GateInPartyViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String party_cd; // PK.
	
	private String agent_nm;

	
	// Prosenjit start on 29.09.2012.
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "party_cd")
			@Transient private GateInOutEBean gateInOutEBeanForGateId;
			
			public GateInOutEBean getGateInOutEBeanForGateId() {
				return gateInOutEBeanForGateId;
			}
			public void setGateInOutEBeanForGateId(
					GateInOutEBean gateInOutEBeanForGateId) {
				this.gateInOutEBeanForGateId = gateInOutEBeanForGateId;
			}
			// Prosenjit end on 29.09.2012.
			
			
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
}
