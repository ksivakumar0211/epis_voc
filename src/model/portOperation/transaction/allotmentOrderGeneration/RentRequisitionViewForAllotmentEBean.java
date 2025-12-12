package model.portOperation.transaction.allotmentOrderGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;


@Entity
@Table(name="PO_T_RENT_REQ_TR_VW")
public class RentRequisitionViewForAllotmentEBean   implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String request_no;
	private String party_code;
	private String party_name;
	private String vessel_no;
	private String vessel_name;
	private String open_covered;
	private String rent_basis;
	private String cargo_code;
	private String cargo_cd_desc;
	private String land_type_code;
	private String land_type;
	private String vcn;
	private String requested_area;
	private String agent_category;
	
	@Temporal(TemporalType.DATE)
	private Date application_date;
	@Transient private String application_date_s;
	
//	@Temporal(TemporalType.TIMESTAMP)
	private String rent_start_date;
	@Transient private String rent_start_date_s;
	
	/* New DB fields added by Soumita on 24.06.2013 as instructed by Subhabrata Da */
	private String rent_basis_desc;
	private String multi_fact;
	/* Adding Ends : Soumita */
	
	/* New DB Field added by Soumita on 30.07.2013 as instructed by Subhabrata Da */
	private String min_rate;
	private String rate_uom;
	
	public String getRequest_no() {
		return request_no;
	}
	public void setRequest_no(String request_no) {
		this.request_no = request_no;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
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
	public String getOpen_covered() {
		return open_covered;
	}
	public void setOpen_covered(String open_covered) {
		this.open_covered = open_covered;
	}
	public String getRent_basis() {
		return rent_basis;
	}
	public void setRent_basis(String rent_basis) {
		this.rent_basis = rent_basis;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	public String getLand_type_code() {
		return land_type_code;
	}
	public void setLand_type_code(String land_type_code) {
		this.land_type_code = land_type_code;
	}
	public String getLand_type() {
		return land_type;
	}
	public void setLand_type(String land_type) {
		this.land_type = land_type;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getApplication_date_s() {
		application_date_s=ModelUtil.dateYYYYToString(this.application_date);
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date=ModelUtil.stringToDateTimeYYYY(application_date_s);
	}
	public String getRent_start_date_s() {
		if(this.rent_start_date != null)
			return this.rent_start_date;
		return rent_start_date_s;
	}
	public void setRent_start_date_s(String rent_start_date_s) {
		this.rent_start_date_s = rent_start_date_s;
		if(this.rent_start_date_s != null)
			this.rent_start_date = rent_start_date_s;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getRent_start_date() {
		return rent_start_date;
	}
	public void setRent_start_date(String rent_start_date) {
		this.rent_start_date = rent_start_date;
	}
	public String getRequested_area() {
		return requested_area;
	}
	public void setRequested_area(String requested_area) {
		this.requested_area = requested_area;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	public String getRent_basis_desc() {
		return rent_basis_desc;
	}
	public void setRent_basis_desc(String rent_basis_desc) {
		this.rent_basis_desc = rent_basis_desc;
	}
	public String getMulti_fact() {
		return multi_fact;
	}
	public void setMulti_fact(String multi_fact) {
		this.multi_fact = multi_fact;
	}
	public String getMin_rate() {
		return min_rate;
	}
	public void setMin_rate(String min_rate) {
		this.min_rate = min_rate;
	}
	public String getRate_uom() {
		return rate_uom;
	}
	public void setRate_uom(String rate_uom) {
		this.rate_uom = rate_uom;
	}
	
	
		
}
