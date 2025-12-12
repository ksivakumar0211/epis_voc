package model.portOperation.transaction.cargoAllocation;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@Table(name="PO_TH_STORAGE_PLAN")
public class CargoStoragePlanHeaderEBean implements IAuditEBean, Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String plan_id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date plan_date;
	
	private String warehouse_type;
	private String quantity;
	private String uom;
	private String pack_type;
	private String tot_area;
	private String max_length;
	private String max_width;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date alloc_from_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date alloc_to_date;
	
	private String zone_id;
	private String plan_closer;
	private String area_uom;
	private String length_uom;
	private String width_uom;
	private String vcn;
	private String party_cd;
	private String i_e_t_flag;
	private String ia_ea_no;
	private String item_no;
	private String cargo_desc;
	private String cargo_type_id;
	private String cargo_cd;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String modified_by; 
	
	
	public String getPlan_id() {
		return plan_id;
	}

	public void setPlan_id(String plan_id) {
		this.plan_id = plan_id;
	}

	public Date getPlan_date() {
		return plan_date;
	}

	public void setPlan_date(Date plan_date) {
		this.plan_date = plan_date;
	}

	public String getWarehouse_type() {
		return warehouse_type;
	}

	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getPack_type() {
		return pack_type;
	}

	public void setPack_type(String pack_type) {
		this.pack_type = pack_type;
	}

	public String getTot_area() {
		return tot_area;
	}

	public void setTot_area(String tot_area) {
		this.tot_area = tot_area;
	}

	public String getMax_length() {
		return max_length;
	}

	public void setMax_length(String max_length) {
		this.max_length = max_length;
	}

	public String getMax_width() {
		return max_width;
	}

	public void setMax_width(String max_width) {
		this.max_width = max_width;
	}

	public Date getAlloc_from_date() {
		return alloc_from_date;
	}

	public void setAlloc_from_date(Date alloc_from_date) {
		this.alloc_from_date = alloc_from_date;
	}

	public Date getAlloc_to_date() {
		return alloc_to_date;
	}

	public void setAlloc_to_date(Date alloc_to_date) {
		this.alloc_to_date = alloc_to_date;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getPlan_closer() {
		return plan_closer;
	}

	public void setPlan_closer(String plan_closer) {
		this.plan_closer = plan_closer;
	}

	public String getArea_uom() {
		return area_uom;
	}

	public void setArea_uom(String area_uom) {
		this.area_uom = area_uom;
	}

	public String getLength_uom() {
		return length_uom;
	}

	public void setLength_uom(String length_uom) {
		this.length_uom = length_uom;
	}

	public String getWidth_uom() {
		return width_uom;
	}

	public void setWidth_uom(String width_uom) {
		this.width_uom = width_uom;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getI_e_t_flag() {
		return i_e_t_flag;
	}

	public void setI_e_t_flag(String i_e_t_flag) {
		this.i_e_t_flag = i_e_t_flag;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public String getCargo_type_id() {
		return cargo_type_id;
	}

	public void setCargo_type_id(String cargo_type_id) {
		this.cargo_type_id = cargo_type_id;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	

}
