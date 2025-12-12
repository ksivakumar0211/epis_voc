package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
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
import model.portOperation.master.reasonMaster.ReasonMasterEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(CargoLogSheetStoppageDetailPK.class)
@Table(name="PO_TD_LOGSHEET_SFTSTOP_TR")
public class CargoLogSheetStoppageDetailEBean implements IAuditEBean, Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static DateFormat formatterHHmm = new SimpleDateFormat("HH:mm");
	
	@Id private String sft_stop_log_srlno; 
	@Id private String log_sheet_no; 
	
	private String stoppage_accnt; 
	@Transient private String stoppageAccntDesc; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date from_time; 
	@Transient private String from_time_s;
	@Transient private String fromTime;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date upto_time; 
	@Transient private String upto_time_s;
	@Transient private String uptoTime;
	
	private String dtn_duration; 
	@Transient private String dtn_duration_in_words; 
	
	private String reason_code; 
	@Transient private String reason_name; 
	
	private String remarks; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String hook_no;
	
	private String hatch_no;
	private String gang_no;
	
	private String stoppage_type;
	@Transient private String stoppage_type_desc;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false, updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="reason_code",insertable=false,updatable=false)
	private ReasonMasterEBean reasonBean;
	
	public String getSft_stop_log_srlno() {
		return sft_stop_log_srlno;
	}

	public void setSft_stop_log_srlno(String sft_stop_log_srlno) {
		this.sft_stop_log_srlno = sft_stop_log_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getStoppage_accnt() {
		return stoppage_accnt;
	}

	public void setStoppage_accnt(String stoppage_accnt) {
		this.stoppage_accnt = stoppage_accnt;
	}

	public Date getFrom_time() {
		return from_time;
	}

	public void setFrom_time(Date from_time) {
		this.from_time = from_time;
	}

	public Date getUpto_time() {
		return upto_time;
	}

	public void setUpto_time(Date upto_time) {
		this.upto_time = upto_time;
	}

	public String getDtn_duration() {
		return dtn_duration;
	}

	public void setDtn_duration(String dtn_duration) {
		this.dtn_duration = dtn_duration;
	}

	public String getReason_code() {
		return reason_code;
	}

	public void setReason_code(String reason_code) {
		this.reason_code = reason_code;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	public String getFrom_time_s() {
		from_time_s=ModelUtil.dateTimeYYYYToString(this.from_time);
		return from_time_s;
	}

	public void setFrom_time_s(String from_time_s) {
		this.from_time_s = from_time_s;
		this.from_time=ModelUtil.stringToDateTimeYYYY(from_time_s);
	}

	public String getUpto_time_s() {
		upto_time_s=ModelUtil.dateTimeYYYYToString(this.upto_time);
		return upto_time_s;
	}

	public void setUpto_time_s(String upto_time_s) {
		this.upto_time_s = upto_time_s;
		this.upto_time=ModelUtil.stringToDateTimeYYYY(upto_time_s);
	}

	public CargoLogSheetHdrEBean getCargologSheetHeader() {
		return cargologSheetHeader;
	}

	public void setCargologSheetHeader(CargoLogSheetHdrEBean cargologSheetHeader) {
		this.cargologSheetHeader = cargologSheetHeader;
	}

	public String getReason_name() {
		if(this.reasonBean != null)
			return this.reasonBean.getReason_desc();
		return reason_name;
	}

	public void setReason_name(String reason_name) {
		this.reason_name = reason_name;
	}

	public ReasonMasterEBean getReasonBean() {
		return reasonBean;
	}

	public void setReasonBean(ReasonMasterEBean reasonBean) {
		this.reasonBean = reasonBean;
	}

	public String getStoppageAccntDesc() {
		if(this.stoppage_accnt.equals("A"))
			return "Agent";
		if(this.stoppage_accnt.equals("P"))
			return "Port";
		
		return stoppageAccntDesc;
	}

	public void setStoppageAccntDesc(String stoppageAccntDesc) {
		this.stoppageAccntDesc = stoppageAccntDesc;
	}

	public String getHook_no() {
		return hook_no;
	}

	public void setHook_no(String hook_no) {
		this.hook_no = hook_no;
	}

	public String getFromTime() {
		if (this.from_time == null)
			return "";
		String s = formatterHHmm.format(this.from_time);
		return s;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getUptoTime() {
		if (this.upto_time == null)
			return "";
		String s = formatterHHmm.format(this.upto_time);
		return s;
	}

	public void setUptoTime(String uptoTime) {
		this.uptoTime = uptoTime;
	}

	public static DateFormat getFormatterHHmm() {
		return formatterHHmm;
	}

	public static void setFormatterHHmm(DateFormat formatterHHmm) {
		CargoLogSheetStoppageDetailEBean.formatterHHmm = formatterHHmm;
	}

	public String getHatch_no() {
		return hatch_no;
	}

	public void setHatch_no(String hatch_no) {
		this.hatch_no = hatch_no;
	}

	public String getGang_no() {
		return gang_no;
	}

	public void setGang_no(String gang_no) {
		this.gang_no = gang_no;
	}

	public String getStoppage_type() {
		return stoppage_type;
	}

	public void setStoppage_type(String stoppage_type) {
		this.stoppage_type = stoppage_type;
	}

	public String getStoppage_type_desc() {
		if(this.stoppage_type != null)
		{
			if(this.stoppage_type.equals("PR"))
				return "PRE";
			if(this.stoppage_type.equals("DU"))
				return "DURING";
			if(this.stoppage_type.equals("PO"))
				return "POST";
		}
		return stoppage_type_desc;
	}

	public void setStoppage_type_desc(String stoppage_type_desc) {
		this.stoppage_type_desc = stoppage_type_desc;
	}

	public String getDtn_duration_in_words() {
		if(this.dtn_duration != null)
		{
			try {
				int dtnDurationInMin=Integer.parseInt(this.dtn_duration);
				int hr=dtnDurationInMin/60;
				int min=dtnDurationInMin%60;
				String dtnDurationWords = "";
				
				if(String.valueOf(min).length()==1){
					min = Integer.parseInt("0"+String.valueOf(min));
					dtnDurationWords=Integer.toString(hr)+":0"+Integer.toString(min);
				}
				else
					dtnDurationWords=Integer.toString(hr)+":"+Integer.toString(min);
				
				return dtnDurationWords;
			} catch (NumberFormatException e) {
				return dtn_duration;
			}
		}
		return dtn_duration_in_words;
	}

	public void setDtn_duration_in_words(String dtn_duration_in_words) {
		this.dtn_duration_in_words = dtn_duration_in_words;
	}
}
