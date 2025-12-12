package model.railwayOperation.transaction.rakeGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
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
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.wagonType.WagonTypeEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(WagonDetailPK.class)
@Table(name="RO_TD_WAGON_DETAIL")
public class WagonDetailEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String rake_no; 
	@Id private String wagon_no; 

	private String or_cd;
	private String wagon_type_cd;
	private String cc;
	private String cons_cd;
	private String consig_cd;
	private String cargo_type;
	private String cargo_cd;
	private String tare_wt;
	private String cont_no1;
	private String cont_no2;
	private String no_of_bag;
	
	private String load_emp_flag;
	@Transient private String loadEmpFlagDesc; 
	
	private String seal_flag;
	@Transient private String sealFlagDesc; 
	
	private String load_unload_status_flag;
	@Transient private String loadUnloadStatusFlagDesc; 
	
	private String rr_recv_flag;
	@Transient private String rrRecvFlagDesc; 
	
	private String cont_size1;
	@Transient private String contSize1Desc; 
	
	private String cont_size2;
	@Transient private String contSize2Desc; 
	
	private String unhandle_flag;
	@Transient private String unhandleFlagDesc; 
	
	private String unconnt_flag; 
	@Transient private String unconntFlagDesc; 
	
	private String cargo_cont_flag;
	@Transient private String cargoContFlag;

	private String cont1_load_empty_flag;
	@Transient private String cont1LoadEmptyFlagDesc; 
	
	private String cont2_load_empty_flag; 
	@Transient private String cont2LoadEmptyFlagDesc;
	
	@Transient private String cargo_category ;
	@Transient private String srl_no ;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	
	/*@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="rake_no",referencedColumnName="rake_no",insertable=false, updatable=false)
				  }
				)
	private RakeGenerationHdrEBean rakeGenerationHdr;*/
	
	// Mapping with Wagon Type //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "wagon_type_cd", insertable = false, updatable = false)
		private WagonTypeEBean wagonTypeEBean;
		
		@Transient private String wagonTypeDesc;
		
	// Mapping with Wagon Type for Wagon Type //
		
	// Mapping with Owing RailWay //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "or_cd", insertable = false, updatable = false)
		private OwingRailwayEBean owingRailwayEBean;
		
		@Transient private String orDesc;
		
	// Mapping with Owing RailWay //
		
	// Mapping with Cargo Type //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "cargo_type", referencedColumnName="cargo_type_cd", insertable = false, updatable = false)
		private POScargoTypeEBean cargoTypeEBean;
		
		@Transient private String cargoTypeDesc;
		
	// Mapping with Agent for Cargo Type //
		
	// Mapping with Agent for Cargo //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
		private CargoEBean cargoEBean;
		
		@Transient private String cargoDesc;
		
	// Mapping with Agent for Cargo //
		
	// Mapping with Agent for Consignee //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "consig_cd", insertable = false, updatable = false)
		private AgentRegistrationEBean agRegEBeanForConsignee;
		
		@Transient private String consigneeNm;
		
	// Mapping with Agent for Consignee //
		
	// Mapping with Agent for Consignor //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "cons_cd", insertable = false, updatable = false)
		private AgentRegistrationEBean agRegEBeanForConsignor;
		
		@Transient private String consignorNm;
		
	// Mapping with Agent for Consignor //
	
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
	public String getOr_cd() {
		return or_cd;
	}
	public void setOr_cd(String or_cd) {
		this.or_cd = or_cd;
	}
	public String getWagon_type_cd() {
		return wagon_type_cd;
	}
	public void setWagon_type_cd(String wagon_type_cd) {
		this.wagon_type_cd = wagon_type_cd;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	public String getLoad_emp_flag() {
		return load_emp_flag;
	}
	public void setLoad_emp_flag(String load_emp_flag) {
		this.load_emp_flag = load_emp_flag;
	}
	public String getSeal_flag() {
		return seal_flag;
	}
	public void setSeal_flag(String seal_flag) {
		this.seal_flag = seal_flag;
	}
	public String getLoad_unload_status_flag() {
		return load_unload_status_flag;
	}
	public void setLoad_unload_status_flag(String load_unload_status_flag) {
		this.load_unload_status_flag = load_unload_status_flag;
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
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getRr_recv_flag() {
		return rr_recv_flag;
	}
	public void setRr_recv_flag(String rr_recv_flag) {
		this.rr_recv_flag = rr_recv_flag;
	}
	public String getTare_wt() {
		return tare_wt;
	}
	public void setTare_wt(String tare_wt) {
		this.tare_wt = tare_wt;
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
	public String getUnhandle_flag() {
		return unhandle_flag;
	}
	public void setUnhandle_flag(String unhandle_flag) {
		this.unhandle_flag = unhandle_flag;
	}
	public String getUnconnt_flag() {
		return unconnt_flag;
	}
	public void setUnconnt_flag(String unconnt_flag) {
		this.unconnt_flag = unconnt_flag;
	}
	public String getNo_of_bag() {
		return no_of_bag;
	}
	public void setNo_of_bag(String no_of_bag) {
		this.no_of_bag = no_of_bag;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getLoadEmpFlagDesc() {
		if(this.load_emp_flag != null)
		{
			if(this.load_emp_flag.equals("L"))
				return "Load";
			else 
				if(this.load_emp_flag.equals("E"))
					return "Empty";
				else
					return "...";
		}
		return loadEmpFlagDesc;
	}
	public void setLoadEmpFlagDesc(String loadEmpFlagDesc) {
		this.loadEmpFlagDesc = loadEmpFlagDesc;
	}
	public String getSealFlagDesc() {
		if(this.load_emp_flag != null)
		{
			if(this.load_emp_flag.equals("Y"))
				return "Yes";
			else 
				if(this.load_emp_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return sealFlagDesc;
	}
	public void setSealFlagDesc(String sealFlagDesc) {
		this.sealFlagDesc = sealFlagDesc;
	}
	public String getLoadUnloadStatusFlagDesc() {
		return loadUnloadStatusFlagDesc;
	}
	public void setLoadUnloadStatusFlagDesc(String loadUnloadStatusFlagDesc) {
		this.loadUnloadStatusFlagDesc = loadUnloadStatusFlagDesc;
	}
	public String getRrRecvFlagDesc() {
		return rrRecvFlagDesc;
	}
	public void setRrRecvFlagDesc(String rrRecvFlagDesc) {
		this.rrRecvFlagDesc = rrRecvFlagDesc;
	}
	
	public String getUnhandleFlagDesc() {
		if(this.unhandle_flag != null)
		{
			if(this.unhandle_flag.equals("Y"))
				return "Yes";
			else 
				if(this.unhandle_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return unhandleFlagDesc;
	}
	public void setUnhandleFlagDesc(String unhandleFlagDesc) {
		this.unhandleFlagDesc = unhandleFlagDesc;
	}
	public String getUnconntFlagDesc() {
		if(this.unconnt_flag != null)
		{
			if(this.unconnt_flag.equals("Y"))
				return "Yes";
			else 
				if(this.unconnt_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return unconntFlagDesc;
	}
	public void setUnconntFlagDesc(String unconntFlagDesc) {
		this.unconntFlagDesc = unconntFlagDesc;
	}
	
	public String getCargo_cont_flag() {
		return cargo_cont_flag;
	}
	public void setCargo_cont_flag(String cargo_cont_flag) {
		this.cargo_cont_flag = cargo_cont_flag;
	}
	public String getCargoContFlag() {
		if(this.cargo_cont_flag != null)
		{
			if(this.cargo_cont_flag.equals("C"))
				return "Cargo";
			else 
				if(this.cargo_cont_flag.equals("T"))
					return "Container";
				else
					return "...";
		}
		return cargoContFlag;
	}
	public void setCargoContFlag(String cargoContFlag) {
		this.cargoContFlag = cargoContFlag;
	}
	public String getContSize1Desc() {
		if(this.cont_size1 != null)
		{
			if(this.cont_size1.equals("T"))
				return "TEU(20)";
			else 
				if(this.cont_size1.equals("F"))
					return "FEU(Greater Than 20)";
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
				return "TEU(20)";
			else 
				if(this.cont_size2.equals("F"))
					return "FEU(Greater Than 20)";
				else
					return "...";
		}
		return contSize2Desc;
	}
	public void setContSize2Desc(String contSize2Desc) {
		this.contSize2Desc = contSize2Desc;
	}
	public WagonTypeEBean getWagonTypeEBean() {
		return wagonTypeEBean;
	}
	public void setWagonTypeEBean(WagonTypeEBean wagonTypeEBean) {
		this.wagonTypeEBean = wagonTypeEBean;
	}
	public String getWagonTypeDesc() {
		if (this.wagonTypeEBean != null)
		{
			return this.wagonTypeEBean.getWagon_type_desc();
		}
		return wagonTypeDesc;
	}
	public void setWagonTypeDesc(String wagonTypeDesc) {
		this.wagonTypeDesc = wagonTypeDesc;
	}
	public OwingRailwayEBean getOwingRailwayEBean() {
		return owingRailwayEBean;
	}
	public void setOwingRailwayEBean(OwingRailwayEBean owingRailwayEBean) {
		this.owingRailwayEBean = owingRailwayEBean;
	}
	public String getOrDesc() {
		if (this.owingRailwayEBean != null)
		{
			return this.owingRailwayEBean.getOr_desc();
		}
		return orDesc;
	}
	public void setOrDesc(String orDesc) {
		this.orDesc = orDesc;
	}
	public POScargoTypeEBean getCargoTypeEBean() {
		return cargoTypeEBean;
	}
	public void setCargoTypeEBean(POScargoTypeEBean cargoTypeEBean) {
		this.cargoTypeEBean = cargoTypeEBean;
	}
	public String getCargoTypeDesc() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getCargo_type_desc();
		}
		return cargoTypeDesc;
	}
	public void setCargoTypeDesc(String cargoTypeDesc) {
		this.cargoTypeDesc = cargoTypeDesc;
	}
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public String getCargoDesc() {
		if (this.cargoEBean != null)
		{
			return this.cargoEBean.getCargo_cd_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public AgentRegistrationEBean getAgRegEBeanForConsignee() {
		return agRegEBeanForConsignee;
	}
	public void setAgRegEBeanForConsignee(
			AgentRegistrationEBean agRegEBeanForConsignee) {
		this.agRegEBeanForConsignee = agRegEBeanForConsignee;
	}
	public String getConsigneeNm() {
		if (this.agRegEBeanForConsignee != null)
		{
			return this.agRegEBeanForConsignee.getAgent_nm();
		}
		return consigneeNm;
	}
	public void setConsigneeNm(String consigneeNm) {
		this.consigneeNm = consigneeNm;
	}
	public AgentRegistrationEBean getAgRegEBeanForConsignor() {
		return agRegEBeanForConsignor;
	}
	public void setAgRegEBeanForConsignor(
			AgentRegistrationEBean agRegEBeanForConsignor) {
		this.agRegEBeanForConsignor = agRegEBeanForConsignor;
	}
	public String getConsignorNm() {
		if (this.agRegEBeanForConsignor != null)
		{
			return this.agRegEBeanForConsignor.getAgent_nm();
		}
		return consignorNm;
	}
	public void setConsignorNm(String consignorNm) {
		this.consignorNm = consignorNm;
	}
	/*public RakeGenerationHdrEBean getRakeGenerationHdr() {
		return rakeGenerationHdr;
	}
	public void setRakeGenerationHdr(RakeGenerationHdrEBean rakeGenerationHdr) {
		this.rakeGenerationHdr = rakeGenerationHdr;
	}*/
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
	public String getCont1LoadEmptyFlagDesc() {
		return cont1LoadEmptyFlagDesc;
	}
	public void setCont1LoadEmptyFlagDesc(String cont1LoadEmptyFlagDesc) {
		this.cont1LoadEmptyFlagDesc = cont1LoadEmptyFlagDesc;
	}
	public String getCont2LoadEmptyFlagDesc() {
		return cont2LoadEmptyFlagDesc;
	}
	public void setCont2LoadEmptyFlagDesc(String cont2LoadEmptyFlagDesc) {
		this.cont2LoadEmptyFlagDesc = cont2LoadEmptyFlagDesc;
	}
	
	public String getCargo_category() {
		
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getCargo_category();
		}
		
		return cargo_category;
	}
	public void setCargo_category(String cargo_category) {
		this.cargo_category = cargo_category;
	}
	

	public String getSrl_no() {
		return srl_no;
	}
	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}
}
