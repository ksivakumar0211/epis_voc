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

import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.reasonMaster.ReasonMasterEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.CargoLogSheetGangViewEBean;

@Entity
@IdClass(CargoLogSheetGangDetailPK.class)
@Table(name="PO_TD_LOGSHEET_GANG_TR")
public class CargoLogSheetGangDetailEBean implements IAuditEBean, Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static DateFormat formatterHHmm = new SimpleDateFormat("HH:mm");
	
	@Id private String gang_log_srlno; 
	@Id private String log_sheet_no; 
	private String bga_id; 
	private String indent_code; 
	private String gang_no; 
	
	private String on_board_or_shore;
	@Transient private String on_board_or_shore_desc;
	
	private String detaintion_type; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date start_time; 
	@Transient private String start_time_s; 
	@Transient private String startTime; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_time; 
	@Transient private String end_time_s; 
	@Transient private String endTime; 
	
	private String dtn_duration; 
	@Transient private String dtn_duration_in_words; 
	private String remarks; 
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String qty;
	
	private String cargo_cd;
	@Transient private String cargo_name;
	@Transient private String agent_cd;
	@Transient private String agent_name;
	
	private String operation_type; 
	@Transient private String operation_type_desc; 
	
	private String hook_no;
	
	private String reason_code; 
	@Transient private String reason_name; 
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false, updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="cargo_cd",insertable=false,updatable=false)
	private CargoEBean cargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="bga_id",insertable=false,updatable=false)
	private CargoLogSheetGangViewEBean gangView;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="reason_code",insertable=false,updatable=false)
	private ReasonMasterEBean reasonBean;

	
	// Ayan End
	
	public String getGang_log_srlno() {
		return gang_log_srlno;
	}

	public void setGang_log_srlno(String gang_log_srlno) {
		this.gang_log_srlno = gang_log_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getBga_id() {
		return bga_id;
	}

	public void setBga_id(String bga_id) {
		this.bga_id = bga_id;
	}

	public String getIndent_code() {
		return indent_code;
	}

	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}

	public String getGang_no() {
		return gang_no;
	}

	public void setGang_no(String gang_no) {
		this.gang_no = gang_no;
	}

	public String getOn_board_or_shore() {
		return on_board_or_shore;
	}

	public void setOn_board_or_shore(String on_board_or_shore) {
		this.on_board_or_shore = on_board_or_shore;
	}

	public String getDetaintion_type() {
		return detaintion_type;
	}

	public void setDetaintion_type(String detaintion_type) {
		this.detaintion_type = detaintion_type;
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

	public String getDtn_duration() {
		return dtn_duration;
	}

	public void setDtn_duration(String dtn_duration) {
		this.dtn_duration = dtn_duration;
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

	public CargoLogSheetHdrEBean getCargologSheetHeader() {
		return cargologSheetHeader;
	}

	public void setCargologSheetHeader(CargoLogSheetHdrEBean cargologSheetHeader) {
		this.cargologSheetHeader = cargologSheetHeader;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_name() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargo_name;
	}

	public void setCargo_name(String cargo_name) {
		this.cargo_name = cargo_name;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getAgent_name() {
		if(this.gangView != null)
			return this.gangView.getAgent_name();
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}

	public CargoLogSheetGangViewEBean getGangView() {
		return gangView;
	}

	public void setGangView(CargoLogSheetGangViewEBean gangView) {
		this.gangView = gangView;
	}

	public String getOperation_type() {
		return operation_type;
	}

	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}

	public String getOperation_type_desc() {
		if(this.operation_type != null)
		{
			if(this.operation_type.equals("S"))
				return "Sling";
			if(this.operation_type.equals("G"))
				return "Grab";
			if(this.operation_type.equals("B"))
				return "Bulk";
		}
		return operation_type_desc;
	}

	public void setOperation_type_desc(String operation_type_desc) {
		this.operation_type_desc = operation_type_desc;
	}

	public String getOn_board_or_shore_desc() {
		if(this.on_board_or_shore != null)
		{
			if(this.on_board_or_shore.equals("L"))
				return "Casual Labour";
			if(this.on_board_or_shore.equals("N"))
				return "On Board";	
			if(this.on_board_or_shore.equals("S"))
				return "Shore";	
		}
		return on_board_or_shore_desc;
	}

	public void setOn_board_or_shore_desc(String on_board_or_shore_desc) {
		this.on_board_or_shore_desc = on_board_or_shore_desc;
	}

	public String getHook_no() {
		return hook_no;
	}

	public void setHook_no(String hook_no) {
		this.hook_no = hook_no;
	}

	public String getReason_code() {
		return reason_code;
	}

	public void setReason_code(String reason_code) {
		this.reason_code = reason_code;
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

	public static DateFormat getFormatterHHmm() {
		return formatterHHmm;
	}

	public static void setFormatterHHmm(DateFormat formatterHHmm) {
		CargoLogSheetGangDetailEBean.formatterHHmm = formatterHHmm;
	}

	public String getStartTime() {
		if (this.start_time == null)
			return "";
		String s = formatterHHmm.format(this.start_time);
		return s;
		
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		if (this.end_time == null)
			return "";
		String s = formatterHHmm.format(this.end_time);
		return s;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public String getDtn_duration_in_words() {
		if(this.dtn_duration != null)
		{
			try {
				int dtnDurationInMin=Integer.parseInt(this.dtn_duration);
				int hr=dtnDurationInMin/60;
				int min=dtnDurationInMin%60;
				String dtnDurationWords=Integer.toString(hr)+":"+Integer.toString(min);
				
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
