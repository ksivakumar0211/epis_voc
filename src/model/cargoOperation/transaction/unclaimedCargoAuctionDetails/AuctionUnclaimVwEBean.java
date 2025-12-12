package model.cargoOperation.transaction.unclaimedCargoAuctionDetails;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="PO_AUCTION_UNCLAIM_VW")
public class AuctionUnclaimVwEBean implements Serializable{
	private static final long serialVersionUID = 1L;
	@Id private String unclaim_no;
	private Date unclaim_date;
	@Transient
	private String unclaim_date_s;
	private String allotment_no;
	private Date allotment_date;
	@Transient
	private String allotment_date_s;
	private String cargo_cd;
	private String cargo_desc;
	public String getUnclaim_no() {
		return unclaim_no;
	}
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "unclaim_no")
	@Transient private UnclaimedCargoAuctionDetailsEBean unclaimedCargoAuction;
	
	public void setUnclaim_no(String unclaim_no) {
		this.unclaim_no = unclaim_no;
	}
	public Date getUnclaim_date() {
		return unclaim_date;
	}
	public void setUnclaim_date(Date unclaim_date) {
		this.unclaim_date = unclaim_date;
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
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getUnclaim_date_s() {
		unclaim_date_s=ModelUtil.dateYYYYToString(this.unclaim_date);
		return unclaim_date_s;
	}
	public void setUnclaim_date_s(String unclaim_date_s) {
		this.unclaim_date_s = unclaim_date_s;
		this.unclaim_date=ModelUtil.stringToDateYYYY(this.unclaim_date_s);
	}
	public String getAllotment_date_s() {
		allotment_date_s=ModelUtil.dateYYYYToString(this.allotment_date);
		return allotment_date_s;
	}
	public void setAllotment_date_s(String allotment_date_s) {
		this.allotment_date_s = allotment_date_s;
		this.allotment_date=ModelUtil.stringToDateYYYY(this.allotment_date_s);
	}
	public UnclaimedCargoAuctionDetailsEBean getUnclaimedCargoAuction() {
		return unclaimedCargoAuction;
	}
	public void setUnclaimedCargoAuction(
			UnclaimedCargoAuctionDetailsEBean unclaimedCargoAuction) {
		this.unclaimedCargoAuction = unclaimedCargoAuction;
	}
	
	
}
