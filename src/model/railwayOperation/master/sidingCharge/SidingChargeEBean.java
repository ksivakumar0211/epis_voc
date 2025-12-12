package model.railwayOperation.master.sidingCharge;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@Table(name = "RO_M_SIDING_CHARGE")
public class SidingChargeEBean implements IAuditEBean, Serializable{

	private static final long serialVersionUID = 1L;

	@Id private String rate_cd; // PK
	
	private String cargo_type_cd;
	@Transient private String cargo_type;
	//For Cargo Type (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type_cd", insertable = false, updatable = false)
	private POScargoTypeEBean cargoTypeEBean;
	//For Cargo Type (ends)
	
	private String cargo_cd;
	@Transient private String cargo;
	//For Cargo(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargoEBean;
	//For Cargo(ends)
	
	private String cargo_unit;
	
	private String uom_cd;
	@Transient private String uom;
	//For Unit Of Measurement(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	//For Unit Of Measurement(ends)
	
	private String rate_amt;
	
	private String cargo_cont_flag;
	@Transient private String cargoContFlagDesc;
	
	private String cont_size_flag;
	@Transient private String contSizeFlagDesc;
	
	private String load_empty_flag;
	@Transient private String loadEmptyFlagDesc;
	
	private String private_flag;
	@Transient private String privateFlagDesc;
	
	private String loco_flag;
	@Transient private String locoFlagDesc;
	
	private String agent_cd;
	@Transient private String agent;
	//For Unit Of Measurement(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	//For Unit Of Measurement(ends)
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date eff_from_dt;
	@Transient private String eff_from_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date eff_to_dt;
	@Transient private String eff_to_dt_s;
	
	private String del_flag;
	@Transient private String delFlagDesc;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	//Getter and Setter Methods :
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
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
	public String getCargo_unit() {
		return cargo_unit;
	}
	public void setCargo_unit(String cargo_unit) {
		this.cargo_unit = cargo_unit;
	}
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getRate_amt() {
		return rate_amt;
	}
	public void setRate_amt(String rate_amt) {
		this.rate_amt = rate_amt;
	}
	public String getCargo_cont_flag() {
		return cargo_cont_flag;
	}
	public void setCargo_cont_flag(String cargo_cont_flag) {
		this.cargo_cont_flag = cargo_cont_flag;
	}
	public String getCont_size_flag() {
		return cont_size_flag;
	}
	public void setCont_size_flag(String cont_size_flag) {
		this.cont_size_flag = cont_size_flag;
	}
	public String getLoad_empty_flag() {
		return load_empty_flag;
	}
	public void setLoad_empty_flag(String load_empty_flag) {
		this.load_empty_flag = load_empty_flag;
	}
	public String getPrivate_flag() {
		return private_flag;
	}
	public void setPrivate_flag(String private_flag) {
		this.private_flag = private_flag;
	}
	public String getLoco_flag() {
		return loco_flag;
	}
	public void setLoco_flag(String loco_flag) {
		this.loco_flag = loco_flag;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public Date getEff_from_dt() {
		return eff_from_dt;
	}
	public void setEff_from_dt(Date eff_from_dt) {
		this.eff_from_dt = eff_from_dt;
	}
	public Date getEff_to_dt() {
		return eff_to_dt;
	}
	public void setEff_to_dt(Date eff_to_dt) {
		this.eff_to_dt = eff_to_dt;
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
	public String getCargo_type() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getCargo_type_desc();
		}
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getCargo() {
		if (this.cargoEBean != null)
		{
			return this.cargoEBean.getCargo_cd_desc();
		}
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	public String getEff_from_dt_s() {
		eff_from_dt_s=ModelUtil.dateTimeYYYYToString(this.eff_from_dt);
		return eff_from_dt_s;
	}
	public void setEff_from_dt_s(String eff_from_dt_s) {
		this.eff_from_dt=ModelUtil.stringToDateTimeYYYY(eff_from_dt_s);
		this.eff_from_dt_s = eff_from_dt_s;
	}
	public String getEff_to_dt_s() {
		eff_to_dt_s=ModelUtil.dateTimeYYYYToString(this.eff_to_dt);
		return eff_to_dt_s;
	}
	public void setEff_to_dt_s(String eff_to_dt_s) {
		this.eff_to_dt=ModelUtil.stringToDateTimeYYYY(eff_to_dt_s);
		this.eff_to_dt_s = eff_to_dt_s;
	}
	public String getCargoContFlagDesc() {
		if(this.cargo_cont_flag != null)
		{
			if(this.cargo_cont_flag.equals("Z"))
				return "Please Select";
			else
			{
				if(this.cargo_cont_flag.equals("C"))
					return "Cargo";
				else 
					if(this.cargo_cont_flag.equals("T"))
							return "Container";
					else
						return "...";
			}
		}
		return cargoContFlagDesc;
	}
	public void setCargoContFlagDesc(String cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}
	public String getContSizeFlagDesc() {
		if(this.cont_size_flag != null)
		{
			if(this.cont_size_flag.equals("T"))
				return "20";
			else 
				if(this.cont_size_flag.equals("F"))
					return "Greater than 20";
				else
					return "...";
		}
		return contSizeFlagDesc;
	}
	public void setContSizeFlagDesc(String contSizeFlagDesc) {
		this.contSizeFlagDesc = contSizeFlagDesc;
	}
	public String getLoadEmptyFlagDesc() {
		if(this.load_empty_flag != null)
		{
			if(this.load_empty_flag.equals("L"))
				return "Loaded";
			else 
				if(this.load_empty_flag.equals("E"))
					return "Empty";
				else
					return "...";
		}
		return loadEmptyFlagDesc;
	}
	public void setLoadEmptyFlagDesc(String loadEmptyFlagDesc) {
		this.loadEmptyFlagDesc = loadEmptyFlagDesc;
	}
	public String getPrivateFlagDesc() {
		if(this.private_flag != null)
		{
			if(this.private_flag.equals("Y"))
				return "Private";
			else 
				if(this.private_flag.equals("N"))
					return "Not Private";
				else
					return "...";
		}
		return privateFlagDesc;
	}
	public void setPrivateFlagDesc(String privateFlagDesc) {
		this.privateFlagDesc = privateFlagDesc;
	}
	public String getLocoFlagDesc() {
		if(this.loco_flag != null)
		{
			if(this.loco_flag.equals("Y"))
				return "With Loco";
			else 
				if(this.loco_flag.equals("N"))
					return "Without Loco";
				else
					return "...";
		}
		return locoFlagDesc;
	}
	public void setLocoFlagDesc(String locoFlagDesc) {
		this.locoFlagDesc = locoFlagDesc;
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
	public POScargoTypeEBean getCargoTypeEBean() {
		return cargoTypeEBean;
	}
	public void setCargoTypeEBean(POScargoTypeEBean cargoTypeEBean) {
		this.cargoTypeEBean = cargoTypeEBean;
	}
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public String getUom() {
		if (this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public String getAgent() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	
	
	//Getter and Setter Methods :
}
