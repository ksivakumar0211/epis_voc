package model.portOperation.transaction.loadListGeneration;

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

import model.portOperation.transaction.cargoAdmission.UomVw130EBean;
import model.portOperation.transaction.rentRequisition.VSMCargoMst1VwEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_LOAD_LIST")
public class LoadListGenerationEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String load_list_id; // PK
	
	private String vcn;
	private String cargo_source_flag;
	private String logsheet_id;
	private String srl_no;
	private String ia_ea_no;
	private String item_no;
	private String store_order_id;
	private String loc_id;
	private String sb_no;
	
	@Temporal(TemporalType.DATE)
	private Date sb_dt;
	// NON - DB Field
	@Transient
	String sb_dt_s;
	
	private String cargo_cd;
	private String qty;
	private String uom;
	private String pack_type;
	private String status_flag;
	private String activity_flag;
	private String closure_flag;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;

	@Transient
	private String cargoDesc,uomDesc,locationName;
		
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom", insertable = false, updatable = false)
	private UomVw130EBean uomVw130EBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private VSMCargoMst1VwEBean vsmCargoMst1VwEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns(		
			{
				@JoinColumn(name = "ia_ea_no", referencedColumnName = "ia_ea_no", insertable = false, updatable = false),
				@JoinColumn(name = "item_no", referencedColumnName = "item_no", insertable = false, updatable = false)
			}
		)
	private LoadListGenerationIAEAViewEBean loadListGenerationIAEAViewEBean;
	
	public String getLoad_list_id() {
		return load_list_id;
	}

	public void setLoad_list_id(String load_list_id) {
		this.load_list_id = load_list_id;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getCargo_source_flag() {
		return cargo_source_flag;
	}

	public void setCargo_source_flag(String cargo_source_flag) {
		this.cargo_source_flag = cargo_source_flag;
	}

	public String getLogsheet_id() {
		return logsheet_id;
	}

	public void setLogsheet_id(String logsheet_id) {
		this.logsheet_id = logsheet_id;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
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

	public String getStore_order_id() {
		return store_order_id;
	}

	public void setStore_order_id(String store_order_id) {
		this.store_order_id = store_order_id;
	}

	public String getLoc_id() {
		return loc_id;
	}

	public void setLoc_id(String loc_id) {
		this.loc_id = loc_id;
	}

	public String getSb_no() {
		return sb_no;
	}

	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}

	public Date getSb_dt() {
		return sb_dt;
	}

	public void setSb_dt(Date sb_dt) {
		this.sb_dt = sb_dt;
	}

	public String getSb_dt_s() {
		return ModelUtil.dateYYYYToString(this.sb_dt);
//		return sb_dt_s;
	}

	public void setSb_dt_s(String sb_dt_s) {
		this.sb_dt = ModelUtil.stringToDateYYYY(sb_dt_s);
		this.sb_dt_s = sb_dt_s;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getPack_type() {
		return pack_type;
	}

	public void setPack_type(String pack_type) {
		this.pack_type = pack_type;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getActivity_flag() {
		return activity_flag;
	}

	public void setActivity_flag(String activity_flag) {
		this.activity_flag = activity_flag;
	}

	public String getClosure_flag() {
		return closure_flag;
	}

	public void setClosure_flag(String closure_flag) {
		this.closure_flag = closure_flag;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getCargoDesc() {
		if(this.vsmCargoMst1VwEBean != null)
		{
			return this.vsmCargoMst1VwEBean.getCargo_cd_desc();
		}
		return cargoDesc;
	}

	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}

	public String getUomDesc() {
		if(this.uomVw130EBean != null)
		{
			return this.uomVw130EBean.getUom_desc();
		}
		return uomDesc;
	}

	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}

	public String getLocationName() {
		if(this.loadListGenerationIAEAViewEBean != null)
		{
			return this.loadListGenerationIAEAViewEBean.getLoc_name();
		}
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public UomVw130EBean getUomVw130EBean() {
		return uomVw130EBean;
	}

	public void setUomVw130EBean(UomVw130EBean uomVw130EBean) {
		this.uomVw130EBean = uomVw130EBean;
	}

	public VSMCargoMst1VwEBean getVsmCargoMst1VwEBean() {
		return vsmCargoMst1VwEBean;
	}

	public void setVsmCargoMst1VwEBean(VSMCargoMst1VwEBean vsmCargoMst1VwEBean) {
		this.vsmCargoMst1VwEBean = vsmCargoMst1VwEBean;
	}

	public LoadListGenerationIAEAViewEBean getLoadListGenerationIAEAViewEBean() {
		return loadListGenerationIAEAViewEBean;
	}

	public void setLoadListGenerationIAEAViewEBean(
			LoadListGenerationIAEAViewEBean loadListGenerationIAEAViewEBean) {
		this.loadListGenerationIAEAViewEBean = loadListGenerationIAEAViewEBean;
	}
}
