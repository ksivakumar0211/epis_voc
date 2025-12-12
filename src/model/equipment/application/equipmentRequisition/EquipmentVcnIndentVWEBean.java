package model.equipment.application.equipmentRequisition;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmentHeaderEBean;


@Entity
@Table(name="EQ_VCN_INDENT_VW")
public class EquipmentVcnIndentVWEBean  implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String calinv_vcn;
	
	private String party_cd,agent_nm,calinv_amendment_number,vessel_name,status_foreign_coastal;

	 /* Rittwika Start */
    private String vessel_no;
    /* Rittwika End */
    
	// Ayan Start
	
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
		private BerthWiseGangAllotmentHeaderEBean gangHeader;
		
		// Ayan End
	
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

	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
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

	public BerthWiseGangAllotmentHeaderEBean getGangHeader() {
		return gangHeader;
	}

	public void setGangHeader(BerthWiseGangAllotmentHeaderEBean gangHeader) {
		this.gangHeader = gangHeader;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}

	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}
	
	
}
