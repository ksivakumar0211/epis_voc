package model.rsm.transaction.agentDGDeclaration;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@IdClass(AgentDGDeclarationEBeanPK.class)
@Table(name="RM_T_DECL_DOC_FROM_AGENT")
public class AgentDGDeclarationEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String vcn;
	
	@Id
	private String imdg_un_no; 
	
	private String imdg_code_or_page_no;
	
	private String class_value;
	
	private String ca_code;
	
	private String agent_nm;
	
	private String agent_cd;
	
	private String shipper_name;
	
	public String getShipper_name() {
		return shipper_name;
	}

	public void setShipper_name(String shipper_name) {
		this.shipper_name = shipper_name;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getAgent_nm() {
		return agent_nm;
	}

	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}

	public String getCa_code() {
		return ca_code;
	}

	public void setCa_code(String ca_code) {
		this.ca_code = ca_code;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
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

	public String getClass_value() {
		return class_value;
	}

	public void setClass_value(String class_value) {
		this.class_value = class_value;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	

	public String getExcepted_quantities() {
		return excepted_quantities;
	}

	public void setExcepted_quantities(String excepted_quantities) {
		this.excepted_quantities = excepted_quantities;
	}

	public String getGross_weight_of_cargo() {
		return gross_weight_of_cargo;
	}

	public void setGross_weight_of_cargo(String gross_weight_of_cargo) {
		this.gross_weight_of_cargo = gross_weight_of_cargo;
	}

	public String getGross_weight_of_container() {
		return gross_weight_of_container;
	}

	public void setGross_weight_of_container(String gross_weight_of_container) {
		this.gross_weight_of_container = gross_weight_of_container;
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

	public String getLimited_quantities() {
		return limited_quantities;
	}

	public void setLimited_quantities(String limited_quantities) {
		this.limited_quantities = limited_quantities;
	}

	public String getMarine_pollutants() {
		return marine_pollutants;
	}

	public void setMarine_pollutants(String marine_pollutants) {
		this.marine_pollutants = marine_pollutants;
	}

	public String getMfag_table_no() {
		return mfag_table_no;
	}

	public void setMfag_table_no(String mfag_table_no) {
		this.mfag_table_no = mfag_table_no;
	}

	public String getNature_cargo() {
		return nature_cargo;
	}

	public void setNature_cargo(String nature_cargo) {
		this.nature_cargo = nature_cargo;
	}

	
	public String getPropertis_and_observation() {
		return propertis_and_observation;
	}

	public void setPropertis_and_observation(String propertis_and_observation) {
		this.propertis_and_observation = propertis_and_observation;
	}

	public String getStowage_and_segregation() {
		return stowage_and_segregation;
	}

	public void setStowage_and_segregation(String stowage_and_segregation) {
		this.stowage_and_segregation = stowage_and_segregation;
	}

	public String getUn_tank_n_bulk_cont_inst() {
		return un_tank_n_bulk_cont_inst;
	}

	public void setUn_tank_n_bulk_cont_inst(String un_tank_n_bulk_cont_inst) {
		this.un_tank_n_bulk_cont_inst = un_tank_n_bulk_cont_inst;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}


	                  
	public String getEms_no() {
		return ems_no;
	}

	public void setEms_no(String ems_no) {
		this.ems_no = ems_no;
	}

	public String getPacking_group() {
		return packing_group;
	}

	public void setPacking_group(String packing_group) {
		this.packing_group = packing_group;
	}
	
	public String getEmergency_responses() {
		return emergency_responses;
	}

	public void setEmergency_responses(String emergency_responses) {
		this.emergency_responses = emergency_responses;
	}

	public String getEquipments_names() {
		return equipments_names;
	}

	public void setEquipments_names(String equipments_names) {
		this.equipments_names = equipments_names;
	}

	public String getSafety_instructions() {
		return safety_instructions;
	}

	public void setSafety_instructions(String safety_instructions) {
		this.safety_instructions = safety_instructions;
	}

	public String getMedical_responses() {
		return medical_responses;
	}

	public void setMedical_responses(String medical_responses) {
		this.medical_responses = medical_responses;
	}

	private String excepted_quantities;      
	private String gross_weight_of_cargo;   
	private String gross_weight_of_container;
	private String ibc_packing_instructions; 
	private String ibc_special_provisions;   
	              
	private String limited_quantities;       
	private String marine_pollutants;        
	private String mfag_table_no;            
	private String nature_cargo;             
	private String packing_group;            
	private String propertis_and_observation;
	private String stowage_and_segregation;  
	private String un_tank_n_bulk_cont_inst; 
	private String vessel_name;  
	private String container_no;            
	private String ems_no;    
	private String risk_label;
	
	private String emergency_responses;	
	private String equipments_names;
	private String safety_instructions;
	private String medical_responses;
	
	private String dg_declaration;

	
	public String getDg_declaration() {
		return dg_declaration;
	}

	public void setDg_declaration(String dg_declaration) {
		this.dg_declaration = dg_declaration;
	}

	public String getRisk_label() {
		return risk_label;
	}

	public void setRisk_label(String risk_label) {
		this.risk_label = risk_label;
	}


	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Override
	public String getCreated_by() {
		return created_by;
	}

	@Override
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	@Override
	public Date getCreated_on() {
		return created_on;
	}
	
	@Override
	public String getModified_by() {
		return modified_by;
	}

	@Override
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
	@Override
	public Date getModified_on() {
		return modified_on;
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
