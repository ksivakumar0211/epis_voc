package model.containerOperations.transaction.coprar;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


import model.util.IAuditEBean;
@Entity
@IdClass(CoprarDtlPK.class)
@Table(name="CT_TD_COPRAR_PCS")
public class CoprarDtlEBean implements IAuditEBean,Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String coprar_dtl_srlno,coprar_document_number,coprar_amendment_number;
	
	

	private String equip_status_code;
	private String cont_no;
	private String cont_type;
	private String iso_code;
	private String cont_tare_weight;
	private String cont_gross_weight;
	private String custom_cont_seal_no;
	private String agent_cont_seal_no;
	private String origin_port;
	private String loading_port;
	private String place_of_staffing;
	private String cargo_desc;
	private String bl_no;
	private String house_bl_no;
	private String igm_line_no;
	private String igm_sub_line_no;
	private String cargo_type;
	private String cont_agent_code;
	private String container_line_code;
	private String imo_class;
	private String un_no;
	private String discharge_port;
	private String destination_port;
	private String disposal_mode;
	private String icd_indicator;
	private String arrival_mode;
	private String soc_flag;
	private String unit_of_temperature;
	private String max_temperature;
	private String min_temperature;
	private String dimention_code;
	private String over_dim_length;
	private String over_dim_width;
	private String over_dim_height;
	private String message_type;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@ManyToOne
	@JoinColumns(
				  {
				 
				 	@JoinColumn(name="coprar_document_number", referencedColumnName="coprar_document_number", insertable=false, updatable=false),
				 	@JoinColumn(name="coprar_amendment_number", referencedColumnName="coprar_amendment_number", insertable=false, updatable=false)
				  }
				)
	private CoprarEBean coprarEBean;
	
	public CoprarEBean getCoprarEBean() {
		return coprarEBean;
	}
	public void setCoprarEBean(CoprarEBean coprarEBean) {
		this.coprarEBean = coprarEBean;
	}
	public String getCoprar_dtl_srlno() {
		return coprar_dtl_srlno;
	}
	public void setCoprar_dtl_srlno(String coprar_dtl_srlno) {
		this.coprar_dtl_srlno = coprar_dtl_srlno;
	}
	public String getCoprar_document_number() {
		return coprar_document_number;
	}
	public void setCoprar_document_number(String coprar_document_number) {
		this.coprar_document_number = coprar_document_number;
	}
	public String getCoprar_amendment_number() {
		return coprar_amendment_number;
	}
	public void setCoprar_amendment_number(String coprar_amendment_number) {
		this.coprar_amendment_number = coprar_amendment_number;
	}
	public String getEquip_status_code() {
		return equip_status_code;
	}
	public void setEquip_status_code(String equip_status_code) {
		this.equip_status_code = equip_status_code;
	}
	public String getCont_no() {
		return cont_no;
	}
	public void setCont_no(String cont_no) {
		this.cont_no = cont_no;
	}
	public String getCont_type() {
		return cont_type;
	}
	public void setCont_type(String cont_type) {
		this.cont_type = cont_type;
	}
	public String getIso_code() {
		return iso_code;
	}
	public void setIso_code(String iso_code) {
		this.iso_code = iso_code;
	}
	public String getCont_tare_weight() {
		return cont_tare_weight;
	}
	public void setCont_tare_weight(String cont_tare_weight) {
		this.cont_tare_weight = cont_tare_weight;
	}
	public String getCont_gross_weight() {
		return cont_gross_weight;
	}
	public void setCont_gross_weight(String cont_gross_weight) {
		this.cont_gross_weight = cont_gross_weight;
	}
	public String getCustom_cont_seal_no() {
		return custom_cont_seal_no;
	}
	public void setCustom_cont_seal_no(String custom_cont_seal_no) {
		this.custom_cont_seal_no = custom_cont_seal_no;
	}
	public String getAgent_cont_seal_no() {
		return agent_cont_seal_no;
	}
	public void setAgent_cont_seal_no(String agent_cont_seal_no) {
		this.agent_cont_seal_no = agent_cont_seal_no;
	}
	public String getOrigin_port() {
		return origin_port;
	}
	public void setOrigin_port(String origin_port) {
		this.origin_port = origin_port;
	}
	public String getLoading_port() {
		return loading_port;
	}
	public void setLoading_port(String loading_port) {
		this.loading_port = loading_port;
	}
	public String getPlace_of_staffing() {
		return place_of_staffing;
	}
	public void setPlace_of_staffing(String place_of_staffing) {
		this.place_of_staffing = place_of_staffing;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getBl_no() {
		return bl_no;
	}
	public void setBl_no(String bl_no) {
		this.bl_no = bl_no;
	}
	public String getHouse_bl_no() {
		return house_bl_no;
	}
	public void setHouse_bl_no(String house_bl_no) {
		this.house_bl_no = house_bl_no;
	}
	public String getIgm_line_no() {
		return igm_line_no;
	}
	public void setIgm_line_no(String igm_line_no) {
		this.igm_line_no = igm_line_no;
	}
	public String getIgm_sub_line_no() {
		return igm_sub_line_no;
	}
	public void setIgm_sub_line_no(String igm_sub_line_no) {
		this.igm_sub_line_no = igm_sub_line_no;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getCont_agent_code() {
		return cont_agent_code;
	}
	public void setCont_agent_code(String cont_agent_code) {
		this.cont_agent_code = cont_agent_code;
	}
	public String getImo_class() {
		return imo_class;
	}
	public void setImo_class(String imo_class) {
		this.imo_class = imo_class;
	}
	public String getUn_no() {
		return un_no;
	}
	public void setUn_no(String un_no) {
		this.un_no = un_no;
	}
	public String getDischarge_port() {
		return discharge_port;
	}
	public void setDischarge_port(String discharge_port) {
		this.discharge_port = discharge_port;
	}
	public String getDestination_port() {
		return destination_port;
	}
	public void setDestination_port(String destination_port) {
		this.destination_port = destination_port;
	}
	public String getDisposal_mode() {
		return disposal_mode;
	}
	public void setDisposal_mode(String disposal_mode) {
		this.disposal_mode = disposal_mode;
	}
	
	public String getIcd_indicator() {
		return icd_indicator;
	}
	public void setIcd_indicator(String icd_indicator) {
		this.icd_indicator = icd_indicator;
	}
	public String getArrival_mode() {
		return arrival_mode;
	}
	public void setArrival_mode(String arrival_mode) {
		this.arrival_mode = arrival_mode;
	}
	public String getSoc_flag() {
		return soc_flag;
	}
	public void setSoc_flag(String soc_flag) {
		this.soc_flag = soc_flag;
	}
	public String getUnit_of_temperature() {
		return unit_of_temperature;
	}
	public void setUnit_of_temperature(String unit_of_temperature) {
		this.unit_of_temperature = unit_of_temperature;
	}
	public String getMax_temperature() {
		return max_temperature;
	}
	public void setMax_temperature(String max_temperature) {
		this.max_temperature = max_temperature;
	}
	public String getMin_temperature() {
		return min_temperature;
	}
	public void setMin_temperature(String min_temperature) {
		this.min_temperature = min_temperature;
	}
	public String getDimention_code() {
		return dimention_code;
	}
	public void setDimention_code(String dimention_code) {
		this.dimention_code = dimention_code;
	}
	public String getOver_dim_length() {
		return over_dim_length;
	}
	
	public String getOver_dim_width() {
		return over_dim_width;
	}
	public void setOver_dim_width(String over_dim_width) {
		this.over_dim_width = over_dim_width;
	}
	public void setOver_dim_length(String over_dim_length) {
		this.over_dim_length = over_dim_length;
	}
	public String getOver_dim_height() {
		return over_dim_height;
	}
	public void setOver_dim_height(String over_dim_height) {
		this.over_dim_height = over_dim_height;
	}
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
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
	public String getContainer_line_code() {
		return container_line_code;
	}
	public void setContainer_line_code(String container_line_code) {
		this.container_line_code = container_line_code;
	}

	
	
	
	
	


}
