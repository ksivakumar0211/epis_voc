package model.portOperation.transaction.storageOrder;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name="PO_T_STORE_ORDER")
public class StorageOrderEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String store_order_id; 
	
	@Temporal(TemporalType.DATE)
	private Date store_order_date;
	@Transient private String store_order_date_s;
	
	private String vcn; 
	private String party_cd; 
	private String logsheet_no; 
	private String log_srl; 
	private String ia_ea_no; 
	private String gate_pass_no;
	private String cargo_desc; 
	private String cargo_type_id; 
	private String cargo_cd; 
	private String quantity; 
	private String uom;
	private String store_order_closer; 
	private String zone_id;
	private String weight_demurrage; 
	private String uom_demurrage; 
	private String warehouse_type; 
	private String invoice_no; 
	private String type_of_invoice;
	private String item_no;
	private String active_flag;
	private String reference_no; 
	private String unclaimed_id;
	private String allotment_order;
	
	private String i_e_t_flag; 
	@Transient private String ietFlagDesc; 
	
	private String order_type; 
	@Transient private String orderTypeDesc; 
	
	@Temporal(TemporalType.DATE)
	private Date alloc_from_date;
	@Transient private String alloc_from_date_s; 
	
	@Temporal(TemporalType.DATE)
	private Date alloc_to_date;
	@Transient private String alloc_to_date_s; 
	
	@Temporal(TemporalType.DATE)
	private Date invoice_dt; 
	@Transient private String invoice_dt_s; 
	
	@Temporal(TemporalType.DATE)
	private Date reference_dt; 
	@Transient private String reference_dt_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	@Transient private String agentNm;
	@Transient private String cargoTypeDesc;
	@Transient private String uomDesc;
	@Transient private String warehouseTypeDesc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private Party1Vw122EBean partyVwEBean;
	
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "logsheet_no", insertable = false, updatable = false)
//	private Logsheet124EBean logSheetVwEBean;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns(
			  {
			 	@JoinColumn(name="ia_ea_no",referencedColumnName="ia_ea_no",insertable=false, updatable=false),
			 	@JoinColumn(name="item_no",referencedColumnName="item_no",insertable=false, updatable=false)
			  }
			)
	private IaEaVw123EBean iaEaVw123EBean;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "invoice_no", insertable = false, updatable = false)
	private AssessDemurrageVw129 assessDemurrageVw129;
	
	
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}
	public Date getStore_order_date() {
		return store_order_date;
	}
	public void setStore_order_date(Date store_order_date) {
		this.store_order_date = store_order_date;
	}
	public String getStore_order_date_s() {
		store_order_date_s=ModelUtil.dateToString(this.store_order_date);
		return store_order_date_s;
	}
	public void setStore_order_date_s(String store_order_date_s) {
		this.store_order_date_s = store_order_date_s;
		this.store_order_date=ModelUtil.stringToDate(store_order_date_s);
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getI_e_t_flag() {
		return i_e_t_flag;
	}
	public void setI_e_t_flag(String i_e_t_flag) {
		this.i_e_t_flag = i_e_t_flag;
	}
	public String getIetFlagDesc() {
		if(this.i_e_t_flag != null)
		{
			if(this.i_e_t_flag.equals("I"))
				return "Import";
			else 
				if(this.i_e_t_flag.equals("E"))
					return "Export";
				else 
					if(this.i_e_t_flag.equals("T"))
						return "Transhipment";
					else
						return "...";
		}
		return ietFlagDesc;
	}
	public void setIetFlagDesc(String ietFlagDesc) {
		this.ietFlagDesc = ietFlagDesc;
	}
	public String getLogsheet_no() {
		return logsheet_no;
	}
	public void setLogsheet_no(String logsheet_no) {
		this.logsheet_no = logsheet_no;
	}
	public String getLog_srl() {
		return log_srl;
	}
	public void setLog_srl(String log_srl) {
		this.log_srl = log_srl;
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getGate_pass_no() {
		return gate_pass_no;
	}
	public void setGate_pass_no(String gate_pass_no) {
		this.gate_pass_no = gate_pass_no;
	}
	public String getOrder_type() {
		return order_type;
	}
	public void setOrder_type(String order_type) {
		this.order_type = order_type;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getCargo_type_id() {
		return cargo_type_id;
	}
	public void setCargo_type_id(String cargo_type_id) {
		this.cargo_type_id = cargo_type_id;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public Date getAlloc_from_date() {
		return alloc_from_date;
	}
	public void setAlloc_from_date(Date alloc_from_date) {
		this.alloc_from_date = alloc_from_date;
	}
	public String getAlloc_from_date_s() {
		alloc_from_date_s=ModelUtil.dateToString(this.alloc_from_date);
		return alloc_from_date_s;
	}
	public void setAlloc_from_date_s(String alloc_from_date_s) {
		this.alloc_from_date_s = alloc_from_date_s;
		this.alloc_from_date=ModelUtil.stringToDate(alloc_from_date_s);
	}
	public Date getAlloc_to_date() {
		return alloc_to_date;
	}
	public void setAlloc_to_date(Date alloc_to_date) {
		this.alloc_to_date = alloc_to_date;
	}
	public String getAlloc_to_date_s() {
		alloc_to_date_s=ModelUtil.dateToString(this.alloc_to_date);
		return alloc_to_date_s;
	}
	public void setAlloc_to_date_s(String alloc_to_date_s) {
		this.alloc_to_date_s = alloc_to_date_s;
		this.alloc_to_date=ModelUtil.stringToDate(alloc_to_date_s);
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
	public String getStore_order_closer() {
		return store_order_closer;
	}
	public void setStore_order_closer(String store_order_closer) {
		this.store_order_closer = store_order_closer;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getAgentNm() {
//		if (this.partyVwEBean != null)
//		{
//			return this.partyVwEBean.getAgent_nm();
//		}iaEaVw123EBean
		
	if (this.iaEaVw123EBean != null)
		{
			return this.iaEaVw123EBean.getAgent_name();
		}
		return agentNm;
	}
	
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}
	public String getCargoTypeDesc() {
		if (this.iaEaVw123EBean != null)
		{
			return this.iaEaVw123EBean.getCargo_type_desc();
		}
		return cargoTypeDesc;
	}
	public void setCargoTypeDesc(String cargoTypeDesc) {
		this.cargoTypeDesc = cargoTypeDesc;
	}
	public Party1Vw122EBean getPartyVwEBean() {
		return partyVwEBean;
	}
	public void setPartyVwEBean(Party1Vw122EBean partyVwEBean) {
		this.partyVwEBean = partyVwEBean;
	}
//	public Logsheet124EBean getLogSheetVwEBean() {
//		return logSheetVwEBean;
//	}
//	public void setLogSheetVwEBean(Logsheet124EBean logSheetVwEBean) {
//		this.logSheetVwEBean = logSheetVwEBean;
//	}
	public String getOrderTypeDesc() {
		if(this.order_type != null)
		{
			if(this.order_type.equals("R"))					//"Rental Plot" field added by Prosenjit on 17.12.2012 as instructed by Subhabrata da. 
				return "Rental Plot";
			else 
				if(this.order_type.equals("S"))
					return "Store";
				else 
					if(this.order_type.equals("D"))
						return "Direct Delivery/Shipment";
					else
						return "...";
		}
		return orderTypeDesc;
	}
	public void setOrderTypeDesc(String orderTypeDesc) {
		this.orderTypeDesc = orderTypeDesc;
	}
	public String getWeight_demurrage() {
		return weight_demurrage;
	}
	public void setWeight_demurrage(String weight_demurrage) {
		this.weight_demurrage = weight_demurrage;
	}
	public String getUom_demurrage() {
		return uom_demurrage;
	}
	public void setUom_demurrage(String uom_demurrage) {
		this.uom_demurrage = uom_demurrage;
	}
	public String getWarehouse_type() {
		return warehouse_type;
	}
	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}
	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public Date getInvoice_dt() {
		return invoice_dt;
	}
	public void setInvoice_dt(Date invoice_dt) {
		this.invoice_dt = invoice_dt;
	}
	public String getInvoice_dt_s() {
		invoice_dt_s=ModelUtil.dateToString(this.invoice_dt);
		return invoice_dt_s;
	}
	public void setInvoice_dt_s(String invoice_dt_s) {
		this.invoice_dt_s = invoice_dt_s;
		this.invoice_dt=ModelUtil.stringToDate(invoice_dt_s);
	}
	public String getReference_no() {
		return reference_no;
	}
	public void setReference_no(String reference_no) {
		this.reference_no = reference_no;
	}
	public Date getReference_dt() {
		return reference_dt;
	}
	public void setReference_dt(Date reference_dt) {
		this.reference_dt = reference_dt;
	}
	public String getReference_dt_s() {
		reference_dt_s=ModelUtil.dateToString(this.reference_dt);
		return reference_dt_s;
	}
	public void setReference_dt_s(String reference_dt_s) {
		this.reference_dt_s = reference_dt_s;
		this.reference_dt=ModelUtil.stringToDate(reference_dt_s);
	}
	public String getType_of_invoice() {
		return type_of_invoice;
	}
	public void setType_of_invoice(String type_of_invoice) {
		this.type_of_invoice = type_of_invoice;
	}
	public IaEaVw123EBean getIaEaVw123EBean() {
		return iaEaVw123EBean;
	}
	public void setIaEaVw123EBean(IaEaVw123EBean iaEaVw123EBean) {
		this.iaEaVw123EBean = iaEaVw123EBean;
	}
	public String getUomDesc() {
		if (this.iaEaVw123EBean != null)
		{
			return this.iaEaVw123EBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getWarehouseTypeDesc() {
		if (this.assessDemurrageVw129 != null)
		{
			return this.assessDemurrageVw129.getWarehouse_type_desc();
		}
		return warehouseTypeDesc;
	}
	public void setWarehouseTypeDesc(String warehouseTypeDesc) {
		this.warehouseTypeDesc = warehouseTypeDesc;
	}
	public AssessDemurrageVw129 getAssessDemurrageVw129() {
		return assessDemurrageVw129;
	}
	public void setAssessDemurrageVw129(AssessDemurrageVw129 assessDemurrageVw129) {
		this.assessDemurrageVw129 = assessDemurrageVw129;
	}
	public String getUnclaimed_id() {
		return unclaimed_id;
	}
	public void setUnclaimed_id(String unclaimed_id) {
		this.unclaimed_id = unclaimed_id;
	}
	public String getAllotment_order() {
		return allotment_order;
	}
	public void setAllotment_order(String allotment_order) {
		this.allotment_order = allotment_order;
	}

	
}
