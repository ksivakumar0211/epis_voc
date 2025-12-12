package model.vessel.transaction.tugIndent;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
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
import model.vessel.transaction.tugUtilization.TugUtilizationEBean;

@Entity
@Table(name="VS_T_TUG_INDENT") 
public class TugIndentEBean  implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String tug_indent_no; // PK
	
	private String vessel_no; 
	private String party_cd;
	private String tug_req_hour; 
	private String tug_indt_purpose; 
	private String tug_indt_remarks; 
	private String zone_id; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date tug_req_from;
	@Transient private String tug_req_from_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date tug_req_to;
	@Transient private String tug_req_to_s;

	private String status_foreign_coastal; 
	@Transient private String voyageFlagDesc;
	
	private String tug_type;
	@Transient private String tugTypeFlagDesc;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String voyageNo;
	@Transient private String agentNm;
	@Transient private String vslNm;
	@Transient private String diff;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="vessel_no",referencedColumnName="vessel_no",insertable=false,updatable=false)
	private VesselInfoViewEBean view;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="party_cd",insertable=false,updatable=false)
	private AgentRegistrationEBean agent;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "tug_indent_no")
	@Transient private TugUtilizationEBean tugUtilization;
	
	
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
	public String getTug_req_hour() {
		return tug_req_hour;
	}
	public void setTug_req_hour(String tug_req_hour) {
		this.tug_req_hour = tug_req_hour;
	}
	public String getTug_indt_purpose() {
		return tug_indt_purpose;
	}
	public void setTug_indt_purpose(String tug_indt_purpose) {
		this.tug_indt_purpose = tug_indt_purpose;
	}
	public String getTug_indt_remarks() {
		return tug_indt_remarks;
	}
	public void setTug_indt_remarks(String tug_indt_remarks) {
		this.tug_indt_remarks = tug_indt_remarks;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getTug_req_from_s() {
		tug_req_from_s=ModelUtil.dateTimeYYYYToString(this.tug_req_from);
		return tug_req_from_s;
	}
	public void setTug_req_from_s(String tug_req_from_s) {
		this.tug_req_from_s = tug_req_from_s;
		this.tug_req_from=ModelUtil.stringToDateTimeYYYY(tug_req_from_s);
	}
	public String getTug_req_to_s() {
		tug_req_to_s=ModelUtil.dateTimeYYYYToString(this.tug_req_to);
		return tug_req_to_s;
	}
	public void setTug_req_to_s(String tug_req_to_s) {
		this.tug_req_to_s = tug_req_to_s;
		this.tug_req_to=ModelUtil.stringToDateTimeYYYY(tug_req_to_s);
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
	public Date getTug_req_from() {
		return tug_req_from;
	}
	public void setTug_req_from(Date tug_req_from) {
		this.tug_req_from = tug_req_from;
	}
	public Date getTug_req_to() {
		return tug_req_to;
	}
	public void setTug_req_to(Date tug_req_to) {
		this.tug_req_to = tug_req_to;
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
	public TugUtilizationEBean getTugUtilization() {
		return tugUtilization;
	}
	public void setTugUtilization(TugUtilizationEBean tugUtilization) {
		this.tugUtilization = tugUtilization;
	}
	public String getDiff() {
		return diff;
	}
	public void setDiff(String diff) {
		this.diff = diff;
	}

}
