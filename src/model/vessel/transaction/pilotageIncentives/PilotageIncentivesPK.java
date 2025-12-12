package model.vessel.transaction.pilotageIncentives;

import java.io.Serializable;
import java.util.Date;


import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

public class PilotageIncentivesPK implements Serializable {

	private static final long serialVersionUID = 1L;
	private String allowance_type,pilot_cd; 
	@Temporal(TemporalType.DATE)
	private Date allowance_date;
	
	@Transient private String allowance_date_s;
		
	public PilotageIncentivesPK() {super();}

	public PilotageIncentivesPK(String allowance_type,String pilot_cd,Date allowance_date) {
		super();
		this.allowance_type = allowance_type;
		this.pilot_cd = pilot_cd;
		this.allowance_date = allowance_date;
		
	}
		
	public Date getAllowance_date() {
		return allowance_date;
	}

	public void setAllowance_date(Date allowance_date) {
		this.allowance_date = allowance_date;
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

	

	public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof PilotageIncentivesPK)) return false;
        PilotageIncentivesPK pk = (PilotageIncentivesPK) obj;
        return pk.allowance_type.equals(allowance_type)&& pk.pilot_cd.equals(pilot_cd)&& pk.allowance_date_s.equals(allowance_date_s);
    }

}
