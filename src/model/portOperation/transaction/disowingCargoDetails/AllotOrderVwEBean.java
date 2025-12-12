package model.portOperation.transaction.disowingCargoDetails;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;


@Entity
@Table(name="PO_T_ALLOT_ORDER_VW")
public class AllotOrderVwEBean implements Serializable{
	
	

	private static final long serialVersionUID = 1L;

	@Id private String allotment_order_no;
	
	

	private String  agent_code;
	
	private String party_code;
	private String cargo_code;
	private String cargo_desc;
	private String area;
	private String location_code;
	private String location_desc;
	private String caution_deposit_opbal;  
	
	@Temporal(TemporalType.DATE)
	private Date allotment_order_date;
	@Transient private String allotment_order_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date last_rent_paid_date;
	@Transient private String last_rent_paid_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date claim_paid_upto;
	@Transient private String claim_paid_upto_s;
	
	private String uom;
	private String uom_desc;

	private String vessel_no;
	private String vessel_name;

	public String getAllotment_order_no() {
		return allotment_order_no;
	}

	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}

	public String getAgent_code() {
		return agent_code;
	}

	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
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

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getLocation_code() {
		return location_code;
	}

	public void setLocation_code(String location_code) {
		this.location_code = location_code;
	}

	public String getLocation_desc() {
		return location_desc;
	}

	public void setLocation_desc(String location_desc) {
		this.location_desc = location_desc;
	}

	public String getCaution_deposit_opbal() {
		return caution_deposit_opbal;
	}

	public void setCaution_deposit_opbal(String caution_deposit_opbal) {
		this.caution_deposit_opbal = caution_deposit_opbal;
	}

	public Date getAllotment_order_date() {
		return allotment_order_date;
	}

	public void setAllotment_order_date(Date allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}

	public Date getLast_rent_paid_date() {
		return last_rent_paid_date;
	}

	public void setLast_rent_paid_date(Date last_rent_paid_date) {
		this.last_rent_paid_date = last_rent_paid_date;
	}

	public Date getClaim_paid_upto() {
		return claim_paid_upto;
	}

	public void setClaim_paid_upto(Date claim_paid_upto) {
		this.claim_paid_upto = claim_paid_upto;
	}

	public String getAllotment_order_date_s() {
		return ModelUtil.dateYYYYToString(this.allotment_order_date);
	}

	public void setAllotment_order_date_s(String allotment_order_date_s) {
		this.allotment_order_date=ModelUtil.stringToDateYYYY(allotment_order_date_s);
	}

	public String getLast_rent_paid_date_s() {
		return ModelUtil.dateYYYYToString(this.last_rent_paid_date);	
	}

	public void setLast_rent_paid_date_s(String last_rent_paid_date_s) {
		this.last_rent_paid_date=ModelUtil.stringToDateYYYY(last_rent_paid_date_s);
	}

	public String getClaim_paid_upto_s() {
		return ModelUtil.dateYYYYToString(this.claim_paid_upto);	
	}

	public void setClaim_paid_upto_s(String claim_paid_upto_s) {
		this.claim_paid_upto=ModelUtil.stringToDateYYYY(claim_paid_upto_s);
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getUom_desc() {
		return uom_desc;
	}

	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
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
		
}
