package model.portOperation.transaction.cargoRelease;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_CARGO_RELEASE_VW155")
public class CargoReleaseVw155EBean implements Serializable {
		
		private static final long serialVersionUID = 1L;
		
		@Id private String release_id;
		
		private String store_order_id;
		private String release_date;
		private String purpose;
		private String ia_ea_no;
		private String ia_ea_date;
		private String item_no;
		private String igm_no;
		private String igm_date;
		private String line_no;
		private String sub_line_no;
		private String sb_no;
		private String sb_date;
		private String cargo;
		private String quantity;
		private String uom_desc;
 
		
		public String getRelease_id() {
			return release_id;
		}
		public void setRelease_id(String release_id) {
			this.release_id = release_id;
		}
		public String getStore_order_id() {
			return store_order_id;
		}
		public void setStore_order_id(String store_order_id) {
			this.store_order_id = store_order_id;
		}
		public String getRelease_date() {
			return release_date;
		}
		public void setRelease_date(String release_date) {
			this.release_date = release_date;
		}
		public String getPurpose() {
			return purpose;
		}
		public void setPurpose(String purpose) {
			this.purpose = purpose;
		}
		public String getIa_ea_no() {
			return ia_ea_no;
		}
		public void setIa_ea_no(String ia_ea_no) {
			this.ia_ea_no = ia_ea_no;
		}
		public String getIa_ea_date() {
			return ia_ea_date;
		}
		public void setIa_ea_date(String ia_ea_date) {
			this.ia_ea_date = ia_ea_date;
		}
		public String getItem_no() {
			return item_no;
		}
		public void setItem_no(String item_no) {
			this.item_no = item_no;
		}
		public String getIgm_no() {
			return igm_no;
		}
		public void setIgm_no(String igm_no) {
			this.igm_no = igm_no;
		}
		public String getIgm_date() {
			return igm_date;
		}
		public void setIgm_date(String igm_date) {
			this.igm_date = igm_date;
		}
		public String getLine_no() {
			return line_no;
		}
		public void setLine_no(String line_no) {
			this.line_no = line_no;
		}
		public String getSub_line_no() {
			return sub_line_no;
		}
		public void setSub_line_no(String sub_line_no) {
			this.sub_line_no = sub_line_no;
		}
		public String getSb_no() {
			return sb_no;
		}
		public void setSb_no(String sb_no) {
			this.sb_no = sb_no;
		}
		public String getSb_date() {
			return sb_date;
		}
		public void setSb_date(String sb_date) {
			this.sb_date = sb_date;
		}
		public String getCargo() {
			return cargo;
		}
		public void setCargo(String cargo) {
			this.cargo = cargo;
		}
		public String getQuantity() {
			return quantity;
		}
		public void setQuantity(String quantity) {
			this.quantity = quantity;
		}
		public String getUom_desc() {
			return uom_desc;
		}
		public void setUom_desc(String uom_desc) {
			this.uom_desc = uom_desc;
		}
		
		
}
