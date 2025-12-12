package model.portOperation.master.posCargoType;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.transaction.calinf.CALINFDetailEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.IAuditEBean;
import model.portOperation.master.configuration.TabDetPCSEBean;

@Entity
@Table(name="VS_M_CARGOTYPE") 
public class POScargoTypeEBean implements IAuditEBean, Serializable 
{

	private static final long serialVersionUID = 1L;
	@Id private String cargo_type_cd; //subgroup code
	private String man_code; 
	private String cargo_type_desc; //subgroup description
	private String cmb_srl_no;
	private String del_flag; 
	@Transient private String delFlagDesc;
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String cargo_category; // Group Code
	@Transient private String group_desc;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_category", insertable = false, updatable = false)
	@Transient private GroupDescViewEBean groupDescViewEBean;
	
	private String pcs_cargo_type_cd; 
	
	//@Transient private String field_code;
	
	@OneToOne
	@JoinColumn(name="cargo_type_cd")
    @Transient
	private CargoEBean cargoEBean;
	
	/***********Prosenjit Start Mapping for Cargo -> ManEntryReqcacEBean *************/	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_type_cd")
	@Transient private ManEntryReqcacEBean cargoManualEntryEBean;	
	
	public ManEntryReqcacEBean getCargoManualEntryEBean() {
		return cargoManualEntryEBean;
	}
	public void setCargoManualEntryEBean(ManEntryReqcacEBean cargoManualEntryEBean) {
		this.cargoManualEntryEBean = cargoManualEntryEBean;
	}

	/***********Prosenjit End Mapping for Cargo -> ManEntryReqcacEBean *************/
	
	//Added By Nivedita 25/May/2012
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="cargo_type_cd")
	@Transient
	private CargoChargeAssesmentDetailEBean cargoChargeAssesmentEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="cargo_type_cd")
	@Transient
	private IGMCargoDetailEBean IGMNatureOfCargoEBean;
	//Added By Nivedita 25/May/2012
	//Added By Prosenjit 18/July/2012
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name="cargo_type_cd")
		@Transient
		private CALINFDetailEBean calinfDetailEBean;
	//Added By Prosenjit 18/July/2012
		
	// Priyanka Starts:Mapping with Rake Generation For Wagon Type //

		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_type")
		@Transient private WagonDetailEBean wagonDetailEBean;
				
	// Priyanka Ends:Mapping with Rake Generation For Wagon Type //
	
	// Priyanka Starts:Mapping with Rake Departure //
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_type_cd")
		@Transient private RakeDepartureDetailEBean rakeDepEBean;
		
	// Priyanka Ends:Mapping with Rake Departure //
		
	public String getCargo_type_cd() {
		return cargo_type_cd;
	}
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public void setCargo_type_cd(String cargo_type_cd) {
		this.cargo_type_cd = cargo_type_cd;
	}
	public String getCargo_type_desc() {
		return cargo_type_desc;
	}
	public void setCargo_type_desc(String cargo_type_desc) {
		this.cargo_type_desc = cargo_type_desc;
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
	public String getCmb_srl_no() {
		return cmb_srl_no;
	}
	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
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
	public String getMan_code() {
		return man_code;
	}
	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}
	public String getPcs_cargo_type_cd() {
		return pcs_cargo_type_cd;
	}
	public void setPcs_cargo_type_cd(String pcs_cargo_type_cd) {
		this.pcs_cargo_type_cd = pcs_cargo_type_cd;
	}
	public String getCargo_category() {
		return cargo_category;
	}
	public void setCargo_category(String cargo_category) {
		this.cargo_category = cargo_category;
	}

	public CargoChargeAssesmentDetailEBean getCargoChargeAssesmentEBean() {
		return cargoChargeAssesmentEBean;
	}
	public void setCargoChargeAssesmentEBean(
			CargoChargeAssesmentDetailEBean cargoChargeAssesmentEBean) {
		this.cargoChargeAssesmentEBean = cargoChargeAssesmentEBean;
	}
	public IGMCargoDetailEBean getIGMNatureOfCargoEBean() {
		return IGMNatureOfCargoEBean;
	}
	public void setIGMNatureOfCargoEBean(IGMCargoDetailEBean iGMNatureOfCargoEBean) {
		IGMNatureOfCargoEBean = IGMNatureOfCargoEBean;
	}
	public CALINFDetailEBean getCalinfDetailEBean() {
		return calinfDetailEBean;
	}
	public void setCalinfDetailEBean(CALINFDetailEBean calinfDetailEBean) {
		this.calinfDetailEBean = calinfDetailEBean;
	}
	public WagonDetailEBean getWagonDetailEBean() {
		return wagonDetailEBean;
	}
	public void setWagonDetailEBean(WagonDetailEBean wagonDetailEBean) {
		this.wagonDetailEBean = wagonDetailEBean;
	}
	public RakeDepartureDetailEBean getRakeDepEBean() {
		return rakeDepEBean;
	}
	public void setRakeDepEBean(RakeDepartureDetailEBean rakeDepEBean) {
		this.rakeDepEBean = rakeDepEBean;
	}
	public String getGroup_desc() {
		if(this.groupDescViewEBean != null)
			return groupDescViewEBean.getDescript();
		return group_desc;
	}
	public void setGroup_desc(String group_desc) {
		this.group_desc = group_desc;
	}
	public GroupDescViewEBean getGroupDescViewEBean() {
		return groupDescViewEBean;
	}
	public void setGroupDescViewEBean(GroupDescViewEBean groupDescViewEBean) {
		this.groupDescViewEBean = groupDescViewEBean;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	

}
