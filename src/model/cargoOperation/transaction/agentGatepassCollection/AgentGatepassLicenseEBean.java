package model.cargoOperation.transaction.agentGatepassCollection;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.transaction.depositAccountPassCollection.DepositAccountPassCollectionEBean;
import model.cargoOperation.transaction.gatepassLicense.GatepassRateViewEBean;
import model.cargoOperation.transaction.gatepassLicenseBackDate.GatepassBackDateRateViewEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_AGENT_GATEPASS_LICENSE_CR")
public class AgentGatepassLicenseEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id	private String gatepass_license_id;				//PK
	private String cfs_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cfs_date;
	@Transient String cfs_date_s; 
	
	private String gatepass_no;
	private String passrate_code;
	@Transient private String passrateDesc;
	@Transient private String passrateBackDesc;
	
	private String shift_code;
	@Transient private String shiftCodeDesc;
	
	private String location;
	@Transient private String locationDesc;
	
	private String cancel;
	//@Transient private String cancelDesc;
	
	private String chargable;
	@Transient private String chargableDesc;
	
	private String period;
	@Transient private String periodDesc;
	
	private String rate;
	private String person_name;
	private String no_of_person;
	private String agent_cd;
	@Transient private String agentNameDesc;
	@Transient private String agentCategory;		//new transient field added on 03.04.2013,as instructed by Suman da.
	
	private String vehicle_pvt_equip;
	private String description;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	@Transient String valid_from_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_to;
	@Transient String valid_to_s; 
	
	@Transient private String no_days;
	
	private String amount;
	private String st_amount;
	private String tot_amount;
	private String purpose;
	private String place_of_operation;
	
	private String category;
	@Transient private String categoryDesc;
	
	private String zone_id;
	@Transient private String zoneIdDesc;
	
	/*Added By Soumita on 04-12-2014 as per mail sent*/
	@Transient
	private String bal_deposit_amt;
	
	public String getBal_deposit_amt() {
		return bal_deposit_amt;
	}
	public void setBal_deposit_amt(String bal_deposit_amt) {
		this.bal_deposit_amt = bal_deposit_amt;
	}
	/* Adding Ends : Soumita */
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String deposit_ac_no;			//NEW DB FIELD ON 23-08-2013.
	@Transient private String trans_no;	 	//NEW NON-DB FIELD ON 23-08-2013.
	
	private String rem_close_day_flg;
	
	private String in_out;					//New field has been added on 24.03.2013 by Prosenjit, as instructed by Suman da.
	@Transient private String inOutDesc;
	
	private String mode_of_payment;		//New field has been added on 17.06.2013 by Prosenjit, as instructed by Suman da.
	@Transient private String modeOfPaymentDesc;
	
	//One-to-one mapping.
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="agent_cd", referencedColumnName="party_cd", insertable=false, updatable=false)
	private AgentRegistrationEBean agentEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="passrate_code", referencedColumnName="rate_code", insertable=false, updatable=false)
	private GatepassRateViewEBean rateVwEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="passrate_code", referencedColumnName="rate_code", insertable=false, updatable=false)
	private GatepassBackDateRateViewEBean rateBackDateVwEBean;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="deposit_ac_no", referencedColumnName="trans_no", insertable=false, updatable=false)
	private DepositAccountPassCollectionEBean depositPassEBean;
	
	/************	get-set of LOV transient fields.	****************/
	public AgentRegistrationEBean getAgentEBean() {
		return agentEBean;
	}
	public void setAgentEBean(AgentRegistrationEBean agentEBean) {
		this.agentEBean = agentEBean;
	}
	public String getAgentNameDesc() {
		if (this.agentEBean != null)
		{
			return this.agentEBean.getAgent_nm();
		}
		return agentNameDesc;
	}
	public void setAgentNameDesc(String agentNameDesc) {
		this.agentNameDesc = agentNameDesc;
	}
	
	public GatepassRateViewEBean getRateVwEBean() {
		return rateVwEBean;
	}
	public void setRateVwEBean(GatepassRateViewEBean rateVwEBean) {
		this.rateVwEBean = rateVwEBean;
	}
	public String getPassrateDesc() {
		if (this.rateVwEBean != null)
		{
			return this.rateVwEBean.getPass_description();
		}
		return passrateDesc;
	}
	public void setPassrateDesc(String passrateDesc) {
		this.passrateDesc = passrateDesc;
	}
	
	public GatepassBackDateRateViewEBean getRateBackDateVwEBean() {
		return rateBackDateVwEBean;
	}
	public void setRateBackDateVwEBean(
			GatepassBackDateRateViewEBean rateBackDateVwEBean) {
		this.rateBackDateVwEBean = rateBackDateVwEBean;
	}
	public String getPassrateBackDesc() {
		if (this.rateBackDateVwEBean != null)
		{
			return this.rateBackDateVwEBean.getPass_description();
		}
		return passrateBackDesc;
	}
	public void setPassrateBackDesc(String passrateBackDesc) {
		this.passrateBackDesc = passrateBackDesc;
	}
	//period is not coming from LOV, as it has been made drop-down, on 28.03.2013,as instructed by Suman da.
	/*public String getPeriodDesc() {
		if (this.rateVwEBean != null)
		{
			return this.rateVwEBean.getPass_period_desc();
		}
		return periodDesc;
	}
	public void setPeriodDesc(String periodDesc) {
		this.periodDesc = periodDesc;
	}*/
	public DepositAccountPassCollectionEBean getDepositPassEBean() {
		return depositPassEBean;
	}
	public void setDepositPassEBean(
			DepositAccountPassCollectionEBean depositPassEBean) {
		this.depositPassEBean = depositPassEBean;
	}
	public String getTrans_no() {
		if (this.depositPassEBean != null)
		{
			return this.depositPassEBean.getAgentNm();
		}
		return trans_no;
	}
	public void setTrans_no(String trans_no) {
		this.trans_no = trans_no;
	}
	
	//-------------------------------
	
	
	
	/**	Date-string type cast **/
	public String getCfs_date_s() {
		cfs_date_s = ModelUtil.dateTimeYYYYToString(this.cfs_date);
		return cfs_date_s;
	}
	public void setCfs_date_s(String cfs_date_s) {
		//
		this.cfs_date = ModelUtil.stringToDateTimeYYYY(cfs_date_s);
		this.cfs_date_s = cfs_date_s;
	}
	public String getValid_from_s() {
		valid_from_s = ModelUtil.dateTimeYYYYToString(this.valid_from);
		return valid_from_s;
	}
	public void setValid_from_s(String valid_from_s) {
		this.valid_from_s = valid_from_s;
		this.valid_from = ModelUtil.stringToDateTimeYYYY(valid_from_s);
	}
	public String getValid_to_s() {
		valid_to_s = ModelUtil.dateTimeYYYYToString(this.valid_to);
		return valid_to_s;
	}
	public void setValid_to_s(String valid_to_s) {
		this.valid_to_s = valid_to_s;
		this.valid_to = ModelUtil.stringToDateTimeYYYY(valid_to_s);
	}
	/**	Date-string type cast end **/
	
	// Drop-down field added.
		public String getLocationDesc() {
			if(this.location != null)
			{
				if(this.location.equals("GG"))
					return "Green Gatepass Section";
				else 
					if(this.location.equals("CP"))
						return "Checkpost Pass Section";
					else 
						if(this.location.equals("CT"))
							return "Container Pass Section";
						else 
							if(this.location.equals("VP"))
								return "Visitor Pass Section";
							else
								if(this.location.equals("ZB"))
									return "Zone B Pass Section";
								else
						           return "...";
			}
			return locationDesc;
		}
		public void setLocationDesc(String locationDesc) {
			this.locationDesc = locationDesc;
		}
		
		/*public String getCancelDesc() {
			if(this.cancel != null)
			{
				if(this.cancel.equals("L"))
					return "Loading";
				else 
					if(this.cancel.equals("U"))
						return "Unloading";
					else
						return "...";
			}
			return cancelDesc;
		}
		public void setCancelDesc(String cancelDesc) {
			this.cancelDesc = cancelDesc;
		}*/
		
		public String getChargableDesc() {
			if(this.chargable != null)
			{
				if(this.chargable.equals("Y"))
					return "Yes";
				else 
					if(this.chargable.equals("N"))
						return "No";
					else
						return "...";
			}
			return chargableDesc;
		}
		public void setChargableDesc(String chargableDesc) {
			this.chargableDesc = chargableDesc;
		}
		
		public String getPeriodDesc() {
			if(this.period != null)
			{
				if(this.period.equals("D"))
					return "Daily";
				else 
					if(this.period.equals("A"))
						return "Annual";
					else 
						if(this.period.equals("E"))
							return "Others";
					else
						if(this.period.equals("W"))					//new fields added on 13.04.2013,by prosenjit.
							return "Weekly";
						else 
							if(this.period.equals("M"))
								return "Monthly";
							else 
								if(this.period.equals("H"))
									return "Half-Yearly";
								else
									return "...";
			}
			return periodDesc;
		}
		public void setPeriodDesc(String periodDesc) {
			this.periodDesc = periodDesc;
		}
		
		public String getZoneIdDesc() {
			if(this.zone_id != null)
			{
				if(this.zone_id.equals("ZONE/1"))
					return "A";
				else 
					if(this.zone_id.equals("ZONE/2"))
						return "B";
					else
						return "...";
			}
			return zoneIdDesc;
		}
		public void setZoneIdDesc(String zoneIdDesc) {
			this.zoneIdDesc = zoneIdDesc;
		}
		
		public String getCategoryDesc() {
			if(this.category != null)
			{
				if(this.category.equals("I"))
					return "Individual";
				else 
					if(this.category.equals("V"))
						return "Vehicle";
					else 
						if(this.category.equals("E"))
							return "Equipment";
					else
						return "...";
			}
			return categoryDesc;
		}
		public void setCategoryDesc(String categoryDesc) {
			this.categoryDesc = categoryDesc;
		}
		
		public String getShiftCodeDesc() {
			if(this.shift_code != null)
			{
				if(this.shift_code.equals("1"))
					return "I";
				else 
					if(this.shift_code.equals("2"))
						return "II";
					else 
						if(this.shift_code.equals("3"))
							return "III";
					else
						return "...";
			}
			return shiftCodeDesc;
		}
		public void setShiftCodeDesc(String shiftCodeDesc) {
			this.shiftCodeDesc = shiftCodeDesc;
		}
		
		public String getInOutDesc() {
			if(this.in_out != null)
			{
				if(this.in_out.equals("I"))
					return "Inside";
				else 
					if(this.in_out.equals("O"))
						return "Outside";
					else 
						if(this.in_out.equals("MI"))
							return "Manual In";
						else 
							if(this.in_out.equals("MO"))
								return "Manual Out";
							else 
								if(this.in_out.equals("OT"))
									return "Others";
					else
						return "...";
			}
			return inOutDesc;
		}
		public void setInOutDesc(String inOutDesc) {
			this.inOutDesc = inOutDesc;
		}
		/** added on 17.06.2013 **/
		public String getModeOfPaymentDesc() {
			if(this.mode_of_payment != null)
			{
				if(this.mode_of_payment.equals("C"))
					return "Cash";
				else 
					if(this.mode_of_payment.equals("P"))
						return "PCS";
					else
						return "...";
			}
			return modeOfPaymentDesc;
		}
		public void setModeOfPaymentDesc(String modeOfPaymentDesc) {
			this.modeOfPaymentDesc = modeOfPaymentDesc;
		}
		// Drop-down field ended.
	
	//Get-set methods.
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
	public Date getCfs_date() {
		return cfs_date;
	}
	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}
	public String getGatepass_no() {
		return gatepass_no;
	}
	public void setGatepass_no(String gatepass_no) {
		this.gatepass_no = gatepass_no;
	}
	public String getPassrate_code() {
		return passrate_code;
	}
	public void setPassrate_code(String passrate_code) {
		this.passrate_code = passrate_code;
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
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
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
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	public String getAgentCategory() {
		return agentCategory;
	}
	public void setAgentCategory(String agentCategory) {
		this.agentCategory = agentCategory;
	}
	public String getNo_days() {
		return no_days;
	}
	public void setNo_days(String no_days) {
		this.no_days = no_days;
	}
	public String getMode_of_payment() {
		return mode_of_payment;
	}
	public void setMode_of_payment(String mode_of_payment) {
		this.mode_of_payment = mode_of_payment;
	}
	public String getDeposit_ac_no() {
		return deposit_ac_no;
	}
	public void setDeposit_ac_no(String deposit_ac_no) {
		this.deposit_ac_no = deposit_ac_no;
	}
	/*public String getTrans_no() {
		return trans_no;
	}
	public void setTrans_no(String trans_no) {
		this.trans_no = trans_no;
	}*/
	

}
