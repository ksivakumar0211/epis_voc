package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.cargologsheet.CargoLogSheetGangDetailEBean;

@Entity
@Table(name="PO_LOGSHEET_GANG_VW")
public class CargoLogSheetGangViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String gang_number; 
	@Id private String berth_gang_allot_id; 
	private String indent_code; 
	private String vcn; 
	private String cargo_cd; 
	private String cargo_cd_desc; 
	private String stevedor_agent; 
	private String agent_name;
	private String type_of_indent;
	private String type_of_indent_desc;
	private String shift;
	private String actual_date_of_work;
	
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "berth_gang_allot_id")
	@Transient private CargoLogSheetGangDetailEBean gang;
	
	
	// Ayan End
	
	public String getGang_number() {
		return gang_number;
	}
	public void setGang_number(String gang_number) {
		this.gang_number = gang_number;
	}
	public String getBerth_gang_allot_id() {
		return berth_gang_allot_id;
	}
	public void setBerth_gang_allot_id(String berth_gang_allot_id) {
		this.berth_gang_allot_id = berth_gang_allot_id;
	}
	public String getIndent_code() {
		return indent_code;
	}
	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	public String getStevedor_agent() {
		return stevedor_agent;
	}
	public void setStevedor_agent(String stevedor_agent) {
		this.stevedor_agent = stevedor_agent;
	}
	public String getAgent_name() {
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public CargoLogSheetGangDetailEBean getGang() {
		return gang;
	}
	public void setGang(CargoLogSheetGangDetailEBean gang) {
		this.gang = gang;
	}
	public String getType_of_indent_desc() {
		return type_of_indent_desc;
	}
	public void setType_of_indent_desc(String type_of_indent_desc) {
		this.type_of_indent_desc = type_of_indent_desc;
	}
	public String getType_of_indent() {
		return type_of_indent;
	}
	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getActual_date_of_work() {
		return actual_date_of_work;
	}
	public void setActual_date_of_work(String actual_date_of_work) {
		this.actual_date_of_work = actual_date_of_work;
	}

}
