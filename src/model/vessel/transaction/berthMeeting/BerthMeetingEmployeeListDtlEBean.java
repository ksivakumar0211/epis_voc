package model.vessel.transaction.berthMeeting;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.vessel.common.VsEmpInfoVwEBean;


@Entity
@IdClass(BerthMeetingEmployeeListDtlPK.class)
@Table(name="VS_TD_BERTH_MEETING_EMPLIST")
public class BerthMeetingEmployeeListDtlEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	//Composite PK
	
	@Id private String berth_meeting_no;//PK
	@Id private String berth_meeting_amd_no;//PK
	@Id private String emp_id;//PK
	private String del_flag;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP) private Date created_on;//Date
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP) private Date modified_on;//Date
	private String type;

	//Getter Setters Start
	
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}

	//Mapping For LOV of CHLP Employee Starts(VS_EMPINFO_VW)
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "emp_id", insertable = false, updatable = false)
	@Transient private VsEmpInfoVwEBean vsEmpInfoEBean;
	
	@Transient private String employeeName;
	
	

	
	//Mapping For LOV of CHLP Employee Ends (VS_EMPINFO_VW)
	
	//Mapping With Hdr
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="berth_meeting_no", referencedColumnName="berth_meeting_no", insertable=false, updatable=false),
			@JoinColumn(name="berth_meeting_amd_no", referencedColumnName="berth_meeting_amd_no", insertable=false, updatable=false)
				})
    private BerthMeetingHdrEBean berthMeetHdrEBean;

	
	public BerthMeetingHdrEBean getBerthMeetHdrEBean() {
		return berthMeetHdrEBean;
	}

	public void setBerthMeetHdrEBean(BerthMeetingHdrEBean berthMeetHdrEBean) {
		this.berthMeetHdrEBean = berthMeetHdrEBean;
	}
	

	/*Getter Setters Start Here*/
	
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

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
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
	
	/*Getter Setters End Here*/
	
	//Getter Setters CHLP LOV(VS_EMPINFO_VW) Start
	
	public String getEmployeeName() {
		if(this.vsEmpInfoEBean != null) {
			return vsEmpInfoEBean.getEmployee_name();
		}
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public VsEmpInfoVwEBean getVsEmpInfoEBean() {
		return vsEmpInfoEBean;
	}

	public void setVsEmpInfoEBean(VsEmpInfoVwEBean vsEmpInfoEBean) {
		this.vsEmpInfoEBean = vsEmpInfoEBean;
	}
	//Getter Setters CHLP LOV(VS_EMPINFO_VW) End
	
}
