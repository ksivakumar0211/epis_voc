package model.rsm.master.equipmentRequired;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@IdClass(EquipmentRequiredEBeanPK.class)

@Table(name="RM_M_Equipment_Required")
public class EquipmentRequiredEBean implements IAuditEBean, Serializable {

	private String imdg_code_or_page_no;
	@Id
	private String imdg_un_no;
	@Id
	private String equipment_id;
	
	private String type;
	
	private String available;
	
	public String getAvailable() {
		return available;
	}

	public void setAvailable(String available) {
		this.available = available;
	}

	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public String getEquipment_id() {
		return equipment_id;
	}


	public void setEquipment_id(String equipment_id) {
		this.equipment_id = equipment_id;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	private String description;
	
private String del_flag;
	
	@Transient
	private String delFlagDesc;

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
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
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private static final long serialVersionUID = 1L;

	public EquipmentRequiredEBean() {
		super();
	}


	public String getImdg_code_or_page_no() {
		return imdg_code_or_page_no;
	}


	public void setImdg_code_or_page_no(String imdg_code_or_page_no) {
		this.imdg_code_or_page_no = imdg_code_or_page_no;
	}

	public String getImdg_un_no() {
		return imdg_un_no;
	}


	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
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

}
