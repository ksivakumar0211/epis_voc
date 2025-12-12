package model.equipment.transaction.rentalOrderGeneration;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="EQ_TH_RENT_ORDER")
public class RentOrderHeaderEBean implements IAuditEBean,Serializable{
	
    private static final long serialVersionUID = 1L;
	
	@Id
	private String equip_rent_order_no;
	
	private String equip_rent_appl_id,zone_id,pvt_govt_flag;
	
	
	
    String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	String zoneDesc;
	
	@Transient
	String pvtGovtFlagDesc;
	
	@OneToMany(mappedBy="rentOrderHeader",cascade=CascadeType.ALL)
    private List<RentOrderDetailEBean> RentOrderDetail;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "zone_id", insertable = false, updatable = false)
	private ZoneEBean zoneEBean;

	public String getEquip_rent_order_no() {
		return equip_rent_order_no;
	}

	public void setEquip_rent_order_no(String equip_rent_order_no) {
		this.equip_rent_order_no = equip_rent_order_no;
	}

	public String getEquip_rent_appl_id() {
		return equip_rent_appl_id;
	}

	public void setEquip_rent_appl_id(String equip_rent_appl_id) {
		this.equip_rent_appl_id = equip_rent_appl_id;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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

	public List<RentOrderDetailEBean> getRentOrderDetail() {
		return RentOrderDetail;
	}

	public void setRentOrderDetail(List<RentOrderDetailEBean> rentOrderDetail) {
		RentOrderDetail = rentOrderDetail;
	}

	public String getZoneDesc() {
		if(this.zoneEBean != null)
		{
			return this.zoneEBean.getZone();
		}
		return zoneDesc;
	}

	public void setZoneDesc(String zoneDesc) {
		this.zoneDesc = zoneDesc;
	}

	public ZoneEBean getZoneEBean() {
		return zoneEBean;
	}

	public void setZoneEBean(ZoneEBean zoneEBean) {
		this.zoneEBean = zoneEBean;
	}

	public String getPvtGovtFlagDesc() {
		if(this.pvt_govt_flag != null)
		{
			if(this.pvt_govt_flag.equals("P"))
				return "Private";
			else if(this.pvt_govt_flag.equals("G"))
				return "Govt";			
			else
				return "...";
		}
		return pvtGovtFlagDesc;
	}

	public void setPvtGovtFlagDesc(String pvtGovtFlagDesc) {
		this.pvtGovtFlagDesc = pvtGovtFlagDesc;
	}

	public String getPvt_govt_flag() {
		return pvt_govt_flag;
	}

	public void setPvt_govt_flag(String pvt_govt_flag) {
		this.pvt_govt_flag = pvt_govt_flag;
	}
		

}
