package model.vessel.transaction.berthMeeting;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;

import javax.persistence.Id;
import javax.persistence.IdClass;

import javax.persistence.OneToMany;

import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(BerthMeetingHdrPK.class)
@Table(name="VS_TH_BERTH_MEETING")
public class BerthMeetingHdrEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	//Composite PK
	@Id private String berth_meeting_no;//PK
	@Id private String berth_meeting_amd_no;//PK
	
	@Temporal(TemporalType.DATE) private Date berth_meeting_date;//Date
	@Transient private String berth_meeting_date_s;
	@Temporal(TemporalType.DATE) private Date schedule_date_from;//Date
	@Transient private String schedule_date_from_s;
	@Temporal(TemporalType.TIMESTAMP) private Date schedule_date_to;//Date
	@Transient private String schedule_date_to_s;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP) private Date created_on;//Date
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP) private Date modified_on;//Date
	
	private String del_flag;
	private String zone_id;
	
	@Transient private String vessel_no;
	@Transient private String status;
		
	
	// Berth Meeting Detail
		@OneToMany(mappedBy="berthMeetHdrEBean",cascade=CascadeType.ALL)
	    private List<BerthMeetingVoyageListDtlEBean> berthMeetVoyageDtlEBean;
		
	// Employee Detail
	@OneToMany(mappedBy="berthMeetHdrEBean",cascade=CascadeType.ALL)
	private List<BerthMeetingEmployeeListDtlEBean> berthMeetEmpDtlEBean;

	
	public List<BerthMeetingVoyageListDtlEBean> getBerthMeetVoyageDtlEBean() {
		return berthMeetVoyageDtlEBean;
	}
	public void setBerthMeetVoyageDtlEBean(
			List<BerthMeetingVoyageListDtlEBean> berthMeetVoyageDtlEBean) {
		this.berthMeetVoyageDtlEBean = berthMeetVoyageDtlEBean;
	}
	public List<BerthMeetingEmployeeListDtlEBean> getBerthMeetEmpDtlEBean() {
		return berthMeetEmpDtlEBean;
	}
	public void setBerthMeetEmpDtlEBean(
			List<BerthMeetingEmployeeListDtlEBean> berthMeetEmpDtlEBean) {
		this.berthMeetEmpDtlEBean = berthMeetEmpDtlEBean;
	}
	
	
	/*Getter Setters Start Here */
	
	public String getBerth_meeting_no() {
		return berth_meeting_no;
	}
	public void setBerth_meeting_no(String berth_meeting_no) {
		this.berth_meeting_no = berth_meeting_no;
	}
	public String getBerth_meeting_amd_no() {
		return berth_meeting_amd_no;
	}
	public void setBerth_meeting_amd_no(String berth_meeting_amd_no) {
		this.berth_meeting_amd_no = berth_meeting_amd_no;
	}
	public Date getBerth_meeting_date() {
		return berth_meeting_date;
	}
	public void setBerth_meeting_date(Date berth_meeting_date) {
		this.berth_meeting_date = berth_meeting_date;
	}
	public String getBerth_meeting_date_s() {
		berth_meeting_date_s=ModelUtil.dateToString(this.berth_meeting_date);
		return berth_meeting_date_s;
	}
	public void setBerth_meeting_date_s(String berth_meeting_date_s) {
		this.berth_meeting_date_s = berth_meeting_date_s;
		this.berth_meeting_date=ModelUtil.stringToDate(berth_meeting_date_s);
	}
	public Date getSchedule_date_from() {
		return schedule_date_from;
	}
	public void setSchedule_date_from(Date schedule_date_from) {
		this.schedule_date_from = schedule_date_from;
	}
	public String getSchedule_date_from_s() {
		schedule_date_from_s=ModelUtil.dateYYYYToString(this.schedule_date_from);
		return schedule_date_from_s;
	}
	public void setSchedule_date_from_s(String schedule_date_from_s) {
		this.schedule_date_from_s = schedule_date_from_s;
		this.schedule_date_from=ModelUtil.stringToDateYYYY(schedule_date_from_s);
	}
	public Date getSchedule_date_to() {
		return schedule_date_to;
	}
	public void setSchedule_date_to(Date schedule_date_to) {
		this.schedule_date_to = schedule_date_to;
	}
	public String getSchedule_date_to_s() {
		schedule_date_to_s=ModelUtil.dateTimeYYYYToString(this.schedule_date_to);
		return schedule_date_to_s;
	}
	public void setSchedule_date_to_s(String schedule_date_to_s) {
		this.schedule_date_to_s = schedule_date_to_s;
		this.schedule_date_to=ModelUtil.stringToDateTimeYYYY(schedule_date_to_s);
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
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	
	public String getStatus() {
	    return status;
	}

	public void setStatus(String status) {
	    this.status = status;
	}
	/*Getter Setters End Here */
	
}
