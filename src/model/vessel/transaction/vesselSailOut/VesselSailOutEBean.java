package model.vessel.transaction.vesselSailOut;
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
@Table(name="VS_T_SAIL_OUT")
public class VesselSailOutEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String vessel_no; 
	
	
	private String calinv_vcn;
	private String party_cd;
	private String captain_name; 
	private String bound_to; 
	private String port_clr_to;
	private String no_of_crew;
	private String nrt; 
	private String grt; 
	private String mv_mt_flag;
	@Temporal(TemporalType.TIMESTAMP)
	private Date sailed_date;
	private String del_flag; 
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Transient
	@Temporal(TemporalType.TIMESTAMP)
	private Date clearanceDate;
	
	private String zone_id;//Priyanka added as per instruction of suvashish da @ 03.04.2013//

	
	public Date getClearanceDate() {
		return clearanceDate;
	}
	public void setClearanceDate(Date clearanceDate) {
		this.clearanceDate = clearanceDate;
	}

	@Transient 
	private String sailed_date_s ,agent_name,delFlagDesc,vessel_name,clearanceDate_s,mv_mt_flagDesc;
	
	public String getMv_mt_flagDesc() {
		
		if(this.mv_mt_flag != null)
		{
			if(this.mv_mt_flag.equals("V"))
				return "MV";
			else 
				if(this.mv_mt_flag.equals("T"))
					return "MT";
				else
					return "...";
		}
		return mv_mt_flagDesc;
	}
	public void setMv_mt_flagDesc(String mv_mt_flagDesc) {
		this.mv_mt_flagDesc = mv_mt_flagDesc;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	
	public String getClearanceDate_s() {
		clearanceDate_s=ModelUtil.dateTimeYYYYToString(this.clearanceDate);
		return clearanceDate_s;
	}
	public void setClearanceDate_s(String clearanceDate_s) {
		this.clearanceDate_s = clearanceDate_s;
		this.clearanceDate=ModelUtil.stringToDateTimeYYYY(clearanceDate_s);
	}

	public String getAgent_name() {
		 return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	
	public String getSailed_date_s() {
		sailed_date_s=ModelUtil.dateTimeYYYYToString(this.sailed_date);
		return sailed_date_s;
	}
	public void setSailed_date_s(String sailed_date_s) {
		this.sailed_date_s = sailed_date_s;
		this.sailed_date=ModelUtil.stringToDateTimeYYYY(sailed_date_s);
	}
	
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getCaptain_name() {
		return captain_name;
	}
	public void setCaptain_name(String captain_name) {
		this.captain_name = captain_name;
	}
	public String getBound_to() {
		return bound_to;
	}
	public void setBound_to(String bound_to) {
		this.bound_to = bound_to;
	}
	public String getPort_clr_to() {
		return port_clr_to;
	}
	public void setPort_clr_to(String port_clr_to) {
		this.port_clr_to = port_clr_to;
	}
	public String getNo_of_crew() {
		return no_of_crew;
	}
	public void setNo_of_crew(String no_of_crew) {
		this.no_of_crew = no_of_crew;
	}
	public String getNrt() {
		return nrt;
	}
	public void setNrt(String nrt) {
		this.nrt = nrt;
	}
	public String getGrt() {
		return grt;
	}
	public void setGrt(String grt) {
		this.grt = grt;
	}
	public String getMv_mt_flag() {
		return mv_mt_flag;
	}
	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}
	public Date getSailed_date() {
		return sailed_date;
	}
	public void setSailed_date(Date sailed_date) {
		this.sailed_date = sailed_date;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

}
