/*********************************************************************
*
* File Name:				StowagePlanHdrEBean.java
* Date of Creation:		    16-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II; Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package model.portOperation.application.stowagePlan;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.application.dailyTransactionSummary.VesProCalINVEBean;
import model.portOperation.application.stowagePlan.StowagePlanDtlEBean;
import model.portOperation.transaction.dischargePlanning.DischargePlanningEBean;
import model.util.IAuditEBean;


@Entity
@IdClass(StowagePlanHdrPK.class)
@Table(name="PO_TH_STOPLN_PCS") 

public class StowagePlanHdrEBean implements IAuditEBean, Serializable{
private static final long serialVersionUID = 1L;
	
	@Id private String stopln_document_number;
	@Id private String stopln_amendment_number;   //Composite PK
	
	private String record_type; 
	private String vcn;
	private String imo_no; 
	private String call_sign_vessel_code;
	private String voyage_number;
	private String status_flag; 
	private String stopln_closure;
	private String stopln_activity;
	private String created_by;
	private String modified_by; 
	private String pcs_client_time; 
	private String zone_id;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String statusFlagDesc;
	
	
	
	/* ***************************************************
	 * Mapping for StowagePlan Starts Here
	 * ***************************************************/
	
	@OneToMany(mappedBy="stowagePlanHdr",cascade=CascadeType.ALL)
	private List<StowagePlanDtlEBean> stowagePlanDtl;	
	
	/* ****************************************************
	 * Mapping for StowagePlan Ends Here
	 * ****************************************************/
	
	
	//Added By Rittwika Starts
	@OneToMany(mappedBy="stowagePlanningHdr",cascade=CascadeType.ALL)
	private List<DischargePlanningEBean> dischargePlanningDtl;	
	
	public List<DischargePlanningEBean> getDischargePlanningDtl() {
		return dischargePlanningDtl;
	}
	public void setDischargePlanningDtl(List<DischargePlanningEBean> dischargePlanningDtl) {
		this.dischargePlanningDtl = dischargePlanningDtl;
	}
	// Rittwika Ends	
	
	//Added By Rittwika Starts
//	@OneToMany(mappedBy="stowagePlanningHdr",cascade=CascadeType.ALL)
//	private List<StowagePlanningHdrEBean> stowagePlanningDtl;	
//	
//	public List<StowagePlanningHdrEBean> getStowagePlanningDtl() {
//		return stowagePlanningDtl;
//	}
//	public void setStowagePlanningDtl(List<StowagePlanningHdrEBean> stowagePlanningDtl) {
//		this.stowagePlanningDtl = stowagePlanningDtl;
//	}
	// Rittwika Ends	
	
	
	public List<StowagePlanDtlEBean> getStowagePlanDtl() {
		return stowagePlanDtl;
	}
	public void setStowagePlanDtl(List<StowagePlanDtlEBean> stowagePlanDtl) {
		this.stowagePlanDtl = stowagePlanDtl;
	}
	
/*LOV For VCN*/ 
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false,referencedColumnName="calinv_vcn")
	private VesProCalINVEBean vesProCalEBean;
		
	@Transient
	private String calinv_vcn;
	@Transient
	private String imo_number;
	@Transient
	private String call_sign;
	@Transient
	private String vessel_name;
	@Transient
	private String voyage_no;
	//calinv_vcn,call_sign,imo_number,voyage_number,vessel_name
	
	/* Status Flag start */
	
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getImo_number() {
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	public String getCall_sign() {
		return call_sign;
	}
	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getVoyage_no() {
		return voyage_no;
	}
	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}
	public VesProCalINVEBean getVesProCalEBean() {
		return vesProCalEBean;
	}
	public void setVesProCalEBean(VesProCalINVEBean vesProCalEBean) {
		this.vesProCalEBean = vesProCalEBean;
	}
	
	
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	/* Status Flag start */
	
	/*getter setter Start */
	
	public String getStopln_document_number() {
		return stopln_document_number;
	}
	public void setStopln_document_number(String stopln_document_number) {
		this.stopln_document_number = stopln_document_number;
	}
	public String getStopln_amendment_number() {
		return stopln_amendment_number;
	}
	public void setStopln_amendment_number(String stopln_amendment_number) {
		this.stopln_amendment_number = stopln_amendment_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getImo_no() {
		return imo_no;
	}
	public void setImo_no(String imo_no) {
		this.imo_no = imo_no;
	}
	public String getCall_sign_vessel_code() {
		return call_sign_vessel_code;
	}
	public void setCall_sign_vessel_code(String call_sign_vessel_code) {
		this.call_sign_vessel_code = call_sign_vessel_code;
	}
	public String getVoyage_number() {
		return voyage_number;
	}
	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getStopln_closure() {
		return stopln_closure;
	}
	public void setStopln_closure(String stopln_closure) {
		this.stopln_closure = stopln_closure;
	}
	public String getStopln_activity() {
		return stopln_activity;
	}
	public void setStopln_activity(String stopln_activity) {
		this.stopln_activity = stopln_activity;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(String pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	
	
	
	
	
	/*getter setter End */
	

}
