package model.vessel.transaction.actualBerthing;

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


@Entity
@IdClass(BerthProgHdrPK.class)
@Table(name="VS_TH_BERTH_PROGRAM")
public class BerthProgrammeHdrEBean  implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Id private Date meeting_date;
	@Transient private String meeting_date_s;

	@Id private String meeting_amd_no;
	
	private String del_flag;
	private String zone_id;
	private String meeting_remarks;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@OneToMany(mappedBy="berthProgHdr",cascade=CascadeType.ALL)
    private List<BerthProgrammeDtlEBean> berthProgDTL;
	
	public Date getMeeting_date() {
		return meeting_date;
	}
	public void setMeeting_date(Date meeting_date) {
		this.meeting_date = meeting_date;
	}
	public String getMeeting_date_s() {
		return meeting_date_s;
	}
	public void setMeeting_date_s(String meeting_date_s) {
		this.meeting_date_s = meeting_date_s;
	}
	public String getMeeting_amd_no() {
		return meeting_amd_no;
	}
	public void setMeeting_amd_no(String meeting_amd_no) {
		this.meeting_amd_no = meeting_amd_no;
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
	public String getMeeting_remarks() {
		return meeting_remarks;
	}
	public void setMeeting_remarks(String meeting_remarks) {
		this.meeting_remarks = meeting_remarks;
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
	public List<BerthProgrammeDtlEBean> getBerthProgDTL() {
		return berthProgDTL;
	}
	public void setBerthProgDTL(List<BerthProgrammeDtlEBean> berthProgDTL) {
		this.berthProgDTL = berthProgDTL;
	}
	
	
}
