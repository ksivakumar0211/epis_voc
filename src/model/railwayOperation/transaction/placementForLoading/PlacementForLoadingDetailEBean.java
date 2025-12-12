package model.railwayOperation.transaction.placementForLoading;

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

import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.wagonType.WagonTypeEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(PlacementForLoadingPK.class)
@Table(name="RO_TD_WAGON_PLACE_LOAD")
public class PlacementForLoadingDetailEBean implements IAuditEBean,Serializable{

	private static final long serialVersionUID = 1L;
	@Id private String rake_no;
	@Id private String wagon_no;
	@Id private String side_cd;
	
	//For Wagon Number (starts)
/*	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "wagon_no", insertable = false, updatable = false)
	private WagonDetailEBean wagonDetailEBean;*/
	//For Wagon Number (ends)
	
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
			
		// Mapping with Owing RailWay //

	
	@Temporal(TemporalType.TIMESTAMP)
	private Date place_date;
	@Transient private String place_date_s;
	
	@Transient private String cargo_category;
	@Transient private String cargo_cd_desc ;
	
	@Transient private String srl_no ;
	
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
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
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date release_date;
	@Transient private String release_date_s;
	
	private String cargo_quantity;
	
	private String uom_cd;
	@Transient private String uom;
	//For Unit Of Measurement(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	//For Unit Of Measurement(ends)
	
	private String cargo_cont_flag;
	@Transient private String cargoContFlagDesc;
	
	private String cont_no1;
	private String cont_no2;
	
	private String cont_size1;
	@Transient private String contSize1Desc;
	
	private String cont_size2;
	@Transient private String contSize2Desc;
	
	private String release_flag;
	@Transient private String releaseFlagDesc;
	
	private String man_mec_flag;
	@Transient private String manMecFlagDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date commence_work_date;
	@Transient private String commence_work_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date finish_work_date;
	@Transient private String finish_work_date_s;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String or_cd;
	private String wagon_type_cd;
	private String load_emp_flag;
	private String seal_flag;
	private String cont1_load_empty_flag;
	private String cont2_load_empty_flag;
	private String remarks;
	@Transient private String orDesc;
	
	@ManyToOne
	@JoinColumns(
		{
		 @JoinColumn(name="rake_no",referencedColumnName="rake_no",insertable=false,updatable=false),
		 @JoinColumn(name="side_cd",referencedColumnName="side_cd",insertable=false,updatable=false)
		}
	)
	private PlacementForLoadingEBean placementForLoadingEBean;
	
	public PlacementForLoadingEBean getPlacementForLoadingEBean() {
		return placementForLoadingEBean;
	}
	public void setPlacementForLoadingEBean(
			PlacementForLoadingEBean placementForLoadingEBean) {
		this.placementForLoadingEBean = placementForLoadingEBean;
	}
	
	
	//Getter Setter Methods Start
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
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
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
	public Date getPlace_date() {
		return place_date;
	}
	public void setPlace_date(Date place_date) {
		this.place_date = place_date;
	}
	public String getPlace_date_s() {
		place_date_s=ModelUtil.dateTimeYYYYToString(this.place_date);
		return place_date_s;
	}
	public void setPlace_date_s(String place_date_s) {
		this.place_date_s = place_date_s;
		this.place_date=ModelUtil.stringToDateTimeYYYY(place_date_s);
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
	public Date getRelease_date() {
		return release_date;
	}
	public void setRelease_date(Date release_date) {
		this.release_date = release_date;
	}
	public String getRelease_date_s() {
		release_date_s=ModelUtil.dateTimeYYYYToString(this.release_date);
		return release_date_s;
	}
	public void setRelease_date_s(String release_date_s) {
		this.release_date_s = release_date_s;
		this.release_date=ModelUtil.stringToDateTimeYYYY(release_date_s);
	}
	public String getCargo_quantity() {
		return cargo_quantity;
	}
	public void setCargo_quantity(String cargo_quantity) {
		this.cargo_quantity = cargo_quantity;
	}
	public String getCargo_cont_flag() {
		return cargo_cont_flag;
	}
	public void setCargo_cont_flag(String cargo_cont_flag) {
		this.cargo_cont_flag = cargo_cont_flag;
	}
	public String getCargoContFlagDesc() {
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
		return cargoContFlagDesc;
	}
	public void setCargoContFlagDesc(String cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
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
	public String getRelease_flag() {
		return release_flag;
	}
	public void setRelease_flag(String release_flag) {
		this.release_flag = release_flag;
	}
	public String getReleaseFlagDesc() {
		if(this.release_flag != null)
		{
			if(this.release_flag.equals("L"))
				return "Yes";
			else 
				if(this.release_flag.equals("E"))
					return "No";
				else
					return "...";
		}
		return releaseFlagDesc;
	}
	public void setReleaseFlagDesc(String releaseFlagDesc) {
		this.releaseFlagDesc = releaseFlagDesc;
	}
	public String getMan_mec_flag() {
		return man_mec_flag;
	}
	public void setMan_mec_flag(String man_mec_flag) {
		this.man_mec_flag = man_mec_flag;
	}
	public String getManMecFlagDesc() {
		if(this.man_mec_flag != null)
		{
			if(this.man_mec_flag.equals("MAN"))
				return "Manual";
			else 
				if(this.man_mec_flag.equals("MEC"))
					return "Mechanical";
				else
					return "...";
		}
		return manMecFlagDesc;
	}
	public void setManMecFlagDesc(String manMecFlagDesc) {
		this.manMecFlagDesc = manMecFlagDesc;
	}
	public Date getCommence_work_date() {
		return commence_work_date;
	}
	public void setCommence_work_date(Date commence_work_date) {
		this.commence_work_date = commence_work_date;
	}
	public String getCommence_work_date_s() {
		commence_work_date_s=ModelUtil.dateTimeYYYYToString(this.commence_work_date);
		return commence_work_date_s;
	}
	public void setCommence_work_date_s(String commence_work_date_s) {
		this.commence_work_date_s = commence_work_date_s;
		this.commence_work_date=ModelUtil.stringToDateTimeYYYY(commence_work_date_s);
	}
	public Date getFinish_work_date() {
		return finish_work_date;
	}
	public void setFinish_work_date(Date finish_work_date) {
		this.finish_work_date = finish_work_date;
	}
	public String getFinish_work_date_s() {
		finish_work_date_s=ModelUtil.dateTimeYYYYToString(this.finish_work_date);
		return finish_work_date_s;
	}
	public void setFinish_work_date_s(String finish_work_date_s) {
		this.finish_work_date_s = finish_work_date_s;
		this.finish_work_date=ModelUtil.stringToDateTimeYYYY(finish_work_date_s);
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
					if(this.cont_size2.equals("G"))
						return "Above 40 Feet";
					else
						 return "...";
		}
		return contSize2Desc;
	}
	public void setContSize2Desc(String contSize2Desc) {
		this.contSize2Desc = contSize2Desc;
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
	public String getSide_cd() {
		return side_cd;
	}
	public void setSide_cd(String side_cd) {
		this.side_cd = side_cd;
	}
	public WagonTypeEBean getWagonTypeEBean() {
		return wagonTypeEBean;
	}
	public void setWagonTypeEBean(WagonTypeEBean wagonTypeEBean) {
		this.wagonTypeEBean = wagonTypeEBean;
	}
	public OwingRailwayEBean getOwingRailwayEBean() {
		return owingRailwayEBean;
	}
	public void setOwingRailwayEBean(OwingRailwayEBean owingRailwayEBean) {
		this.owingRailwayEBean = owingRailwayEBean;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
	
/*	public WagonDetailEBean getWagonDetailEBean() {
		return wagonDetailEBean;
	}
	public void setWagonDetailEBean(WagonDetailEBean wagonDetailEBean) {
		this.wagonDetailEBean = wagonDetailEBean;
	}*/
	
	//Getter Setter Methods End
}
