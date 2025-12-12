package model.portOperation.transaction.trafficIncentiveGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.chlp.master.shift.CHLPShiftEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
@Entity
//@IdClass(TrafficIncentiveGenerationPK.class)
@Table(name="CHLP_T_TRAFFIC_INCENTIVE_ST")
public class TrafficIncentiveGenerationStEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String transaction_id; 
	private String emp_no;
	
	@Temporal(TemporalType.DATE)
	private Date transaction_date;
	@Transient private String transaction_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date process_date;
	@Transient private String process_date_s;
	
	
	private String shift;
	@Transient private String shift_desc;
	
	private String location;
	@Transient private String location_desc;
	
	private String designation;
	@Transient private String designation_desc;
	
	private String cargo_cd;
	@Transient private String cargo_desc;
	
	private String qty;
	
	private String operation_type;
	@Transient private String operation_type_desc;
	
	private String avg_total_basic;
	private String da_pct; 
	private String da;
	private String total_pay_plus_da;
	private String avg_pay_plus_da;
	private String process_wage;
	private String incentive_amount;
	private String remarks;
	
	@Transient private String month;
	@Transient private String year;
	
	@Transient private String fromDate;
	@Transient private String toDate;
	
	@Transient private String slab1;
	@Transient private String slab2;
	@Transient private String slab3;
	@Transient private String datum;
	
	private String total_amount;
	private String gang_no;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "shift", referencedColumnName = "shift_id",insertable=false, updatable=false)
    @ManyToOne
	private CHLPShiftEBean shiftBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "location", referencedColumnName = "location_cd",insertable=false, updatable=false)
    @ManyToOne
	private LocationEBean locationBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "designation", referencedColumnName = "designation_id",insertable=false, updatable=false)
    @ManyToOne
	private CHLPDesignationEBean desigBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "cargo_cd", referencedColumnName = "cargo_cd",insertable=false, updatable=false)
    @ManyToOne
	private CargoEBean cargoBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "operation_type", referencedColumnName = "mode_of_operation_id",insertable=false, updatable=false)
    @ManyToOne
	private CHLPModeOfOperationEBean operationBean;
	
	public String getTransaction_id() {
		return transaction_id;
	}
	public void setTransaction_id(String transaction_id) {
		this.transaction_id = transaction_id;
	}
	public String getEmp_no() {
		return emp_no;
	}
	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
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
	public String getOperation_type() {
		return operation_type;
	}
	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}
	public String getAvg_total_basic() {
		return avg_total_basic;
	}
	public void setAvg_total_basic(String avg_total_basic) {
		this.avg_total_basic = avg_total_basic;
	}
	public String getDa_pct() {
		return da_pct;
	}
	public void setDa_pct(String da_pct) {
		this.da_pct = da_pct;
	}
	public String getDa() {
		return da;
	}
	public void setDa(String da) {
		this.da = da;
	}
	public String getTotal_pay_plus_da() {
		return total_pay_plus_da;
	}
	public void setTotal_pay_plus_da(String total_pay_plus_da) {
		this.total_pay_plus_da = total_pay_plus_da;
	}
	public String getAvg_pay_plus_da() {
		return avg_pay_plus_da;
	}
	public void setAvg_pay_plus_da(String avg_pay_plus_da) {
		this.avg_pay_plus_da = avg_pay_plus_da;
	}
	public String getProcess_wage() {
		return process_wage;
	}
	public void setProcess_wage(String process_wage) {
		this.process_wage = process_wage;
	}
	public String getIncentive_amount() {
		return incentive_amount;
	}
	public void setIncentive_amount(String incentive_amount) {
		this.incentive_amount = incentive_amount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	public String getTransaction_date_s() {
		transaction_date_s=ModelUtil.dateYYYYToString(this.transaction_date);
		return transaction_date_s;
	}
	public void setTransaction_date_s(String transaction_date_s) {
		this.transaction_date_s = transaction_date_s;
		this.transaction_date=ModelUtil.stringToDateYYYY(transaction_date_s);
	}
	public String getProcess_date_s() {
		process_date_s=ModelUtil.dateYYYYToString(this.process_date);
		return process_date_s;
	}
	public void setProcess_date_s(String process_date_s) {
		this.process_date_s = process_date_s;
		this.process_date=ModelUtil.stringToDateYYYY(process_date_s);
	}
	public Date getTransaction_date() {
		return transaction_date;
	}
	public void setTransaction_date(Date transaction_date) {
		this.transaction_date = transaction_date;
	}
	public Date getProcess_date() {
		return process_date;
	}
	public void setProcess_date(Date process_date) {
		this.process_date = process_date;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getShift_desc() {
		if(this.shiftBean != null)
			return this.shiftBean.getShift_name();
		return shift_desc;
	}
	public void setShift_desc(String shift_desc) {
		this.shift_desc = shift_desc;
	}
	public String getLocation_desc() {
		if(this.locationBean != null)
			return this.locationBean.getLocation_name();
		return location_desc;
	}
	public void setLocation_desc(String location_desc) {
		this.location_desc = location_desc;
	}
	public String getDesignation_desc() {
		if(this.desigBean != null)
			return this.desigBean.getDesignation_name();
		return designation_desc;
	}
	public void setDesignation_desc(String designation_desc) {
		this.designation_desc = designation_desc;
	}
	public String getCargo_desc() {
		if(this.cargoBean != null)
			return this.cargoBean.getCargo_cd_desc();
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getOperation_type_desc() {
		if(this.operation_type != null)
		{	
			if(this.operation_type.equals("S"))
				return "SLING";
			if(this.operation_type.equals("G"))
				return "GRAB";
			if(this.operation_type.equals("B"))
				return "BULK";
		}
		return operation_type_desc;
	}
	public void setOperation_type_desc(String operation_type_desc) {
		this.operation_type_desc = operation_type_desc;
	}
	public CHLPShiftEBean getShiftBean() {
		return shiftBean;
	}
	public void setShiftBean(CHLPShiftEBean shiftBean) {
		this.shiftBean = shiftBean;
	}
	public LocationEBean getLocationBean() {
		return locationBean;
	}
	public void setLocationBean(LocationEBean locationBean) {
		this.locationBean = locationBean;
	}
	public CHLPDesignationEBean getDesigBean() {
		return desigBean;
	}
	public void setDesigBean(CHLPDesignationEBean desigBean) {
		this.desigBean = desigBean;
	}
	public CargoEBean getCargoBean() {
		return cargoBean;
	}
	public void setCargoBean(CargoEBean cargoBean) {
		this.cargoBean = cargoBean;
	}
	public CHLPModeOfOperationEBean getOperationBean() {
		return operationBean;
	}
	public void setOperationBean(CHLPModeOfOperationEBean operationBean) {
		this.operationBean = operationBean;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getSlab1() {
		return slab1;
	}
	public void setSlab1(String slab1) {
		this.slab1 = slab1;
	}
	public String getSlab2() {
		return slab2;
	}
	public void setSlab2(String slab2) {
		this.slab2 = slab2;
	}
	public String getSlab3() {
		return slab3;
	}
	public void setSlab3(String slab3) {
		this.slab3 = slab3;
	}
	public String getDatum() {
		return datum;
	}
	public void setDatum(String datum) {
		this.datum = datum;
	}
	public String getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(String total_amount) {
		this.total_amount = total_amount;
	}
	public String getGang_no() {
		return gang_no;
	}
	public void setGang_no(String gang_no) {
		this.gang_no = gang_no;
	}
}
