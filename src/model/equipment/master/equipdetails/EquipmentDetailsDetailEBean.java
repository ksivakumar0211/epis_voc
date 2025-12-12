package model.equipment.master.equipdetails;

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
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;


@Entity
@IdClass(EquipmentDetailsDetailPK.class)
@Table(name="EQ_MD_EQUIP_DETAILS")
public class EquipmentDetailsDetailEBean implements IAuditEBean,Serializable{
	
    private static final long serialVersionUID = 1L;
	
	@Id private String equip_type_cd; 
	@Id private String equip_no;
	
	private String del_flag,equip_condition,uom_cd,hauling_capacity,reference_no,status;
	
	private String sub_type_cd,equipment_name,equip_make,equip_cost,sub_type_desc;
    
    @Temporal(TemporalType.TIMESTAMP)
	private Date last_check_date;
    
    @Temporal(TemporalType.TIMESTAMP)
	private Date manufacture_date;
    
    @Temporal(TemporalType.TIMESTAMP)
	private Date purchase_date;
    
    @Temporal(TemporalType.TIMESTAMP)
	private Date warranty_valid_date;
    
    @Temporal(TemporalType.TIMESTAMP)
	private Date write_off_date;
    
    @Temporal(TemporalType.TIMESTAMP)
	private Date reference_date;	
    
    @Transient
	String last_check_date_s;
	
	@Transient
	String manufacture_date_s;
	
	@Transient
	String purchase_date_s;
	
	@Transient
	String warranty_valid_date_s;
	
	@Transient
	String write_off_date_s;
	
	@Transient
	String reference_date_s;

	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="equip_type_cd",referencedColumnName="equip_type_cd",insertable=false, updatable=false)})
	private EquipmentDetailsHeaderEBean equipHeader;
	
	@Transient
	private String uomDesc;	
	
	@Transient
	private String eqTypeDesc;
	
	//LOV for Equipment Type Code
/*	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean eqTypeEBean;*/

	//LOV for UOM Code
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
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

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getEquip_condition() {
		return equip_condition;
	}

	public void setEquip_condition(String equip_condition) {
		this.equip_condition = equip_condition;
	}

	public String getUom_cd() {
		return uom_cd;
	}

	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}

	public String getReference_no() {
		return reference_no;
	}

	public void setReference_no(String reference_no) {
		this.reference_no = reference_no;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getHauling_capacity() {
		return hauling_capacity;
	}

	public void setHauling_capacity(String hauling_capacity) {
		this.hauling_capacity = hauling_capacity;
	}	

	public Date getLast_check_date() {
		return last_check_date;
	}

	public void setLast_check_date(Date last_check_date) {
		this.last_check_date = last_check_date;
	}

	public Date getManufacture_date() {
		return manufacture_date;
	}

	public void setManufacture_date(Date manufacture_date) {
		this.manufacture_date = manufacture_date;
	}

	public Date getPurchase_date() {
		return purchase_date;
	}

	public void setPurchase_date(Date purchase_date) {
		this.purchase_date = purchase_date;
	}

	public Date getWarranty_valid_date() {
		return warranty_valid_date;
	}

	public void setWarranty_valid_date(Date warranty_valid_date) {
		this.warranty_valid_date = warranty_valid_date;
	}

	public Date getWrite_off_date() {
		return write_off_date;
	}

	public void setWrite_off_date(Date write_off_date) {
		this.write_off_date = write_off_date;
	}

	public Date getReference_date() {
		return reference_date;
	}

	public void setReference_date(Date reference_date) {
		this.reference_date = reference_date;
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

	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public EquipmentDetailsHeaderEBean getEquipHeader() {
		return equipHeader;
	}

	public void setEquipHeader(EquipmentDetailsHeaderEBean equipHeader) {
		this.equipHeader = equipHeader;
	}	
	
	public String getLast_check_date_s() {		
		return ModelUtil.dateTimeToString(this.last_check_date);
	}

	public void setLast_check_date_s(String last_check_date_s) {		
		this.last_check_date=ModelUtil.stringToDateTime(last_check_date_s);
	}

	public String getManufacture_date_s() {		
		return ModelUtil.dateTimeToString(this.manufacture_date);
	}

	public void setManufacture_date_s(String manufacture_date_s) {
		this.manufacture_date = ModelUtil.stringToDateTime(manufacture_date_s);
	}

	public String getPurchase_date_s() {		
		return ModelUtil.dateTimeToString(this.purchase_date);
	}

	public void setPurchase_date_s(String purchase_date_s) {
		this.purchase_date = ModelUtil.stringToDateTime(purchase_date_s);
	}

	public String getWarranty_valid_date_s() {		
		return ModelUtil.dateTimeToString(this.warranty_valid_date);
	}

	public void setWarranty_valid_date_s(String warranty_valid_date_s) {
		this.warranty_valid_date = ModelUtil.stringToDateTime(warranty_valid_date_s);
	}

	public String getWrite_off_date_s() {		
		return ModelUtil.dateTimeToString(this.write_off_date);
	}

	public void setWrite_off_date_s(String write_off_date_s) {
		this.write_off_date = ModelUtil.stringToDateTime(write_off_date_s);
	}

	public String getReference_date_s() {		
		return ModelUtil.dateTimeToString(this.reference_date);
	}

	public void setReference_date_s(String reference_date_s) {
		this.reference_date = ModelUtil.stringToDateTime(reference_date_s);
	}

	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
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

	public String getEqTypeDesc() {
		if(this.equipHeader != null)
		{
			return this.equipHeader.getEquip_type_desc();
		}
		return eqTypeDesc;
	}

	public void setEqTypeDesc(String eqTypeDesc) {
		this.eqTypeDesc = eqTypeDesc;
	}

	public String getSub_type_cd() {
		return sub_type_cd;
	}

	public void setSub_type_cd(String sub_type_cd) {
		this.sub_type_cd = sub_type_cd;
	}

	public String getEquipment_name() {
		return equipment_name;
	}

	public void setEquipment_name(String equipment_name) {
		this.equipment_name = equipment_name;
	}

	public String getEquip_make() {
		return equip_make;
	}

	public void setEquip_make(String equip_make) {
		this.equip_make = equip_make;
	}

	public String getEquip_cost() {
		return equip_cost;
	}

	public void setEquip_cost(String equip_cost) {
		this.equip_cost = equip_cost;
	}

	public String getSub_type_desc() {
		return sub_type_desc;
	}

	public void setSub_type_desc(String sub_type_desc) {
		this.sub_type_desc = sub_type_desc;
	}

/*	public EquipmentDetailsHeaderEBean getEqTypeEBean() {
		return eqTypeEBean;
	}

	public void setEqTypeEBean(EquipmentDetailsHeaderEBean eqTypeEBean) {
		this.eqTypeEBean = eqTypeEBean;
	}*/
	
	

}
