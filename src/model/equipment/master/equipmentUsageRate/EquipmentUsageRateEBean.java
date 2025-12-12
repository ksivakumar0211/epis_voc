package model.equipment.master.equipmentUsageRate;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;


@Entity
@Table(name = "EQ_M_RATE")
public class EquipmentUsageRateEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
    private String rate_cd;
	
	private String equip_vehicle_flag,ref_type_cd,rate_details,foreign_coastal,capacity_from,capacity_to,capacity_uom;
	private String unit_value,unit_uom,rate_value,del_flag;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_from;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_upto;
	
	@Transient
	String valid_from_s;
	
	@Transient
	String valid_upto_s;	
	
	@Transient
	private String refTypeDesc;
	
	@Transient
	private String unitUomDesc;
	
	@Transient
	private String capacityUomDesc;
	
	
    String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	//LOV for UOM Code
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_uom", referencedColumnName="uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
	//LOV for UOM Code For Capacity
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "capacity_uom", referencedColumnName="uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean1;
	
	//LOV for UOM Code
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ref_type_cd", referencedColumnName="equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	@Transient
	private String delFlagDesc;
	
	@Transient
	private String equipmentVehicleFlag;
	
	@Transient
	private String foreignCoastalFlag;
	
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
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	public String getEquip_vehicle_flag() {		
		return equip_vehicle_flag;
	}
	public void setEquip_vehicle_flag(String equip_vehicle_flag) {
		this.equip_vehicle_flag = equip_vehicle_flag;
	}
	public String getRef_type_cd() {
		return ref_type_cd;
	}
	public void setRef_type_cd(String ref_type_cd) {
		this.ref_type_cd = ref_type_cd;
	}
	public String getRate_details() {
		return rate_details;
	}
	public void setRate_details(String rate_details) {
		this.rate_details = rate_details;
	}
	public String getForeign_coastal() {		
		return foreign_coastal;
	}
	public void setForeign_coastal(String foreign_coastal) {
		this.foreign_coastal = foreign_coastal;
	}
	public String getCapacity_from() {
		return capacity_from;
	}
	public void setCapacity_from(String capacity_from) {
		this.capacity_from = capacity_from;
	}
	public String getCapacity_to() {
		return capacity_to;
	}
	public void setCapacity_to(String capacity_to) {
		this.capacity_to = capacity_to;
	}
	public String getCapacity_uom() {
		return capacity_uom;
	}
	public void setCapacity_uom(String capacity_uom) {
		this.capacity_uom = capacity_uom;
	}
	public String getUnit_value() {
		return unit_value;
	}
	public void setUnit_value(String unit_value) {
		this.unit_value = unit_value;
	}
	public String getUnit_uom() {
		return unit_uom;
	}
	public void setUnit_uom(String unit_uom) {
		this.unit_uom = unit_uom;
	}
	public String getRate_value() {
		return rate_value;
	}
	public void setRate_value(String rate_value) {
		this.rate_value = rate_value;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public Date getValid_from() {
		return valid_from;
	}
	public void setValid_from(Date valid_from) {
		this.valid_from = valid_from;
	}
	
	public String getValid_from_s() {
		return ModelUtil.dateTimeToString(this.valid_from);			
	}
	public void setValid_from_s(String valid_from_s) {
		this.valid_from = ModelUtil.stringToDateTime(valid_from_s);			
	}
	
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public String getRefTypeDesc() {
		if(this.equipmentDetailsHeaderEBean != null)
		{
			return this.equipmentDetailsHeaderEBean.getEquip_type_desc();
		}
		return refTypeDesc;
	}
	public void setRefTypeDesc(String refTypeDesc) {
		this.refTypeDesc = refTypeDesc;
	}
	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}
	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}
	public Date getValid_upto() {
		return valid_upto;
	}
	public void setValid_upto(Date valid_upto) {
		this.valid_upto = valid_upto;
	}
	public String getValid_upto_s() {
		return ModelUtil.dateTimeToString(this.valid_upto);			
	}
	public void setValid_upto_s(String valid_upto_s) {
		this.valid_upto = ModelUtil.stringToDateTime(valid_upto_s);			
	}
	public String getUnitUomDesc() {
		if(this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return unitUomDesc;
	}
	public void setUnitUomDesc(String unitUomDesc) {
		this.unitUomDesc = unitUomDesc;
	}
	public String getCapacityUomDesc() {
		if(this.uomEBean1 != null)
		{
			return this.uomEBean1.getUom_desc();
		}
		return capacityUomDesc;
	}
	public void setCapacityUomDesc(String capacityUomDesc) {
		this.capacityUomDesc = capacityUomDesc;
	}

	public String getEquipmentVehicleFlag() {
		if(this.equip_vehicle_flag != null)
		{
			if(this.equip_vehicle_flag.equals("E"))
				return "EQUIPMENT";
			else 
				if(this.equip_vehicle_flag.equals("V"))
					return "VEHICLE";
				else
					return "...";
		}
		return equipmentVehicleFlag;
	}

	public void setEquipmentVehicleFlag(String equipmentVehicleFlag) {
		this.equipmentVehicleFlag = equipmentVehicleFlag;
	}

	public String getForeignCoastalFlag() {
		if(this.foreign_coastal != null)
		{
			if(this.foreign_coastal.equals("F"))
				return "FOREIGN";
			else 
				if(this.foreign_coastal.equals("C"))
					return "COASTAL";
				else
					return "...";
		}
		return foreignCoastalFlag;
	}

	public void setForeignCoastalFlag(String foreignCoastalFlag) {
		this.foreignCoastalFlag = foreignCoastalFlag;
	}

	public UOMEBean getUomEBean1() {
		return uomEBean1;
	}

	public void setUomEBean1(UOMEBean uomEBean1) {
		this.uomEBean1 = uomEBean1;
	}

}
