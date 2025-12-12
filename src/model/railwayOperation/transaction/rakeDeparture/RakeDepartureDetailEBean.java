package model.railwayOperation.transaction.rakeDeparture;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(RakeDepartureDetailPK.class)
@Table(name="RO_TD_RAKE_DEPARTURE")
public class RakeDepartureDetailEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String departure_rake_no; 
	@Id private String wagon_no; 
	
	private String load_empty_flag; 
	@Transient private String loadEmptyDesc; 
	
	private String cons_cd; 
	@Transient private String consName; 
	
	private String consig_cd; 
	@Transient private String consigName; 
	
	private String cargo_type_cd;
	@Transient private String cargoTypeName; 
	
	private String cargo_cd; 
	@Transient private String cargoName;
	
	private String cargo_cont_flag;
	@Transient private String cargoContFlagDesc;
	
	private String cargo_quantity; 
	private String cont_no1; 
	private String cont_no2; 
	
	private String cont1_load_empty_flag; 
	@Transient private String cont1LoadEmptyDesc; 
	
	private String cont2_load_empty_flag; 
	@Transient private String cont2LoadEmptyDesc; 
	
	private String cont_size1; 
	@Transient private String contSize1Desc;
	
	private String cont_size2; 
	@Transient private String contSize2Desc;
	
	@Transient private String cargo_category;
	
	
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
    @Transient
    private String sl_no;
	
	@ManyToOne
	@JoinColumn(name="departure_rake_no",referencedColumnName="departure_rake_no",insertable=false, updatable=false)
	private RakeDepartureHdrEBean rakeDepartureHeader;
	
	// Mapping Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cons_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean congignor;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "consig_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean consignee;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type_cd", insertable = false, updatable = false)
	private POScargoTypeEBean cargoType;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargo;
	
	//Mapping End
	
	public String getDeparture_rake_no() {
		return departure_rake_no;
	}

	public void setDeparture_rake_no(String departure_rake_no) {
		this.departure_rake_no = departure_rake_no;
	}

	public String getWagon_no() {
		return wagon_no;
	}

	public void setWagon_no(String wagon_no) {
		this.wagon_no = wagon_no;
	}

	public String getLoad_empty_flag() {
		return load_empty_flag;
	}

	public void setLoad_empty_flag(String load_empty_flag) {
		this.load_empty_flag = load_empty_flag;
	}

	public String getCons_cd() {
		return cons_cd;
	}

	public void setCons_cd(String cons_cd) {
		this.cons_cd = cons_cd;
	}

	public String getConsig_cd() {
		return consig_cd;
	}

	public void setConsig_cd(String consig_cd) {
		this.consig_cd = consig_cd;
	}

	public String getCargo_type_cd() {
		return cargo_type_cd;
	}

	public void setCargo_type_cd(String cargo_type_cd) {
		this.cargo_type_cd = cargo_type_cd;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_cont_flag() {
		return cargo_cont_flag;
	}

	public void setCargo_cont_flag(String cargo_cont_flag) {
		this.cargo_cont_flag = cargo_cont_flag;
	}

	public String getCargo_quantity() {
		return cargo_quantity;
	}

	public void setCargo_quantity(String cargo_quantity) {
		this.cargo_quantity = cargo_quantity;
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

	public RakeDepartureHdrEBean getRakeDepartureHeader() {
		return rakeDepartureHeader;
	}

	public void setRakeDepartureHeader(RakeDepartureHdrEBean rakeDepartureHeader) {
		this.rakeDepartureHeader = rakeDepartureHeader;
	}

	public String getConsName() {
		if(this.congignor != null)
			return this.congignor.getAgent_nm();
		return consName;
	}

	public void setConsName(String consName) {
		this.consName = consName;
	}

	public String getConsigName() {
		if(this.consignee != null)
			return this.consignee.getAgent_nm();
		return consigName;
	}

	public void setConsigName(String consigName) {
		this.consigName = consigName;
	}

	public String getCargoTypeName() {
		if(this.cargoType != null)
			return this.cargoType.getCargo_type_desc();
		return cargoTypeName;
	}

	public void setCargoTypeName(String cargoTypeName) {
		this.cargoTypeName = cargoTypeName;
	}

	public String getCargoName() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargoName;
	}

	public void setCargoName(String cargoName) {
		this.cargoName = cargoName;
	}

	public AgentRegistrationEBean getCongignor() {
		return congignor;
	}

	public void setCongignor(AgentRegistrationEBean congignor) {
		this.congignor = congignor;
	}

	public AgentRegistrationEBean getConsignee() {
		return consignee;
	}

	public void setConsignee(AgentRegistrationEBean consignee) {
		this.consignee = consignee;
	}

	public POScargoTypeEBean getCargoType() {
		return cargoType;
	}

	public void setCargoType(POScargoTypeEBean cargoType) {
		this.cargoType = cargoType;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}

	public String getCargoContFlagDesc() {
		return cargoContFlagDesc;
	}

	public void setCargoContFlagDesc(String cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}

	public String getCont1LoadEmptyDesc() {
		return cont1LoadEmptyDesc;
	}

	public void setCont1LoadEmptyDesc(String cont1LoadEmptyDesc) {
		this.cont1LoadEmptyDesc = cont1LoadEmptyDesc;
	}

	public String getCont2LoadEmptyDesc() {
		return cont2LoadEmptyDesc;
	}

	public void setCont2LoadEmptyDesc(String cont2LoadEmptyDesc) {
		this.cont2LoadEmptyDesc = cont2LoadEmptyDesc;
	}

	public String getContSize1Desc() {
		
		if(this.cont_size1 != null)
		{
			if(this.cont_size1.equals("T"))
				return "20 Feet";
			else 
				if(this.cont_size1.equals("F"))
					return "40 Feet";
				else
					if(this.cont_size1.equals("G"))
						return "Above 40 Feet";
					else
						 return "...";
		}
		return contSize1Desc;
	}

	public void setContSize1Desc(String contSize1Desc) {
		this.contSize1Desc = contSize1Desc;
	}

	public String getContSize2Desc() {
		
		if(this.cont_size2 != null)
		{
			if(this.cont_size2.equals("T"))
				return "20 Feet";
			else 
				if(this.cont_size2.equals("F"))
					return "40 Feet";
				else
					if(this.cont_size1.equals("G"))
						return "Above 40 Feet";
					else
						 return "...";
		}
		
			return contSize2Desc;
	}

	public void setContSize2Desc(String contSize2Desc) {
		this.contSize2Desc = contSize2Desc;
	}

	public String getSl_no() {
		return sl_no;
	}

	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}

	public String getLoadEmptyDesc() {
		return loadEmptyDesc;
	}

	public void setLoadEmptyDesc(String loadEmptyDesc) {
		this.loadEmptyDesc = loadEmptyDesc;
	}
	public String getCargo_category() {
		return cargo_category;
	}

	public void setCargo_category(String cargo_category) {
		this.cargo_category = cargo_category;
	}

}
