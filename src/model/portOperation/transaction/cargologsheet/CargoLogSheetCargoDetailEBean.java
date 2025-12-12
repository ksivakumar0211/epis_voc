package model.portOperation.transaction.cargologsheet;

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

import model.chlp.master.employee.CHLPEmployeeEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.uom.UOMEBean;
import model.view.BergeVCNViewEBean;
import model.view.CargoLogSheetGangViewEBean;
import model.view.CargoLogSheetLocationViewEBean;
import model.view.CargoLogSheetWarfageExemptionViewEBean;
import model.view.ImportExportApplicationViewEBean;

@Entity
@IdClass(CargoLogSheetCargoDetailPK.class)
@Table(name="PO_TD_LOGSHEET_CAR_TR")
public class CargoLogSheetCargoDetailEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	@Id private String cargo_log_srlno; 
	@Id private String log_sheet_no; 
	
	private String imp_exp_trans_flg; 
	@Transient private String impExpTransDesc;
	
	private String cargo_desc; 
	@Transient private String cargo_desc_value; 
//	private String literage; 
	
	private String hazardous_flg; 
	private String cargo_of_oth_port; 
	private String exemption_flg; 
	
	private String exemption_reason_cd; 
	@Transient private String exemption_reason_name; 
	
	private String literage_flg; 
	
	private String literage_loc;
	@Transient private String literage_loc_name;
	
	private String barge_vcn; 
	@Transient private String barge_vessel_no; 
	@Transient private String barge_vessel_name; 
	
	private String barge_equip_id;
	
	private String sling_grab; 
	@Transient private String sling_grab_desc; 
	private String hatch_num; 
	private String hook_num; 
	private String bags; 
	private String qty; 
	
	private String uom; 
	@Transient private String uom_name; 
	
	private String shift_crane_derrik;
	@Transient private String shift_crane_derrik_desc; 
	
	private String ia_ea_no; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String remarks;
	private String dir_load_land_frm_ship_flg;
	
	private String item_no;
	private String qty_mt;
	
	@Transient private String handled_quantity;
	@Transient private String balance_quantity;
	
	@Transient private String ia_ea_quantity;
	@Transient private String pol_flag;
	
	private String equipment_no;
	private String equipment_type;
	
	private String operator_code;
	@Transient private String operator_name;
	
	private String gang_no;
	@Transient private String indent_code;
	@Transient private String gang_id;
	@Transient private String type_of_indent;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false, updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	//Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="barge_vcn",insertable=false,updatable=false)
	private BergeVCNViewEBean bergeBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="uom",insertable=false,updatable=false)
	private UOMEBean uomBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="exemption_reason_cd",insertable=false,updatable=false)
	private CargoLogSheetWarfageExemptionViewEBean reason;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="literage_loc",insertable=false,updatable=false)
	private LocationEBean location;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="cargo_desc",insertable=false,updatable=false)
	private CargoEBean cargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="operator_code",insertable=false,updatable=false)
	private CHLPEmployeeEBean  employee;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumns
	(
	  {
	 	@JoinColumn(name="ia_ea_no",referencedColumnName="ia_ea_no",insertable=false, updatable=false),
	 	@JoinColumn(name="item_no",referencedColumnName="item_no",insertable=false, updatable=false)
	  }
	)
	private ImportExportApplicationViewEBean importExportCargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="gang_no",insertable=false,updatable=false)
	private CargoLogSheetGangViewEBean  gang;
	
	//Ayan End
	
	public String getCargo_log_srlno() {
		return cargo_log_srlno;
	}

	public void setCargo_log_srlno(String cargo_log_srlno) {
		this.cargo_log_srlno = cargo_log_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getImp_exp_trans_flg() {
		return imp_exp_trans_flg;
	}

	public void setImp_exp_trans_flg(String imp_exp_trans_flg) {
		this.imp_exp_trans_flg = imp_exp_trans_flg;
	}

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	
	public String getBarge_vcn() {
		return barge_vcn;
	}

	public void setBarge_vcn(String barge_vcn) {
		this.barge_vcn = barge_vcn;
	}

	public String getBarge_equip_id() {
		return barge_equip_id;
	}

	public void setBarge_equip_id(String barge_equip_id) {
		this.barge_equip_id = barge_equip_id;
	}

	public String getSling_grab() {
		return sling_grab;
	}

	public void setSling_grab(String sling_grab) {
		this.sling_grab = sling_grab;
	}

	public String getHatch_num() {
		return hatch_num;
	}

	public void setHatch_num(String hatch_num) {
		this.hatch_num = hatch_num;
	}

	public String getHook_num() {
		return hook_num;
	}

	public void setHook_num(String hook_num) {
		this.hook_num = hook_num;
	}

	public String getBags() {
		return bags;
	}

	public void setBags(String bags) {
		this.bags = bags;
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

	public String getShift_crane_derrik() {
		return shift_crane_derrik;
	}

	public void setShift_crane_derrik(String shift_crane_derrik) {
		this.shift_crane_derrik = shift_crane_derrik;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public CargoLogSheetHdrEBean getCargologSheetHeader() {
		return cargologSheetHeader;
	}

	public void setCargologSheetHeader(CargoLogSheetHdrEBean cargologSheetHeader) {
		this.cargologSheetHeader = cargologSheetHeader;
	}

	public BergeVCNViewEBean getBergeBean() {
		return bergeBean;
	}

	public void setBergeBean(BergeVCNViewEBean bergeBean) {
		this.bergeBean = bergeBean;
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

	public String getImpExpTransDesc() {
		if(this.imp_exp_trans_flg.equals("I"))
			return "Import";
		if(this.imp_exp_trans_flg.equals("E"))
			return "Export";
		if(this.imp_exp_trans_flg.equals("T"))
			return "Transhipment";
		return impExpTransDesc;
	}

	public void setImpExpTransDesc(String impExpTransDesc) {
		this.impExpTransDesc = impExpTransDesc;
	}

	public String getDir_load_land_frm_ship_flg() {
		return dir_load_land_frm_ship_flg;
	}

	public void setDir_load_land_frm_ship_flg(String dir_load_land_frm_ship_flg) {
		this.dir_load_land_frm_ship_flg = dir_load_land_frm_ship_flg;
	}

	public String getHazardous_flg() {
		return hazardous_flg;
	}

	public void setHazardous_flg(String hazardous_flg) {
		this.hazardous_flg = hazardous_flg;
	}

	public String getCargo_of_oth_port() {
		return cargo_of_oth_port;
	}

	public void setCargo_of_oth_port(String cargo_of_oth_port) {
		this.cargo_of_oth_port = cargo_of_oth_port;
	}

	public String getExemption_flg() {
		return exemption_flg;
	}

	public void setExemption_flg(String exemption_flg) {
		this.exemption_flg = exemption_flg;
	}

	public String getExemption_reason_cd() {
		return exemption_reason_cd;
	}

	public void setExemption_reason_cd(String exemption_reason_cd) {
		this.exemption_reason_cd = exemption_reason_cd;
	}

	public String getLiterage_flg() {
		return literage_flg;
	}

	public void setLiterage_flg(String literage_flg) {
		this.literage_flg = literage_flg;
	}

	public String getLiterage_loc() {
		return literage_loc;
	}

	public void setLiterage_loc(String literage_loc) {
		this.literage_loc = literage_loc;
	}

	public String getLiterage_loc_name() {
		if(this.location != null)
			return this.location.getLocation_name();
		return literage_loc_name;
	}

	public void setLiterage_loc_name(String literage_loc_name) {
		this.literage_loc_name = literage_loc_name;
	}

	public String getExemption_reason_name() {
		if(this.reason != null)
			return this.reason.getDescript();
		return exemption_reason_name;
	}

	public void setExemption_reason_name(String exemption_reason_name) {
		this.exemption_reason_name = exemption_reason_name;
	}

	public CargoLogSheetWarfageExemptionViewEBean getReason() {
		return reason;
	}

	public void setReason(CargoLogSheetWarfageExemptionViewEBean reason) {
		this.reason = reason;
	}

	public LocationEBean getLocation() {
		return location;
	}

	public void setLocation(LocationEBean location) {
		this.location = location;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getCargo_desc_value() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargo_desc_value;
	}

	public void setCargo_desc_value(String cargo_desc_value) {
		this.cargo_desc_value = cargo_desc_value;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}

	public String getIa_ea_quantity() {
		if(this.importExportCargo != null)
			return this.importExportCargo.getQuantity_weight();
		return ia_ea_quantity;
	}

	public void setIa_ea_quantity(String ia_ea_quantity) {
		this.ia_ea_quantity = ia_ea_quantity;
	}

	public String getPol_flag() {
		if(this.importExportCargo != null)
			return this.importExportCargo.getPol_flag();
		return pol_flag;
	}

	public void setPol_flag(String pol_flag) {
		this.pol_flag = pol_flag;
	}

	public ImportExportApplicationViewEBean getImportExportCargo() {
		return importExportCargo;
	}

	public void setImportExportCargo(
			ImportExportApplicationViewEBean importExportCargo) {
		this.importExportCargo = importExportCargo;
	}

	public String getQty_mt() {
		return qty_mt;
	}

	public void setQty_mt(String qty_mt) {
		this.qty_mt = qty_mt;
	}

	public String getBarge_vessel_no() {
		if(this.bergeBean != null)
			return this.bergeBean.getVessel_no();
		return barge_vessel_no;
	}

	public void setBarge_vessel_no(String barge_vessel_no) {
		this.barge_vessel_no = barge_vessel_no;
	}

	public String getBarge_vessel_name() {
		return barge_vessel_name;
	}

	public void setBarge_vessel_name(String barge_vessel_name) {
		this.barge_vessel_name = barge_vessel_name;
	}

	public String getHandled_quantity() {
		return handled_quantity;
	}

	public void setHandled_quantity(String handled_quantity) {
		this.handled_quantity = handled_quantity;
	}

	public String getBalance_quantity() {
		return balance_quantity;
	}

	public void setBalance_quantity(String balance_quantity) {
		this.balance_quantity = balance_quantity;
	}

	public String getEquipment_no() {
		return equipment_no;
	}

	public void setEquipment_no(String equipment_no) {
		this.equipment_no = equipment_no;
	}

	public String getEquipment_type() {
		return equipment_type;
	}

	public void setEquipment_type(String equipment_type) {
		this.equipment_type = equipment_type;
	}

	public String getOperator_code() {
		return operator_code;
	}

	public void setOperator_code(String operator_code) {
		this.operator_code = operator_code;
	}

	public String getOperator_name() {
		if(this.employee != null)
			return this.employee.getEmployee_name();
		return operator_name;
	}

	public void setOperator_name(String operator_name) {
		this.operator_name = operator_name;
	}

	public String getGang_no() {
		return gang_no;
	}

	public void setGang_no(String gang_no) {
		this.gang_no = gang_no;
	}

	public CHLPEmployeeEBean getEmployee() {
		return employee;
	}

	public void setEmployee(CHLPEmployeeEBean employee) {
		this.employee = employee;
	}

	public String getIndent_code() {
		if(this.gang != null)
			return this.gang.getIndent_code();
		return indent_code;
	}

	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}

	public String getGang_id() {
		if(this.gang != null)
			return this.gang.getGang_number();
		return gang_id;
	}

	public void setGang_id(String gang_id) {
		this.gang_id = gang_id;
	}

	public CargoLogSheetGangViewEBean getGang() {
		return gang;
	}

	public void setGang(CargoLogSheetGangViewEBean gang) {
		this.gang = gang;
	}

	public String getType_of_indent() {
		if(this.gang != null)
			return this.gang.getType_of_indent();
		return type_of_indent;
	}

	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}

	public String getSling_grab_desc() {
		if(this.sling_grab != null)
		{
			if(this.sling_grab.equals("S"))
				return "Sling";
			if(this.sling_grab.equals("G"))
				return "Grab";
			if(this.sling_grab.equals("A"))
				return "Bags";
			if(this.sling_grab.equals("C"))
				return "Conveyor";
			if(this.sling_grab.equals("O"))
				return "Others";
		}
		return sling_grab_desc;
	}

	public void setSling_grab_desc(String sling_grab_desc) {
		this.sling_grab_desc = sling_grab_desc;
	}

	public String getShift_crane_derrik_desc() {
		if(this.shift_crane_derrik != null)
		{
			if(this.shift_crane_derrik.equals("S"))
				return "Ship Derrick";
			if(this.shift_crane_derrik.equals("C"))
				return "Crane";
			if(this.shift_crane_derrik.equals("E"))
				return "Port Equipment";
			if(this.shift_crane_derrik.equals("R"))
				return "Private Crane";
			if(this.shift_crane_derrik.equals("L"))
				return "Pipeline";
			if(this.shift_crane_derrik.equals("V"))
				return "Conveyer";
		}
		return shift_crane_derrik_desc;
	}

	public void setShift_crane_derrik_desc(String shift_crane_derrik_desc) {
		this.shift_crane_derrik_desc = shift_crane_derrik_desc;
	}
}
