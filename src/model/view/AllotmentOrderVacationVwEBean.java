package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.cargoOperation.transaction.transitIn.TransitMovementEBean;
import model.portOperation.transaction.rentalEndorsement.RentalEndorseHeaderEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_ALLOT_ORDER_VACATION_VW") 
public class AllotmentOrderVacationVwEBean  implements Serializable{
	private static final long serialVersionUID = 1L;
	@Id private String allotment_order_no; 
	@Temporal(TemporalType.DATE)
	private Date allotment_order_date;
	@Transient String allotment_order_date_s;
	@Temporal(TemporalType.DATE)
	private Date vacation_on;
	@Transient String vacation_on_s;
	private String cargo_code;
	private String cargo_desc;
	private String warehouse_type;
	private String warehouse_type_desc;
	private String party_code;
	private String agent_nm;
	private String vcn;
	private String vessel_no;
	private String vessel_name;
	
	/* New DB fields added by Soumita on 28.05.2013 */
	private String rent_basis;
	private String plot;
	private String imp_exp_flag;
	private String area;
	private String advance_amt;
	private String rent_basis_desc;
	/* Adding Ends : Soumita */
	
	
	private String message_field;
	
	/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="allotment_order_no",insertable=false, updatable=false)
	@Transient private RentalEndorseHeaderEBean rentalEndorseHeaderEBean;
	
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public Date getAllotment_order_date() {
		return allotment_order_date;
	}
	public void setAllotment_order_date(Date allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getWarehouse_type() {
		return warehouse_type;
	}
	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}
	public String getWarehouse_type_desc() {
		return warehouse_type_desc;
	}
	public void setWarehouse_type_desc(String warehouse_type_desc) {
		this.warehouse_type_desc = warehouse_type_desc;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public Date getVacation_on() {
		return vacation_on;
	}
	public void setVacation_on(Date vacation_on) {
		this.vacation_on = vacation_on;
	}
	public String getVacation_on_s() {
		return ModelUtil.dateYYYYToString(this.vacation_on);		
	}
	public void setVacation_on_s(String vacation_on_s) {
		this.vacation_on_s = vacation_on_s;
		this.vacation_on = ModelUtil.stringToDateYYYY(vacation_on_s);			
	}
	public String getRent_basis() {
		return rent_basis;
	}
	public void setRent_basis(String rent_basis) {
		this.rent_basis = rent_basis;
	}
	public String getPlot() {
		return plot;
	}
	public void setPlot(String plot) {
		this.plot = plot;
	}
	public String getImp_exp_flag() {
		return imp_exp_flag;
	}
	public void setImp_exp_flag(String imp_exp_flag) {
		this.imp_exp_flag = imp_exp_flag;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getAdvance_amt() {
		return advance_amt;
	}
	public void setAdvance_amt(String advance_amt) {
		this.advance_amt = advance_amt;
	}
	public String getAllotment_order_date_s() {
		allotment_order_date_s=ModelUtil.dateYYYYToString(this.allotment_order_date);
		return allotment_order_date_s;
	}
	public void setAllotment_order_date_s(String allotment_order_date_s) {
		this.allotment_order_date_s = allotment_order_date_s;
		this.allotment_order_date=ModelUtil.stringToDateYYYY(this.allotment_order_date_s);
	}
	public RentalEndorseHeaderEBean getRentalEndorseHeaderEBean() {
		return rentalEndorseHeaderEBean;
	}
	public void setRentalEndorseHeaderEBean(
			RentalEndorseHeaderEBean rentalEndorseHeaderEBean) {
		this.rentalEndorseHeaderEBean = rentalEndorseHeaderEBean;
	}
	public String getRent_basis_desc() {
		return rent_basis_desc;
	}
	public void setRent_basis_desc(String rent_basis_desc) {
		this.rent_basis_desc = rent_basis_desc;
	}
	public String getMessage_field() {
		return message_field;
	}
	public void setMessage_field(String message_field) {
		this.message_field = message_field;
	}
	
	
}
