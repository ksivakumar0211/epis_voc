package model.portOperation.transaction.cargoOccupancy;

import java.io.Serializable;
import java.util.ArrayList;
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
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.cargoOperation.transaction.cargoOccupancyRentalArea.CargoOccupancyRentalAreaAllotOrderVwEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.CargoOccupancyAreaUomViewEBean;
import model.view.CargoOccupancyLengthUomViewEBean;
import model.view.CargoOccupancyPackageTypeViewEBean;
import model.view.CargoOccupancyStoreOrderViewEBean;
import model.view.CargoOccupancyUomViewEBean;
import model.view.CargoOccupancyWareHouseTypeViewEBean;


@Entity
@Table(name="PO_TH_STORE_MOVE_OCCU")
public class CargoOccupancyHeaderEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String occupancy_id; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date occupancy_date; 
	@Transient private String occupancy_date_s;
	
	private String store_order_id; 
	@Transient private String store_order_name; 
	@Transient private String cargo_desc; 
	/*Commented By Soumita On 21.02.13
	 * 
	 * @Transient private String vcn;
	@Transient private String ia_ea_no;
	@Transient private String item_no;*/
	
	private String warehouse_type; 
	@Transient private String warehouse_type_name; 
	
	private String quantity; 
	
	private String uom; 
	@Transient private String uom_name;
	
	private String pack_type; 
	@Transient private String pack_type_name;
	
	private String tot_area; 
	private String max_length; 
	private String max_width; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date occu_from_date; 
	@Transient private String occu_from_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date occu_to_date; 
	@Transient private String occu_to_date_s; 
	
	private String occupancy_closer; 
	private String occupancy_activity; 
	private String zone_id; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String modified_by; 
	private String operation_type;
	@Transient private String operation_type_name;
	@Transient private String operation;
	
	private String area_uom;
	@Transient private String area_uom_name;
	
	private String length_uom;
	@Transient private String length_uom_name;
	
	private String width_uom;
	@Transient private String width_uom_name;
	
	// Occupancy Detail
	@OneToMany(mappedBy="cargoOccupancyHeader",cascade=CascadeType.ALL)
    private List<CargoOccupancyDetailEBean> occupancyDetail;
	
	// Equipment Occupancy Detail
	@OneToMany(mappedBy="cargoOccupancyHeader",cascade=CascadeType.ALL)
    private List<CargoOccupancyEquipmentDetailEBean> equipmentDetail;
	
	// Ayan Start 
	
	/*Commented By Soumita on 21.02.13 
	 * @NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "store_order_id", insertable = false, updatable = false)
	private CargoOccupancyStoreOrderViewEBean  storeBean;
	
	Commenting Ends : Soumita*/
	
	/* Added By Soumita On 21.02.13 */
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "store_order_id", insertable = false, updatable = false)
	private CargoOccupancyRentalAreaAllotOrderVwEBean  allotOrderBean;
	/*Adding Ends : Soumita */
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "warehouse_type", insertable = false, updatable = false)
	private CargoOccupancyWareHouseTypeViewEBean  wareHouseTypeBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom", insertable = false, updatable = false)
	private CargoOccupancyUomViewEBean  uomBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "pack_type", insertable = false, updatable = false)
	private CargoOccupancyPackageTypeViewEBean  packageBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "area_uom", insertable = false, updatable = false)
	private CargoOccupancyAreaUomViewEBean  areaUom;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "length_uom", insertable = false, updatable = false)
	private CargoOccupancyLengthUomViewEBean  lengthUom;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "width_uom", insertable = false, updatable = false)
	private CargoOccupancyLengthUomViewEBean  widthUom;
	
	// Ayan End
	
	public String getOccupancy_id() {
		return occupancy_id;
	}
	public void setOccupancy_id(String occupancy_id) {
		this.occupancy_id = occupancy_id;
	}
	public Date getOccupancy_date() {
		return occupancy_date;
	}
	public void setOccupancy_date(Date occupancy_date) {
		this.occupancy_date = occupancy_date;
	}
	public String getOccupancy_date_s() {
		this.occupancy_date_s=ModelUtil.dateTimeYYYYToString(this.occupancy_date);	
		return occupancy_date_s;
	}
	public void setOccupancy_date_s(String occupancy_date_s) {
		this.occupancy_date_s = occupancy_date_s;
		this.occupancy_date = ModelUtil.stringToDateTimeYYYY(occupancy_date_s);		
	}
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}
	public String getStore_order_name() {
		return store_order_name;
	}
	public void setStore_order_name(String store_order_name) {
		this.store_order_name = store_order_name;
	}
	public String getWarehouse_type() {
		return warehouse_type;
	}
	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}
	public String getWarehouse_type_name() {
		if(this.wareHouseTypeBean != null)
			return this.wareHouseTypeBean.getDescript();
		return warehouse_type_name;
	}
	public void setWarehouse_type_name(String warehouse_type_name) {
		this.warehouse_type_name = warehouse_type_name;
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
	public String getUom_name() {
		if(this.uomBean != null)
			return this.uomBean.getUom_desc();
		return uom_name;
	}
	public void setUom_name(String uom_name) {
		this.uom_name = uom_name;
	}
	public String getPack_type() {
		return pack_type;
	}
	public void setPack_type(String pack_type) {
		this.pack_type = pack_type;
	}
	public String getPack_type_name() {
		if(this.packageBean != null)
			return this.packageBean.getPackage_type_desc();
		return pack_type_name;
	}
	public void setPack_type_name(String pack_type_name) {
		this.pack_type_name = pack_type_name;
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
	public Date getOccu_from_date() {
		return occu_from_date;
	}
	public void setOccu_from_date(Date occu_from_date) {
		this.occu_from_date = occu_from_date;
	}
	public String getOccu_from_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.occu_from_date);	
	}
	public void setOccu_from_date_s(String occu_from_date_s) {
		this.occu_from_date =  ModelUtil.stringToDateTimeYYYY(occu_from_date_s);		
	}
	public Date getOccu_to_date() {
		return occu_to_date;
	}
	public void setOccu_to_date(Date occu_to_date) {
		this.occu_to_date = occu_to_date;
	}
	public String getOccu_to_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.occu_to_date);	
	}
	public void setOccu_to_date_s(String occu_to_date_s) {
		this.occu_to_date = ModelUtil.stringToDateTimeYYYY(occu_to_date_s);	
	}
	public String getOccupancy_closer() {
		return occupancy_closer;
	}
	public void setOccupancy_closer(String occupancy_closer) {
		this.occupancy_closer = occupancy_closer;
	}
	public String getOccupancy_activity() {
		return occupancy_activity;
	}
	public void setOccupancy_activity(String occupancy_activity) {
		this.occupancy_activity = occupancy_activity;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	public String getOperation_type() {
		return operation_type;
	}
	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}
	public String getOperation_type_name() {
		if(this.operation_type.equals("CO"))
			return "Cargo Occupancy";
		if(this.operation_type.equals("CM"))
			return "Cargo Movement";
		if(this.operation_type.equals("CR"))
			return "Cargo Release";
		return operation_type_name;
	}
	public void setOperation_type_name(String operation_type_name) {
		this.operation_type_name = operation_type_name;
	}
	public List<CargoOccupancyDetailEBean> getOccupancyDetail() {
		return occupancyDetail;
	}
	public void setOccupancyDetail(List<CargoOccupancyDetailEBean> occupancyDetail) {
		this.occupancyDetail = occupancyDetail;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setOccupancyDetails(CargoOccupancyDetailEBean detail) {
		occupancyDetail=new ArrayList();
		this.occupancyDetail.add(detail);
	}
	public List<CargoOccupancyEquipmentDetailEBean> getEquipmentDetail() {
		return equipmentDetail;
	}
	public void setEquipmentDetail(
			List<CargoOccupancyEquipmentDetailEBean> equipmentDetail) {
		this.equipmentDetail = equipmentDetail;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setEquipmentDetails(CargoOccupancyEquipmentDetailEBean detail) {
		equipmentDetail=new ArrayList();
		this.equipmentDetail.add(detail);
	}
	/*public CargoOccupancyStoreOrderViewEBean getStoreBean() {
		return storeBean;
	}
	public void setStoreBean(CargoOccupancyStoreOrderViewEBean storeBean) {
		this.storeBean = storeBean;
	}*/
	public CargoOccupancyWareHouseTypeViewEBean getWareHouseTypeBean() {
		return wareHouseTypeBean;
	}
	public void setWareHouseTypeBean(
			CargoOccupancyWareHouseTypeViewEBean wareHouseTypeBean) {
		this.wareHouseTypeBean = wareHouseTypeBean;
	}
	public CargoOccupancyUomViewEBean getUomBean() {
		return uomBean;
	}
	public void setUomBean(CargoOccupancyUomViewEBean uomBean) {
		this.uomBean = uomBean;
	}
	public CargoOccupancyPackageTypeViewEBean getPackageBean() {
		return packageBean;
	}
	public void setPackageBean(CargoOccupancyPackageTypeViewEBean packageBean) {
		this.packageBean = packageBean;
	}
	public String getArea_uom() {
		return area_uom;
	}
	public void setArea_uom(String area_uom) {
		this.area_uom = area_uom;
	}
	public String getArea_uom_name() {
		if(this.areaUom != null)
			return this.areaUom.getUom_desc();
		return area_uom_name;
	}
	public void setArea_uom_name(String area_uom_name) {
		this.area_uom_name = area_uom_name;
	}
	public String getLength_uom() {
		return length_uom;
	}
	public void setLength_uom(String length_uom) {
		this.length_uom = length_uom;
	}
	public String getLength_uom_name() {
		if(this.lengthUom != null)
			return this.lengthUom.getUom_desc();
		return length_uom_name;
	}
	public void setLength_uom_name(String length_uom_name) {
		this.length_uom_name = length_uom_name;
	}
	public String getWidth_uom() {
		return width_uom;
	}
	public void setWidth_uom(String width_uom) {
		this.width_uom = width_uom;
	}
	public String getWidth_uom_name() {
		if(this.widthUom != null)
			return this.widthUom.getUom_desc();
		return width_uom_name;
	}
	public void setWidth_uom_name(String width_uom_name) {
		this.width_uom_name = width_uom_name;
	}
	public CargoOccupancyAreaUomViewEBean getAreaUom() {
		return areaUom;
	}
	public void setAreaUom(CargoOccupancyAreaUomViewEBean areaUom) {
		this.areaUom = areaUom;
	}
	public CargoOccupancyLengthUomViewEBean getLengthUom() {
		return lengthUom;
	}
	public void setLengthUom(CargoOccupancyLengthUomViewEBean lengthUom) {
		this.lengthUom = lengthUom;
	}
	public CargoOccupancyLengthUomViewEBean getWidthUom() {
		return widthUom;
	}
	public void setWidthUom(CargoOccupancyLengthUomViewEBean widthUom) {
		this.widthUom = widthUom;
	}
	public String getCargo_desc() {
		if(this.allotOrderBean != null)
				return this.allotOrderBean.getCargo_desc();
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	/*public String getVcn() {
		if(this.storeBean != null)
			return this.storeBean.getVcn();
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getIa_ea_no() {
		if(this.storeBean != null)
			return this.storeBean.getIa_ea_no();
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getItem_no() {
		if(this.storeBean != null)
			return this.storeBean.getItem_no();
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}*/
	public String getOperation() {
		if(this.operation_type != null)
			return this.operation_type;
		return operation;
	}
	public void setOperation(String operation) {
		if(this.operation_type != null)
			this.operation=this.operation_type;
		this.operation = operation;
	}
	public CargoOccupancyRentalAreaAllotOrderVwEBean getAllotOrderBean() {
		return allotOrderBean;
	}
	public void setAllotOrderBean(
			CargoOccupancyRentalAreaAllotOrderVwEBean allotOrderBean) {
		this.allotOrderBean = allotOrderBean;
	}
	
	
}
