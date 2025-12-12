/*********************************************************************
*
* File Name:				StowagePlanningHdrEBean.java
* Date of Creation:		    21-AUGUST-2012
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

package model.portOperation.transaction.stowagePlanning;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;


@Entity
@IdClass(StowagePlanningHdrPK.class)
@Table(name="PO_TH_STOWAGE_PLAN") 

public class StowagePlanningHdrEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String stopln_document_number; 
	@Id private String stopln_amendment_number; //Composite PK
	private String record_type;
	private String vcn;
	private String imo_no;
	private String call_sign_vessel_code;
	private String voyage_number;
	private String status_flag;
	private String stopln_closure;
	private String stopln_activity;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP) private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP) private Date modified_on;
	
	@Temporal(TemporalType.TIMESTAMP) private Date pcs_client_time;
	@Transient private String pcs_client_time_s;
	@Temporal(TemporalType.TIMESTAMP) private Date msg_trailer_date;
	@Transient private String msg_trailer_date_s;
	private String zone_id;
	@Transient	private String statusFlagDesc;
	
	/* ***************************************************
	 * Mapping for StowagePlanningDetail Starts Here
	 * ***************************************************/
		
	@OneToMany(mappedBy="stPlHdr",cascade=CascadeType.ALL)
	private List<StowagePlanningDtlEBean> stPlDtl;	
	
	/* ****************************************************
	 * Mapping for StowagePlanningDetail Ends Here
	 * ****************************************************/
	
	public List<StowagePlanningDtlEBean> getStPlDtl() {
		return stPlDtl;
	}
	public void setStPlDtl(List<StowagePlanningDtlEBean> stPlDtl) {
		this.stPlDtl = stPlDtl;
	}	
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
	public Date getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public String getPcs_client_time_s() {
		return pcs_client_time_s;
	}
	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time_s = pcs_client_time_s;
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getMsg_trailer_date_s() {
		return msg_trailer_date_s;
	}
	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date_s = msg_trailer_date_s;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
}
