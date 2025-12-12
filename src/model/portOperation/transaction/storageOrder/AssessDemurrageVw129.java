package model.portOperation.transaction.storageOrder;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="ASSESS_DEMURRAGE_VW129")
public class AssessDemurrageVw129 implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String invoice_no;

	private String ia_ea_no;
	
	@Temporal(TemporalType.DATE)
	private Date invoice_dt;
	@Transient private String invoice_dt_s;
	
	private String reference_no;
	
	@Temporal(TemporalType.DATE)
	private Date reference_dt;
	@Transient private String reference_dt_s;
	
	private String warehouse_type;
	private String weight_demurrage;
	private String uom_demurrage;
	private String type_of_invoice;
	private String warehouse_type_desc;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "invoice_no")
	@Transient private StorageOrderEBean storeEBean;
	
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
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
	public String getWarehouse_type() {
		return warehouse_type;
	}
	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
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
	public String getType_of_invoice() {
		return type_of_invoice;
	}
	public void setType_of_invoice(String type_of_invoice) {
		this.type_of_invoice = type_of_invoice;
	}
	public String getWarehouse_type_desc() {
		return warehouse_type_desc;
	}
	public void setWarehouse_type_desc(String warehouse_type_desc) {
		this.warehouse_type_desc = warehouse_type_desc;
	}
	public StorageOrderEBean getStoreEBean() {
		return storeEBean;
	}
	public void setStoreEBean(StorageOrderEBean storeEBean) {
		this.storeEBean = storeEBean;
	}
	

}
