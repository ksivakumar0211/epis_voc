package model.equipment.application.equipmentAllocation;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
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

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyEquipmentDetailEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;


@Entity
@IdClass(ResourceEquipmentAllocationDOFDPK.class)
@Table(name="EQ_DOFD_RES_ALLO_EQUIP")
public class ResourceEquipmentAllocationDOFDEBean implements IAuditEBean,Serializable {
	
private static final long serialVersionUID = 1L;
	
	@Id private String resource_indent_id; 
	@Id private String equip_srl_no;
	@Id private String specific_equip_srl_no;
	
	private String equip_no,equip_type_cd,remarks,zone_id;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date start_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_time;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String start_time_s;
	
	@Transient
	String end_time_s;
	/*************Added by Jayanta*******************/
	private String location_cd;
	@Transient
	private String location_cd_desc;
	
		@OneToOne(fetch=FetchType.EAGER)
		@JoinColumn(name="location_cd",referencedColumnName="location_cd", insertable=false,updatable=false)
		private LocationEBean locationEBean;
	
	/*******************END**************************/
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="resource_indent_id",referencedColumnName="resource_indent_id",insertable=false, updatable=false),
	@JoinColumn(name="equip_srl_no", referencedColumnName="equip_srl_no", insertable=false, updatable=false)
          })
	private ResourceIndentEquipmentDetailEBean resourceIndentEquipmentDetail;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	
	// Ayan Start

		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumns(
				  {
				 	@JoinColumn(name="resource_indent_id",referencedColumnName="resource_indent_id",insertable=false, updatable=false),
				 	@JoinColumn(name="equip_srl_no",referencedColumnName="equip_srl_no",insertable=false, updatable=false),
				 	@JoinColumn(name="specific_equip_srl_no",referencedColumnName="specific_equip_srl_no",insertable=false, updatable=false)
				  }
				)
		@Transient private CargoOccupancyEquipmentDetailEBean occupancyEquipmentDetail;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumns(
				  {
				 	@JoinColumn(name="resource_indent_id",referencedColumnName="resource_indent_id",insertable=false, updatable=false),
				 	@JoinColumn(name="equip_srl_no",referencedColumnName="equip_srl_no",insertable=false, updatable=false),
				 	@JoinColumn(name="specific_equip_srl_no",referencedColumnName="specific_equip_srl_no",insertable=false, updatable=false)
				  }
				)
		@Transient private CargoOccupancyEquipmentDetailEBean logSheetEquipmentDetail;
			
		// Ayan End
	
    String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)	
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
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

	public String getEquip_no() {
		return equip_no;
	}

	public void setEquip_no(String equip_no) {
		this.equip_no = equip_no;
	}

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getStart_time() {
		return start_time;
	}

	public void setStart_time(Date start_time) {
		this.start_time = start_time;
	}

	public Date getEnd_time() {
		return end_time;
	}

	public void setEnd_time(Date end_time) {
		this.end_time = end_time;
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

	public String getStart_time_s() {
		return ModelUtil.dateTimeToString(this.start_time);		
	}

	public void setStart_time_s(String start_time_s) {		
		this.start_time = ModelUtil.stringToDateTime(start_time_s);
	}

	public String getEnd_time_s() {
		return ModelUtil.dateTimeToString(this.end_time);	
	}

	public void setEnd_time_s(String end_time_s) {		
		this.end_time = ModelUtil.stringToDateTime(end_time_s);
	}

	public EquipmentDetailsHeaderEBean getEquipmentDetailsHeaderEBean() {
		return equipmentDetailsHeaderEBean;
	}

	public void setEquipmentDetailsHeaderEBean(
			EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean) {
		this.equipmentDetailsHeaderEBean = equipmentDetailsHeaderEBean;
	}

	public ResourceIndentEquipmentDetailEBean getResourceIndentEquipmentDetail() {
		return resourceIndentEquipmentDetail;
	}

	public void setResourceIndentEquipmentDetail(
			ResourceIndentEquipmentDetailEBean resourceIndentEquipmentDetail) {
		this.resourceIndentEquipmentDetail = resourceIndentEquipmentDetail;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public CargoOccupancyEquipmentDetailEBean getOccupancyEquipmentDetail() {
		return occupancyEquipmentDetail;
	}

	public void setOccupancyEquipmentDetail(
			CargoOccupancyEquipmentDetailEBean occupancyEquipmentDetail) {
		this.occupancyEquipmentDetail = occupancyEquipmentDetail;
	}

	public CargoOccupancyEquipmentDetailEBean getLogSheetEquipmentDetail() {
		return logSheetEquipmentDetail;
	}

	public void setLogSheetEquipmentDetail(
			CargoOccupancyEquipmentDetailEBean logSheetEquipmentDetail) {
		this.logSheetEquipmentDetail = logSheetEquipmentDetail;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getLocation_cd_desc() {
		if(this.locationEBean!=null)
			this.location_cd_desc=locationEBean.getLocation_name();
		return location_cd_desc;
	}

	public void setLocation_cd_desc(String location_cd_desc) {
		this.location_cd_desc = location_cd_desc;
	}

	public LocationEBean getLocationEBean() {
		return locationEBean;
	}

	public void setLocationEBean(LocationEBean locationEBean) {
		this.locationEBean = locationEBean;
	}
	
	

}
