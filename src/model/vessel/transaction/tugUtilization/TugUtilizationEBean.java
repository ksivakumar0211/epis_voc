package model.vessel.transaction.tugUtilization;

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
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.servicePlan.TugEBean;
import model.vessel.transaction.tugIndent.TugIndentEBean;

@Entity
@Table(name="VS_T_TUG_UTILIZATION") 
public class TugUtilizationEBean  implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String tug_util_no; // PK
	
	private String tug_indent_no;
	private String vessel_no; 
	private String party_cd;
	private String tug_cd;
	private String tug_hour; 
	private String tug_utlz_purpose; 
	private String tug_utlz_remarks; 
	private String zone_id; 
	
	private String status_foreign_coastal; 
	@Transient private String voyageFlagDesc;
	
	private String tug_type;
	@Transient private String tugTypeFlagDesc;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date start_time;
	@Transient private String start_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_time;
	@Transient private String end_time_s;

	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String tugNm;
	@Transient private String voyageNo;
	@Transient private String agentNm;
	@Transient private String vslNm;
		
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date indStartTime;
	@Transient private String indStartTime_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date indEndTime;
	@Transient private String indEndTime_s;
	
	@Transient private String indHr;
	@Transient private String diff;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="vessel_no",referencedColumnName="vessel_no",insertable=false,updatable=false)
	private VesselInfoViewEBean view;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="party_cd",insertable=false,updatable=false)
	private AgentRegistrationEBean agent;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="tug_indent_no",insertable=false,updatable=false)
	private TugIndentEBean tugIndent;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="tug_cd",insertable=false,updatable=false)
	private TugEBean tug;
	
	
	public String getTug_util_no() {
		return tug_util_no;
	}
	public void setTug_util_no(String tug_util_no) {
		this.tug_util_no = tug_util_no;
	}
	public String getTug_indent_no() {
		return tug_indent_no;
	}
	public void setTug_indent_no(String tug_indent_no) {
		this.tug_indent_no = tug_indent_no;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}
	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getTug_type() {
		return tug_type;
	}
	public void setTug_type(String tug_type) {
		this.tug_type = tug_type;
	}
	public String getTug_cd() {
		return tug_cd;
	}
	public void setTug_cd(String tug_cd) {
		this.tug_cd = tug_cd;
	}
	public String getTug_hour() {
		return tug_hour;
	}
	public void setTug_hour(String tug_hour) {
		this.tug_hour = tug_hour;
	}
	public String getTug_utlz_purpose() {
		return tug_utlz_purpose;
	}
	public void setTug_utlz_purpose(String tug_utlz_purpose) {
		this.tug_utlz_purpose = tug_utlz_purpose;
	}
	public String getTug_utlz_remarks() {
		return tug_utlz_remarks;
	}
	public void setTug_utlz_remarks(String tug_utlz_remarks) {
		this.tug_utlz_remarks = tug_utlz_remarks;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public Date getStart_time() {
		return start_time;
	}
	public void setStart_time(Date start_time) {
		this.start_time = start_time;
	}
	public String getStart_time_s() {
		start_time_s=ModelUtil.dateTimeYYYYToString(this.start_time);
		return start_time_s;
	}
	public void setStart_time_s(String start_time_s) {
		this.start_time_s = start_time_s;
		this.start_time=ModelUtil.stringToDateTimeYYYY(start_time_s);
	}
	public Date getEnd_time() {
		return end_time;
	}
	public void setEnd_time(Date end_time) {
		this.end_time = end_time;
	}
	public String getEnd_time_s() {
		end_time_s=ModelUtil.dateTimeYYYYToString(this.end_time);
		return end_time_s;
	}
	public void setEnd_time_s(String end_time_s) {
		this.end_time_s = end_time_s;
		this.end_time=ModelUtil.stringToDateTimeYYYY(end_time_s);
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
	public String getTugNm() {
		if (this.tug != null)
		{
			return this.tug.getTug_nm();
		}
		return tugNm;
	}
	public void setTugNm(String tugNm) {
		this.tugNm = tugNm;
	}
	public VesselInfoViewEBean getView() {
		return view;
	}
	public void setView(VesselInfoViewEBean view) {
		this.view = view;
	}
	public AgentRegistrationEBean getAgent() {
		return agent;
	}
	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	public TugIndentEBean getTugIndent() {
		return tugIndent;
	}
	public void setTugIndent(TugIndentEBean tugIndent) {
		this.tugIndent = tugIndent;
	}
	
	public String getVoyageNo() {
		if (this.view != null)
		{
			return this.view.getVoyage_number();
		}
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getAgentNm() {
		if (this.agent != null)
		{
			return this.agent.getAgent_nm();
		}
		return agentNm;
	}
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}
	public String getVslNm() {
		if (this.view != null)
		{
			return this.view.getVessel_name();
		}
		return vslNm;
	}
	public void setVslNm(String vslNm) {
		this.vslNm = vslNm;
	}
	public String getVoyageFlagDesc() {
		if(this.status_foreign_coastal != null)
		{
			if(this.status_foreign_coastal.equals("F"))
				return "Foreign";
			else 
				if(this.status_foreign_coastal.equals("C"))
					return "Coastal";
				else
					return "...";
		}
		return voyageFlagDesc;
	}
	public void setVoyageFlagDesc(String voyageFlagDesc) {
		this.voyageFlagDesc = voyageFlagDesc;
	}
	public String getTugTypeFlagDesc() {
		if(this.tug_type != null)
		{
			return this.tug_type;
		}
		return tugTypeFlagDesc;
	}
	public void setTugTypeFlagDesc(String tugTypeFlagDesc) {
		this.tugTypeFlagDesc = tugTypeFlagDesc;
	}
	public TugEBean getTug() {
		return tug;
	}
	public void setTug(TugEBean tug) {
		this.tug = tug;
	}
	public Date getIndStartTime() {
		return indStartTime;
	}
	public void setIndStartTime(Date indStartTime) {
		this.indStartTime = indStartTime;
	}
	public String getIndStartTime_s() {
		if (this.tugIndent != null)
		{
			return this.tugIndent.getTug_req_from_s();
		}
		return indStartTime_s;
	}
	public void setIndStartTime_s(String indStartTime_s) {
		this.indStartTime_s = indStartTime_s;
	}
	public Date getIndEndTime() {
		return indEndTime;
	}
	public void setIndEndTime(Date indEndTime) {
		this.indEndTime = indEndTime;
	}
	public String getIndEndTime_s() {
		if (this.tugIndent != null)
		{
			return this.tugIndent.getTug_req_to_s();
		}
		return indEndTime_s;
	}
	public void setIndEndTime_s(String indEndTime_s) {
		this.indEndTime_s = indEndTime_s;
	}
	public String getIndHr() {
		if (this.tugIndent != null)
		{
			return this.tugIndent.getTug_req_hour();
		}
		return indHr;
	}
	public void setIndHr(String indHr) {
		this.indHr = indHr;
	}
	public String getDiff() {
		return diff;
	}
	public void setDiff(String diff) {
		this.diff = diff;
	}
}
