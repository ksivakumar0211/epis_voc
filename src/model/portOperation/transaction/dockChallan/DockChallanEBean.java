/*********************************************************************
*
* File Name:				DockChallanEBean.java
* Date of Creation:		    20-JULY-2012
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

package model.portOperation.transaction.dockChallan;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.transaction.cargoChargeAssessmentEntry.PartyViewEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_DOCK_CHALLAN_TR") 

public class DockChallanEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	// Added by prosenjit on 19.10.2012,as instructed by Subhabrata da.
	@Transient private String no_of_dc;
	// End of Addition by prosenjit on 19.10.2012,as instructed by Subhabrata da.
	
	@Id private String dc_doc_number; //PK
	
	private String cargo_admision_doc_no; 

	@Temporal(TemporalType.TIMESTAMP)
	private Date admission_date;
	@Transient private String admission_date_s;
	
	private String ea_no; 
	private String item_no; 
	private String sb_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_date;
	@Transient private String sb_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date dc_time;
	@Transient private String dc_time_s;
	
	private String dc_issued_to; 
	private String contact_no; 
	private String party_code; 
	private String vechile_no; 
	private String cargo_code; 
	private String dc_qty; 
	private String uom; 
	private String package_cd; 
	private String zone_id;
	private String dc_clouser; 
	private String dc_activity;
	private String gate_pass_number;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/* Added by Soumita on 15.12.2012 */
	@Transient private String pending_qty;
	/* Adding Ends */
	
	@Transient private String ea_date;			//cargo adm
	@Transient private String admission_qty;		//cargo adm
	@Transient private String uomDesc;				//cargo adm
	@Transient private String packageCodeDesc;		//cargo adm
	@Transient private String cargoDesc;			//cargo adm
	@Transient private String status;					//flag
	@Transient private String partyName;			//party vw
	@Transient private String gatePassHolder;		//gate pass
	
	
	/// One-to-one mapping for LOV added on 19.10.2012 by Prosenjit. ///
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	private PartyViewEBean partyViewEBean;
	public PartyViewEBean getPartyViewEBean() {
		return partyViewEBean;
	}
	public void setPartyViewEBean(PartyViewEBean partyViewEBean) {
		this.partyViewEBean = partyViewEBean;
	}
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_admision_doc_no", insertable = false, updatable = false)
	private CargoAdmissionView150EBean cargoAdmisionView150EBean;
	public CargoAdmissionView150EBean getCargoAdmisionView150EBean() {
		return cargoAdmisionView150EBean;
	}
	public void setCargoAdmisionView150EBean(
			CargoAdmissionView150EBean cargoAdmisionView150EBean) {
		this.cargoAdmisionView150EBean = cargoAdmisionView150EBean;
	}

	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "gate_pass_number", insertable = false, updatable = false)
	private GatePassView181EBean gatePassViewEBean;
	public GatePassView181EBean getGatePassViewEBean() {
		return gatePassViewEBean;
	}
	public void setGatePassViewEBean(GatePassView181EBean gatePassViewEBean) {
		this.gatePassViewEBean = gatePassViewEBean;
	}
	/// One-to-one mapping for LOV end on 19.10.2012 by Prosenjit. ///
	
	// get-set of the transient fields for LOV added on 20.10.2012. //
		
	public String getEa_date() {
		if (this.cargoAdmisionView150EBean != null)
		{
			return this.cargoAdmisionView150EBean.getEa_date();
		}
		return ea_date;
	}
	public void setEa_date(String ea_date) {
		this.ea_date = ea_date;
	}
	public String getAdmission_qty() {
		if (this.cargoAdmisionView150EBean != null)
		{
			return this.cargoAdmisionView150EBean.getAdmission_qty();
		}
		return admission_qty;
	}
	public void setAdmission_qty(String admission_qty) {
		this.admission_qty = admission_qty;
	}
	public String getUomDesc() {
		if (this.cargoAdmisionView150EBean != null)
		{
			return this.cargoAdmisionView150EBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	public String getPackageCodeDesc() {
		if (this.cargoAdmisionView150EBean != null)
		{
			return this.cargoAdmisionView150EBean.getPack_desc();
		}
		return packageCodeDesc;
	}
	public void setPackageCodeDesc(String packageCodeDesc) {
		this.packageCodeDesc = packageCodeDesc;
	}
	public String getCargoDesc() {
		if (this.cargoAdmisionView150EBean != null)
		{
			return this.cargoAdmisionView150EBean.getCargo_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
		
	//-------------------------------
	
	public String getPartyName() {
		if (this.partyViewEBean != null)
		{
			return this.partyViewEBean.getAgent_nm();
		}
		return partyName;
	}
	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}
	//----------------------------------
	public String getGatePassHolder() {
		if (this.gatePassViewEBean != null)
		{
			return this.gatePassViewEBean.getGate_pass_holder();
		}
		return gatePassHolder;
	}
	public void setGatePassHolder(String gatePassHolder) {
		this.gatePassHolder = gatePassHolder;
	}
	
	// End get-set of the transient fields for LOV added on 20.10.2012. //
	
	
	/*public String getCargoDesc() {
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}*/
	/*public String getPackageCodeDesc() {
		return packageCodeDesc;
	}
	public void setPackageCodeDesc(String packageCodeDesc) {
		this.packageCodeDesc = packageCodeDesc;
	}*/
	/*public String getUomDesc() {
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}*/
	/*public String getAdmission_qty() {
		return admission_qty;
	}
	public void setAdmission_qty(String admission_qty) {
		this.admission_qty = admission_qty;
	}*/
	/*public String getEa_date() {
		return ea_date;
	}
	public void setEa_date(String ea_date) {
		this.ea_date = ea_date;
	}*/
	public String getDc_doc_number() {
		return dc_doc_number;
	}
	public void setDc_doc_number(String dc_doc_number) {
		this.dc_doc_number = dc_doc_number;
	}
	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}
	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}
	public Date getAdmission_date() {
		return admission_date;
	}
	public void setAdmission_date(Date admission_date) {
		this.admission_date = admission_date;
	}
	public String getAdmission_date_s() {
		this.admission_date_s = ModelUtil.dateYYYYToString(admission_date);
		return admission_date_s;
	}
	public void setAdmission_date_s(String admission_date_s) {
		this.admission_date_s = admission_date_s;
		this.admission_date = ModelUtil.stringToDateYYYY(admission_date_s);
	}
	public String getEa_no() {
		return ea_no;
	}
	public void setEa_no(String ea_no) {
		this.ea_no = ea_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getSb_date_s() {
		this.sb_date_s = ModelUtil.dateYYYYToString(sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date = ModelUtil.stringToDateYYYY(sb_date_s);
	}
	public Date getDc_time() {
		return dc_time;
	}
	public void setDc_time(Date dc_time) {
		this.dc_time = dc_time;
	}
	public String getDc_time_s() {
		this.dc_time_s = ModelUtil.dateTimeYYYYToString(dc_time);
		return dc_time_s;
	}
	public void setDc_time_s(String dc_time_s) {
		this.dc_time_s = dc_time_s;
		this.dc_time = ModelUtil.stringToDateTimeYYYY(dc_time_s);
	}
	public String getDc_issued_to() {
		return dc_issued_to;
	}
	public void setDc_issued_to(String dc_issued_to) {
		this.dc_issued_to = dc_issued_to;
	}
	public String getContact_no() {
		return contact_no;
	}
	public void setContact_no(String contact_no) {
		this.contact_no = contact_no;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getVechile_no() {
		return vechile_no;
	}
	public void setVechile_no(String vechile_no) {
		this.vechile_no = vechile_no;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getDc_qty() {
		return dc_qty;
	}
	public void setDc_qty(String dc_qty) {
		this.dc_qty = dc_qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getPackage_cd() {
		return package_cd;
	}
	public void setPackage_cd(String package_cd) {
		this.package_cd = package_cd;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getDc_clouser() {
		return dc_clouser;
	}
	public void setDc_clouser(String dc_clouser) {
		this.dc_clouser = dc_clouser;
	}
	public String getDc_activity() {
		return dc_activity;
	}
	public void setDc_activity(String dc_activity) {
		this.dc_activity = dc_activity;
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
	public String getStatus() {
		if(this.dc_activity != null)
		{
			if(this.dc_activity.equalsIgnoreCase("Y"))
				return "Gate in";
			else
				if(this.dc_activity.equalsIgnoreCase("N"))
					return "Not Gate in";
				else
					return "....";
		}
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getGate_pass_number() {
		return gate_pass_number;
	}
	public void setGate_pass_number(String gate_pass_number) {
		this.gate_pass_number = gate_pass_number;
	}
	/*public String getGatePassHolder() {
		return gatePassHolder;
	}
	public void setGatePassHolder(String gatePassHolder) {
		this.gatePassHolder = gatePassHolder;
	}*/
	
	// Added by prosenjit on 19.10.2012,as instructed by Subhabrata da.
	public String getNo_of_dc() {
		return no_of_dc;
	}
	public void setNo_of_dc(String no_of_dc) {
		this.no_of_dc = no_of_dc;
	}
	// End of Addition by prosenjit on 19.10.2012,as instructed by Subhabrata da.
	public String getPending_qty() {
		return pending_qty;
	}
	public void setPending_qty(String pending_qty) {
		this.pending_qty = pending_qty;
	}
	
	
}
