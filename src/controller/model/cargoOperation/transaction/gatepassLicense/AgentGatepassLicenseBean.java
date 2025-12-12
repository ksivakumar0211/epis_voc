package controller.model.cargoOperation.transaction.gatepassLicense;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import controller.model.agent.master.registration.AgentRegistrationBean;

@Entity
@Table(name="PO_T_AGENT_GATEPASS_LICENSE_CR") 
public class AgentGatepassLicenseBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id 
	private String gatepass_license_id;
	
	private String cfs_no, gatepass_no, shift_code, location, cancel, chargable, period, rate, person_name, no_of_person, vehicle_pvt_equip, description, amount, purpose, place_of_operation, created_by, modified_by, zone_id, category, st_amount, tot_amount, rem_close_day_flg, in_out, mode_of_payment, deposit_ac_no;
	
	private Date created_on, modified_on, cfs_date, valid_from, valid_to;
	
	/*@Formula("DECODE(LOCATION,'GG','Green Gatepass Section','CP','Checkpost Pass Section','CT','Container Pass Section','VP','Visitor Pass Section','ZB','Zone B Pass Section')")*/
	//private String locationDesc;

	@OneToOne
	@JoinColumn(name="agent_cd", referencedColumnName="party_cd")
	private AgentRegistrationBean agent;
	
	@OneToOne
	@JoinColumn(name="passrate_code", referencedColumnName="rate_code")
	private GatepassRateViewBean rateVwBean;

	@Transient
	private String passrate_code,agent_cd,locationDesc;

	//@NotFound(action=NotFoundAction.IGNORE)
	/*@OneToOne
	@JoinColumn(name="deposit_ac_no", referencedColumnName="trans_no")
	private DepositAccountPassCollectionBean depositPassBean;*/

	public String getGatepass_license_id() {
		return gatepass_license_id;
	}

	public void setGatepass_license_id(String gatepass_license_id) {
		this.gatepass_license_id = gatepass_license_id;
	}

	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public String getGatepass_no() {
		return gatepass_no;
	}

	public void setGatepass_no(String gatepass_no) {
		this.gatepass_no = gatepass_no;
	}


	public String getShift_code() {
		return shift_code;
	}

	public void setShift_code(String shift_code) {
		this.shift_code = shift_code;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCancel() {
		return cancel;
	}

	public void setCancel(String cancel) {
		this.cancel = cancel;
	}

	public String getChargable() {
		return chargable;
	}

	public void setChargable(String chargable) {
		this.chargable = chargable;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getPerson_name() {
		return person_name;
	}

	public void setPerson_name(String person_name) {
		this.person_name = person_name;
	}

	public String getNo_of_person() {
		return no_of_person;
	}

	public void setNo_of_person(String no_of_person) {
		this.no_of_person = no_of_person;
	}

	public String getVehicle_pvt_equip() {
		return vehicle_pvt_equip;
	}

	public void setVehicle_pvt_equip(String vehicle_pvt_equip) {
		this.vehicle_pvt_equip = vehicle_pvt_equip;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getPlace_of_operation() {
		return place_of_operation;
	}

	public void setPlace_of_operation(String place_of_operation) {
		this.place_of_operation = place_of_operation;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSt_amount() {
		return st_amount;
	}

	public void setSt_amount(String st_amount) {
		this.st_amount = st_amount;
	}

	public String getTot_amount() {
		return tot_amount;
	}

	public void setTot_amount(String tot_amount) {
		this.tot_amount = tot_amount;
	}

	public String getRem_close_day_flg() {
		return rem_close_day_flg;
	}

	public void setRem_close_day_flg(String rem_close_day_flg) {
		this.rem_close_day_flg = rem_close_day_flg;
	}

	public String getIn_out() {
		return in_out;
	}

	public void setIn_out(String in_out) {
		this.in_out = in_out;
	}

	public String getMode_of_payment() {
		return mode_of_payment;
	}

	public void setMode_of_payment(String mode_of_payment) {
		this.mode_of_payment = mode_of_payment;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public Date getCfs_date() {
		return cfs_date;
	}

	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}

	public Date getValid_from() {
		return valid_from;
	}

	public void setValid_from(Date valid_from) {
		this.valid_from = valid_from;
	}

	public Date getValid_to() {
		return valid_to;
	}

	public void setValid_to(Date valid_to) {
		this.valid_to = valid_to;
	}


	public String getLocationDesc() {
		return locationDesc;
	}

	public void setLocationDesc(String locationDesc) {
		this.locationDesc = locationDesc;
	}

	public GatepassRateViewBean getRateVwBean() {
		return rateVwBean;
	}

	public void setRateVwBean(GatepassRateViewBean rateVwBean) {
		this.rateVwBean = rateVwBean;
	}

	
	public AgentRegistrationBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationBean agent) {
		this.agent = agent;
	}
	

	public String getPassrate_code() {
		if(rateVwBean!=null)passrate_code = rateVwBean.getRate_code(); 
		return passrate_code;
	}

	public void setPassrate_code(String passrate_code) {
		this.passrate_code = passrate_code;
		if(rateVwBean==null && this.passrate_code!=null){rateVwBean = new GatepassRateViewBean();rateVwBean.setRate_code(passrate_code);}
	}


	public String getAgent_cd() {
		if(agent!=null)agent_cd = agent.getParty_cd();
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
		if(agent==null && this.agent_cd!=null){agent = new AgentRegistrationBean();agent.setParty_cd(agent_cd);}
	}

	public String getDeposit_ac_no() {
		return deposit_ac_no;
	}

	public void setDeposit_ac_no(String deposit_ac_no) {
		this.deposit_ac_no = deposit_ac_no;
	}

	/*public DepositAccountPassCollectionBean getDepositPassBean() {
		return depositPassBean;
	}

	public void setDepositPassBean(DepositAccountPassCollectionBean depositPassBean) {
		this.depositPassBean = depositPassBean;
	}*/


}
