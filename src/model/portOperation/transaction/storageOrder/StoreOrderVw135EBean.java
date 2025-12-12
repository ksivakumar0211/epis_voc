package model.portOperation.transaction.storageOrder;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PO_T_STORE_ORDER_VW135")
public class StoreOrderVw135EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String store_order_id;
	
	
	private String store_order_date;
	
	
	private String vcn;
	private String party_cd;
	private String ia_ea_no;
	private String item_no;
	
	private String order_type;
	@Transient private String orderTypeDesc;
	
	private String cargo_desc;
	private String quantity;
	private String uom;
	
	
	public String getStore_order_id() {
		return store_order_id;
	}
	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}
	public String getStore_order_date() {
		return store_order_date;
	}
	public void setStore_order_date(String store_order_date) {
		this.store_order_date = store_order_date;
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
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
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
	
	public String getOrderTypeDesc() {
		if(this.order_type != null)
		{
			if(this.order_type.equals("S"))
				return "Store";
			else 
				if(this.order_type.equals("D"))
					return "Direct Delivery";
					else
						return "...";
		}
		return orderTypeDesc;
	}
	public void setOrderTypeDesc(String orderTypeDesc) {
		this.orderTypeDesc = orderTypeDesc;
	}
}
