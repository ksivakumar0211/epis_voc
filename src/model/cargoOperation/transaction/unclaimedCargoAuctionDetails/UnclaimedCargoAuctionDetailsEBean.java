package model.cargoOperation.transaction.unclaimedCargoAuctionDetails;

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

import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_AUCTION_CR")
 
public class UnclaimedCargoAuctionDetailsEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id private String unclaim_no; // PK
	
	@Temporal(TemporalType.DATE)
	private Date unclaim_date;
	@Transient
	private String unclaim_date_s;
	private String allotment_no;
	@Temporal(TemporalType.DATE)
	private Date allotment_date;
	@Transient
	private String allotment_date_s;
	private String cargo_code;      
	private String tender_notice_no;
	private Date auction_date;
	@Transient
	private String auction_date_s;
	private String delivered_to;    
	private Date vacated_date;
	@Transient
	private String vacated_date_s;
	private String auc_reference;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unclaim_no", insertable = false, updatable = false)
	private AuctionUnclaimVwEBean auctionUnclaimVwEBean;
	
	@Transient
	private String cargoDesc;
	
	public String getUnclaim_no() {
		return unclaim_no;
	}
	public void setUnclaim_no(String unclaim_no) {
		this.unclaim_no = unclaim_no;
	}
	public Date getUnclaim_date() {
		return unclaim_date;
	}
	public void setUnclaim_date(Date unclaim_date) {
		this.unclaim_date = unclaim_date;
	}
	public String getUnclaim_date_s() {
		unclaim_date_s=ModelUtil.dateYYYYToString(this.unclaim_date);
		return unclaim_date_s;
	}
	public void setUnclaim_date_s(String unclaim_date_s) {
		this.unclaim_date_s = unclaim_date_s;
		this.unclaim_date=ModelUtil.stringToDateYYYY(this.unclaim_date_s);
	}
	public String getAllotment_no() {
		return allotment_no;
	}
	public void setAllotment_no(String allotment_no) {
		this.allotment_no = allotment_no;
	}
	public Date getAllotment_date() {
		return allotment_date;
	}
	public void setAllotment_date(Date allotment_date) {
		this.allotment_date = allotment_date;
	}
	public String getAllotment_date_s() {
		allotment_date_s=ModelUtil.dateYYYYToString(this.allotment_date);
		return allotment_date_s;
	}
	public void setAllotment_date_s(String allotment_date_s) {
		this.allotment_date_s = allotment_date_s;
		this.allotment_date=ModelUtil.stringToDateYYYY(this.allotment_date_s);
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getTender_notice_no() {
		return tender_notice_no;
	}
	public void setTender_notice_no(String tender_notice_no) {
		this.tender_notice_no = tender_notice_no;
	}
	public Date getAuction_date() {
		return auction_date;
	}
	public void setAuction_date(Date auction_date) {
		this.auction_date = auction_date;
	}
	public String getAuction_date_s() {
		auction_date_s=ModelUtil.dateYYYYToString(this.auction_date);
		return auction_date_s;
	}
	public void setAuction_date_s(String auction_date_s) {
		this.auction_date_s = auction_date_s;
		this.auction_date=ModelUtil.stringToDateYYYY(this.auction_date_s);
	}
	public String getDelivered_to() {
		return delivered_to;
	}
	public void setDelivered_to(String delivered_to) {
		this.delivered_to = delivered_to;
	}
	public Date getVacated_date() {
		return vacated_date;
	}
	public void setVacated_date(Date vacated_date) {
		this.vacated_date = vacated_date;
	}
	public String getVacated_date_s() {
		vacated_date_s=ModelUtil.dateTimeYYYYToString(this.vacated_date);
		return vacated_date_s;
	}
	public void setVacated_date_s(String vacated_date_s) {
		this.vacated_date_s = vacated_date_s;
		this.vacated_date=ModelUtil.stringToDateTimeYYYY(this.vacated_date_s);
	}
	public String getAuc_reference() {
		return auc_reference;
	}
	public void setAuc_reference(String auc_reference) {
		this.auc_reference = auc_reference;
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
	public AuctionUnclaimVwEBean getAuctionUnclaimVwEBean() {
		return auctionUnclaimVwEBean;
	}
	public void setAuctionUnclaimVwEBean(AuctionUnclaimVwEBean auctionUnclaimVwEBean) {
		this.auctionUnclaimVwEBean = auctionUnclaimVwEBean;
	}
	public String getCargoDesc() {
		if(this.auctionUnclaimVwEBean != null)
			return this.auctionUnclaimVwEBean.getCargo_desc();
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
}
