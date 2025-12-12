package model.chlp.transaction.endorsement;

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

import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeViewPK;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.IAuditEBean;
@Entity
@IdClass(EndorsementDetailPK.class)
@Table(name = "CHLP_TD_ACTUAL_LEVY")
public class EndorsementDetailEBean implements IAuditEBean, Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String tran_no; // PK.
	@Id private String gl_code; // PK
	
	@Transient
	private String piece_rate_wages;
	@Transient
	private String dust_allowance;
	@Transient
	private String crane_allowance;
	@Transient
	private String actual_levy_amount;
	@Transient
	private String actual_pf_levy_amount;
	@Transient
	private String actual_tr_levy_amount;
	
	@Transient private String type_desc;
	
	private String s_tax;
	private String tds;
	private String rate;
	private String act_qty;
	private String amt;
	private String type;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumns(
		{
		 @JoinColumn(name="tran_no",referencedColumnName="tran_no",insertable=false, updatable=false)
		}
	)
	
	private EndorsementEBean endorsementHeader;
	
	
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
	public String getPiece_rate_wages() {
		return piece_rate_wages;
	}
	public void setPiece_rate_wages(String piece_rate_wages) {
		this.piece_rate_wages = piece_rate_wages;
	}
	public String getDust_allowance() {
		return dust_allowance;
	}
	public void setDust_allowance(String dust_allowance) {
		this.dust_allowance = dust_allowance;
	}
	public String getCrane_allowance() {
		return crane_allowance;
	}
	public void setCrane_allowance(String crane_allowance) {
		this.crane_allowance = crane_allowance;
	}
	public String getActual_levy_amount() {
		return actual_levy_amount;
	}
	public void setActual_levy_amount(String actual_levy_amount) {
		this.actual_levy_amount = actual_levy_amount;
	}
	public String getActual_pf_levy_amount() {
		return actual_pf_levy_amount;
	}
	public void setActual_pf_levy_amount(String actual_pf_levy_amount) {
		this.actual_pf_levy_amount = actual_pf_levy_amount;
	}
	public String getActual_tr_levy_amount() {
		return actual_tr_levy_amount;
	}
	public void setActual_tr_levy_amount(String actual_tr_levy_amount) {
		this.actual_tr_levy_amount = actual_tr_levy_amount;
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
	public String getAct_qty() {
		return act_qty;
	}
	public void setAct_qty(String act_qty) {
		this.act_qty = act_qty;
	}
	public String getAmt() {
		return amt;
	}
	public void setAmt(String amt) {
		this.amt = amt;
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
	public EndorsementEBean getEndorsementHeader() {
		return endorsementHeader;
	}
	public void setEndorsementHeader(EndorsementEBean endorsementHeader) {
		this.endorsementHeader = endorsementHeader;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getType_desc() {
		if(this.type != null)
		{
			if(this.type.equals("LA"))
				return "Actual Levy Amount";
			if(this.type.equals("PFLA"))
				return "Actual Pension Fund Amount";
			if(this.type.equals("TRLA"))
				return "Actual Time Rate Amount";
			if(this.type.equals("PI"))
				return "Piece Rate Amount";
			if(this.type.equals("DST"))
				return "Dust Allowance Amount";
			if(this.type.equals("CRN"))
				return "Crane Allowance Amount";
		}
		return type_desc;
	}
	public void setType_desc(String type_desc) {
		this.type_desc = type_desc;
	}
}
