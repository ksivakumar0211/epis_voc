package model.equipment.application.equipmentRequisition;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(ResourceIndentEquipmentDetailPK.class)
@Table(name="EQ_TD_RES_INDENT_EQUIP")
public class ResourceIndentEquipmentDetailEBean implements IAuditEBean,Serializable{
	
private static final long serialVersionUID = 1L;
	
	@Id private String resource_indent_id; 
	@Id private String equip_srl_no;
	
	private String no_of_equip_req,equip_type_cd,sub_type_cd,sub_type_desc;
	
	//@Transient
	//String sub_type_desc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date start_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_time;	
	
	String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)	
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	@Transient
	String equipTypeDesc;
	
	@Transient
	String start_time_s;
	
	@Transient
	String end_time_s;	
	/* Rittwika Start: get VCN,Vessel Name,Vessel No from header*/
	@Transient private String vcn;
	@Transient private String vesselName;
	@Transient private String vesselNo;
	@Transient private String rateValue;
	/* Rittwika End */
	
	@Transient
	String rateDesc;
	
	@Transient
	String uomDesc;
	
	@Transient
	String rateCd;
	
	@Transient
	String capacityFrom;
	
	@Transient
	String capacityTo;

	@ManyToOne
	@JoinColumns({@JoinColumn(name="resource_indent_id",referencedColumnName="resource_indent_id",insertable=false, updatable=false)})
	private ResourceIndentHeaderEBean resourceIndentHeader;
	
	@OneToMany(mappedBy="resourceIndentEquipmentDetail",cascade=CascadeType.ALL)
    private List<ResourceEquipmentAllocationDOFDEBean> resourceEquipmentAllocationDOFD;
	
	//LOV for Equipment Type
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "equip_type_cd", insertable = false, updatable = false)
	private EquipmentDetailsHeaderEBean equipmentDetailsHeaderEBean;
	
	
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

	public String getNo_of_equip_req() {
		return no_of_equip_req;
	}

	public void setNo_of_equip_req(String no_of_equip_req) {
		this.no_of_equip_req = no_of_equip_req;
	}

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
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
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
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

	public ResourceIndentHeaderEBean getResourceIndentHeader() {
		return resourceIndentHeader;
	}

	public void setResourceIndentHeader(ResourceIndentHeaderEBean resourceIndentHeader) {
		this.resourceIndentHeader = resourceIndentHeader;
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

	public List<ResourceEquipmentAllocationDOFDEBean> getResourceEquipmentAllocationDOFD() {
		return resourceEquipmentAllocationDOFD;
	}

	public void setResourceEquipmentAllocationDOFD(
			List<ResourceEquipmentAllocationDOFDEBean> resourceEquipmentAllocationDOFD) {
		this.resourceEquipmentAllocationDOFD = resourceEquipmentAllocationDOFD;
	}

	public String getVcn() {
		if(this.resourceIndentHeader != null)
		{
			return this.resourceIndentHeader.getVcn();
		}
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getVesselName() {
		if(this.resourceIndentHeader != null)
		{
			return this.resourceIndentHeader.getVessel_name();
		}
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselNo() {
		if(this.resourceIndentHeader != null)
		{
			return this.resourceIndentHeader.getVessel_no();
		}
		return vesselNo;
	}

	public void setVesselNo(String vesselNo) {
		this.vesselNo = vesselNo;
	}

	public String getRateDesc() {
		return rateDesc;
	}

	public void setRateDesc(String rateDesc) {
		this.rateDesc = rateDesc;
	}

	public String getUomDesc() {
		return uomDesc;
	}

	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}

	public String getRateCd() {
		return rateCd;
	}

	public void setRateCd(String rateCd) {
		this.rateCd = rateCd;
	}

	public String getRateValue() {
		return rateValue;
	}

	public void setRateValue(String rateValues) {
		rateValue = rateValues;
	}

	public String getSub_type_cd() {
		return sub_type_cd;
	}

	public void setSub_type_cd(String sub_type_cd) {
		this.sub_type_cd = sub_type_cd;
	}

	public String getCapacityFrom() {
		return capacityFrom;
	}

	public void setCapacityFrom(String capacityFrom) {
		this.capacityFrom = capacityFrom;
	}

	public String getCapacityTo() {
		return capacityTo;
	}

	public void setCapacityTo(String capacityTo) {
		this.capacityTo = capacityTo;
	}

	public String getSub_type_desc() {
		return sub_type_desc;
	}

	public void setSub_type_desc(String sub_type_desc) {
		this.sub_type_desc = sub_type_desc;
	}
	
	
}
