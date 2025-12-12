package model.vessel.transaction.pilotageCertificateForShifting;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.transaction.servicePlan.TugEBean;




@Entity
@IdClass(PilotageCertificateForShiftingDtlPK.class)
@Table(name="VS_TD_SHIFT_PILOTAGE_CERTF") 
public class PilotageCertificateForShiftingDtlEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String shift_pilotage_certf_no; // PK
	@Id private String tug_cd; // PK
	
	private String del_flag;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String checked;
	
	private Date start_dt;
   	@Transient private String start_dt_s;
   	
   	private Date end_dt;
   	@Transient private String end_dt_s;
	
   	private String tot_duration_hr;
   	@Transient private String tug_name;
   	
 	
   	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "tug_cd", referencedColumnName = "tug_cd",insertable=false, updatable=false)
    @ManyToOne
	private TugEBean tug;
   	
	// Header Mapping Starts //
	
		@ManyToOne
		@JoinColumns({@JoinColumn(name="shift_pilotage_certf_no",referencedColumnName="shift_pilotage_certf_no",insertable=false, updatable=false)
			        })
		private PilotageCertificateForShiftingEBean pilotageCert;
	
	// Header Mapping Ends //
		
	public String getShift_pilotage_certf_no() {
		return shift_pilotage_certf_no;
	}
	public void setShift_pilotage_certf_no(String shift_pilotage_certf_no) {
		this.shift_pilotage_certf_no = shift_pilotage_certf_no;
	}
	public String getTug_cd() {
		return tug_cd;
	}
	public void setTug_cd(String tug_cd) {
		this.tug_cd = tug_cd;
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
	public PilotageCertificateForShiftingEBean getPilotageCert() {
		return pilotageCert;
	}
	public void setPilotageCert(PilotageCertificateForShiftingEBean pilotageCert) {
		this.pilotageCert = pilotageCert;
	}
	public String getChecked() {
		if(this.checked!=null)
		{
			if(this.checked.equalsIgnoreCase("true"))
			{
				return "true";
			}
			else 
				if(this.checked.equalsIgnoreCase("false"))
					return "false";
		}
		return checked;
	}
	public void setChecked(String checked) {
		this.checked = checked;
	}
	
	public Date getStart_dt() {
		return start_dt;
	}



	public void setStart_dt(Date start_dt) {
		this.start_dt = start_dt;
	}



	public String getStart_dt_s() {
		start_dt_s=ModelUtil.dateTimeYYYYToString(this.start_dt);
		return start_dt_s;
	}



	public void setStart_dt_s(String start_dt_s) {
		this.start_dt_s = start_dt_s;
		this.start_dt=ModelUtil.stringToDateTimeYYYY(start_dt_s);
	}



	public Date getEnd_dt() {
		return end_dt;
	}



	public void setEnd_dt(Date end_dt) {
		this.end_dt = end_dt;
	}



	public String getEnd_dt_s() {
		end_dt_s=ModelUtil.dateTimeYYYYToString(this.end_dt);
		return end_dt_s;
	}



	public void setEnd_dt_s(String end_dt_s) {
		this.end_dt_s = end_dt_s;
		this.end_dt=ModelUtil.stringToDateTimeYYYY(end_dt_s);
	}
	public String getTot_duration_hr() {
		return tot_duration_hr;
	}
	public void setTot_duration_hr(String tot_duration_hr) {
		this.tot_duration_hr = tot_duration_hr;
	}
	public String getTug_name() {
		if(this.tug != null)
			return this.tug.getTug_nm();
		return tug_name;
	}
	public void setTug_name(String tug_name) {
		this.tug_name = tug_name;
	}
	public TugEBean getTug() {
		return tug;
	}
	public void setTug(TugEBean tug) {
		this.tug = tug;
	}
}
