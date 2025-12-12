/*********************************************************************
*
* File Name:				AllotmentOrderGenerationEBean.java
* Date of Creation:		    04-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.transaction.allotmentOrderGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(AllotmentOrderGenerationPK.class)
@Table(name="PO_TD_RENT_REQ_TR")
public class AllotmentOrderGenerationEBean implements IAuditEBean, Serializable { 
	private static final long serialVersionUID = 1L;

	@Id	private String allot_order_dtl_no;//PK
	
	private String position_id;//LOV 103
	
	@Id	private String rent_req_document_no;//PK
	@Id private String rent_req_amend_no;//PK
	
	private String total_area;
	private String uom;//LOV 104
	
	@Temporal(TemporalType.DATE) private Date start_date;//Date
	@Transient private String start_date_s;
	
	@Temporal(TemporalType.DATE) private Date end_date;//Date
	@Transient private String end_date_s;
	
	private Date created_on;
	private String created_by;
	private Date modified_on;
	private String modified_by;
	@Transient private String rate_uom;
	/* *************************************************************************
	 * Mapping For RentRequisitionEBean with Composite PK Starts Here
	 * *************************************************************************/
		@ManyToOne
		@JoinColumns({
			@JoinColumn(name="rent_req_document_no", referencedColumnName="rent_req_document_no", insertable=false, updatable=false),
			@JoinColumn(name="rent_req_amend_no", referencedColumnName="rent_req_amend_no", insertable=false, updatable=false)
				})
		private RentRequisitionEBean rentRequisition;
		
		public RentRequisitionEBean getRentRequisition() {
			return rentRequisition;
		}
		public void setRentRequisition(RentRequisitionEBean rentRequisition) {
			this.rentRequisition = rentRequisition;
		}
		
	/* *************************************************************************
	 * Mapping For RentRequisitionEBean with Composite PK Starts Here
	 * *************************************************************************/
		
	//Getter Setters Start
	public String getAllot_order_dtl_no() {
		return allot_order_dtl_no;
	}
	public void setAllot_order_dtl_no(String allot_order_dtl_no) {
		this.allot_order_dtl_no = allot_order_dtl_no;
	}
	public String getPosition_id() {
		return position_id;
	}
	public void setPosition_id(String position_id) {
		this.position_id = position_id;
	}
	public String getRent_req_document_no() {
		return rent_req_document_no;
	}
	public void setRent_req_document_no(String rent_req_document_no) {
		this.rent_req_document_no = rent_req_document_no;
	}
	public String getRent_req_amend_no() {
		return rent_req_amend_no;
	}
	public void setRent_req_amend_no(String rent_req_amend_no) {
		this.rent_req_amend_no = rent_req_amend_no;
	}
	public String getTotal_area() {
		return total_area;
	}
	public void setTotal_area(String total_area) {
		this.total_area = total_area;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public Date getStart_date() {
		return start_date;
	}
	public void setStart_date(Date start_date) {
		this.start_date = start_date;
	}
	public String getStart_date_s() {
		return ModelUtil.dateYYYYToString(this.start_date);
	}
	public void setStart_date_s(String start_date_s) {
		this.start_date_s = start_date_s;
		this.start_date = ModelUtil.stringToDateYYYY(start_date_s);
	}
	public Date getEnd_date() {
		return end_date;
	}
	public void setEnd_date(Date end_date) {
		this.end_date = end_date;
	}
	public String getEnd_date_s() {
		return ModelUtil.dateYYYYToString(this.end_date);
	}
	public void setEnd_date_s(String end_date_s) {
		this.end_date_s = end_date_s;
		this.end_date = ModelUtil.stringToDateYYYY(end_date_s);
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
	//Getter Setters End
	
	//Look Up Mapping Starts
	
	//For Position Id Lookup (starts)
		@Transient private String warehouse_desc;
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "position_id", insertable = false, updatable = false)
		private StorePositionVwEBean storePositionVwEBean;
	//For Position Id Lookup (ends)
	
	//For UOM Lookup (starts)
		@Transient private String uom_desc;
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "uom", insertable = false, updatable = false)
		private VSUOMVwEBean vsUOMVwEBean;
	//For UOM Lookup (ends)	
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "position_id", insertable = false, updatable = false)
		private GroundAllotmentViewEBean ground;
		
	//Look Up Mapping Ends	
		
		//Look Up Getter Setters Start
		public String getWarehouse_desc() {
			if(this.storePositionVwEBean!=null){		
				return this.storePositionVwEBean.getWarehouse_desc();
			}
			return warehouse_desc;
		}
		public void setWarehouse_desc(String warehouse_desc) {
			this.warehouse_desc = warehouse_desc;
		}
		
		public StorePositionVwEBean getStorePositionVwEBean() {
			return storePositionVwEBean;
		}
		
		public void setStorePositionVwEBean(StorePositionVwEBean storePositionVwEBean) {
			this.storePositionVwEBean = storePositionVwEBean;
		}
		
		public String getUom_desc() {
			if(this.vsUOMVwEBean!=null){		
				return this.vsUOMVwEBean.getUom_desc();
			}
			return uom_desc;
		}
		public void setUom_desc(String uom_desc) {
			this.uom_desc = uom_desc;
		}
		public VSUOMVwEBean getVsUOMVwEBean() {
			return vsUOMVwEBean;
		}
		public void setVsUOMVwEBean(VSUOMVwEBean vsUOMVwEBean) {
			this.vsUOMVwEBean = vsUOMVwEBean;
		}
		public String getRate_uom() {
			if(this.ground != null)
				return this.ground.getRate_uom();
			return rate_uom;
		}
		public void setRate_uom(String rate_uom) {
			this.rate_uom = rate_uom;
		}
		public GroundAllotmentViewEBean getGround() {
			return ground;
		}
		public void setGround(GroundAllotmentViewEBean ground) {
			this.ground = ground;
		}
		
		//Look Up Getter Setters End
	
		
}
