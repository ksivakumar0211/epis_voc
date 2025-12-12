/*********************************************************************
*
* File Name:				AdvanceLevyChargeViewEBean.java
* Date of Creation:		    25-SEP-2012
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

package model.chlp.transaction.advanceLevyCharge;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@IdClass(AdvanceLevyChargeViewPK.class)
@Table(name="CHLP_M_ADV_LEVY_CHG_VW")
public class AdvanceLevyChargeViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String op_flag, cargo_cd, neture_of_cargo; /* Composite PK. */
	
	private String rate_amt_shr;
	private String time_rate_shr;
	private String pension_amt_shr;
	private String rate_amt_stv;
	private String time_rate_stv;
	private String pension_amt_stv;
	
	@Transient
	private String decissionVariable; /* This is used for Page Control only (i.e., Stevedore or Shore)*/
	
	public String getOp_flag() {
		return op_flag;
	}
	public void setOp_flag(String op_flag) {
		this.op_flag = op_flag;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getNeture_of_cargo() {
		return neture_of_cargo;
	}
	public void setNeture_of_cargo(String neture_of_cargo) {
		this.neture_of_cargo = neture_of_cargo;
	}
	public String getRate_amt_shr() {
		return rate_amt_shr;
	}
	public void setRate_amt_shr(String rate_amt_shr) {
		this.rate_amt_shr = rate_amt_shr;
	}
	public String getTime_rate_shr() {
		return time_rate_shr;
	}
	public void setTime_rate_shr(String time_rate_shr) {
		this.time_rate_shr = time_rate_shr;
	}
	public String getPension_amt_shr() {
		return pension_amt_shr;
	}
	public void setPension_amt_shr(String pension_amt_shr) {
		this.pension_amt_shr = pension_amt_shr;
	}
	public String getRate_amt_stv() {
		return rate_amt_stv;
	}
	public void setRate_amt_stv(String rate_amt_stv) {
		this.rate_amt_stv = rate_amt_stv;
	}
	public String getTime_rate_stv() {
		return time_rate_stv;
	}
	public void setTime_rate_stv(String time_rate_stv) {
		this.time_rate_stv = time_rate_stv;
	}
	public String getPension_amt_stv() {
		return pension_amt_stv;
	}
	public void setPension_amt_stv(String pension_amt_stv) {
		this.pension_amt_stv = pension_amt_stv;
	}
	public String getDecissionVariable() {
		return decissionVariable;
	}
	public void setDecissionVariable(String decissionVariable) {
		this.decissionVariable = decissionVariable;
	}
}
