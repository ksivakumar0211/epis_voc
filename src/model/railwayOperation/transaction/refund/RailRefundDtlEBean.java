package model.railwayOperation.transaction.refund;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(RailRefundDtlPK.class)
@Table(name="RO_TD_RAIL_REFUND")
public class RailRefundDtlEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String refund_bill_no; 
	@Id private String asst_bill_no; 

	private String vessel_no;
	private String refund_amt;
	private String tot_refund_amt;
	private String cargo_cd;
	private String ass_loaded_20;
	private String ass_loaded_above_20;
	private String ass_empty_20;
	private String ass_empty_above_20;
	private String ass_cargo_qty; 
	private String ass_amt; 
	private String ass_st_amt; 
	private String tot_ass_amt; 
	private String act_loaded_20;
	private String act_loaded_above_20; 
	private String act_empty_20; 
	private String act_empty_above_20; 
	private String act_cargo_qty; 
	private String act_amt; 
	private String act_st_amt; 
	private String tot_act_amt; 
	private String refund_st_amt; 
	private String payment_mode;
	
	
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargo;
	
	@Transient private String cargoDesc;
	
	private String refunded;
	@Transient private String refundedDesc;
	
	private String cargo_cont_flag;
	@Transient private String cargoContFlagDesc;
	
	
	// Mapping with header : starts
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="refund_bill_no",referencedColumnName="refund_bill_no",insertable=false, updatable=false)
				  }
				)
	private RailRefundHdrEBean refundHdr;
	
	//Mapping with header : ends
	
	public String getRefund_bill_no() {
		return refund_bill_no;
	}
	public void setRefund_bill_no(String refund_bill_no) {
		this.refund_bill_no = refund_bill_no;
	}
	public String getAsst_bill_no() {
		return asst_bill_no;
	}
	public void setAsst_bill_no(String asst_bill_no) {
		this.asst_bill_no = asst_bill_no;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getRefund_amt() {
		return refund_amt;
	}
	public void setRefund_amt(String refund_amt) {
		this.refund_amt = refund_amt;
	}
	public String getRefunded() {
		return refunded;
	}
	public void setRefunded(String refunded) {
		this.refunded = refunded;
	}
	public String getTot_refund_amt() {
		return tot_refund_amt;
	}
	public void setTot_refund_amt(String tot_refund_amt) {
		this.tot_refund_amt = tot_refund_amt;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public RailRefundHdrEBean getRefundHdr() {
		return refundHdr;
	}
	public void setRefundHdr(RailRefundHdrEBean refundHdr) {
		this.refundHdr = refundHdr;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_cont_flag() {
		return cargo_cont_flag;
	}
	public void setCargo_cont_flag(String cargo_cont_flag) {
		this.cargo_cont_flag = cargo_cont_flag;
	}
	public String getAss_loaded_20() {
		return ass_loaded_20;
	}
	public void setAss_loaded_20(String ass_loaded_20) {
		this.ass_loaded_20 = ass_loaded_20;
	}
	public String getAss_loaded_above_20() {
		return ass_loaded_above_20;
	}
	public void setAss_loaded_above_20(String ass_loaded_above_20) {
		this.ass_loaded_above_20 = ass_loaded_above_20;
	}
	public String getAss_empty_20() {
		return ass_empty_20;
	}
	public void setAss_empty_20(String ass_empty_20) {
		this.ass_empty_20 = ass_empty_20;
	}
	public String getAss_empty_above_20() {
		return ass_empty_above_20;
	}
	public void setAss_empty_above_20(String ass_empty_above_20) {
		this.ass_empty_above_20 = ass_empty_above_20;
	}
	public String getAss_cargo_qty() {
		return ass_cargo_qty;
	}
	public void setAss_cargo_qty(String ass_cargo_qty) {
		this.ass_cargo_qty = ass_cargo_qty;
	}
	public String getAss_amt() {
		return ass_amt;
	}
	public void setAss_amt(String ass_amt) {
		this.ass_amt = ass_amt;
	}
	public String getAss_st_amt() {
		return ass_st_amt;
	}
	public void setAss_st_amt(String ass_st_amt) {
		this.ass_st_amt = ass_st_amt;
	}
	public String getTot_ass_amt() {
		return tot_ass_amt;
	}
	public void setTot_ass_amt(String tot_ass_amt) {
		this.tot_ass_amt = tot_ass_amt;
	}
	public String getAct_loaded_20() {
		return act_loaded_20;
	}
	public void setAct_loaded_20(String act_loaded_20) {
		this.act_loaded_20 = act_loaded_20;
	}
	public String getAct_loaded_above_20() {
		return act_loaded_above_20;
	}
	public void setAct_loaded_above_20(String act_loaded_above_20) {
		this.act_loaded_above_20 = act_loaded_above_20;
	}
	public String getAct_empty_20() {
		return act_empty_20;
	}
	public void setAct_empty_20(String act_empty_20) {
		this.act_empty_20 = act_empty_20;
	}
	public String getAct_empty_above_20() {
		return act_empty_above_20;
	}
	public void setAct_empty_above_20(String act_empty_above_20) {
		this.act_empty_above_20 = act_empty_above_20;
	}
	public String getAct_cargo_qty() {
		return act_cargo_qty;
	}
	public void setAct_cargo_qty(String act_cargo_qty) {
		this.act_cargo_qty = act_cargo_qty;
	}
	public String getAct_amt() {
		return act_amt;
	}
	public void setAct_amt(String act_amt) {
		this.act_amt = act_amt;
	}
	public String getAct_st_amt() {
		return act_st_amt;
	}
	public void setAct_st_amt(String act_st_amt) {
		this.act_st_amt = act_st_amt;
	}
	public String getTot_act_amt() {
		return tot_act_amt;
	}
	public void setTot_act_amt(String tot_act_amt) {
		this.tot_act_amt = tot_act_amt;
	}
	public String getRefund_st_amt() {
		return refund_st_amt;
	}
	public void setRefund_st_amt(String refund_st_amt) {
		this.refund_st_amt = refund_st_amt;
	}
	public String getCargoDesc() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public String getRefundedDesc() {
		if(this.refunded != null)
		{
			if(this.refunded.equals("Y"))
				return "Yes";
			else 
				if(this.refunded.equals("N"))
					return "No";
				else
					return "...";
		}
		return refundedDesc;
	}
	public void setRefundedDesc(String refundedDesc) {
		this.refundedDesc = refundedDesc;
	}
	public String getCargoContFlagDesc() {
		if(this.cargo_cont_flag != null)
		{
			if(this.cargo_cont_flag.equals("C"))
				return "Cargo";
			else 
				if(this.cargo_cont_flag.equals("T"))
					return "Container";
				else
					return "...";
		}
		return cargoContFlagDesc;
	}
	public void setCargoContFlagDesc(String cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}
	public CargoEBean getCargo() {
		return cargo;
	}
	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}
	
	

}
