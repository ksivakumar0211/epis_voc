/*********************************************************************
 *
 * File Name:				PartyFunctionCodeEBean.java
 * Date of Creation:		    27-APR-2012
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

package model.portOperation.master.partyFunctionCode;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrEBean;
import model.portOperation.transaction.calinf.CALINFHeaderEBean;

import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentEBean;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name = "PO_M_PARTY_FUNCTION_CODE_PCS")
public class PartyFunctionCodeEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	private String party_func_qualifier_code; // PK
	private String party_func_qualifier_desc;
	private String cmb_srl_no;
	private String man_code;

	private String del_flag;

	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	private String pcs_party_func_qualifier_code;

	@Transient
	private String delFlagDesc;
	
	//Added By Nivedita 25/May/2012
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="party_func_qualifier_code")
    @Transient
	private CargoChargeAssesmentEBean cargoChargeAssesmentEBean;
	//Added By Nivedita 25/May/2012
	
	
	/////////// Prosenjit Start Mapping for VesselAssesmentOfChargeHdrEBean LOV show-edit****************/
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "party_func_qualifier_code")
	@Transient private VesselAssesmentOfChargeHdrEBean vesselAssesmentHeaderEBeanForAgencyQualifierCode;
	
	public VesselAssesmentOfChargeHdrEBean getVesselAssesmentHeaderEBeanForAgencyQualifierCode() {
		return vesselAssesmentHeaderEBeanForAgencyQualifierCode;
	}
	public void setVesselAssesmentHeaderEBeanForAgencyQualifierCode(
			VesselAssesmentOfChargeHdrEBean vesselAssesmentHeaderEBeanForAgencyQualifierCode) {
		this.vesselAssesmentHeaderEBeanForAgencyQualifierCode = vesselAssesmentHeaderEBeanForAgencyQualifierCode;
	}

	/////////// Prosenjit End Mapping for VesselAssesmentOfChargeHdrEBean LOV show-edit****************/
	
	public String getParty_func_qualifier_code() {
		return party_func_qualifier_code;
	}

	public void setParty_func_qualifier_code(String party_func_qualifier_code) {
		this.party_func_qualifier_code = party_func_qualifier_code;
	}

	public String getParty_func_qualifier_desc() {
		return party_func_qualifier_desc;
	}

	public void setParty_func_qualifier_desc(String party_func_qualifier_desc) {
		this.party_func_qualifier_desc = party_func_qualifier_desc;
	}

	public String getMan_code() {
		return man_code;
	}

	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}

	public String getCmb_srl_no() {
		return cmb_srl_no;
	}

	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public String getPcs_party_func_qualifier_code() {
		return pcs_party_func_qualifier_code;
	}

	public void setPcs_party_func_qualifier_code(
			String pcs_party_func_qualifier_code) {
		this.pcs_party_func_qualifier_code = pcs_party_func_qualifier_code;
	}

	public String getDelFlagDesc() {
		if (this.del_flag != null) {
			if (this.del_flag.equals("N"))
				return "Yes";
			else if (this.del_flag.equals("Y"))
				return "No";
			else
				return "...";
		}
		return delFlagDesc;
	}

	public CargoChargeAssesmentEBean getCargoChargeAssesmentEBean() {
		return cargoChargeAssesmentEBean;
	}

	public void setCargoChargeAssesmentEBean(
			CargoChargeAssesmentEBean cargoChargeAssesmentEBean) {
		this.cargoChargeAssesmentEBean = cargoChargeAssesmentEBean;
	}
}