package model.portOperation.transaction.cargoRelease;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_CARGO_RELEASE_TR")
public class CargoReleaseEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String release_id;
	
	private String store_order_id;
	private String ia_ea_no;
	private String item_no;
	private String igm_no;
	private String line_no;
	private String sub_line_no;
	private String sb_no;
	private String cargo_cd;
	private String quantity;
	private String uom;
	private String release_closer;
	private String zone_id;
	private String release_activity;
	private String to_loc;
	
	private String i_e_t_flag;
	@Transient private String ietFlagDesc; 
	
	private String shipment_release_flg;
	@Transient private String shipmentReleaseFlagDesc;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date release_date;
	@Transient private String release_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date ia_ea_date;
	@Transient private String ia_ea_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient private String sb_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "store_order_id", insertable = false, updatable = false)
	private StoreordCargoReleaseVw154EBean storeVw154EBean;
	
	@Transient private String cargoDesc;
	
	@Transient private String uomDesc;
	
	@Transient private String be_no;
	@Transient private String be_qty;
	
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
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateToString(this.igm_date);
		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDate(igm_date_s);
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
	public String getShipment_release_flg() {
		return shipment_release_flg;
	}
	public void setShipment_release_flg(String shipment_release_flg) {
		this.shipment_release_flg = shipment_release_flg;
	}
	public String getRelease_closer() {
		return release_closer;
	}
	public void setRelease_closer(String release_closer) {
		this.release_closer = release_closer;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getRelease_activity() {
		return release_activity;
	}
	public void setRelease_activity(String release_activity) {
		this.release_activity = release_activity;
	}
	public String getI_e_t_flag() {
		return i_e_t_flag;
	}
	public void setI_e_t_flag(String i_e_t_flag) {
		this.i_e_t_flag = i_e_t_flag;
	}
	
	
	public String getTo_loc() {
		return to_loc;
	}
	public void setTo_loc(String to_loc) {
		this.to_loc = to_loc;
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
	public Date getRelease_date() {
		return release_date;
	}
	public void setRelease_date(Date release_date) {
		this.release_date = release_date;
	}
	public String getRelease_date_s() {
		release_date_s=ModelUtil.dateToString(this.release_date);
		return release_date_s;
	}
	public void setRelease_date_s(String release_date_s) {
		this.release_date_s = release_date_s;
		this.release_date=ModelUtil.stringToDate(release_date_s);
	}
	public Date getIa_ea_date() {
		return ia_ea_date;
	}
	public void setIa_ea_date(Date ia_ea_date) {
		this.ia_ea_date = ia_ea_date;
	}
	public String getIa_ea_date_s() {
		ia_ea_date_s=ModelUtil.dateToString(this.ia_ea_date);
		return ia_ea_date_s;
	}
	public void setIa_ea_date_s(String ia_ea_date_s) {
		this.ia_ea_date_s = ia_ea_date_s;
		this.ia_ea_date=ModelUtil.stringToDate(ia_ea_date_s);
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDate(sb_date_s);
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
	public String getShipmentReleaseFlagDesc() {
		if(this.shipment_release_flg != null)
		{
			if(this.shipment_release_flg.equals("Y"))
				return "Yes";
			else 
				if(this.shipment_release_flg.equals("N"))
					return "No";
					else
						return "...";
		}
		return shipmentReleaseFlagDesc;
	}
	public void setShipmentReleaseFlagDesc(String shipmentReleaseFlagDesc) {
		this.shipmentReleaseFlagDesc = shipmentReleaseFlagDesc;
	}
	public String getCargoDesc() {
		if (this.storeVw154EBean != null)
			{
				return this.storeVw154EBean.getCargo_cd_desc();
			}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}

	public String getUomDesc() {
		if (this.storeVw154EBean != null)
		{
			return this.storeVw154EBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	public StoreordCargoReleaseVw154EBean getStoreVw154EBean() {
		return storeVw154EBean;
	}
	public void setStoreVw154EBean(StoreordCargoReleaseVw154EBean storeVw154EBean) {
		this.storeVw154EBean = storeVw154EBean;
	}
	public String getBe_no() {
		return be_no;
	}
	public void setBe_no(String be_no) {
		this.be_no = be_no;
	}
	public String getBe_qty() {
		return be_qty;
	}
	public void setBe_qty(String be_qty) {
		this.be_qty = be_qty;
	}
	
	
}
