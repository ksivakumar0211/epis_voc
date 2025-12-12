package model.rsm.master.dgDescription;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Lob;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.rsm.master.dgClass.DGClassEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(DGDescriptionEBeanPK.class)
@NamedNativeQueries({
	@NamedNativeQuery(name="DGDescriptionEBean.allLOV", query="SELECT p.* FROM RM_M_DG_DESCRIPTION p ", resultClass = DGDescriptionEBean.class)
	//@NamedNativeQuery(name="DGClassEBean.classValuesLOV", query="SELECT p.class_value FROM RM_M_DG_Class p ", resultClass = DGClassEBean.class)
})
@Table(name="RM_M_DG_DESCRIPTION")
public class DGDescriptionEBean implements IAuditEBean, Serializable {
	@Id
	private String imdg_code_or_page_no;
	@Id
	private String imdg_un_no;
	
	private String imdg_substance;
	private String class_value;
	private String packing_group;
	private String risk_label;
	private String ems_no;
	private String mfag_table_no;
	private String marine_pollutants;
	private String limited_quantities;
	private String excepted_quantities;
	private String stowage_and_segregation;
	private String propertis_and_observation;
	private String ibc_packing_instructions;
	private String ibc_special_provisions;
	private String un_tank_n_bulk_cont_inst;
	
	@Lob
	private byte[] identification_Marks;
	
	public byte[] getIdentification_Marks() {
		return identification_Marks;
	}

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

	public DGDescriptionEBean() {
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

	public String getImdg_substance() {
		return imdg_substance;
	}

	public void setImdg_substance(String imdg_substance) {
		this.imdg_substance = imdg_substance;
	}

	public String getClass_value() {
		return class_value;
	}

	public void setClass_value(String class_value) {
		this.class_value = class_value;
	}

	public String getPacking_group() {
		return packing_group;
	}

	public void setPacking_group(String packing_group) {
		this.packing_group = packing_group;
	}

	public String getRisk_label() {
		return risk_label;
	}

	public void setRisk_label(String risk_label) {
		this.risk_label = risk_label;
	}

	public String getEms_no() {
		return ems_no;
	}

	public void setEms_no(String ems_no) {
		this.ems_no = ems_no;
	}

	public String getMfag_table_no() {
		return mfag_table_no;
	}

	public void setMfag_table_no(String mfag_table_no) {
		this.mfag_table_no = mfag_table_no;
	}

	public String getMarine_pollutants() {
		return marine_pollutants;
	}

	public void setMarine_pollutants(String marine_pollutants) {
		this.marine_pollutants = marine_pollutants;
	}

	public String getLimited_quantities() {
		return limited_quantities;
	}

	public void setLimited_quantities(String limited_quantities) {
		this.limited_quantities = limited_quantities;
	}

	public String getExcepted_quantities() {
		return excepted_quantities;
	}

	public void setExcepted_quantities(String excepted_quantities) {
		this.excepted_quantities = excepted_quantities;
	}

	public String getStowage_and_segregation() {
		return stowage_and_segregation;
	}

	public void setStowage_and_segregation(String stowage_and_segregation) {
		this.stowage_and_segregation = stowage_and_segregation;
	}

	public String getPropertis_and_observation() {
		return propertis_and_observation;
	}

	public void setPropertis_and_observation(String propertis_and_observation) {
		this.propertis_and_observation = propertis_and_observation;
	}

	public String getIbc_packing_instructions() {
		return ibc_packing_instructions;
	}

	public void setIbc_packing_instructions(String ibc_packing_instructions) {
		this.ibc_packing_instructions = ibc_packing_instructions;
	}

	public String getIbc_special_provisions() {
		return ibc_special_provisions;
	}

	public void setIbc_special_provisions(String ibc_special_provisions) {
		this.ibc_special_provisions = ibc_special_provisions;
	}
	
	public String getUn_tank_n_bulk_cont_inst() {
		return un_tank_n_bulk_cont_inst;
	}

	public void setUn_tank_n_bulk_cont_inst(String un_tank_n_bulk_cont_inst) {
		this.un_tank_n_bulk_cont_inst = un_tank_n_bulk_cont_inst;
	}

	public byte[] getUser_identification_Marks() {
		return identification_Marks;
	}

	public void setIdentification_Marks(byte[] identification_Marks) {
		this.identification_Marks = identification_Marks;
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
