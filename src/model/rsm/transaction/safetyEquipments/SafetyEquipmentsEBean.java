package model.rsm.transaction.safetyEquipments;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

@Entity
@IdClass(SafetyEquipmentsEBeanPK.class)

@Table(name="RM_T_EQUIPMENT_REQ_FR_AGENT")
public class SafetyEquipmentsEBean implements IAuditEBean, Serializable {

	
	@Id private String vcn;
	@Id private String imdg_un_no;
	@Id private String equipment_type_cd;
	
	private String equipment_id;
    private String equipment_name;
    private String equipments_required;
   
	private String available;
    
	private Date from_date;
	@Transient private String from_date_s;
    
    private Date to_date;
    @Transient private String to_date_s;
    
    private String location_cd;
    @Transient private String location_name;
    
    @NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="location_cd",insertable=false,updatable=false)
	private LocationEBean locationBean;
    
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}


	public String getEquipment_id() {
		return equipment_id;
	}


	public void setEquipment_id(String equipment_id) {
		this.equipment_id = equipment_id;
	}

	public String getImdg_un_no() {
		return imdg_un_no;
	}


	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
	}

	public String getEquipment_name() {
		return equipment_name;
	}

	public void setEquipment_name(String equipment_name) {
		this.equipment_name = equipment_name;
	}

	 public String getEquipments_required() {
			return equipments_required;
		}

		public void setEquipments_required(String equipments_required) {
			this.equipments_required = equipments_required;
		}
	
	public String getAvailable() {
		return available;
	}

	public void setAvailable(String available) {
		this.available = available;
	}

	public Date getFrom_date() {
		return from_date;
	}

	public void setFrom_date(Date from_date) {
		this.from_date = from_date;
	}

	public Date getTo_date() {
		return to_date;
	}

	public void setTo_date(Date to_date) {
		this.to_date = to_date;
	}
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private static final long serialVersionUID = 1L;

	public SafetyEquipmentsEBean() {
		super();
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
		 
	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
	public Date getModified_on() {
		return modified_on;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}


	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getFrom_date_s() {
		from_date_s=ModelUtil.dateTimeYYYYToString(this.from_date);
		return from_date_s;
	}

	public void setFrom_date_s(String from_date_s) {
		this.from_date_s = from_date_s;
		this.from_date=ModelUtil.stringToDateTimeYYYY(from_date_s);
	}

	public String getTo_date_s() {
		to_date_s=ModelUtil.dateTimeYYYYToString(this.to_date);
		return to_date_s;
	}

	public void setTo_date_s(String to_date_s) {
		this.to_date_s = to_date_s;
		this.to_date=ModelUtil.stringToDateTimeYYYY(to_date_s);
	}

	public String getEquipment_type_cd() {
		return equipment_type_cd;
	}

	public void setEquipment_type_cd(String equipment_type_cd) {
		this.equipment_type_cd = equipment_type_cd;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getLocation_name() {
		if(this.locationBean != null)
			return this.locationBean.getLocation_name();
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}

	public LocationEBean getLocationBean() {
		return locationBean;
	}

	public void setLocationBean(LocationEBean locationBean) {
		this.locationBean = locationBean;
	}
}
