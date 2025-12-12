package model.cargoOperation.transaction.iaEaClosure;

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

import model.cargoOperation.transaction.igmEgmClosure.IgmEgmViewEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;
import model.view.IaEaClosureShowNewViewEBean;
import model.view.PortVesselInfoViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
@Table(name="PO_T_IA_EA_CLOSURE_CR") 
public class IaEaClosureEBean   implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id	private String ia_ea_no; 						// PK		 
	
	private String ia_ea_closure_id;
	private String cha_name;	
	private String vessel_no;
	@Transient private String vesselNameDesc;
	
	private String cargo_cd;	
	@Transient private String cargoNameDesc;
	
	private String igm_sb_cust_dclr_no;
	private String ia_ea_flag;
	@Transient private String iaEaFlagDesc;	
	
	@Temporal(TemporalType.DATE)
	private Date igm_sb_cust_dclr_date;	
	@Transient private String igm_sb_cust_dclr_date_s; 
	
	private String igm_sb_cust_dclr_line_no;
	private String igm_sb_cust_dclr_sub_line_no;	
	private String igm_sb_cust_dclr_quantity;
	private String actual_quantity;
	private String filed_quantity;
	private String filed_qty_mt;
	private String actual_qty_mt;
	private String filed_fob_cif;
	private String actual_fob_cif;
	private String zone_id;
	private String remarks;
			
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String cfsNo;
	@Transient private String consignee;
	@Transient private String orgDesPort;
	@Transient private String sbNo;
	@Transient private String foreignCostal;
	@Transient private String shipStoreFlg;
	@Transient private String igmNo;
	@Transient private String actualNoOfPackages;
	@Transient private String assNoOfPackages;
	@Transient private String refNoOfPackages;
	@Transient private String refMtQuantity;
	@Transient private String refUomQuantity;
	@Transient private String refFobCif;
	
	/* New transient fields added by Soumita on 30.07.2013 as per new spec sent by Subhabrata da */
	@Transient private String assess_qty;
	@Transient private String assess_st;
	@Transient private String assess_total;
	@Transient private String actual_qty;
	@Transient private String actual_st;
	@Transient private String actual_total;
	@Transient private String refund_qty;
	@Transient private String refund_st;
	@Transient private String refund_total;

	@Transient private String st_agent;
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date arrival_date;
	@Transient private String arrival_date_s; 
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date sailed_dt;
	@Transient private String sailed_dt_s; 
	/* Adding Ends : Soumita */
	
	@Transient private String endorsement_no;
	
	@Temporal(TemporalType.DATE)
	@Transient private Date cfsDate;	
	@Transient private String cfsDate_s; 
	
	@Temporal(TemporalType.DATE)
	@Transient private Date sbDate;	
	@Transient private String sbDate_s; 
	
	@Temporal(TemporalType.DATE)
	@Transient private Date igmDate;	
	@Transient private String igmDate_s; 
	
	private String filed_uom; 
	@Transient private String filed_uom_desc; 
	
	private String actual_uom; 
	@Transient private String actual_uom_desc; 
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ia_ea_no", insertable = false, updatable = false)
	private IgmEgmViewEBean igmEgmVwEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "filed_uom", insertable = false, updatable = false)
	private UOMEBean filedUom;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "actual_uom", insertable = false, updatable = false)
	private UOMEBean actualUom;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", referencedColumnName="vessel_no", insertable = false, updatable = false)
	private PortVesselInfoViewEBean vesselInfo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	private IaEaClosureShowNewViewEBean iaEaClosureShowNewViewEBean;
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getCha_name() {
		return cha_name;
	}
	public void setCha_name(String cha_name) {
		this.cha_name = cha_name;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVesselNameDesc() {
		/*if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getVessel_name();
		}*/
		if (this.iaEaClosureShowNewViewEBean != null)
		{
			return this.iaEaClosureShowNewViewEBean.getVessel_name();
		}
		return vesselNameDesc;
	}
	public void setVesselNameDesc(String vesselNameDesc) {
		this.vesselNameDesc = vesselNameDesc;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargoNameDesc() {
		if (this.cargo != null)
		{
			return this.cargo.getCargo_cd_desc();
		}
		return cargoNameDesc;
	}
	public void setCargoNameDesc(String cargoNameDesc) {
		this.cargoNameDesc = cargoNameDesc;
	}
	public String getIgm_sb_cust_dclr_no() {
		return igm_sb_cust_dclr_no;
	}
	public void setIgm_sb_cust_dclr_no(String igm_sb_cust_dclr_no) {
		this.igm_sb_cust_dclr_no = igm_sb_cust_dclr_no;
	}
	public String getIa_ea_flag() {
		return ia_ea_flag;
	}
	public void setIa_ea_flag(String ia_ea_flag) {
		this.ia_ea_flag = ia_ea_flag;
	}
	public String getIaEaFlagDesc() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getApplication_type();
		}
		return iaEaFlagDesc;
	}
	public void setIaEaFlagDesc(String iaEaFlagDesc) {
		this.iaEaFlagDesc = iaEaFlagDesc;
	}
	public Date getIgm_sb_cust_dclr_date() {
		return igm_sb_cust_dclr_date;
	}
	public void setIgm_sb_cust_dclr_date(Date igm_sb_cust_dclr_date) {
		this.igm_sb_cust_dclr_date = igm_sb_cust_dclr_date;
	}
	public String getIgm_sb_cust_dclr_date_s() {
		igm_sb_cust_dclr_date_s = ModelUtil.dateYYYYToString(this.igm_sb_cust_dclr_date);
		return igm_sb_cust_dclr_date_s;
	}
	public void setIgm_sb_cust_dclr_date_s(String igm_sb_cust_dclr_date_s) {
		this.igm_sb_cust_dclr_date_s = igm_sb_cust_dclr_date_s;
		this.igm_sb_cust_dclr_date = ModelUtil.stringToDateYYYY(igm_sb_cust_dclr_date_s);
	}
	public String getIgm_sb_cust_dclr_line_no() {
		return igm_sb_cust_dclr_line_no;
	}
	public void setIgm_sb_cust_dclr_line_no(String igm_sb_cust_dclr_line_no) {
		this.igm_sb_cust_dclr_line_no = igm_sb_cust_dclr_line_no;
	}
	public String getIgm_sb_cust_dclr_sub_line_no() {
		return igm_sb_cust_dclr_sub_line_no;
	}
	public void setIgm_sb_cust_dclr_sub_line_no(String igm_sb_cust_dclr_sub_line_no) {
		this.igm_sb_cust_dclr_sub_line_no = igm_sb_cust_dclr_sub_line_no;
	}
	public String getIgm_sb_cust_dclr_quantity() {
		return igm_sb_cust_dclr_quantity;
	}
	public void setIgm_sb_cust_dclr_quantity(String igm_sb_cust_dclr_quantity) {
		this.igm_sb_cust_dclr_quantity = igm_sb_cust_dclr_quantity;
	}
	public String getActual_quantity() {
		return actual_quantity;
	}
	public void setActual_quantity(String actual_quantity) {
		this.actual_quantity = actual_quantity;
	}
	public String getActual_fob_cif() {
		return actual_fob_cif;
	}
	public void setActual_fob_cif(String actual_fob_cif) {
		this.actual_fob_cif = actual_fob_cif;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getFiled_qty_mt() {
		return filed_qty_mt;
	}
	public void setFiled_qty_mt(String filed_qty_mt) {
		this.filed_qty_mt = filed_qty_mt;
	}
	public String getFiled_fob_cif() {
		return filed_fob_cif;
	}
	public void setFiled_fob_cif(String filed_fob_cif) {
		this.filed_fob_cif = filed_fob_cif;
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
	public IgmEgmViewEBean getIgmEgmVwEBean() {
		return igmEgmVwEBean;
	}
	public void setIgmEgmVwEBean(IgmEgmViewEBean igmEgmVwEBean) {
		this.igmEgmVwEBean = igmEgmVwEBean;
	}
	public String getIa_ea_closure_id() {
		return ia_ea_closure_id;
	}
	public void setIa_ea_closure_id(String ia_ea_closure_id) {
		this.ia_ea_closure_id = ia_ea_closure_id;
	}
	public String getFiled_quantity() {
		return filed_quantity;
	}
	public void setFiled_quantity(String filed_quantity) {
		this.filed_quantity = filed_quantity;
	}
	public String getActual_qty_mt() {
		return actual_qty_mt;
	}
	public void setActual_qty_mt(String actual_qty_mt) {
		this.actual_qty_mt = actual_qty_mt;
	}
	public String getCfsNo() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getCfs_no();
		}
		return cfsNo;
	}
	public void setCfsNo(String cfsNo) {
		this.cfsNo = cfsNo;
	}
	public String getConsignee() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getConsignee_exporter_code();
		}
		return consignee;
	}
	public void setConsignee(String consignee) {
		this.consignee = consignee;
	}
	public String getOrgDesPort() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getOrg_des_port();
		}
		return orgDesPort;
	}
	public void setOrgDesPort(String orgDesPort) {
		this.orgDesPort = orgDesPort;
	}
	public String getSbNo() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getSb_no();
		}
		return sbNo;
	}
	public void setSbNo(String sbNo) {
		this.sbNo = sbNo;
	}
	public String getForeignCostal() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getForeign_costal();
		}
		return foreignCostal;
	}
	public void setForeignCostal(String foreignCostal) {
		this.foreignCostal = foreignCostal;
	}
	public String getShipStoreFlg() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getShip_store_flg();
		}
		return shipStoreFlg;
	}
	public void setShipStoreFlg(String shipStoreFlg) {
		this.shipStoreFlg = shipStoreFlg;
	}
	public String getIgmNo() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getIgm_no();
		}
		return igmNo;
	}
	public void setIgmNo(String igmNo) {
		this.igmNo = igmNo;
	}
	public String getActualNoOfPackages() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getActual_no_of_packages();
		}
		return actualNoOfPackages;
	}
	public void setActualNoOfPackages(String actualNoOfPackages) {
		this.actualNoOfPackages = actualNoOfPackages;
	}
	public String getAssNoOfPackages() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getNo_of_packages();
		}
		return assNoOfPackages;
	}
	public void setAssNoOfPackages(String assNoOfPackages) {
		this.assNoOfPackages = assNoOfPackages;
	}
	public String getRefNoOfPackages() {
		return refNoOfPackages;
	}
	public void setRefNoOfPackages(String refNoOfPackages) {
		this.refNoOfPackages = refNoOfPackages;
	}
	public String getRefMtQuantity() {
		return refMtQuantity;
	}
	public void setRefMtQuantity(String refMtQuantity) {
		this.refMtQuantity = refMtQuantity;
	}
	public String getRefUomQuantity() {
		return refUomQuantity;
	}
	public void setRefUomQuantity(String refUomQuantity) {
		this.refUomQuantity = refUomQuantity;
	}
	public Date getIgmDate() {
		return igmDate;
	}
	public void setIgmDate(Date igmDate) {
		this.igmDate = igmDate;
	}
	public String getIgmDate_s() {
		igmDate_s = ModelUtil.dateYYYYToString(this.igmDate);
		return igmDate_s;
	}
	public void setIgmDate_s(String igmDate_s) {
		this.igmDate_s = igmDate_s;
		this.igmDate = ModelUtil.stringToDateYYYY(igmDate_s);
	}
	public Date getCfsDate() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getCfs_date();
		}
		return cfsDate;
	}
	public void setCfsDate(Date cfsDate) {
		this.cfsDate = cfsDate;
	}
	public String getCfsDate_s() {
		cfsDate_s = ModelUtil.dateYYYYToString(this.cfsDate);
		return cfsDate_s;
	}
	public void setCfsDate_s(String cfsDate_s) {
		this.cfsDate_s = cfsDate_s;
		this.cfsDate = ModelUtil.stringToDateYYYY(cfsDate_s);
	}
	public Date getSbDate() {
		if (this.igmEgmVwEBean != null)
		{
			return this.igmEgmVwEBean.getSb_date();
		}
		return sbDate;
	}
	public void setSbDate(Date sbDate) {
		this.sbDate = sbDate;
	}
	public String getSbDate_s() {
		sbDate_s = ModelUtil.dateYYYYToString(this.sbDate);
		return sbDate_s;
	}
	public void setSbDate_s(String sbDate_s) {
		this.sbDate_s = sbDate_s;
		this.sbDate = ModelUtil.stringToDateYYYY(sbDate_s);
	}
	public String getRefFobCif() {
		return refFobCif;
	}
	public void setRefFobCif(String refFobCif) {
		this.refFobCif = refFobCif;
	}
	public String getFiled_uom() {
		return filed_uom;
	}
	public void setFiled_uom(String filed_uom) {
		this.filed_uom = filed_uom;
	}
	public String getFiled_uom_desc() {
		if(this.filedUom != null)
			return this.filedUom.getUom_desc();
		return filed_uom_desc;
	}
	public void setFiled_uom_desc(String filed_uom_desc) {
		this.filed_uom_desc = filed_uom_desc;
	}
	public String getActual_uom() {
		return actual_uom;
	}
	public void setActual_uom(String actual_uom) {
		this.actual_uom = actual_uom;
	}
	public String getActual_uom_desc() {
		if(this.actualUom != null)
			return this.actualUom.getUom_desc();
		return actual_uom_desc;
	}
	public void setActual_uom_desc(String actual_uom_desc) {
		this.actual_uom_desc = actual_uom_desc;
	}
	public UOMEBean getFiledUom() {
		return filedUom;
	}
	public void setFiledUom(UOMEBean filedUom) {
		this.filedUom = filedUom;
	}
	public UOMEBean getActualUom() {
		return actualUom;
	}
	public void setActualUom(UOMEBean actualUom) {
		this.actualUom = actualUom;
	}
	public CargoEBean getCargo() {
		return cargo;
	}
	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}
	public PortVesselInfoViewEBean getVesselInfo() {
		return vesselInfo;
	}
	public void setVesselInfo(PortVesselInfoViewEBean vesselInfo) {
		this.vesselInfo = vesselInfo;
	}
	public String getAssess_qty() {
		return assess_qty;
	}
	public void setAssess_qty(String assess_qty) {
		this.assess_qty = assess_qty;
	}
	public String getAssess_st() {
		return assess_st;
	}
	public void setAssess_st(String assess_st) {
		this.assess_st = assess_st;
	}
	public String getAssess_total() {
		return assess_total;
	}
	public void setAssess_total(String assess_total) {
		this.assess_total = assess_total;
	}
	public String getActual_qty() {
		return actual_qty;
	}
	public void setActual_qty(String actual_qty) {
		this.actual_qty = actual_qty;
	}
	public String getActual_st() {
		return actual_st;
	}
	public void setActual_st(String actual_st) {
		this.actual_st = actual_st;
	}
	public String getActual_total() {
		return actual_total;
	}
	public void setActual_total(String actual_total) {
		this.actual_total = actual_total;
	}
	public String getRefund_qty() {
		return refund_qty;
	}
	public void setRefund_qty(String refund_qty) {
		this.refund_qty = refund_qty;
	}
	public String getRefund_st() {
		return refund_st;
	}
	public void setRefund_st(String refund_st) {
		this.refund_st = refund_st;
	}
	public String getRefund_total() {
		return refund_total;
	}
	public void setRefund_total(String refund_total) {
		this.refund_total = refund_total;
	}
	public IaEaClosureShowNewViewEBean getIaEaClosureShowNewViewEBean() {
		return iaEaClosureShowNewViewEBean;
	}
	public void setIaEaClosureShowNewViewEBean(
			IaEaClosureShowNewViewEBean iaEaClosureShowNewViewEBean) {
		this.iaEaClosureShowNewViewEBean = iaEaClosureShowNewViewEBean;
	}
	public String getSt_agent() {
		return st_agent;
	}
	public void setSt_agent(String st_agent) {
		this.st_agent = st_agent;
	}
	public Date getArrival_date() {
		return arrival_date;
	}
	public void setArrival_date(Date arrival_date) {
		this.arrival_date = arrival_date;
	}
	public Date getSailed_dt() {
		return sailed_dt;
	}
	public void setSailed_dt(Date sailed_dt) {
		this.sailed_dt = sailed_dt;
	}
	public String getArrival_date_s() {
		arrival_date_s = ModelUtil.dateYYYYToString(this.arrival_date);
		return arrival_date_s;
	}
	public void setArrival_date_s(String arrival_date_s) {
		this.arrival_date_s = arrival_date_s;
		this.arrival_date = ModelUtil.stringToDateYYYY(arrival_date_s);
	}
	public String getSailed_dt_s() {
		sailed_dt_s = ModelUtil.dateYYYYToString(this.sailed_dt);
		return sailed_dt_s;
	}
	public void setSailed_dt_s(String sailed_dt_s) {
		this.sailed_dt_s = sailed_dt_s;
		this.sailed_dt = ModelUtil.stringToDateYYYY(sailed_dt_s);
	}
	public String getEndorsement_no() {
		return endorsement_no;
	}
	public void setEndorsement_no(String endorsement_no) {
		this.endorsement_no = endorsement_no;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
