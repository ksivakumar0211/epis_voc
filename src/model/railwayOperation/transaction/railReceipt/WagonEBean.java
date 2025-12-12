/*********************************************************************
*
* File Name:				WagonEBean.java
* Date of Creation:		    23-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.railwayOperation.transaction.railReceipt;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.wagonType.WagonTypeEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(WagonPK.class)
@Table(name="RO_TD_IN_RR_WAGONS")
public class WagonEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String rr_no;
	@Id private String srl_no;
	@Id private String wagon_no;
		
	private String or_cd;
	private String wagon_type;
	private String cc;
	private String chargeable_wt;
	private String no_of_bag;
	private String cons_cd;
	private String consig_cd;
	private String cargo_cont_flag;
	private String cont_no1;
	private String cont_no2;
	private String cont_size1;
	private String cont_size2;
	private String cargo_cd;
	private String load_empty_flag;
	private String cargo_type;
	private String wagon_arr_flag;
	private String cont1_load_empty_flag;
	private String cont2_load_empty_flag;
	private String tare_wt;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	@Transient
	private String sl_no;
	@Transient
	private String actual_cargo_qty;
	
	
	@Transient private String cargoContFlagDesc; 
	@Transient private String loadEmptyFlagDesc; 
	@Transient private String wagonArrFlagDesc; 
	@Transient private String cont1LoadEmptyFlagDesc; 
	@Transient private String cont2LoadEmptyFlagDesc; 
	@Transient private String contSize1Desc; 
	@Transient private String contSize2Desc; 
	@Transient private String cargo_category;
	
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="rr_no",referencedColumnName="rr_no",insertable=false, updatable=false),
				 	@JoinColumn(name="srl_no",referencedColumnName="srl_no",insertable=false, updatable=false)
				  }
				)
	private RailReceiptEBean railReceiptEBean;
	
	
	public RailReceiptEBean getRailReceiptEBean() {
		return railReceiptEBean;
	}
	public void setRailReceiptEBean(RailReceiptEBean railReceiptEBean) {
		this.railReceiptEBean = railReceiptEBean;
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
	public String getLoadEmptyFlagDesc() {
		if(this.load_empty_flag != null)
		{
			if(this.load_empty_flag.equals("L"))
				return "Load";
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
	public String getWagonArrFlagDesc() {
		if(this.wagon_arr_flag != null)
		{
			if(this.wagon_arr_flag.equals("Y"))
				return "Yes";
			else 
				if(this.wagon_arr_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return wagonArrFlagDesc;
	}
	public void setWagonArrFlagDesc(String wagonArrFlagDesc) {
		this.wagonArrFlagDesc = wagonArrFlagDesc;
	}
	public String getRr_no() {
		return rr_no;
	}
	public void setRr_no(String rr_no) {
		this.rr_no = rr_no;
	}
	public String getSrl_no() {
		return srl_no;
	}
	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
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
	public String getWagon_type() {
		return wagon_type;
	}
	public void setWagon_type(String wagon_type) {
		this.wagon_type = wagon_type;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	public String getChargeable_wt() {
		return chargeable_wt;
	}
	public void setChargeable_wt(String chargeable_wt) {
		this.chargeable_wt = chargeable_wt;
	}
	public String getNo_of_bag() {
		return no_of_bag;
	}
	public void setNo_of_bag(String no_of_bag) {
		this.no_of_bag = no_of_bag;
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
	public String getCargo_cont_flag() {
		return cargo_cont_flag;
	}
	public void setCargo_cont_flag(String cargo_cont_flag) {
		this.cargo_cont_flag = cargo_cont_flag;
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
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getLoad_empty_flag() {
		return load_empty_flag;
	}
	public void setLoad_empty_flag(String load_empty_flag) {
		this.load_empty_flag = load_empty_flag;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getWagon_arr_flag() {
		return wagon_arr_flag;
	}
	public void setWagon_arr_flag(String wagon_arr_flag) {
		this.wagon_arr_flag = wagon_arr_flag;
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
	public String getTare_wt() {
		return tare_wt;
	}
	public void setTare_wt(String tare_wt) {
		this.tare_wt = tare_wt;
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
	
	public String getCont1LoadEmptyFlagDesc() {
		if(this.cont1_load_empty_flag != null)
		{
			if(this.cont1_load_empty_flag.equals("L"))
				return "Load";
			else 
				if(this.cont1_load_empty_flag.equals("E"))
					return "Empty";
				else
					return "...";
		}
		return cont1LoadEmptyFlagDesc;
	}
	public void setCont1LoadEmptyFlagDesc(String cont1LoadEmptyFlagDesc) {
		this.cont1LoadEmptyFlagDesc = cont1LoadEmptyFlagDesc;
	}
	public String getCont2LoadEmptyFlagDesc() {
		if(this.cont2_load_empty_flag != null)
		{
			if(this.cont2_load_empty_flag.equals("L"))
				return "Load";
			else 
				if(this.cont2_load_empty_flag.equals("E"))
					return "Empty";
				else
					return "...";
		}
		return cont2LoadEmptyFlagDesc;
	}
	public void setCont2LoadEmptyFlagDesc(String cont2LoadEmptyFlagDesc) {
		this.cont2LoadEmptyFlagDesc = cont2LoadEmptyFlagDesc;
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
				return "TEU--20";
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
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "or_cd", insertable = false, updatable = false)
	private OwingRailwayEBean owingRailwayEBean;
	
	@Transient
	private String or_desc;
	
	@Transient
	private String orDesc;


	public OwingRailwayEBean getOwingRailwayEBean() {
		return owingRailwayEBean;
	}
	public void setOwingRailwayEBean(OwingRailwayEBean owingRailwayEBean) {
		this.owingRailwayEBean = owingRailwayEBean;
	}
	public String getOr_desc() {
		if (this.owingRailwayEBean != null)
		{
			return this.owingRailwayEBean.getOr_desc();
		}
		return or_desc;
	}
	public void setOr_desc(String or_desc) {
		this.or_desc = or_desc;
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
	/* Mapping for Wagon Type starts.....*/
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "wagon_type", insertable = false, updatable = false)
	private WagonTypeEBean wagonTypeEBean;
	

	@Transient
	private String wagonType;


	public WagonTypeEBean getWagonTypeEBean() {
		return wagonTypeEBean;
	}
	public void setWagonTypeEBean(WagonTypeEBean wagonTypeEBean) {
		this.wagonTypeEBean = wagonTypeEBean;
	}
	public String getWagonType() {
		if (this.wagonTypeEBean != null)
		{
			return this.wagonTypeEBean.getWagon_type_desc();
		}
		return wagonType;
	}
	public void setWagonType(String wagonType) {
		this.wagonType = wagonType;
	}

	// Mapping with Agent for Consignee //
	
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "consig_cd", insertable = false, updatable = false)
			private AgentRegistrationEBean agRegEBeanForConsignee;
			
			@Transient private String consigneeNm;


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

		// Mapping with Agent for Consignee //
			
			// Mapping with Agent for Consignor //
			
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "cons_cd", insertable = false, updatable = false)
			private AgentRegistrationEBean agRegEBeanForConsignor;
			
			@Transient private String consignorNm;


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
		
		// Mapping with Agent for Consignor //
	
			// Mapping for Cargo //
			
					@NotFound(action=NotFoundAction.IGNORE)
					@OneToOne(fetch = FetchType.EAGER)
					@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
					private CargoEBean cargoEBean;
					
					@Transient private String cargoDesc;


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
		
			// Mapping for Cargo //
					
			// Mapping with POS Cargo Type //
			
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "cargo_type", insertable = false, updatable = false)
			private POScargoTypeEBean cargoTypeEBean;
			
			@Transient private String cargoTypeDesc;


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
			public String getSl_no() {
				return sl_no;
			}
			public void setSl_no(String sl_no) {
				this.sl_no = sl_no;
			}
			public String getActual_cargo_qty() {
				return actual_cargo_qty;
			}
			public void setActual_cargo_qty(String actual_cargo_qty) {
				this.actual_cargo_qty = actual_cargo_qty;
			}
			
			// Mapping with POS Cargo Type //
			
			
}
