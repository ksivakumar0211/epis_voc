/*********************************************************************
*
* File Name:				StoreHdrEBean.java
* Date of Creation:		    30-APR-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.master.store;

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

import model.cargoOperation.transaction.rentalOccupancy.RentalOccupancyDetEBean;
import model.portOperation.common.PortWarehouseViewEBean;
import model.portOperation.master.plotDetails.GroundTypeViewEBean;
import model.util.IAuditEBean;
import model.vessel.master.uom.UOMEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_MH_STORE_POSITION_TR")

public class StoreHdrEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String warehouse_id; // PK
	
	private String warehouse_type;
	private String no_of_bay; 
	private String no_of_row;
	private String total_area; 
	private String uom;
	private String warehouse_closer;
	/*Added By Soumita for Plot Details */
	private String warehouse_desc;
	private String location;
	private String authorised_by;
	private String warehouse_no;
	private String ground_category;
	@Transient
	private String locDesc;
	@Transient
	private String remarks;
	@Transient
	private String decsript;
	/* Adding Ends */
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	//This field will be used for UOM LOV
	@Transient private String uomDesc;
	//This field will be used for Type LOV
	@Transient private String typeDesc;
	
	private String position_length;
	private String position_width;
	private String is_uniform_position;
	
	private String unit_length;
	private String unit_width;
	
	
	/* ***************************************************
	 * Mapping for StoreDetail Starts Here
	 * ***************************************************/
		
	@OneToMany(mappedBy="storeHdr",cascade=CascadeType.ALL)
	private List<StoreDetailEBean> storeDtl;	
	
	/* ****************************************************
	 * Mapping for StoreDetail Ends Here
	 * ****************************************************/
	
	public List<StoreDetailEBean> getStoreDtl() {
		return storeDtl;
	}
	public void setStoreDtl(List<StoreDetailEBean> storeDtl) {
		this.storeDtl = storeDtl;
	}
	
	/* ***********************************************************************
	 * Mapping for LOV Starts Here
	 * ***********************************************************************/
	
	//LOV for UOM LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom", insertable = false, updatable = false)
	private UOMEBean  uomBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "warehouse_id",referencedColumnName = "warehouse_location")
	@Transient private RentalOccupancyDetEBean rental;
	
	public UOMEBean getUomBean() {
		return uomBean;
	}
	public void setUomBean(UOMEBean uomBean) {
		this.uomBean = uomBean;
	}
	/* ***********************************************************************
	 * Mapping for LOV Ends Here
	 * ***********************************************************************/
	
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "warehouse_type", insertable = false, updatable = false)
	private PortWarehouseViewEBean wareHouseTypeBean;
	
	// Ayan End
	
	//LOV for Ground TYpe
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "warehouse_type", insertable = false, updatable = false)
		private GroundTypeViewEBean  groundTypeViewEBean;
		
		
	public GroundTypeViewEBean getGroundTypeViewEBean() {
			return groundTypeViewEBean;
		}
		public void setGroundTypeViewEBean(GroundTypeViewEBean groundTypeViewEBean) {
			this.groundTypeViewEBean = groundTypeViewEBean;
		}
	public String getWarehouse_id() {
		return warehouse_id;
	}
	public void setWarehouse_id(String warehouse_id) {
		this.warehouse_id = warehouse_id;
	}
	public String getWarehouse_type() {
		return warehouse_type;
	}
	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}
	public String getNo_of_bay() {
		return no_of_bay;
	}
	public void setNo_of_bay(String no_of_bay) {
		this.no_of_bay = no_of_bay;
	}
	public String getNo_of_row() {
		return no_of_row;
	}
	public void setNo_of_row(String no_of_row) {
		this.no_of_row = no_of_row;
	}
	public String getTotal_area() {
		return total_area;
	}
	public void setTotal_area(String total_area) {
		this.total_area = total_area;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getWarehouse_closer() {
		return warehouse_closer;
	}
	public void setWarehouse_closer(String warehouse_closer) {
		this.warehouse_closer = warehouse_closer;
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
	public String getUomDesc() 
	{
		if(this.uomBean != null)
		{
			return this.uomBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	public String getTypeDesc() {
		if(this.wareHouseTypeBean != null)
			return this.wareHouseTypeBean.getDescript();
		return typeDesc;
	}
	public void setTypeDesc(String typeDesc) {
		this.typeDesc = typeDesc;
	}
	public String getPosition_length() {
		return position_length;
	}
	public void setPosition_length(String position_length) {
		this.position_length = position_length;
	}
	public String getPosition_width() {
		return position_width;
	}
	public void setPosition_width(String position_width) {
		this.position_width = position_width;
	}
	public String getIs_uniform_position() {
		return is_uniform_position;
	}
	public void setIs_uniform_position(String is_uniform_position) {
		this.is_uniform_position = is_uniform_position;
	}
	public PortWarehouseViewEBean getWareHouseTypeBean() {
		return wareHouseTypeBean;
	}
	public void setWareHouseTypeBean(PortWarehouseViewEBean wareHouseTypeBean) {
		this.wareHouseTypeBean = wareHouseTypeBean;
	}
	
	/* Added By Soumita */
	
	public String getWarehouse_desc() {
		return warehouse_desc;
	}
	public void setWarehouse_desc(String warehouse_desc) {
		this.warehouse_desc = warehouse_desc;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getAuthorised_by() {
		return authorised_by;
	}
	public void setAuthorised_by(String authorised_by) {
		this.authorised_by = authorised_by;
	}
	public String getWarehouse_no() {
		return warehouse_no;
	}
	public void setWarehouse_no(String warehouse_no) {
		this.warehouse_no = warehouse_no;
	}
	
	public String getGround_category() {
		return ground_category;
	}
	public void setGround_category(String ground_category) {
		this.ground_category = ground_category;
	}
	public String getLocDesc() {
		if(this.location != null)
		{
			if(this.location.equals("I"))
				return "Inside";
			else 
				if(this.location.equals("O"))
					return "Outside";
				else
					return "...";
		}
		return locDesc;
	}
	public void setLocDesc(String locDesc) {
		this.locDesc = locDesc;
	}
	public String getRemarks() {
		if (this.groundTypeViewEBean != null)
		{
			return this.groundTypeViewEBean.getRemarks();
		}
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getDecsript() {
		if (this.groundTypeViewEBean != null)
		{
			return this.groundTypeViewEBean.getDescript();
		}
		return decsript;
	}
	public void setDecsript(String decsript) {
		this.decsript = decsript;
	}
	public String getUnit_length() {
		return unit_length;
	}
	public void setUnit_length(String unit_length) {
		this.unit_length = unit_length;
	}
	public String getUnit_width() {
		return unit_width;
	}
	public void setUnit_width(String unit_width) {
		this.unit_width = unit_width;
	}
	public RentalOccupancyDetEBean getRental() {
		return rental;
	}
	public void setRental(RentalOccupancyDetEBean rental) {
		this.rental = rental;
	}
	
	
}
