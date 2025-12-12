package model.vessel.transaction.pilotageIncentives;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

public class PilotageIncentivesSAPPK implements Serializable {

	private static final long serialVersionUID = 1L;
	@Temporal(TemporalType.DATE)
	private Date allowance_date;
	private String allowance_type,pilot_cd;
	@Temporal(TemporalType.TIMESTAMP)
	private Date transaction_dt;
	private String transaction_id;
	
	@Transient private String allowance_date_s,transaction_dt_s;
		
	public PilotageIncentivesSAPPK() {super();}

	public PilotageIncentivesSAPPK(Date allowance_date, String allowance_type,String pilot_cd,Date transaction_dt,String transaction_id) {
		super();
		this.allowance_date = allowance_date;
		this.allowance_type = allowance_type;
		this.pilot_cd = pilot_cd;
		this.transaction_dt = transaction_dt;
		this.transaction_id = transaction_id;
		
	}
		
	public Date getAllowance_date() {
		return allowance_date;
	}

	public void setAllowance_date(Date allowance_date) {
		this.allowance_date = allowance_date;
	}

	public Date getTransaction_dt() {
		return transaction_dt;
	}

	public void setTransaction_dt(Date transaction_dt) {
		this.transaction_dt = transaction_dt;
	}

	public String getAllowance_date_s() {
		allowance_date_s=ModelUtil.dateYYYYToString(this.allowance_date);
		return allowance_date_s;
	}

	public void setAllowance_date_s(String allowance_date_s) {
		this.allowance_date_s = allowance_date_s;
		this.allowance_date=ModelUtil.stringToDateYYYY(allowance_date_s);
	}

	public String getAllowance_type() {
		return allowance_type;
	}

	public void setAllowance_type(String allowance_type) {
		this.allowance_type = allowance_type;
	}

	public String getPilot_cd() {
		return pilot_cd;
	}

	public void setPilot_cd(String pilot_cd) {
		this.pilot_cd = pilot_cd;
	}

	public String getTransaction_dt_s() {
		transaction_dt_s=ModelUtil.dateTimeYYYYToString(this.transaction_dt);
		return transaction_dt_s;
		
	}

	public void setTransaction_dt_s(String transaction_dt_s) {
		this.transaction_dt_s = transaction_dt_s;
		this.transaction_dt=ModelUtil.stringToDateTimeYYYY(transaction_dt_s);
		
	}

	public String getTransaction_id() {
		return transaction_id;
	}

	public void setTransaction_id(String transaction_id) {
		this.transaction_id = transaction_id;
	}

	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof PilotageIncentivesSAPPK)) return false;
        PilotageIncentivesSAPPK pk = (PilotageIncentivesSAPPK) obj;
        return pk.allowance_date_s.equals(allowance_date_s) && pk.allowance_type.equals(allowance_type)&& pk.pilot_cd.equals(pilot_cd)&& pk.transaction_dt_s.equals(transaction_dt_s)&& pk.transaction_id.equals(transaction_id);
    }

	
}
