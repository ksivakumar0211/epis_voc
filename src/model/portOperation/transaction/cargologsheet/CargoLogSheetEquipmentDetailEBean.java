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

import model.chlp.master.employee.CHLPEmployeeEBean;
import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseEBean;
import model.portOperation.master.reasonMaster.ReasonMasterEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(CargoLogSheetEquipmentDetailPK.class)
@Table(name="PO_TD_LOGSHEET_EQUIP_TR")
public class CargoLogSheetEquipmentDetailEBean implements IAuditEBean, Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static DateFormat formatterHHmm = new SimpleDateFormat("HH:mm");
	
	@Id private String log_sheet_no; 
	@Id private String equip_log_srlno; 
	
	private String port_pvt_flag; 
	@Transient private String port_pvt_flag_desc;
	
	private String resource_indent_id; 
	private String equip_srl_no; 
	private String specific_equip_srl_no; 
	
	private String equip_type_cd; 
	@Transient private String equip_type_name;
	
	private String equip_no; 
	private String license_id; 
	private String equip_id_no; 
	private String idle_flag; 
	private String cfs_no;
	
	private String reason_cd;
	@Transient private String reason_name;
	
	private String qty; 
	
	private String uom; 
	@Transient private String uom_name; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date from_time; 
	@Transient private String from_time_s; 
	@Transient private String fromTime; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date to_time; 
	@Transient private String to_time_s; 
	@Transient private String toTime; 
	
	private String tons_handled; 
	private String no_of_hoist;
	private String no_of_pack;
	private String no_of_shifts;
	private String no_of_hrs;
	
	private String remarks;
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String tonnes_per_hoist; 
	private String work_status; 
	private String eqp_duration;
	@Transient private String eqp_duration_in_words; 
	
	private String employee_roll;
	@Transient private String employee_name;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false,updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns(
			  {
			 	@JoinColumn(name="resource_indent_id",referencedColumnName="resource_indent_id",insertable=false, updatable=false),
			 	@JoinColumn(name="equip_srl_no",referencedColumnName="equip_srl_no",insertable=false, updatable=false),
			 	@JoinColumn(name="specific_equip_srl_no",referencedColumnName="specific_equip_srl_no",insertable=false, updatable=false)
			  }
			)
	private ResourceEquipmentAllocationDOFDEBean  equipmentBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "license_id", insertable = false, updatable = false)
	private PvtEquipmentLicenseEBean  licenceBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "reason_cd", insertable = false, updatable = false)
	private ReasonMasterEBean  reasonBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom", insertable = false, updatable = false)
	private UOMEBean  uomBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "employee_roll", referencedColumnName = "employee_roll",insertable=false, updatable=false)
    @ManyToOne
	private CHLPEmployeeEBean  employee;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getEquip_log_srlno() {
		return equip_log_srlno;
	}

	public void setEquip_log_srlno(String equip_log_srlno) {
		this.equip_log_srlno = equip_log_srlno;
	}

	public String getPort_pvt_flag() {
		return port_pvt_flag;
	}

	public void setPort_pvt_flag(String port_pvt_flag) {
		this.port_pvt_flag = port_pvt_flag;
	}

	public String getResource_indent_id() {
		return resource_indent_id;
	}

	public void setResource_indent_id(String resource_indent_id) {
		this.resource_indent_id = resource_indent_id;
	}

	public String getEquip_srl_no() {
		return equip_srl_no;
	}

	public void setEquip_srl_no(String equip_srl_no) {
		this.equip_srl_no = equip_srl_no;
	}

	public String getSpecific_equip_srl_no() {
		return specific_equip_srl_no;
	}

	public void setSpecific_equip_srl_no(String specific_equip_srl_no) {
		this.specific_equip_srl_no = specific_equip_srl_no;
	}

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public String getEquip_no() {
		return equip_no;
	}

	public void setEquip_no(String equip_no) {
		this.equip_no = equip_no;
	}

	public String getLicense_id() {
		return license_id;
	}

	public void setLicense_id(String license_id) {
		this.license_id = license_id;
	}

	public String getEquip_id_no() {
		return equip_id_no;
	}

	public void setEquip_id_no(String equip_id_no) {
		this.equip_id_no = equip_id_no;
	}

	public String getIdle_flag() {
		return idle_flag;
	}

	public void setIdle_flag(String idle_flag) {
		this.idle_flag = idle_flag;
	}

	public String getReason_cd() {
		return reason_cd;
	}

	public void setReason_cd(String reason_cd) {
		this.reason_cd = reason_cd;
	}

	public String getReason_name() {
		if(this.reasonBean != null)
			return this.reasonBean.getReason_desc();
		return reason_name;
	}

	public void setReason_name(String reason_name) {
		this.reason_name = reason_name;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public Date getFrom_time() {
		return from_time;
	}

	public void setFrom_time(Date from_time) {
		this.from_time = from_time;
	}

	public String getFrom_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.from_time);	
	}

	public void setFrom_time_s(String from_time_s) {
		this.from_time_s = from_time_s;
		this.from_time=ModelUtil.stringToDateTimeYYYY(from_time_s);		
	}

	public Date getTo_time() {
		return to_time;
	}

	public void setTo_time(Date to_time) {
		this.to_time = to_time;
	}

	public String getTo_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.to_time);	
	}

	public void setTo_time_s(String to_time_s) {
		this.to_time_s = to_time_s;
		this.to_time=ModelUtil.stringToDateTimeYYYY(to_time_s);		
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

	public String getTons_handled() {
		return tons_handled;
	}

	public void setTons_handled(String tons_handled) {
		this.tons_handled = tons_handled;
	}

	public String getNo_of_hoist() {
		return no_of_hoist;
	}

	public void setNo_of_hoist(String no_of_hoist) {
		this.no_of_hoist = no_of_hoist;
	}

	public String getNo_of_pack() {
		return no_of_pack;
	}

	public void setNo_of_pack(String no_of_pack) {
		this.no_of_pack = no_of_pack;
	}

	public String getNo_of_shifts() {
		return no_of_shifts;
	}

	public void setNo_of_shifts(String no_of_shifts) {
		this.no_of_shifts = no_of_shifts;
	}

	public String getNo_of_hrs() {
		return no_of_hrs;
	}

	public void setNo_of_hrs(String no_of_hrs) {
		this.no_of_hrs = no_of_hrs;
	}

	public ResourceEquipmentAllocationDOFDEBean getEquipmentBean() {
		return equipmentBean;
	}

	public void setEquipmentBean(ResourceEquipmentAllocationDOFDEBean equipmentBean) {
		this.equipmentBean = equipmentBean;
	}

	public PvtEquipmentLicenseEBean getLicenceBean() {
		return licenceBean;
	}

	public void setLicenceBean(PvtEquipmentLicenseEBean licenceBean) {
		this.licenceBean = licenceBean;
	}

	public ReasonMasterEBean getReasonBean() {
		return reasonBean;
	}

	public void setReasonBean(ReasonMasterEBean reasonBean) {
		this.reasonBean = reasonBean;
	}

	public String getUom_name() {
		if(this.uomBean != null)
			return this.uomBean.getUom_desc();
		return uom_name;
	}

	public void setUom_name(String uom_name) {
		this.uom_name = uom_name;
	}

	public UOMEBean getUomBean() {
		return uomBean;
	}

	public void setUomBean(UOMEBean uomBean) {
		this.uomBean = uomBean;
	}

	public String getEquip_type_name() {
		if(this.equipmentDetailsHeaderEBean != null)
			return this.equipmentDetailsHeaderEBean.getEquip_type_desc();
		return equip_type_name;
	}

	public void setEquip_type_name(String equip_type_name) {
		this.equip_type_name = equip_type_name;
	}

	public String getPort_pvt_flag_desc() {
		if (this.port_pvt_flag != null) 
		{
			if (this.port_pvt_flag.equals("P"))
				return "Port";
			if (this.port_pvt_flag.equals("V"))
				return "Private";
		}
		return port_pvt_flag_desc;
	}

	public void setPort_pvt_flag_desc(String port_pvt_flag_desc) {
		this.port_pvt_flag_desc = port_pvt_flag_desc;
	}

	public String getTonnes_per_hoist() {
		return tonnes_per_hoist;
	}

	public void setTonnes_per_hoist(String tonnes_per_hoist) {
		this.tonnes_per_hoist = tonnes_per_hoist;
	}

	public String getWork_status() {
		return work_status;
	}

	public void setWork_status(String work_status) {
		this.work_status = work_status;
	}

	public String getEmployee_roll() {
		return employee_roll;
	}

	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}

	public String getEmployee_name() {
		if(this.employee != null)
			return this.employee.getEmployee_name();
		return employee_name;
	}

	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}

	public CHLPEmployeeEBean getEmployee() {
		return employee;
	}

	public void setEmployee(CHLPEmployeeEBean employee) {
		this.employee = employee;
	}

	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}

	public String getEqp_duration() {
		return eqp_duration;
	}

	public void setEqp_duration(String eqp_duration) {
		this.eqp_duration = eqp_duration;
	}

	public static DateFormat getFormatterHHmm() {
		return formatterHHmm;
	}

	public static void setFormatterHHmm(DateFormat formatterHHmm) {
		CargoLogSheetEquipmentDetailEBean.formatterHHmm = formatterHHmm;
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

	public String getToTime() {
		if (this.to_time == null)
			return "";
		String s = formatterHHmm.format(this.to_time);
		return s;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public String getEqp_duration_in_words() {
		if(this.eqp_duration != null)
		{
			try {
				int dtnDurationInMin=Integer.parseInt(this.eqp_duration);
				int hr=dtnDurationInMin/60;
				int min=dtnDurationInMin%60;
				String dtnDurationWords=Integer.toString(hr)+":"+Integer.toString(min);
				
				return dtnDurationWords;
			} catch (NumberFormatException e) {
				return eqp_duration;
			}
		}
		return eqp_duration_in_words;
	}

	public void setEqp_duration_in_words(String eqp_duration_in_words) {
		this.eqp_duration_in_words = eqp_duration_in_words;
	}

	
}
