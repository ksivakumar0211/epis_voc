package model.cargoOperation.transaction.banningOfVehicle;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_BANDED_VEHICLES")

public class BanningOfVehicleEBean implements Serializable, IAuditEBean{
	
	private static final long serialVersionUID = 1L;
	
	// db feilds
	
	@Id private String docno;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date entry_date;
	@Transient String entry_date_s;
	
	private String cfs_no ;           
	private String vehicle_no;         
	private String band_type;  
	
	@Temporal(TemporalType.DATE)
	private Date banded_from_on;
	@Transient private String banded_from_on_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date band_to_revoke_on;  
	@Transient private String band_to_revoke_on_s;
	
	private String band_remark;        
	private String revoke_remark;      
	private String band_revoke_by;     
	private String agent_code;         
	private String no_of_times;        
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;  
	
	private String zone_id;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentEBean;
	
	
	// Non-DB fields //
	@Transient private String bandTypeDesc;
	
	@Transient private String agentNm;
	
	@Transient private String previously_banded_frm;
	@Transient private String previously_banded_to;
	@Transient private String previously_banded_type;
	@Transient private String noTimes;
	
	//Get-set methods

	public String getDocno() {
		return docno;
	}

	public void setDocno(String docno) {
		this.docno = docno;
	}

	public Date getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(Date entry_date) {
		this.entry_date = entry_date;
	}

	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public String getVehicle_no() {
		return vehicle_no;
	}

	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}

	public String getBand_type() {
		return band_type;
	}

	public void setBand_type(String band_type) {
		this.band_type = band_type;
	}

	public Date getBanded_from_on() {
		return banded_from_on;
	}

	public void setBanded_from_on(Date banded_from_on) {
		this.banded_from_on = banded_from_on;
	}

	//	Date-string type cast 
	
	public String getBanded_from_on_s() {
		banded_from_on_s = ModelUtil.dateYYYYToString(this.banded_from_on);
		return banded_from_on_s;
	}

	public void setBanded_from_on_s(String banded_from_on_s) {
		this.banded_from_on_s = banded_from_on_s;
		this.banded_from_on = ModelUtil.stringToDateYYYY(banded_from_on_s);
	}
	
	public String getBand_to_revoke_on_s() {
		band_to_revoke_on_s = ModelUtil.dateTimeYYYYToString(this.band_to_revoke_on);
		return band_to_revoke_on_s;
	}

	public void setBand_to_revoke_on_s(String band_to_revoke_on_s) {
		this.band_to_revoke_on_s = band_to_revoke_on_s;
		this.band_to_revoke_on = ModelUtil.stringToDateTimeYYYY(band_to_revoke_on_s);
		
		
	}
	
	public String getEntry_date_s() {
		entry_date_s = ModelUtil.dateTimeYYYYToString(this.entry_date);
		return entry_date_s;
	}

	public void setEntry_date_s(String entry_date_s) {
		this.entry_date_s = entry_date_s;
		this.entry_date = ModelUtil.stringToDateTimeYYYY(entry_date_s);
	}
	
   // Date-string type cast 

	public Date getBand_to_revoke_on() {
		return band_to_revoke_on;
	}

	public void setBand_to_revoke_on(Date band_to_revoke_on) {
		this.band_to_revoke_on = band_to_revoke_on;
	}

	

	public String getBand_remark() {
		return band_remark;
	}

	public void setBand_remark(String band_remark) {
		this.band_remark = band_remark;
	}

	public String getRevoke_remark() {
		return revoke_remark;
	}

	public void setRevoke_remark(String revoke_remark) {
		this.revoke_remark = revoke_remark;
	}

	public String getBand_revoke_by() {
		return band_revoke_by;
	}

	public void setBand_revoke_by(String band_revoke_by) {
		this.band_revoke_by = band_revoke_by;
	}

	public String getAgent_code() {
		return agent_code;
	}

	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}

	public String getNo_of_times() {
		return no_of_times;
	}

	public void setNo_of_times(String no_of_times) {
		this.no_of_times = no_of_times;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getBandTypeDesc() {
		if(this.band_type != null)
		{
			if(this.band_type.equals("B"))
				return "Banned Only";
			else 
				if(this.band_type.equals("F"))
					return "Fine Only";
			else 
					if(this.band_type.equals("A"))
						return "Banned and Fine";
			else
					return "...";
		}
		return bandTypeDesc;
	}

	public void setBandTypeDesc(String bandTypeDesc) {
		this.bandTypeDesc = bandTypeDesc;
	}

	public AgentRegistrationEBean getAgentEBean() {
		return agentEBean;
	}

	public void setAgentEBean(AgentRegistrationEBean agentEBean) {
		this.agentEBean = agentEBean;
	}

	public String getAgentNm() {
		if(this.agentEBean != null)
			return this.agentEBean.getAgent_nm();
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getPreviously_banded_frm() {
		return previously_banded_frm;
	}

	public void setPreviously_banded_frm(String previously_banded_frm) {
		this.previously_banded_frm = previously_banded_frm;
	}

	public String getPreviously_banded_to() {
		return previously_banded_to;
	}

	public void setPreviously_banded_to(String previously_banded_to) {
		this.previously_banded_to = previously_banded_to;
	}

	public String getPreviously_banded_type() {
		return previously_banded_type;
	}

	public void setPreviously_banded_type(String previously_banded_type) {
		this.previously_banded_type = previously_banded_type;
	}

	public String getNoTimes() {
		return noTimes;
	}

	public void setNoTimes(String noTimes) {
		this.noTimes = noTimes;
	}

	
	
	
	
	
	
	
	

}
