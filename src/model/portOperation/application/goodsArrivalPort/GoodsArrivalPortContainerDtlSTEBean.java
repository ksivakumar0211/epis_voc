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
@IdClass(GoodsArrivalPortContainerDtlPK.class)
@Table(name="PO_TD_POCHE06_GD_ARIV_C_PCS_ST")
public class GoodsArrivalPortContainerDtlSTEBean implements IAuditEBean,Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String poche06_good_cont_no,poche06_document_number,poche06_amendment_number;
	private String message_type;
	private String site_id;
	private String sb_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_date;
	private String container_no;
	private String container_seal_no;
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
	private GoodsArrivalPortSTEBean goodsArrivalPortEBean;
	
	@Transient
	private String sb_date_s;
	
	public String getSb_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.sb_date);
		
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date=ModelUtil.stringToDateTimeYYYY(sb_date_s);
		
	}
	public GoodsArrivalPortSTEBean getGoodsArrivalPortEBean() {
		return goodsArrivalPortEBean;
	}
	public void setGoodsArrivalPortEBean(GoodsArrivalPortSTEBean goodsArrivalPortEBean) {
		this.goodsArrivalPortEBean = goodsArrivalPortEBean;
	}
	public String getPoche06_good_cont_no() {
		return poche06_good_cont_no;
	}
	public void setPoche06_good_cont_no(String poche06_good_cont_no) {
		this.poche06_good_cont_no = poche06_good_cont_no;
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
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getContainer_seal_no() {
		return container_seal_no;
	}
	public void setContainer_seal_no(String container_seal_no) {
		this.container_seal_no = container_seal_no;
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
