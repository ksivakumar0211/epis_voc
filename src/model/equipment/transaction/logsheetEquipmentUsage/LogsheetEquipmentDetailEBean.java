package model.equipment.transaction.logsheetEquipmentUsage;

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

import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.portOperation.master.reasonMaster.ReasonMasterEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;




@Entity
@IdClass(LogsheetEquipmentDetailPK.class)
@Table(name="EQ_TD_LOGSHEET_EQUIP_TR")
public class LogsheetEquipmentDetailEBean implements IAuditEBean,Serializable{
	
	 private static final long serialVersionUID = 1L;
		
	@Id private String log_sheet_no; 
	@Id private String equip_log_srlno;
	
	private String port_pvt_flag,resource_indent_id,equip_srl_no,specific_equip_srl_no,equip_type_cd,equip_no,license_id,equip_id_no;
	private String idle_flag,reason_cd,qty,uom,remarks,zone_id;	
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date from_time;

	@Temporal(TemporalType.TIMESTAMP)
	private Date to_time;
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	String from_time_s;

	@Transient
	String to_time_s;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String idleFlagDesc;
	
	@Transient
	String reasonDesc;
	
	@Transient
	String uomDesc;
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="log_sheet_no",insertable=false, updatable=false)})
	private CargoLogSheetHdrEBean cargoLogSheetHdr;
	
	//LOV for UOM Code
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom", referencedColumnName="uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	//LOV for Reason Desc
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "reason_cd", referencedColumnName="reason_type_cd", insertable = false, updatable = false)
	private ReasonMasterEBean reasonMasterEBean;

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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getFrom_time() {
		return from_time;
	}

	public void setFrom_time(Date from_time) {
		this.from_time = from_time;
	}

	public Date getTo_time() {
		return to_time;
	}

	public void setTo_time(Date to_time) {
		this.to_time = to_time;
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
		return ModelUtil.dateTimeToString(this.from_time);			
	}

	public void setFrom_time_s(String from_time_s) {
		this.from_time = ModelUtil.stringToDateTime(from_time_s);
	}

	public String getTo_time_s() {
		return ModelUtil.dateTimeToString(this.to_time);
	}

	public void setTo_time_s(String to_time_s) {
		this.to_time = ModelUtil.stringToDateTime(to_time_s);			
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getEquipTypeDesc() {
		if(this.equipmentDetailsHeaderEBean != null)
		{
			return this.equipmentDetailsHeaderEBean.getEquip_type_desc();
		}
		return equipTypeDesc;
	}

	public void setEquipTypeDesc(String equipTypeDesc) {
		this.equipTypeDesc = equipTypeDesc;
	}

	public String getIdleFlagDesc() {
		if(this.idle_flag != null)
		{
			if(this.idle_flag.equals("Y"))
				return "Yes";
			else 
				if(this.idle_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return idleFlagDesc;
	}

	public void setIdleFlagDesc(String idleFlagDesc) {
		this.idleFlagDesc = idleFlagDesc;
	}

	public String getReasonDesc() {
		if(this.reasonMasterEBean != null)
		{
			return this.reasonMasterEBean.getReason_desc();
		}
		return reasonDesc;
	}

	public void setReasonDesc(String reasonDesc) {
		this.reasonDesc = reasonDesc;
	}

	public String getUomDesc() {
		if(this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return uomDesc;
	}

	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}

	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}

	public ReasonMasterEBean getReasonMasterEBean() {
		return reasonMasterEBean;
	}

	public void setReasonMasterEBean(ReasonMasterEBean reasonMasterEBean) {
		this.reasonMasterEBean = reasonMasterEBean;
	}

	public CargoLogSheetHdrEBean getCargoLogSheetHdr() {
		return cargoLogSheetHdr;
	}

	public void setCargoLogSheetHdr(CargoLogSheetHdrEBean cargoLogSheetHdr) {
		this.cargoLogSheetHdr = cargoLogSheetHdr;
	}
	
	

}
