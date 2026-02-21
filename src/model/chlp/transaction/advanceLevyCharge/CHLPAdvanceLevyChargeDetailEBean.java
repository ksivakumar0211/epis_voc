/*********************************************************************
*
* File Name:				CHLPAdvanceLevyChargeDetailEBean.java
* Date of Creation:		    16-OCT-2012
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
package model.chlp.transaction.advanceLevyCharge;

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

import model.util.IAuditEBean;

@Entity
@IdClass(CHLPAdvanceLevyChargeDetailPK.class)
@Table(name="CHLP_TD_ADV_LEVY_CHG")
public class CHLPAdvanceLevyChargeDetailEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7653361189134975809L;
	
	@Id private String tran_no;
	@Id private String gl_code;
	private String s_tax;
	private String tds;
	private String rate;
	private String qty_of_cargo;
	private String amt;
	private String created_by;
	
	@Transient
	private String levyAmt;
	@Transient
	private String pfLevyAmt;
	@Transient
	private String trLevyAmt;
	@Transient
	private String levyAmtRate;
	@Transient
	private String pfLevyAmtRate;
	@Transient
	private String trLevyAmtRate;
	
	private String type;


	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;	
	
	private String payment_mode;
	
	@Transient
	private String paymentModeDesc;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="tran_no",referencedColumnName="tran_no",insertable=false, updatable=false)
				  }
				)
	private AdvanceLevyChargeEBean levyHeader;
	
	/* Achintya Start - 19102012 */
	@Transient
	private String assesmentType; 
	/* Achintya End - 19102012 */
	
	public String getTran_no() {
		return tran_no;
	}

	public void setTran_no(String tran_no) {
		this.tran_no = tran_no;
	}

	public String getGl_code() {
		return gl_code;
	}

	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}

	public String getS_tax() {
		return s_tax;
	}

	public void setS_tax(String s_tax) {
		this.s_tax = s_tax;
	}

	public String getTds() {
		return tds;
	}

	public void setTds(String tds) {
		this.tds = tds;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getQty_of_cargo() {
		return qty_of_cargo;
	}

	public void setQty_of_cargo(String qty_of_cargo) {
		this.qty_of_cargo = qty_of_cargo;
	}

	public String getAmt() {
		return amt;
	}

	public void setAmt(String amt) {
		this.amt = amt;
	}

	public AdvanceLevyChargeEBean getLevyHeader() {
		return levyHeader;
	}

	public void setLevyHeader(AdvanceLevyChargeEBean levyHeader) {
		this.levyHeader = levyHeader;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_by()
	 */
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_by(java.lang.String)
	 */
	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		this.created_by = created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_by()
	 */
	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_by(java.lang.String)
	 */
	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		this.modified_by = modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_on()
	 */
	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_on(java.util.Date)
	 */
	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		this.created_on = created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_on()
	 */
	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return modified_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_on(java.util.Date)
	 */
	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		this.modified_on = modified_on;
	}

	public String getLevyAmt() {
		return levyAmt;
	}

	public void setLevyAmt(String levyAmt) {
		this.levyAmt = levyAmt;
	}

	public String getPfLevyAmt() {
		return pfLevyAmt;
	}

	public void setPfLevyAmt(String pfLevyAmt) {
		this.pfLevyAmt = pfLevyAmt;
	}

	public String getTrLevyAmt() {
		return trLevyAmt;
	}

	public void setTrLevyAmt(String trLevyAmt) {
		this.trLevyAmt = trLevyAmt;
	}

	public String getLevyAmtRate() {
		return levyAmtRate;
	}

	public void setLevyAmtRate(String levyAmtRate) {
		this.levyAmtRate = levyAmtRate;
	}

	public String getPfLevyAmtRate() {
		return pfLevyAmtRate;
	}

	public void setPfLevyAmtRate(String pfLevyAmtRate) {
		this.pfLevyAmtRate = pfLevyAmtRate;
	}

	public String getTrLevyAmtRate() {
		return trLevyAmtRate;
	}

	public void setTrLevyAmtRate(String trLevyAmtRate) {
		this.trLevyAmtRate = trLevyAmtRate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPayment_mode() {
		return payment_mode;
	}

	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}

	public String getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(String paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}

	public String getAssesmentType() {
		if(this.type != null)
		{
			if(this.type.equals("LA"))
			{
				return "Royalty Amount";
			}
			else if(this.type.equals("PFLA"))
			{
				return "Pension Fund Royalty Amount";
			}
			else if(this.type.equals("TRLA"))
			{
				return "Time Rate Royalty Amount";
			}
		}
		return assesmentType;
	}

	public void setAssesmentType(String assesmentType) {
		this.assesmentType = assesmentType;
	}
	
	
}
