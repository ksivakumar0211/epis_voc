package model.equipment.master.equipdetails;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.persistence.Table;

import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.util.IAuditEBean;




@Entity
@Table(name="EQ_MH_EQUIP_TYPE")
public class EquipmentDetailsHeaderEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String equip_type_cd;
	private String equip_type_desc,del_flag;
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	@OneToMany(mappedBy="equipHeader",cascade=CascadeType.ALL)
    private List<EquipmentDetailsDetailEBean> equipmentDeatil;
	
	 //LOV Equipment type
	 @OneToOne(cascade = CascadeType.ALL)
	 @JoinColumn(name = "equip_type_cd")
	 @Transient private ResourceIndentHeaderEBean resourceIndentHeaderEBean;
	 
	//LOV Equipment Desc
/*	 @OneToOne(cascade = CascadeType.ALL)
	 @JoinColumn(name = "equip_type_cd")
	 @Transient private EquipmentDetailsDetailEBean equipmentDetailsDetail;*/

	public String getEquip_type_cd() {
		return equip_type_cd;
	}

	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}

	public String getEquip_type_desc() {
		return equip_type_desc;
	}

	public void setEquip_type_desc(String equip_type_desc) {
		this.equip_type_desc = equip_type_desc;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public List<EquipmentDetailsDetailEBean> getEquipmentDeatil() {
		return equipmentDeatil;
	}

	public void setEquipmentDeatil(List<EquipmentDetailsDetailEBean> equipmentDeatil) {
		this.equipmentDeatil = equipmentDeatil;
	}

	public ResourceIndentHeaderEBean getResourceIndentHeaderEBean() {
		return resourceIndentHeaderEBean;
	}

	public void setResourceIndentHeaderEBean(ResourceIndentHeaderEBean resourceIndentHeaderEBean) {
		this.resourceIndentHeaderEBean = resourceIndentHeaderEBean;
	}

/*	public EquipmentDetailsDetailEBean getEquipmentDetailsDetail() {
		return equipmentDetailsDetail;
	}

	public void setEquipmentDetailsDetail(EquipmentDetailsDetailEBean equipmentDetailsDetail) {
		this.equipmentDetailsDetail = equipmentDetailsDetail;
	}	*/

}
