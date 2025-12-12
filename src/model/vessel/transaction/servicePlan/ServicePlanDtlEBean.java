package model.vessel.transaction.servicePlan;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;



import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.rate.RateEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.uom.UOMEBean;


@Entity
@IdClass(ServicePlanDtlPK.class)
@Table(name = "VS_TD_SERVICE_PLAN")
public class ServicePlanDtlEBean implements Serializable,IAuditEBean {
    private static final long serialVersionUID = 1L;
   
    @Id
    private String calinv_vcn;
    @Id
    private String serv_req_id;
    @Id
    private String serv_req_amendment_no;
  
    @Temporal(TemporalType.TIMESTAMP)
    private Date serv_req_date;
    @Transient
    private String  serv_req_date_s;
  
    private String party_cd;
  
    private String reqvac_document_number;

    private String reqvac_amendment_number;
 
    private String service_cd;
    @Transient 
    private String service_desc;
    @Transient 
    private String service_type_cd;
    @Transient 
    private String service_type;
 
   
    private String status_foreign_coastal;
   
    private String ref_serv_req_id;
    
    private String total_qty;
  
    private String uom_cd;
    @Transient
    private String	uom_desc;
  
    private String status_flag;
   
    private String bill_asst_no;
   
    @Temporal(TemporalType.TIMESTAMP)
    private Date bill_asst_dt;
    @Transient
    private String bill_asst_dt_s;
   
    private String del_flag;
 
    private String rate_cd;
    @Transient
    private String rate_details;
  
   
    private String no_of_tug_barge;
 
    private String port_conv_flag;
   
    private String loc_cat_cd1;
    @Transient
    private String location_cat_desc1;
    @Transient
    private String no_of_tug;
    
 
    private String loc_cat_cd2;
    @Transient
    private String location_cat_desc2;
   
    private String location_cd1;
    @Transient
    private String location_desc1;
   
    
    
    
    private String location_cd2;
    @Transient
    private String location_desc2;
   
  
    private String remarks;
   
    private String cold_move_flag;
  
    private String berth_type_flag;
 
    private String port_premisis_flag;
  
    private String owned_by_port_flag;
  
    private String ballast_reship_unship_flag;
   
    private String cargo_tonnage;
   
    private String deck_cargo_tonnage;
   
    @Temporal(TemporalType.TIMESTAMP)
    private Date last_visit_dt;
    @Transient
    private String last_visit_dt_s;
   
    private String towage_flag;
  
    private String wharf_crane_avl_flag;
   
    private String nw_period_hday_flag;
    
    private String priority_vessel_no;
    
    @Transient
    private String last_port_call;
   
    @Transient
    private String berthing_type_desc,vessel_operation_type_desc,harber_tugcraft_desc;
    
    @Transient
    private String isModified;
    
    @Transient
	@Temporal(TemporalType.TIMESTAMP)
  	private Date etd;
    @Transient
    private String etd_s,pay_or_not,ref_calinv_vcn,vessel_rotation;
    
    @Transient
    private String berthingTypeCmb;
    
    public String getBerthingTypeCmb() {
    	if(this.port_premisis_flag != null)
		{
    		if(port_premisis_flag==null||port_premisis_flag.equalsIgnoreCase("D"))
    			berthing_type_desc="";
			if(this.port_premisis_flag.equals("N"))
				return "Normal";
			else 
				if(this.port_premisis_flag.equals("P"))
					return "Priority";
				else 
					if(this.port_premisis_flag.equals("O"))
						return "Ousting Priority";
					else
						return "...";
		}
		return berthingTypeCmb;
	}
	public void setBerthingTypeCmb(String berthingTypeCmb) {
		this.berthingTypeCmb = berthingTypeCmb;
	}
	public String getRef_calinv_vcn() {
		return ref_calinv_vcn;
	}
	public void setRef_calinv_vcn(String ref_calinv_vcn) {
		this.ref_calinv_vcn = ref_calinv_vcn;
	}
	public String getVessel_rotation() {
		return vessel_rotation;
	}
	public void setVessel_rotation(String vessel_rotation) {
		this.vessel_rotation = vessel_rotation;
	}
	public String getPay_or_not() {
		return pay_or_not;
	}
	public void setPay_or_not(String pay_or_not) {
		this.pay_or_not = pay_or_not;
	}



	@Transient
   	@Temporal(TemporalType.TIMESTAMP)
     	private Date eta;
       @Transient
       private String eta_s;
    
    
    String created_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date created_on;
  	String modified_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date modified_on;
  	
  	private String more_than_10ton_flag;
  	

    @Temporal(TemporalType.TIMESTAMP)
  	private Date start_date;
    @Transient
    private String start_date_s;
    
    @Temporal(TemporalType.TIMESTAMP)
  	private Date end_date;
    @Transient
    private String end_date_s;
    
  // Priyanka Starts:For Service Cancellation //
    private String cancel_service_cd;
    @Transient
    private String cancelServDesc;
    @Transient
	private String delFlagDesc;
 // Priyanka Starts:For Service Cancellation //
  	
  	//********************************Combo********************************************
	@Transient
	private String vslOppTypeCmb,berth_type_desc,cancelled_flag,isDeletable;
	
	@Transient
	 private String   dod_pilot_cd, dod_qty, dod_tug_barge_vessel_no,dod_pilot_name,dod_tug_nm;
	
	 private String harbour_type;
	 @Transient
	 private String harbour_type_desc;
	
	public String getVslOppTypeCmb() {
		if(this.ballast_reship_unship_flag != null)
		{
			if(this.ballast_reship_unship_flag.equals("G"))
				return "General";
			else 
				if(this.ballast_reship_unship_flag.equals("B"))
					return "Ballast";
				else 
					if(this.ballast_reship_unship_flag.equals("R"))
						return "Reship";
				else
					return "...";
		}
		return vslOppTypeCmb;
	}

  	
  	
  	@ManyToOne
	@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
	private ServicePlanHdrEBean servicePlanHdrEBean;
 
  	@ManyToOne
	@JoinColumn(name = "location_cd1", referencedColumnName="location_cd", insertable = false, updatable = false)
	private LocationEBean  formLocationEBean;
	@ManyToOne
	@JoinColumn(name = "location_cd2", referencedColumnName="location_cd", insertable = false, updatable = false)
	private LocationEBean  toLocationEBean;
  	

	@ManyToOne
	@JoinColumn(name = "service_cd", referencedColumnName="service_cd", insertable = false, updatable = false)
	private ServiceEBean  serviceEBean;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToMany(mappedBy="servicePlanDtlEBean",cascade=CascadeType.ALL,fetch = FetchType.EAGER)
	private List<ServicePlanDtlOfDtlEBean> servicePlanDtlOfDtlEBeans;
    	
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "rate_cd", insertable = false, updatable = false)
		private RateEBean rateEBean;
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "uom_cd", referencedColumnName="uom_cd", insertable = false, updatable = false)
		private UOMEBean uomEBean;
				
		
		
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getServ_req_id() {
		return serv_req_id;
	}
	public void setServ_req_id(String serv_req_id) {
		this.serv_req_id = serv_req_id;
	}
	public String getServ_req_amendment_no() {
		return serv_req_amendment_no;
	}
	public void setServ_req_amendment_no(String serv_req_amendment_no) {
		this.serv_req_amendment_no = serv_req_amendment_no;
	}
	public Date getServ_req_date() {
		return serv_req_date;
	}
	public void setServ_req_date(Date serv_req_date) {
		this.serv_req_date = serv_req_date;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getReqvac_document_number() {
		return reqvac_document_number;
	}
	public void setReqvac_document_number(String reqvac_document_number) {
		this.reqvac_document_number = reqvac_document_number;
	}
	
	public String getService_cd() {
		return service_cd;
	}
	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}
	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}
	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}
	public String getRef_serv_req_id() {
		return ref_serv_req_id;
	}
	public void setRef_serv_req_id(String ref_serv_req_id) {
		this.ref_serv_req_id = ref_serv_req_id;
	}
	
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getBill_asst_no() {
		return bill_asst_no;
	}
	public void setBill_asst_no(String bill_asst_no) {
		this.bill_asst_no = bill_asst_no;
	}
	public Date getBill_asst_dt() {
		return bill_asst_dt;
	}
	public void setBill_asst_dt(Date bill_asst_dt) {
		this.bill_asst_dt = bill_asst_dt;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getRate_cd() {
		return rate_cd;
	}
	public void setRate_cd(String rate_cd) {
		this.rate_cd = rate_cd;
	}
	
	public String getPort_conv_flag() {
		return port_conv_flag;
	}
	public void setPort_conv_flag(String port_conv_flag) {
		this.port_conv_flag = port_conv_flag;
	}
	public String getLoc_cat_cd1() {
		return loc_cat_cd1;
	}
	public void setLoc_cat_cd1(String loc_cat_cd1) {
		this.loc_cat_cd1 = loc_cat_cd1;
	}
	public String getLoc_cat_cd2() {
		return loc_cat_cd2;
	}
	public void setLoc_cat_cd2(String loc_cat_cd2) {
		this.loc_cat_cd2 = loc_cat_cd2;
	}
	public String getLocation_cd1() {
		return location_cd1;
	}
	public void setLocation_cd1(String location_cd1) {
		this.location_cd1 = location_cd1;
	}
	public String getLocation_cd2() {
		return location_cd2;
	}
	public void setLocation_cd2(String location_cd2) {
		this.location_cd2 = location_cd2;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getCold_move_flag() {
		return cold_move_flag;
	}
	public void setCold_move_flag(String cold_move_flag) {
		this.cold_move_flag = cold_move_flag;
	}
	public String getBerth_type_flag() {
		return berth_type_flag;
	}
	public void setBerth_type_flag(String berth_type_flag) {
		this.berth_type_flag = berth_type_flag;
	}
	public String getPort_premisis_flag() {
		return port_premisis_flag;
	}
	public void setPort_premisis_flag(String port_premisis_flag) {
		this.port_premisis_flag = port_premisis_flag;
	}
	public String getOwned_by_port_flag() {
		return owned_by_port_flag;
	}
	public void setOwned_by_port_flag(String owned_by_port_flag) {
		this.owned_by_port_flag = owned_by_port_flag;
	}
	public String getBallast_reship_unship_flag() {
		return ballast_reship_unship_flag;
	}
	public void setBallast_reship_unship_flag(String ballast_reship_unship_flag) {
		this.ballast_reship_unship_flag = ballast_reship_unship_flag;
	}
	
	
	public Date getLast_visit_dt() {
		return last_visit_dt;
	}
	public void setLast_visit_dt(Date last_visit_dt) {
		this.last_visit_dt = last_visit_dt;
	}
	public String getTowage_flag() {
		return towage_flag;
	}
	public void setTowage_flag(String towage_flag) {
		this.towage_flag = towage_flag;
	}
	public String getWharf_crane_avl_flag() {
		return wharf_crane_avl_flag;
	}
	public void setWharf_crane_avl_flag(String wharf_crane_avl_flag) {
		this.wharf_crane_avl_flag = wharf_crane_avl_flag;
	}
	public String getNw_period_hday_flag() {
		return nw_period_hday_flag;
	}
	public void setNw_period_hday_flag(String nw_period_hday_flag) {
		this.nw_period_hday_flag = nw_period_hday_flag;
	}
	public String getPriority_vessel_no() {
		return priority_vessel_no;
	}
	public void setPriority_vessel_no(String priority_vessel_no) {
		this.priority_vessel_no = priority_vessel_no;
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
	public String getServ_req_date_s() {
		serv_req_date_s=ModelUtil.dateTimeYYYYToString(this.serv_req_date);
		return serv_req_date_s;
	}
	public void setServ_req_date_s(String serv_req_date_s) {
		this.serv_req_date=ModelUtil.stringToDateTimeYYYY(serv_req_date_s);
		this.serv_req_date_s = serv_req_date_s;
	}
	public String getReqvac_amendment_number() {
		return reqvac_amendment_number;
	}
	public void setReqvac_amendment_number(String reqvac_amendment_number) {
		this.reqvac_amendment_number = reqvac_amendment_number;
	}
	public String getTotal_qty() {
		return total_qty;
	}
	public void setTotal_qty(String total_qty) {
		this.total_qty = total_qty;
	}
	public String getBill_asst_dt_s() {
		bill_asst_dt_s=ModelUtil.dateTimeYYYYToString(this.bill_asst_dt);
		return bill_asst_dt_s;
	}
	public void setBill_asst_dt_s(String bill_asst_dt_s) {
		this.bill_asst_dt=ModelUtil.stringToDateTimeYYYY(bill_asst_dt_s);
		this.bill_asst_dt_s = bill_asst_dt_s;
	}
	public String getNo_of_tug_barge() {
		return no_of_tug_barge;
	}
	public void setNo_of_tug_barge(String no_of_tug_barge) {
		this.no_of_tug_barge = no_of_tug_barge;
	}
	public String getCargo_tonnage() {
		return cargo_tonnage;
	}
	public void setCargo_tonnage(String cargo_tonnage) {
		this.cargo_tonnage = cargo_tonnage;
	}
	public String getDeck_cargo_tonnage() {
		return deck_cargo_tonnage;
	}
	public void setDeck_cargo_tonnage(String deck_cargo_tonnage) {
		this.deck_cargo_tonnage = deck_cargo_tonnage;
	}
	public String getLast_visit_dt_s() {
		
		last_visit_dt_s=ModelUtil.dateTimeYYYYToString(this.last_visit_dt);
		return last_visit_dt_s;
	}
	public void setLast_visit_dt_s(String last_visit_dt_s) {
		this.last_visit_dt=ModelUtil.stringToDateTimeYYYY(last_visit_dt_s);
		this.last_visit_dt_s = last_visit_dt_s;
	}
	
	/******************************@Transient**************************************/
	public String getService_desc() {
		if(this.serviceEBean!=null)
			return this.service_desc=serviceEBean.getService_desc();
		else
		return service_desc;
	}
	public void setService_desc(String service_desc) {
		
		this.service_desc = service_desc;
	}
	public String getRate_details() {
		if(this.rateEBean!=null)
			return rateEBean.getRate_details();
			else
		return rate_details;
	}
	public void setRate_details(String rate_details) {
		this.rate_details = rate_details;
	}
	public String getLocation_cat_desc1() {
		return location_cat_desc1;
	}
	public void setLocation_cat_desc1(String location_cat_desc1) {
		this.location_cat_desc1 = location_cat_desc1;
	}
	public String getLocation_cat_desc2() {
		return location_cat_desc2;
	}
	public void setLocation_cat_desc2(String location_cat_desc2) {
		this.location_cat_desc2 = location_cat_desc2;
	}
	public String getLocation_desc1() {
		if(this.formLocationEBean!=null)
			return this.location_desc1=formLocationEBean.getLocation_name();
		else
		return location_desc1;
	}
	public void setLocation_desc1(String location_desc1) {
		this.location_desc1 = location_desc1;
	}
	public String getLocation_desc2() {
		if(this.toLocationEBean!=null)
			return this.location_desc2=toLocationEBean.getLocation_name();
		else
		return location_desc2;
	}
	public void setLocation_desc2(String location_desc2) {
		this.location_desc2 = location_desc2;
	}
	public String getNo_of_tug() {
		return no_of_tug;
	}
	public void setNo_of_tug(String no_of_tug) {
		this.no_of_tug = no_of_tug;
	}
	
	public ServicePlanHdrEBean getServicePlanHdrEBean() {
		return servicePlanHdrEBean;
	}
	public void setServicePlanHdrEBean(ServicePlanHdrEBean servicePlanHdrEBean) {
		this.servicePlanHdrEBean = servicePlanHdrEBean;
	}
	public String getLast_port_call() {
		return last_port_call;
	}
	public void setLast_port_call(String last_port_call) {
		this.last_port_call = last_port_call;
	}
	public String getService_type_cd() {
		if(this.serviceEBean!=null)
			return this.service_type_cd=serviceEBean.getService_type_cd();
		else
		return service_type_cd;
	}
	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}
	public String getService_type() {
		//Priyanka Starts
		if(this.serviceEBean!=null)
			return this.serviceEBean.getServtypeEBean().getService_type_desc();
		return service_type;
		//Priyanka Ends
	}
	public void setService_type(String service_type) {
		this.service_type = service_type;
	}
	public List<ServicePlanDtlOfDtlEBean> getServicePlanDtlOfDtlEBeans() {
		return servicePlanDtlOfDtlEBeans;
	}
	public void setServicePlanDtlOfDtlEBeans(
			List<ServicePlanDtlOfDtlEBean> servicePlanDtlOfDtlEBeans) {
		this.servicePlanDtlOfDtlEBeans = servicePlanDtlOfDtlEBeans;
	}
	public void setVslOppTypeCmb(String vslOppTypeCmb) {
		this.vslOppTypeCmb = vslOppTypeCmb;
	}
	public LocationEBean getFrimLocationEBean() {
		return formLocationEBean;
	}
	public void setFrimLocationEBean(LocationEBean formLocationEBean) {
		this.formLocationEBean = formLocationEBean;
	}
	public LocationEBean getFormLocationEBean() {
		return formLocationEBean;
	}
	public void setFormLocationEBean(LocationEBean formLocationEBean) {
		this.formLocationEBean = formLocationEBean;
	}
	public LocationEBean getToLocationEBean() {
		return toLocationEBean;
	}
	public void setToLocationEBean(LocationEBean toLocationEBean) {
		this.toLocationEBean = toLocationEBean;
	}
	public ServiceEBean getServiceEBean() {
		return serviceEBean;
	}
	public void setServiceEBean(ServiceEBean serviceEBean) {
		this.serviceEBean = serviceEBean;
	}
	
	public Date getStart_date() {
		return start_date;
	}

	public void setStart_date(Date start_date) {
		this.start_date = start_date;
	}

	public String getStart_date_s() {
		start_date_s=ModelUtil.dateTimeYYYYToString(this.start_date);
		return start_date_s;
	}

	public void setStart_date_s(String start_date_s) {
		this.start_date=ModelUtil.stringToDateTimeYYYY(start_date_s);
		this.start_date_s = start_date_s;
	}

	public Date getEnd_date() {
		return end_date;
	}

	public void setEnd_date(Date end_date) {
		this.end_date = end_date;
	}

	public String getEnd_date_s() {
		end_date_s=ModelUtil.dateTimeYYYYToString(this.end_date);
		return end_date_s;
	}

	public void setEnd_date_s(String end_date_s) {
		this.end_date=ModelUtil.stringToDateTimeYYYY(end_date_s);
		this.end_date_s = end_date_s;
	}
	public String getCancel_service_cd() {
		return cancel_service_cd;
	}
	public void setCancel_service_cd(String cancel_service_cd) {
		this.cancel_service_cd = cancel_service_cd;
	}
	public String getCancelServDesc() {
		if(this.serviceEBean!=null)
			return this.service_desc=serviceEBean.getService_desc();
		else
		return cancelServDesc;
	}
	public void setCancelServDesc(String cancelServDesc) {
		this.cancelServDesc = cancelServDesc;
	}
	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public String getBerth_type_desc() {
		if(this.berth_type_flag != null)
		{
			if(this.berth_type_flag.equals("Y"))
				return "General";
			else 
				if(this.berth_type_flag.equals("P"))
					return "Priority Berthing";
				else 
					if(this.berth_type_flag.equals("O"))
						return "Ousting Priority Berthing";
					else 
						if(this.berth_type_flag.equals("D"))
							return "Double Banking";
				else
					return "General";
		}
		
		return berth_type_desc;
	}
	public void setBerth_type_desc(String berth_type_desc) {
		this.berth_type_desc = berth_type_desc;
	}
	public RateEBean getRateEBean() {
		return rateEBean;
	}
	public void setRateEBean(RateEBean rateEBean) {
		this.rateEBean = rateEBean;
	}
	public String getMore_than_10ton_flag() {
		return more_than_10ton_flag;
	}
	public void setMore_than_10ton_flag(String more_than_10ton_flag) {
		this.more_than_10ton_flag = more_than_10ton_flag;
	}
	public String getUom_desc() {
		if(uomEBean!=null)
			this.uom_desc=uomEBean.getUom_desc();
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public String getBerthing_type_desc() {
		if(port_premisis_flag==null||port_premisis_flag.equalsIgnoreCase("D"))
		berthing_type_desc="";
		else{
				if(port_premisis_flag.equalsIgnoreCase("I"))
					berthing_type_desc="Inside";
				if(port_premisis_flag.equalsIgnoreCase("O"))
					berthing_type_desc="Outside";
			}
		return berthing_type_desc;
	}
	public String getVessel_operation_type_desc() {
		
		if(ballast_reship_unship_flag==null||ballast_reship_unship_flag.equalsIgnoreCase("G"))
			vessel_operation_type_desc="General";
		else 
			if(ballast_reship_unship_flag.equalsIgnoreCase("B"))
				vessel_operation_type_desc="Ballast";
			else 
				if(ballast_reship_unship_flag.equalsIgnoreCase("R"))
					vessel_operation_type_desc="Reship/Unship/Repair";
			
		return vessel_operation_type_desc;
	}
	public String getHarber_tugcraft_desc() {
		
		if(more_than_10ton_flag==null ||more_than_10ton_flag.equalsIgnoreCase("D"))
			this.harber_tugcraft_desc="";
		else
		{
		if(more_than_10ton_flag.equalsIgnoreCase("N"))
			harber_tugcraft_desc="Other Tug/Craft";
		if(this.more_than_10ton_flag.equalsIgnoreCase("Y"))
			harber_tugcraft_desc="Harbour tugs of more than 10 Ton Bollard Pull";
		}
		
		
		return harber_tugcraft_desc;
	}
	public void setBerthing_type_desc(String berthing_type_desc) {
		this.berthing_type_desc = berthing_type_desc;
	}
	public void setVessel_operation_type_desc(String vessel_operation_type_desc) {
		this.vessel_operation_type_desc = vessel_operation_type_desc;
	}
	public void setHarber_tugcraft_desc(String harber_tugcraft_desc) {
		this.harber_tugcraft_desc = harber_tugcraft_desc;
	}
	public String getIsModified() {
		return isModified;
	}
	public void setIsModified(String isModified) {
		this.isModified = isModified;
	}
	public String getHarbour_type() {
		return harbour_type;
	}
	public void setHarbour_type(String harbour_type) {
		this.harbour_type = harbour_type;
	}
	public String getHarbour_type_desc() {
		if(this.harbour_type!=null)
		{
			if(this.harbour_type.equalsIgnoreCase("I"))
			{
				this.harbour_type_desc="Inside";
			}
			else if(this.harbour_type.equalsIgnoreCase("O"))
				this.harbour_type_desc="Outside";
			else
				this.harbour_type_desc="";
				
			
			
		}
		
		return harbour_type_desc;
	}
	public void setHarbour_type_desc(String harbour_type_desc) {
		this.harbour_type_desc = harbour_type_desc;
	}
	public String getCancelled_flag() {
		if(this.cancel_service_cd!=null&&this.cancel_service_cd.length()>0)
		this.cancelled_flag="true";
		
		return cancelled_flag;
	}
	public void setCancelled_flag(String cancelled_flag) {
		this.cancelled_flag = cancelled_flag;
	}
	public String getIsDeletable() {
		return isDeletable;
	}
	public void setIsDeletable(String isDeletable) {
		if(this.bill_asst_no!=null)
		{
			if(this.bill_asst_no.trim().length()>0)
				this.isDeletable = "no";
			else
				this.isDeletable = "yes";
		}
		
		else
			this.isDeletable = "yes";
	}
	public Date getEtd() {
		return etd;
	}
	public void setEtd(Date etd) {
		this.etd = etd;
	}
	public String getEtd_s() {
		
		etd_s=ModelUtil.dateTimeYYYYToString(this.etd);
		return etd_s;
	}
	public void setEtd_s(String etd_s) {
		this.etd=ModelUtil.stringToDateTimeYYYY(etd_s);
		this.etd_s = etd_s;
	}
	public Date getEta() {
		return eta;
	}
	public void setEta(Date eta) {
		this.eta = eta;
	}
	public String getEta_s() {
		
		eta_s=ModelUtil.dateTimeYYYYToString(this.eta);
		return eta_s;
	}
	public void setEta_s(String eta_s) {
		this.eta=ModelUtil.stringToDateTimeYYYY(eta_s);
		this.eta_s = eta_s;
	}
	public String getDod_pilot_cd() {
		return dod_pilot_cd;
	}
	public void setDod_pilot_cd(String dod_pilot_cd) {
		this.dod_pilot_cd = dod_pilot_cd;
	}
	public String getDod_qty() {
		return dod_qty;
	}
	public void setDod_qty(String dod_qty) {
		this.dod_qty = dod_qty;
	}
	public String getDod_tug_barge_vessel_no() {
		return dod_tug_barge_vessel_no;
	}
	public void setDod_tug_barge_vessel_no(String dod_tug_barge_vessel_no) {
		this.dod_tug_barge_vessel_no = dod_tug_barge_vessel_no;
	}
	public String getDod_pilot_name() {
		return dod_pilot_name;
	}
	public void setDod_pilot_name(String dod_pilot_name) {
		this.dod_pilot_name = dod_pilot_name;
	}
	public String getDod_tug_nm() {
		return dod_tug_nm;
	}
	public void setDod_tug_nm(String dod_tug_nm) {
		this.dod_tug_nm = dod_tug_nm;
	}
	
	

}
