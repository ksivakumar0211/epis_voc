package model.portOperation.application.goodsArrivalPort;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


import model.util.IAuditEBean;
import model.util.ModelUtil;
@Entity
@IdClass(GoodsArrivalPortCargoDtlSTPK.class)
@Table(name="PO_TD_POCHE06_GD_ARIV_R_PCS_ST ")
public class GoodsArrivalPortCargoDtlSTEBean implements IAuditEBean,Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String poche06_good_reg_no,poche06_document_number,poche06_amendment_number;
	private String message_type;
	private String site_id;
	private String sb_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_date;
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_recpt_good;
	private String nature_of_cargo;
	private String no_of_pack;
	private String gross_wt;
	private String unit_of_wt;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumns(
				  {
				 
				 	@JoinColumn(name="poche06_document_number", referencedColumnName="poche06_document_number", insertable=false, updatable=false),
				 	@JoinColumn(name="poche06_amendment_number", referencedColumnName="poche06_amendment_number", insertable=false, updatable=false)
				  }
				)
	private GoodsArrivalPortEBean goodsArrivalPortEBean;
	
	@Transient
	private String sb_date_s,date_of_recpt_good_s;
	
	public String getSb_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.sb_date);
		
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date=ModelUtil.stringToDateTimeYYYY(sb_date_s);
		
	}
	public String getDate_of_recpt_good_s() {
		return ModelUtil.dateTimeYYYYToString(this.date_of_recpt_good);
		
	}
	public void setDate_of_recpt_good_s(String date_of_recpt_good_s) {
		this.date_of_recpt_good=ModelUtil.stringToDateTimeYYYY(date_of_recpt_good_s);
	
	}
	public GoodsArrivalPortEBean getGoodsArrivalPortEBean() {
		return goodsArrivalPortEBean;
	}
	public void setGoodsArrivalPortEBean(GoodsArrivalPortEBean goodsArrivalPortEBean) {
		this.goodsArrivalPortEBean = goodsArrivalPortEBean;
	}
	public String getPoche06_good_reg_no() {
		return poche06_good_reg_no;
	}
	public void setPoche06_good_reg_no(String poche06_good_reg_no) {
		this.poche06_good_reg_no = poche06_good_reg_no;
	}
	public String getPoche06_document_number() {
		return poche06_document_number;
	}
	public void setPoche06_document_number(String poche06_document_number) {
		this.poche06_document_number = poche06_document_number;
	}
	public String getPoche06_amendment_number() {
		return poche06_amendment_number;
	}
	public void setPoche06_amendment_number(String poche06_amendment_number) {
		this.poche06_amendment_number = poche06_amendment_number;
	}
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}
	public String getSite_id() {
		return site_id;
	}
	public void setSite_id(String site_id) {
		this.site_id = site_id;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public Date getDate_of_recpt_good() {
		return date_of_recpt_good;
	}
	public void setDate_of_recpt_good(Date date_of_recpt_good) {
		this.date_of_recpt_good = date_of_recpt_good;
	}
	public String getNature_of_cargo() {
		return nature_of_cargo;
	}
	public void setNature_of_cargo(String nature_of_cargo) {
		this.nature_of_cargo = nature_of_cargo;
	}
	public String getNo_of_pack() {
		return no_of_pack;
	}
	public void setNo_of_pack(String no_of_pack) {
		this.no_of_pack = no_of_pack;
	}
	public String getGross_wt() {
		return gross_wt;
	}
	public void setGross_wt(String gross_wt) {
		this.gross_wt = gross_wt;
	}
	public String getUnit_of_wt() {
		return unit_of_wt;
	}
	public void setUnit_of_wt(String unit_of_wt) {
		this.unit_of_wt = unit_of_wt;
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


}
