package model.portOperation.transaction.allotmentOrderGeneration;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;

@Entity
@Table(name="PO_M_GROUND_ALLOT_VW")
public class GroundAllotmentViewEBean  implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id 
	private String position_id;
	
	private String warehouse_id;
	private String warehouse_desc;
	private String ground_category;
	private String warehouse_type;
	private String warehouse_type_desc;
	private String total_area;
	private String rate;
	private String advance_amt_rate;//Added By Soumita on 01.04.2013//
	private String w_val;
	private String m_val;
	private String rate_uom;
	
	private String unit_length;
	private String unit_width;
	private String max_bay;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "position_id")
	@Transient private RentRequisitionEBean rentRequisitionEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "position_id")
	@Transient private AllotmentOrderGenerationEBean allot;
	
	public String getWarehouse_id() {
		return warehouse_id;
	}
	public void setWarehouse_id(String warehouse_id) {
		this.warehouse_id = warehouse_id;
	}
	public String getWarehouse_desc() {
		return warehouse_desc;
	}
	public void setWarehouse_desc(String warehouse_desc) {
		this.warehouse_desc = warehouse_desc;
	}
	public String getGround_category() {
		return ground_category;
	}
	public void setGround_category(String ground_category) {
		this.ground_category = ground_category;
	}
	public String getWarehouse_type() {
		return warehouse_type;
	}
	public void setWarehouse_type(String warehouse_type) {
		this.warehouse_type = warehouse_type;
	}
	public String getWarehouse_type_desc() {
		return warehouse_type_desc;
	}
	public void setWarehouse_type_desc(String warehouse_type_desc) {
		this.warehouse_type_desc = warehouse_type_desc;
	}
	public String getTotal_area() {
		return total_area;
	}
	public void setTotal_area(String total_area) {
		this.total_area = total_area;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public String getPosition_id() {
		return position_id;
	}
	public void setPosition_id(String position_id) {
		this.position_id = position_id;
	}
	public String getW_val() {
		return w_val;
	}
	public void setW_val(String w_val) {
		this.w_val = w_val;
	}
	public String getM_val() {
		return m_val;
	}
	public void setM_val(String m_val) {
		this.m_val = m_val;
	}
	public String getAdvance_amt_rate() {
		return advance_amt_rate;
	}
	public void setAdvance_amt_rate(String advance_amt_rate) {
		this.advance_amt_rate = advance_amt_rate;
	}
	public RentRequisitionEBean getRentRequisitionEBean() {
		return rentRequisitionEBean;
	}
	public void setRentRequisitionEBean(RentRequisitionEBean rentRequisitionEBean) {
		this.rentRequisitionEBean = rentRequisitionEBean;
	}
	public String getRate_uom() {
		return rate_uom;
	}
	public void setRate_uom(String rate_uom) {
		this.rate_uom = rate_uom;
	}
	public AllotmentOrderGenerationEBean getAllot() {
		return allot;
	}
	public void setAllot(AllotmentOrderGenerationEBean allot) {
		this.allot = allot;
	}
	public String getUnit_length() {
		return unit_length;
	}
	public void setUnit_length(String unit_length) {
		this.unit_length = unit_length;
	}
	public String getUnit_width() {
		return unit_width;
	}
	public void setUnit_width(String unit_width) {
		this.unit_width = unit_width;
	}
	public String getMax_bay() {
		return max_bay;
	}
	public void setMax_bay(String max_bay) {
		this.max_bay = max_bay;
	}
	
	
	
}

