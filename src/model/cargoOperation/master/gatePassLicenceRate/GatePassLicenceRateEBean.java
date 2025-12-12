/*********************************************************************
*
* File Name:				GatePassLicenceRateEBean.java
* Date of Creation:		    21-FEB-2013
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

package model.cargoOperation.master.gatePassLicenceRate;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;


@Entity
@Table(name="PO_M_GATE_PASS_SOR_CR")

public class GatePassLicenceRateEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	//DB fields //
	
	@Id private String rate_id; // PK
	
	private String pass_description;
	private String pass_period;
	private String pass_head_count;
	private String pass_rate;
	/* Added new fields as instructed by Subhabrata Da on 28.03.2013 : Soumita */
	private String in_out;
	private String category_cd;
	/* Adding Ends */
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	
	
	private String gl_code;
	
	
	// Non-DB fields //
	
	@Transient private String passPeriodDesc;
	@Transient private String passHeadCountDesc;
	
	/* Added new transient fields as instructed by Subhabrata Da on 28.03.2013 : Soumita */
	@Transient private String inOutDesc;
	@Transient private String categoryCdDesc;
	/* Adding Ends */
	
	//**************//

	public String getRate_id() {
		return rate_id;
	}

	public void setRate_id(String rate_id) {
		this.rate_id = rate_id;
	}

	public String getPass_description() {
		return pass_description;
	}

	public void setPass_description(String pass_description) {
		this.pass_description = pass_description;
	}

	public String getPass_period() {
		return pass_period;
	}

	public void setPass_period(String pass_period) {
		this.pass_period = pass_period;
	}

	public String getPass_head_count() {
		return pass_head_count;
	}

	public void setPass_head_count(String pass_head_count) {
		this.pass_head_count = pass_head_count;
	}

	public String getPass_rate() {
		return pass_rate;
	}

	public void setPass_rate(String pass_rate) {
		this.pass_rate = pass_rate;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getPassPeriodDesc() {
		if(this.pass_period != null)
		{
			if(this.pass_period.equals("D"))
				return "Per day";
			else 
				if(this.pass_period.equals("A"))
					return "Per annum";
			else 
					if(this.pass_period.equals("E"))
						return "Each";
			else
					return "...";
		}
			return passPeriodDesc;
	}

	public void setPassPeriodDesc(String passPeriodDesc) {
		this.passPeriodDesc = passPeriodDesc;
	}

	public String getPassHeadCountDesc() {
		if(this.pass_head_count != null)
		{
			if(this.pass_head_count.equals("E"))
				return "Each";
			else 
				if(this.pass_head_count.equals("H"))
					return "Per head";
				else
					return "...";
		}
		return passHeadCountDesc;
	}

	public void setPassHeadCountDesc(String passHeadCountDesc) {
		this.passHeadCountDesc = passHeadCountDesc;
	}

	public String getGl_code() {
		return gl_code;
	}

	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}

	public String getIn_out() {
		return in_out;
	}

	public void setIn_out(String in_out) {
		this.in_out = in_out;
	}

	public String getCategory_cd() {
		return category_cd;
	}

	public void setCategory_cd(String category_cd) {
		this.category_cd = category_cd;
	}

	public String getInOutDesc() {
		return inOutDesc;
	}

	public void setInOutDesc(String inOutDesc) {
		this.inOutDesc = inOutDesc;
	}

	public String getCategoryCdDesc() {
		return categoryCdDesc;
	}

	public void setCategoryCdDesc(String categoryCdDesc) {
		this.categoryCdDesc = categoryCdDesc;
	}

	
	
}
