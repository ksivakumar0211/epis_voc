package model.cargoOperation.transaction.remittanceSlipGen;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_REMITTANCE_CR") 
public class RemittanceSlipGenEBean  implements IAuditEBean,Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id	private String remittance_run_id;					//PK
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date remittance_run_date;
	@Transient String remittance_run_date_s; 
	
	@Temporal(TemporalType.DATE)
	private Date remittance_for_date;
	@Transient String remittance_for_date_s; 
	
	private String tot_rem_amount;
	private String payment_mode;
	private String instrument_flag;
	private String instrument_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date instrument_date;
	@Transient String instrument_date_s;
	
	private String location;
	@Transient private String locationDesc;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/**	Date-string type cast **/
	public String getRemittance_run_date_s() {
		remittance_run_date_s = ModelUtil.dateTimeYYYYToString(this.remittance_run_date);
		return remittance_run_date_s;
	}
	public void setRemittance_run_date_s(String remittance_run_date_s) {
		this.remittance_run_date_s = remittance_run_date_s;
		this.remittance_run_date = ModelUtil.stringToDateTimeYYYY(remittance_run_date_s);
	}
	public String getRemittance_for_date_s() {
		remittance_for_date_s = ModelUtil.dateYYYYToString(this.remittance_for_date);
		return remittance_for_date_s;
	}
	public void setRemittance_for_date_s(String remittance_for_date_s) {
		this.remittance_for_date_s = remittance_for_date_s;
		this.remittance_for_date = ModelUtil.stringToDateYYYY(remittance_for_date_s);
	}
	public String getInstrument_date_s() {
		instrument_date_s = ModelUtil.dateTimeYYYYToString(this.instrument_date);
		return instrument_date_s;
	}
	public void setInstrument_date_s(String instrument_date_s) {
		this.instrument_date_s = instrument_date_s;
		this.instrument_date = ModelUtil.stringToDateTimeYYYY(instrument_date_s);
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
	// Drop-down field ended.
	
	// Get-Set methods.
	public String getRemittance_run_id() {
		return remittance_run_id;
	}
	public void setRemittance_run_id(String remittance_run_id) {
		this.remittance_run_id = remittance_run_id;
	}
	
	public Date getRemittance_run_date() {
		return remittance_run_date;
	}
	public void setRemittance_run_date(Date remittance_run_date) {
		this.remittance_run_date = remittance_run_date;
	}
	public Date getRemittance_for_date() {
		return remittance_for_date;
	}
	public void setRemittance_for_date(Date remittance_for_date) {
		this.remittance_for_date = remittance_for_date;
	}
	public String getTot_rem_amount() {
		return tot_rem_amount;
	}
	public void setTot_rem_amount(String tot_rem_amount) {
		this.tot_rem_amount = tot_rem_amount;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getInstrument_flag() {
		return instrument_flag;
	}
	public void setInstrument_flag(String instrument_flag) {
		this.instrument_flag = instrument_flag;
	}
	public String getInstrument_no() {
		return instrument_no;
	}
	public void setInstrument_no(String instrument_no) {
		this.instrument_no = instrument_no;
	}
	public Date getInstrument_date() {
		return instrument_date;
	}
	public void setInstrument_date(Date instrument_date) {
		this.instrument_date = instrument_date;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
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
	

}
