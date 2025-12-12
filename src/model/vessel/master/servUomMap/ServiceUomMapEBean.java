package model.vessel.master.servUomMap;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@Table(name = "VS_T_SERVICE_UOM_MAP")

public class ServiceUomMapEBean implements IAuditEBean,Serializable{
	private static final long serialVersionUID = 1L;
	@Id
    private String service_uom_map_cd;
    //private String service_cd;
	private String service_type_cd;
    private String uom_cd;
    private String del_flag;
    
    private String serv_plan_actual_flag;//added by jayanta
    	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	private String uom_desc;
	@Transient
	private String service_desc;
	
    @JoinColumn(name = "uom_cd", referencedColumnName = "uom_cd",insertable=false, updatable=false)
    @ManyToOne
    private UOMEBean  uomeBean;
    
   
    @JoinColumn(name = "service_type_cd", referencedColumnName = "service_type_cd",insertable=false, updatable=false)
    @ManyToOne
    private ServiceTypeEBean  serviceTypeEBean;
	
	
    @Transient
  	private String delFlagDesc;
  	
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
	
	

	public String getService_uom_map_cd() {
		return service_uom_map_cd;
	}



	public void setService_uom_map_cd(String service_uom_map_cd) {
		this.service_uom_map_cd = service_uom_map_cd;
	}


	public String getUom_cd() {
		return uom_cd;
	}

	public String getService_type_cd() {
		return service_type_cd;
	}



	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}



	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	
	
	public String getUom_desc() {
		if(this.uomeBean!=null)
			return uomeBean.getUom_desc();
			else
			return 	uom_desc;
	}

	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}

	public String getService_desc() {
		if(this.serviceTypeEBean!=null)
			return serviceTypeEBean.getService_type_desc();
			else
			return 	service_desc;
	}

	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}

	public UOMEBean getUomeBean() {
		return uomeBean;
	}

	public void setUomeBean(UOMEBean uomeBean) {
		this.uomeBean = uomeBean;
	}

	
	public ServiceTypeEBean getServiceTypeEBean() {
		return serviceTypeEBean;
	}



	public void setServiceTypeEBean(ServiceTypeEBean serviceTypeEBean) {
		this.serviceTypeEBean = serviceTypeEBean;
	}



	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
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



	public String getServ_plan_actual_flag() {
		return serv_plan_actual_flag;
	}



	public void setServ_plan_actual_flag(String serv_plan_actual_flag) {
		this.serv_plan_actual_flag = serv_plan_actual_flag;
	}
	
	
}
