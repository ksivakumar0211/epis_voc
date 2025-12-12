package model.containerOperations.master.rentalCharges;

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

@Table(name="CT_M_SOR43_RENTAL_CHARGES")
public class RentalChargesEBean implements IAuditEBean, Serializable {
	@Id
	private String rent_id;

	
	private String ct_length_in_foot;
	private String loading_status;
	

	private String movement;
	private String security_wall;
	private String days_slab;
	private String rate_per_day;
	private String currency;
	private String origin; //F/C vessel
	
	private String terminal_operator;
	
	private String start_day;
	public String getStart_day() {
		return start_day;
	}

	public void setStart_day(String start_day) {
		this.start_day = start_day;
	}

	public String getEnd_day() {
		return end_day;
	}

	public void setEnd_day(String end_day) {
		this.end_day = end_day;
	}

	public String getFree_days() {
		return free_days;
	}

	public void setFree_days(String free_days) {
		this.free_days = free_days;
	}

	private String end_day;
	private String free_days;
	
	private String gl_value;
	
	//Non-DB fields
	
	@Transient private String vesselTypeList;
	@Transient private String movementTypeList;
	@Transient private String loadingStatusList;
	@Transient private String daySlabList;
	@Transient private String securityTypeList;
	
	//end of Non-Db fields declaration.
	
	
	public String getGl_value() {
		return gl_value;
	}

	public void setGl_value(String gl_value) {
		this.gl_value = gl_value;
	}
	 
	
	public String getOrigin() {
		return origin;
	}


	public void setOrigin(String origin) {
		this.origin = origin;
	}


		public String getDays_slab() {
			return days_slab;
		}


		public void setDays_slab(String days_slab) {
			this.days_slab = days_slab;
		}

		
	public String getRent_id() {
		return rent_id;
	}


	public void setRent_id(String rent_id) {
		this.rent_id = rent_id;
	}


	public String getCt_length_in_foot() {
		return ct_length_in_foot;
	}

	public void setCt_length_in_foot(String ct_length_in_foot) {
		this.ct_length_in_foot = ct_length_in_foot;
	}

	public String getLoading_status() {
		return loading_status;
	}


	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}


	public String getMovement() {
		return movement;
	}


	public void setMovement(String movement) {
		this.movement = movement;
	}


	public String getSecurity_wall() {
		return security_wall;
	}


	public void setSecurity_wall(String security_wall) {
		this.security_wall = security_wall;
	}




	public String getRate_per_day() {
		return rate_per_day;
	}


	public void setRate_per_day(String rate_per_day) {
		this.rate_per_day = rate_per_day;
	}


	public String getCurrency() {
		return currency;
	}


	public void setCurrency(String currency) {
		this.currency = currency;
	}

private String del_flag;
	
	@Transient
	private String delFlagDesc;

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_from;
	public Date getEffective_from() {
		return effective_from;
	}

	public void setEffective_from(Date effective_from) {
		this.effective_from = effective_from;
	}

	public Date getEffective_to() {
		return effective_to;
	}

	public void setEffective_to(Date effective_to) {
		this.effective_to = effective_to;
	}

	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_to;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private static final long serialVersionUID = 1L;

	public RentalChargesEBean() {
		super();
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
		 
	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
	public Date getModified_on() {
		return modified_on;
	}

	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}


	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getVesselTypeList() {
		if(this.origin != null)
		{
			if(this.origin.equals("C"))
				return "Coastal";
			else 
				if(this.origin.equals("F"))
					return "Foreign";
				else
					return "...";
		}	
		return vesselTypeList;
	}

	public void setVesselTypeList(String vesselTypeList) {
		this.vesselTypeList = vesselTypeList;
	}

	public String getMovementTypeList() {
		if(this.movement != null)
		{
			if(this.movement.equals("E"))
				return "Export";
			if(this.movement.equals("I"))
				return "Import";
			if(this.movement.equals("T"))
				return "Transhipment";
			else
				return "...";
		}	
		return movementTypeList;
	}

	public void setMovementTypeList(String movementTypeList) {
		this.movementTypeList = movementTypeList;
	}

	public String getLoadingStatusList() {
		if(this.loading_status != null)
		{
			if(this.loading_status.equals("E"))
				return "Empty";
			else 
				if(this.loading_status.equals("F"))
					return "Full";
				else
					return "...";
		}	
		return loadingStatusList;
	}

	public void setLoadingStatusList(String loadingStatusList) {
		this.loadingStatusList = loadingStatusList;
	}

	public String getDaySlabList() {
		if(this.days_slab != null)
		{
			if(this.days_slab.equals("0"))
				return "per Days Imp Exp n Tran";
			if(this.days_slab.equals("1"))
				return "6 to 15 Days Import Export";
			if(this.days_slab.equals("2"))
				return "16 to 22 Days Import Export";
			if(this.days_slab.equals("3"))
				return "23 to -- Days Import Export";
			if(this.days_slab.equals("6"))
				return "16 to 30 Days Transhipment";
			if(this.days_slab.equals("7"))
				return "31 to -- Days Transhipment";
			else
				return "...";
		}	
		return daySlabList;
	}

	public void setDaySlabList(String daySlabList) {
		this.daySlabList = daySlabList;
	}

	public String getSecurityTypeList() {
		if(this.security_wall != null)
		{
			if(this.security_wall.equals("I"))
				return "In side";
			else 
				if(this.security_wall.equals("O"))
					return "Out side";
				else
					return "...";
		}	
		return securityTypeList;
	}

	public void setSecurityTypeList(String securityTypeList) {
		this.securityTypeList = securityTypeList;
	}

	public String getTerminal_operator() {
		return terminal_operator;
	}

	public void setTerminal_operator(String terminal_operator) {
		this.terminal_operator = terminal_operator;
	}

	
}
