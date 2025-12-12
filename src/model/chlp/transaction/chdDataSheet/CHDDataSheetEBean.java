/*********************************************************************
*
* File Name:				CHDDataSheetEBean.java
* Date of Creation:		    02-AUG-2013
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

package model.chlp.transaction.chdDataSheet;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity
@Table(name="CHLP_DATA_SHEET_WH")
public class CHDDataSheetEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String gang_id; // PK.
	
	private String vcn;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date op_date;
	// NON - DB Field.
	@Transient
	private String op_date_s;
	
	
	private String shift;
	private String berth_code;
	private String mode_of_op;
	private String cargo_cd;
	private String agent_cd;
	private String gang_number;
	private String cargo_qty;
	private String finalize;
	
	
	/* Achintya Start - 07112013 
	 * Type of Change: Add the following filed in the EBean. 
	 * Reason for Change: To Synchronize with DB. (New filed "Datum" added in the Database) and as per Issue/Request
	 * Ref. Issue ID: CH01NOV13_0001 */
	private String datum;
	/* Achintya End - 07112013 */
	
	// NON - DB Field
	@Transient
	private String vesselNo, vesselName, locationName;
	
	public String getDatum() {
		return datum;
	}
	public void setDatum(String datum) {
		this.datum = datum;
	}
	public String getGang_id() {
		return gang_id;
	}
	public void setGang_id(String gang_id) {
		this.gang_id = gang_id;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public Date getOp_date() {
		return op_date;
	}
	public void setOp_date(Date op_date) {
		this.op_date = op_date;
	}
	public String getOp_date_s() {
		return op_date_s;
	}
	public void setOp_date_s(String op_date_s) {
		this.op_date_s = op_date_s;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getBerth_code() {
		return berth_code;
	}
	public void setBerth_code(String berth_code) {
		this.berth_code = berth_code;
	}
	public String getMode_of_op() {
		return mode_of_op;
	}
	public void setMode_of_op(String mode_of_op) {
		this.mode_of_op = mode_of_op;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getGang_number() {
		return gang_number;
	}
	public void setGang_number(String gang_number) {
		this.gang_number = gang_number;
	}
	public String getCargo_qty() {
		return cargo_qty;
	}
	public void setCargo_qty(String cargo_qty) {
		this.cargo_qty = cargo_qty;
	}
	public String getFinalize() {
		return finalize;
	}
	public void setFinalize(String finalize) {
		this.finalize = finalize;
	}
	public String getVesselNo() {
		return vesselNo;
	}
	public void setVesselNo(String vesselNo) {
		this.vesselNo = vesselNo;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getLocationName() {
		return locationName;
	}
	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}
}
