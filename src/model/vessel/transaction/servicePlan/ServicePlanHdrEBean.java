package model.vessel.transaction.servicePlan;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name = "VS_TH_SERVICE_PLAN")

public class ServicePlanHdrEBean implements Serializable,IAuditEBean {
    private static final long serialVersionUID = 1L;
    @Id
    
    private String calinv_vcn;
    
    private String vessel_no;
   
    private String vsl_type_cd;
 
    private String asst_sl;
  
    private String re_asst_sl;
    @Transient
    private String vslName,imo_number,vessel_type,expected_arrival_date_s,agentName,agentCode,voyagestatus,anchoragedate,grt_mt,mv_mt_flag;
    
   
    public String getVoyagestatus() {
		return voyagestatus;
	}

	public void setVoyagestatus(String voyagestatus) {
		this.voyagestatus = voyagestatus;
	}

	public String getAnchoragedate() {
		return anchoragedate;
	}

	public void setAnchoragedate(String anchoragedate) {
		this.anchoragedate = anchoragedate;
	}

	public String getGrt_mt() {
		return grt_mt;
	}

	public void setGrt_mt(String grt_mt) {
		this.grt_mt = grt_mt;
	}

	public String getMv_mt_flag() {
		return mv_mt_flag;
	}

	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}
	@Transient private String voyageNo;// Priyanka Added
    
    String created_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date created_on;
  	String modified_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date modified_on;
  	
    private String zone_id;
    
    
    
    
    @Transient
   	@Temporal(TemporalType.TIMESTAMP)
     	private Date etd;
       @Transient
       private String etd_s;
       
       @Transient
      	@Temporal(TemporalType.TIMESTAMP)
        	private Date eta;
          @Transient
          private String eta_s;
    
    
    
    @OneToMany(mappedBy="servicePlanHdrEBean",cascade=CascadeType.ALL) 
	private List<ServicePlanDtlEBean> servicePlanDtlEBeans;


    

	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getVsl_type_cd() {
		return vsl_type_cd;
	}

	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}

	

	public String getAsst_sl() {
		return asst_sl;
	}

	public void setAsst_sl(String asst_sl) {
		this.asst_sl = asst_sl;
	}

	public String getRe_asst_sl() {
		return re_asst_sl;
	}

	public void setRe_asst_sl(String re_asst_sl) {
		this.re_asst_sl = re_asst_sl;
	}

	
	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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

	public List<ServicePlanDtlEBean> getServicePlanDtlEBeans() {
		return servicePlanDtlEBeans;
	}

	public void setServicePlanDtlEBeans(
			List<ServicePlanDtlEBean> servicePlanDtlEBeans) {
		this.servicePlanDtlEBeans = servicePlanDtlEBeans;
	}

	public String getVslName() {
		return vslName;
	}

	public void setVslName(String vslName) {
		this.vslName = vslName;
	}

	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}

	public String getVessel_type() {
		return vessel_type;
	}

	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}

	public String getExpected_arrival_date_s() {
		return expected_arrival_date_s;
	}

	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
		this.expected_arrival_date_s = expected_arrival_date_s;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getAgentCode() {
		return agentCode;
	}

	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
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
   
   


   
   
}
