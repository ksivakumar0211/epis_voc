package model.railwayOperation.transaction.rakeGeneration;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;


@Entity
@IdClass(WagonsReadyForDepartureViewPK.class)
@Table(name="WAGONS_READY_FOR_DEPARTURE_VW")
public class WagonsReadyForDepartureViewEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id private String rake_no,wagon_no;
	
	private String load_empty_flag ;
	
	private String cargo_cont_flag;
	private String cons_cd;
	private String consignornm;
	private String consig_cd;
	private String consigneenm;
	private String cargo_type;
	private String cargotypedesc;
	private String cargo_cd;
	private String cargodesc;
	private String cargo_category;
	private String cont_no1;
	private String cont_no2; 
	private String cont_size1; 
	private String cont_size2;
	private String cont1_load_empty_flag; 
	private String cont2_load_empty_flag;
	private String cargo_quantity;
	
	public String getLoad_empty_flag() {
		return load_empty_flag;
	}
	public void setLoad_empty_flag(String load_empty_flag) {
		this.load_empty_flag = load_empty_flag;
	}
	
	public String getRake_no() {
		return rake_no;
	}
	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}
	public String getWagon_no() {
		return wagon_no;
	}
	public void setWagon_no(String wagon_no) {
		this.wagon_no = wagon_no;
	}
	
	public String getCargo_cont_flag() {
		return cargo_cont_flag;
	}
	public void setCargo_cont_flag(String cargo_cont_flag) {
		this.cargo_cont_flag = cargo_cont_flag;
	}
	public String getCons_cd() {
		return cons_cd;
	}
	public void setCons_cd(String cons_cd) {
		this.cons_cd = cons_cd;
	}
	public String getConsignornm() {
		return consignornm;
	}
	public void setConsignornm(String consignornm) {
		this.consignornm = consignornm;
	}
	public String getConsig_cd() {
		return consig_cd;
	}
	public void setConsig_cd(String consig_cd) {
		this.consig_cd = consig_cd;
	}
	public String getConsigneenm() {
		return consigneenm;
	}
	public void setConsigneenm(String consigneenm) {
		this.consigneenm = consigneenm;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getCargotypedesc() {
		return cargotypedesc;
	}
	public void setCargotypedesc(String cargotypedesc) {
		this.cargotypedesc = cargotypedesc;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargodesc() {
		return cargodesc;
	}
	public void setCargodesc(String cargodesc) {
		this.cargodesc = cargodesc;
	}
	public String getCargo_category() {
		return cargo_category;
	}
	public void setCargo_category(String cargo_category) {
		this.cargo_category = cargo_category;
	}
	public String getCont_no1() {
		return cont_no1;
	}
	public void setCont_no1(String cont_no1) {
		this.cont_no1 = cont_no1;
	}
	public String getCont_no2() {
		return cont_no2;
	}
	public void setCont_no2(String cont_no2) {
		this.cont_no2 = cont_no2;
	}
	public String getCont_size1() {
		return cont_size1;
	}
	public void setCont_size1(String cont_size1) {
		this.cont_size1 = cont_size1;
	}
	public String getCont_size2() {
		return cont_size2;
	}
	public void setCont_size2(String cont_size2) {
		this.cont_size2 = cont_size2;
	}
	public String getCont1_load_empty_flag() {
		return cont1_load_empty_flag;
	}
	public void setCont1_load_empty_flag(String cont1_load_empty_flag) {
		this.cont1_load_empty_flag = cont1_load_empty_flag;
	}
	public String getCont2_load_empty_flag() {
		return cont2_load_empty_flag;
	}
	public void setCont2_load_empty_flag(String cont2_load_empty_flag) {
		this.cont2_load_empty_flag = cont2_load_empty_flag;
	}
	public String getCargo_quantity() {
		return cargo_quantity;
	}
	public void setCargo_quantity(String cargo_quantity) {
		this.cargo_quantity = cargo_quantity;
	}
	
}
