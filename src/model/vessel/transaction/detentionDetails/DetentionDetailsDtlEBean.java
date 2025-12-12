package model.vessel.transaction.detentionDetails;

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
import model.util.ModelUtil;
import model.vessel.master.detention.DetentionEBean;




@Entity
@IdClass(DetentionDetailsDtlPK.class)
@Table(name="VS_TD_DETENTION")

public class DetentionDetailsDtlEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String dtn_id; 
	@Id private String sl_no;
	
	private String dtn_cd;
	private String del_flag;
	private String service_type_cd;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date start_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_time;
	
	@Transient
	String start_time_s;
	
	@Transient
	String end_time_s;
	
	@Transient
	String total_dtn_time;
	
	@Transient
	String serviceType;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	

	@Transient
	private String delFlagDesc;
	
	@Transient
	private String service_desc;
	
	@Transient
	private String service_cd;
	
	@Transient 
	private String detention_desc;
	
	@Transient
	private String detention_duration,start_time_transient,end_time_transient;
	
	@Transient private String totalDtnTimeDisplay;
	
	public String getStart_time_transient() {
		return start_time_transient;
	}

	public void setStart_time_transient(String start_time_transient) {
		this.start_time_transient = start_time_transient;
	}

	public String getEnd_time_transient() {
		return end_time_transient;
	}

	public void setEnd_time_transient(String end_time_transient) {
		this.end_time_transient = end_time_transient;
	}

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "dtn_cd", insertable = false, updatable = false)
	private DetentionEBean dtnEBeanForServ;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "dtn_cd", insertable = false, updatable = false)
	private DetentionEBean detEBeanForDtnDesc;
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="dtn_id",referencedColumnName="dtn_id",insertable=false, updatable=false)
		        })
	
	private DetentionDetailsHdrEBean detentionHdr;
	
	public String getDtn_id() {
		return dtn_id;
	}

	public void setDtn_id(String dtn_id) {
		this.dtn_id = dtn_id;
	}

	public String getSl_no() {
		return sl_no;
	}

	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}

	public String getDtn_cd() {
		return dtn_cd;
	}

	public void setDtn_cd(String dtn_cd) {
		this.dtn_cd = dtn_cd;
	}

	public Date getStart_time() {
		return start_time;
	}

	public void setStart_time(Date start_time) {
		this.start_time = start_time;
	}

	public Date getEnd_time() {
		return end_time;
	}

	public void setEnd_time(Date end_time) {
		this.end_time = end_time;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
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

	public DetentionDetailsHdrEBean getDetentionHdr() {
		return detentionHdr;
	}

	public String getService_cd() {
		if (this.dtnEBeanForServ != null)
		{
			return this.dtnEBeanForServ.getService_cd();
		}
		return service_cd;
	}

	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}

	public void setDetentionHdr(DetentionDetailsHdrEBean detentionHdr) {
		this.detentionHdr = detentionHdr;
	}

	

	public String getDetention_duration() {
		return detention_duration;
	}

	public void setDetention_duration(String detention_duration) {
		this.detention_duration = detention_duration;
	}

	

	public void setDetention_desc(String detention_desc) {
		this.detention_desc = detention_desc;
	}

	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}

	public DetentionEBean getDtnEBeanForServ() {
		return dtnEBeanForServ;
	}

	public void setDtnEBeanForServ(DetentionEBean dtnEBeanForServ) {
		this.dtnEBeanForServ = dtnEBeanForServ;
	}

	public DetentionEBean getDetEBeanForDtnDesc() {
		return detEBeanForDtnDesc;
	}

	public void setDetEBeanForDtnDesc(DetentionEBean detEBeanForDtnDesc) {
		this.detEBeanForDtnDesc = detEBeanForDtnDesc;
	}

	public String getService_desc() {
		if (this.dtnEBeanForServ != null)
		{
			return this.dtnEBeanForServ.getService_desc();
		}
		return service_desc;
	}

	public String getDetention_desc() {
		if (this.detEBeanForDtnDesc != null)
		{
			return this.detEBeanForDtnDesc.getDtn_detail();
		}
		return detention_desc;
	}

	public String getStart_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.start_time);
	}

	public void setStart_time_s(String start_time_s) {
		this.start_time=ModelUtil.stringToDateTimeYYYY(start_time_s);
	}

	public String getEnd_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.end_time);
	}

	public void setEnd_time_s(String end_time_s) {
		this.end_time=ModelUtil.stringToDateTimeYYYY(end_time_s);
	}

	public String getTotal_dtn_time() {
		return total_dtn_time;
	}

	public void setTotal_dtn_time(String total_dtn_time) {
		this.total_dtn_time = total_dtn_time;
	}

	public String getService_type_cd() {
		return service_type_cd;
	}

	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getTotalDtnTimeDisplay() {
		if(this.total_dtn_time != null)
		{
			try {
				int dtnDurationInMin=Integer.parseInt(this.total_dtn_time);
				int hr=dtnDurationInMin/60;
				int min=dtnDurationInMin%60;
				
				String hour =  ((hr < 10) ? "0"+hr : hr).toString();
				String minute = ((min < 10) ? "0"+min : min).toString();
				
				String dtnDurationWords=hour+":"+minute;
				
				return dtnDurationWords;
			} catch (NumberFormatException e) {
				return total_dtn_time;
			}
		}
		return totalDtnTimeDisplay;
	}
	public void setTotalDtnTimeDisplay(String totalDtnTimeDisplay) {
		this.totalDtnTimeDisplay = totalDtnTimeDisplay;
	}

	
}
