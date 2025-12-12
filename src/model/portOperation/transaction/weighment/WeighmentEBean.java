package model.portOperation.transaction.weighment;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_WEIGHMENT_TR")
public class WeighmentEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String weighment_no; //PK.
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date weighment_date;
	@Transient String weighment_date_s;
	
	private String machine_id;
	@Transient private String machineIdDesc;
	public String getMachineIdDesc() {
		return machineIdDesc;
	}

	public void setMachineIdDesc(String machineIdDesc) {
		this.machineIdDesc = machineIdDesc;
	}

	private String vehicle_no;
	private String empty_vehicle_wt;
	private String loaded_vehicle_wt;
	
	private String do_dc_flag;
	@Transient private String doDcFlagDesc;
	
	private String delivery_order_id;
	private String dock_challan_id;
	
	private String assessment_no;
	
	@Temporal(TemporalType.DATE)
	private Date assess_date;
	@Transient String assess_date_s;
	
	private String permit_no;
	private String gatepass_no;
	private String weighment_clouser;
	private String zone_id;
	private String ia_ea_no;
	@Transient private String ia_ea_date_s;			//New transient field added on 18.03.2013.
	
	private String item_no;
	private String qty_tonnage;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String modified_by;
	
	@Transient private String gatePassHolder;
	@Transient private String applicantName;
	
	@Transient private String cfs_no;			//New transient fields added on 18.03.2013.
	@Transient private String cfs_date_s;		//New transient fields added on 18.03.2013.
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	//@JoinColumn(name = "ia_ea_no", insertable = false, updatable = false)
	@JoinColumns(
			  {
			 	@JoinColumn(name="ia_ea_no",referencedColumnName="ia_ea_no",insertable=false, updatable=false),
			 	@JoinColumn(name="item_no",referencedColumnName="item_no",insertable=false, updatable=false)
			  }
			)
	private IaEaWeighmentVwEBean iaEaView;
	
	@Transient private String assessedWeight;			//New transient fields added on 20.03.2013.
	@Transient private String qtyAlreadyWeighed;		//New transient fields added on 20.03.2013.
	@Transient private String balanceQty;			//New transient fields added on 20.03.2013.	
	
	public String getWeighment_no() {
		return weighment_no;
	}

	public void setWeighment_no(String weighment_no) {
		this.weighment_no = weighment_no;
	}

	public Date getWeighment_date() {
		return weighment_date;
	}

	public void setWeighment_date(Date weighment_date) {
		this.weighment_date = weighment_date;
	}

	public String getWeighment_date_s() {
		weighment_date_s=ModelUtil.dateTimeYYYYToString(this.weighment_date);
		return weighment_date_s;
	}

	public void setWeighment_date_s(String weighment_date_s) {
		this.weighment_date=ModelUtil.stringToDateTimeYYYY(weighment_date_s);
		this.weighment_date_s = weighment_date_s;
	}

	public String getMachine_id() {
		return machine_id;
	}

	public void setMachine_id(String machine_id) {
		this.machine_id = machine_id;
	}

	public String getVehicle_no() {
		return vehicle_no;
	}

	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}

	public String getEmpty_vehicle_wt() {
		return empty_vehicle_wt;
	}

	public void setEmpty_vehicle_wt(String empty_vehicle_wt) {
		this.empty_vehicle_wt = empty_vehicle_wt;
	}

	public String getLoaded_vehicle_wt() {
		return loaded_vehicle_wt;
	}

	public void setLoaded_vehicle_wt(String loaded_vehicle_wt) {
		this.loaded_vehicle_wt = loaded_vehicle_wt;
	}

	public String getDo_dc_flag() {
		return do_dc_flag;
	}

	public void setDo_dc_flag(String do_dc_flag) {
		this.do_dc_flag = do_dc_flag;
	}

	public String getDoDcFlagDesc() {
		if(this.do_dc_flag != null)
		{
			if(this.do_dc_flag.equals("O"))
				return "Delivery Order";
			else 
				if(this.do_dc_flag.equals("C"))
					return "Dock Challan";
				else
					return "...";
		}
		return doDcFlagDesc;
	}

	public void setDoDcFlagDesc(String doDcFlagDesc) {
		this.doDcFlagDesc = doDcFlagDesc;
	}

	public String getDelivery_order_id() {
		return delivery_order_id;
	}

	public void setDelivery_order_id(String delivery_order_id) {
		this.delivery_order_id = delivery_order_id;
	}

	public String getDock_challan_id() {
		return dock_challan_id;
	}

	public void setDock_challan_id(String dock_challan_id) {
		this.dock_challan_id = dock_challan_id;
	}

	public String getAssessment_no() {
		return assessment_no;
	}

	public void setAssessment_no(String assessment_no) {
		this.assessment_no = assessment_no;
	}

	public Date getAssess_date() {
		return assess_date;
	}

	public void setAssess_date(Date assess_date) {
		this.assess_date = assess_date;
	}

	public String getAssess_date_s() {
		assess_date_s=ModelUtil.dateToString(this.assess_date);
		return assess_date_s;
	}

	public void setAssess_date_s(String assess_date_s) {
		this.assess_date_s = assess_date_s;
		this.assess_date=ModelUtil.stringToDate(assess_date_s);
	}

	public String getPermit_no() {
		return permit_no;
	}

	public void setPermit_no(String permit_no) {
		this.permit_no = permit_no;
	}

	public String getGatepass_no() {
		return gatepass_no;
	}

	public void setGatepass_no(String gatepass_no) {
		this.gatepass_no = gatepass_no;
	}

	public String getWeighment_clouser() {
		return weighment_clouser;
	}

	public void setWeighment_clouser(String weighment_clouser) {
		this.weighment_clouser = weighment_clouser;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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

	public String getGatePassHolder() {
		return gatePassHolder;
	}

	public void setGatePassHolder(String gatePassHolder) {
		this.gatePassHolder = gatePassHolder;
	}

	public String getApplicantName() {
		return applicantName;
	}

	public void setApplicantName(String applicantName) {
		this.applicantName = applicantName;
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

	public String getQty_tonnage() {
		return qty_tonnage;
	}

	public void setQty_tonnage(String qty_tonnage) {
		this.qty_tonnage = qty_tonnage;
	}

	public String getIa_ea_date_s() {
		return ia_ea_date_s;
	}

	public void setIa_ea_date_s(String ia_ea_date_s) {
		this.ia_ea_date_s = ia_ea_date_s;
	}

	public String getCfs_no() {
		if (this.iaEaView != null)
		{
			return this.iaEaView.getRef_cfs_no();
		}
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public String getCfs_date_s() {
		if (this.iaEaView != null)
		{
			return this.iaEaView.getRef_assessment_date_s();
		}
		return cfs_date_s;
	}

	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date_s = cfs_date_s;
	}

	public IaEaWeighmentVwEBean getIaEaView() {
		return iaEaView;
	}

	public void setIaEaView(IaEaWeighmentVwEBean iaEaView) {
		this.iaEaView = iaEaView;
	}
	public String getAssessedWeight() {
		if (this.iaEaView != null)
		{
			return this.iaEaView.getAssessed_weight();
		}
		return assessedWeight;
	}
	public void setAssessedWeight(String assessedWeight) {
		this.assessedWeight = assessedWeight;
	}
	
	public String getQtyAlreadyWeighed() {
		if (this.iaEaView != null)
		{
			return this.iaEaView.getQty_already_weighed();
		}
		return qtyAlreadyWeighed;
	}
	public void setQtyAlreadyWeighed(String qtyAlreadyWeighed) {
		this.qtyAlreadyWeighed = qtyAlreadyWeighed;
	}
	
	public String getBalanceQty() {
		if (this.iaEaView != null)
		{
			return this.iaEaView.getBalance_qty();
		}
		return balanceQty;
	}
	public void setBalanceQty(String balanceQty) {
		this.balanceQty = balanceQty;
	}

}
