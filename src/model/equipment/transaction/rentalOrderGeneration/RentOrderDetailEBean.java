package model.equipment.transaction.rentalOrderGeneration;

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

import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(RentOrderDetailPK.class)
@Table(name="EQ_TD_RENT_ORDER")
public class RentOrderDetailEBean implements Serializable, IAuditEBean{
	
	private static final long serialVersionUID = 1L;
	
	@Id	private String equip_rent_order_no;
	@Id private String rent_order_srl_no;
	
    private String equip_type_cd,equip_no,equip_id,remarks,rent_closing_flag;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_start_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_end_date;	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date actual_start_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date actual_end_date;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String rentClosingFlagDesc;
	
	String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)	
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	String effective_start_date_s;
	
	@Transient
	String effective_end_date_s;
	
	@Transient
	String actual_start_date_s;
	
	@Transient
	String actual_end_date_s;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="equip_rent_order_no",referencedColumnName="equip_rent_order_no",insertable=false, updatable=false)})
	private RentOrderHeaderEBean rentOrderHeader;

	public String getEquip_rent_order_no() {
		return equip_rent_order_no;
	}

	public void setEquip_rent_order_no(String equip_rent_order_no) {
		this.equip_rent_order_no = equip_rent_order_no;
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

	public String getEquip_id() {
		return equip_id;
	}

	public void setEquip_id(String equip_id) {
		this.equip_id = equip_id;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getEffective_start_date() {
		return effective_start_date;
	}

	public void setEffective_start_date(Date effective_start_date) {
		this.effective_start_date = effective_start_date;
	}

	public Date getEffective_end_date() {
		return effective_end_date;
	}

	public void setEffective_end_date(Date effective_end_date) {
		this.effective_end_date = effective_end_date;
	}

	public Date getActual_start_date() {
		return actual_start_date;
	}

	public void setActual_start_date(Date actual_start_date) {
		this.actual_start_date = actual_start_date;
	}

	public Date getActual_end_date() {
		return actual_end_date;
	}

	public void setActual_end_date(Date actual_end_date) {
		this.actual_end_date = actual_end_date;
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

	public String getEffective_start_date_s() {
		return ModelUtil.dateTimeToString(this.effective_start_date);	
	}

	public void setEffective_start_date_s(String effective_start_date_s) {
		this.effective_start_date = ModelUtil.stringToDateTime(effective_start_date_s);	
	}

	public String getEffective_end_date_s() {
		return ModelUtil.dateTimeToString(this.effective_end_date);		
	}

	public void setEffective_end_date_s(String effective_end_date_s) {		
		this.effective_end_date = ModelUtil.stringToDateTime(effective_end_date_s);	
	}

	public String getActual_start_date_s() {
		return ModelUtil.dateTimeToString(this.actual_start_date);	
	}

	public void setActual_start_date_s(String actual_start_date_s) {
		this.actual_start_date = ModelUtil.stringToDateTime(actual_start_date_s);	
	}

	public String getActual_end_date_s() {
		return ModelUtil.dateTimeToString(this.actual_end_date);
	}

	public void setActual_end_date_s(String actual_end_date_s) {
		this.actual_end_date = ModelUtil.stringToDateTime(actual_end_date_s);
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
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

	public RentOrderHeaderEBean getRentOrderHeader() {
		return rentOrderHeader;
	}

	public void setRentOrderHeader(RentOrderHeaderEBean rentOrderHeader) {
		this.rentOrderHeader = rentOrderHeader;
	}

	public String getRent_order_srl_no() {
		return rent_order_srl_no;
	}

	public void setRent_order_srl_no(String rent_order_srl_no) {
		this.rent_order_srl_no = rent_order_srl_no;
	}

	public String getRent_closing_flag() {
		return rent_closing_flag;
	}

	public void setRent_closing_flag(String rent_closing_flag) {
		this.rent_closing_flag = rent_closing_flag;
	}

	public String getRentClosingFlagDesc() {
		return rentClosingFlagDesc;
	}

	public void setRentClosingFlagDesc(String rentClosingFlagDesc) {
		this.rentClosingFlagDesc = rentClosingFlagDesc;
	}
	
	

}
