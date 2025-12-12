/*********************************************************************
*
* File Name:				DischargePlanningEBean.java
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

package model.portOperation.transaction.dischargePlanning;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.application.stowagePlan.StowagePlanHdrEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(DischargePlanningPK.class)
@Table(name="PO_T_DISCHARGE_TR") 

public class DischargePlanningEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String dtl_sl_number;
	@Id private String stopln_document_number;
	@Id private String stopln_amendment_number; //Composite PK
	
	private String discharge_sequence;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String equipment_status; 
	@Transient private String vessel_row; 
	@Transient private String vessel_sub_tier; 
	@Transient private String discharge_hook_no;
	@Transient private String container_number;
	@Transient private String vessel_bay;
	@Transient private String vessel_tier;
	@Transient private String bl_sb_no;
	@Transient private String deck_hold_indicator;	
	@Transient private String load_hook_no; 
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="stopln_document_number", referencedColumnName="stopln_document_number", insertable=false, updatable=false),
			@JoinColumn(name="stopln_amendment_number", referencedColumnName="stopln_amendment_number", insertable=false, updatable=false)
				})
    private StowagePlanHdrEBean stowagePlanningHdr;
	
	public StowagePlanHdrEBean getStowagePlanningHdr() {
		return stowagePlanningHdr;
	}
	public void setStowagePlanningHdr(StowagePlanHdrEBean stowagePlanningHdr) {
		this.stowagePlanningHdr = stowagePlanningHdr;
	}
	
	public String getDtl_sl_number() {
		return dtl_sl_number;
	}
	public void setDtl_sl_number(String dtl_sl_number) {
		this.dtl_sl_number = dtl_sl_number;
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
	public String getDischarge_sequence() {
		return discharge_sequence;
	}
	public void setDischarge_sequence(String discharge_sequence) {
		this.discharge_sequence = discharge_sequence;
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
	public String getEquipment_status() {
		return equipment_status;
	}
	public void setEquipment_status(String equipment_status) {
		this.equipment_status = equipment_status;
	}
	public String getVessel_row() {
		return vessel_row;
	}
	public void setVessel_row(String vessel_row) {
		this.vessel_row = vessel_row;
	}
	public String getVessel_sub_tier() {
		return vessel_sub_tier;
	}
	public void setVessel_sub_tier(String vessel_sub_tier) {
		this.vessel_sub_tier = vessel_sub_tier;
	}
	public String getDischarge_hook_no() {
		return discharge_hook_no;
	}
	public void setDischarge_hook_no(String discharge_hook_no) {
		this.discharge_hook_no = discharge_hook_no;
	}
	public String getContainer_number() {
		return container_number;
	}
	public void setContainer_number(String container_number) {
		this.container_number = container_number;
	}
	public String getVessel_bay() {
		return vessel_bay;
	}
	public void setVessel_bay(String vessel_bay) {
		this.vessel_bay = vessel_bay;
	}
	public String getVessel_tier() {
		return vessel_tier;
	}
	public void setVessel_tier(String vessel_tier) {
		this.vessel_tier = vessel_tier;
	}
	public String getBl_sb_no() {
		return bl_sb_no;
	}
	public void setBl_sb_no(String bl_sb_no) {
		this.bl_sb_no = bl_sb_no;
	}
	public String getDeck_hold_indicator() {
		return deck_hold_indicator;
	}
	public void setDeck_hold_indicator(String deck_hold_indicator) {
		this.deck_hold_indicator = deck_hold_indicator;
	}
	public String getLoad_hook_no() {
		return load_hook_no;
	}
	public void setLoad_hook_no(String load_hook_no) {
		this.load_hook_no = load_hook_no;
	}
}
