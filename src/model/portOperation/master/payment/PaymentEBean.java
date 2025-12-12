/*********************************************************************
*
* File Name:				PaymentEBean.java
* Date of Creation:		    11-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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

package model.portOperation.master.payment;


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
import model.vessel.master.service.ServiceEBean;

@Entity
@Table(name="PO_T_PAYMENT_HEAD") 

public class PaymentEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id	private String chrge_id; 		// PK	
	
	private String chrge_desc;
	private String chrge_base;
	private String chrge_percent;
	private String upper_limit;
	private String lower_limit;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date effect_from_dt;
	@Transient String effect_from_dt_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date effect_to_dt;
	@Transient String effect_to_dt_s; 
	
	private String service_id;
	private String service_desc;
	private String gl_account;
	
	private String fiscal_year;	
	private String del_flag;
	private String cost_center;
	private String company_code;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	//@Transient
	//private String serviceCode;

	// LOV Mapping Start
		
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "service_id", insertable = false, updatable = false)
		 private ServiceEBean serviceEBean;
				
//		public String getService_desc() {
//			if (this.serviceEBean != null)
//			{
//				return this.serviceEBean.getService_desc();
//			}
//			return service_desc;
//		}
//		public void setService_desc(String service_desc) {
//			this.service_desc = service_desc;
//		}
//		
//		public String getService_id() {
//			if (this.serviceEBean != null)
//			{
//				return this.serviceEBean.getService_cd();
//			}		
//			return service_id;
//		}	
//		public void setService_id(String service_id) {
//			this.service_id = service_id;
//		}
		
		public String getService_id() {
			return service_id;
		}
		public void setService_id(String service_id) {
			this.service_id = service_id;
		}
		public String getService_desc() {
			return service_desc;
		}
		public void setService_desc(String service_desc) {
			this.service_desc = service_desc;
		}
		//---------
		public ServiceEBean getServiceEBean() {
			return serviceEBean;
		}
		public void setServiceEBean(ServiceEBean serviceEBean) {
			this.serviceEBean = serviceEBean;
		}	
	// LOV Mapping End
		
		public String getDelFlagDesc() {
			if(this.del_flag != null)
			{
				if(this.del_flag.equals("Y"))
					return "Yes";
				 else 
					 if(this.del_flag.equals("N"))
							return "No";
					else
						return "...";
			}
			return delFlagDesc;
		}
	
		public void setDelFlagDesc(String delFlagDesc) {
			this.delFlagDesc = delFlagDesc;
		}

	//////////Date field type cast
	
	public String getEffect_from_dt_s() {
		return ModelUtil.dateYYYYToString(this.effect_from_dt);		
	}

	public void setEffect_from_dt_s(String effect_from_dt_s) {
		this.effect_from_dt=ModelUtil.stringToDateYYYY(effect_from_dt_s);		
	}

	public String getEffect_to_dt_s() {
		return ModelUtil.dateYYYYToString(this.effect_to_dt);		
	}

	public void setEffect_to_dt_s(String effect_to_dt_s) {
		this.effect_to_dt=ModelUtil.stringToDateYYYY(effect_to_dt_s);		
	}
	
	//Getter-Setter
	
	public String getChrge_id() {
		return chrge_id;
	}

	public void setChrge_id(String chrge_id) {
		this.chrge_id = chrge_id;
	}

	public String getChrge_desc() {
		return chrge_desc;
	}

	public void setChrge_desc(String chrge_desc) {
		this.chrge_desc = chrge_desc;
	}

	public String getChrge_base() {
		return chrge_base;
	}

	public void setChrge_base(String chrge_base) {
		this.chrge_base = chrge_base;
	}

	public String getChrge_percent() {
		return chrge_percent;
	}

	public void setChrge_percent(String chrge_percent) {
		this.chrge_percent = chrge_percent;
	}

	public String getUpper_limit() {
		return upper_limit;
	}

	public void setUpper_limit(String upper_limit) {
		this.upper_limit = upper_limit;
	}

	public String getLower_limit() {
		return lower_limit;
	}

	public void setLower_limit(String lower_limit) {
		this.lower_limit = lower_limit;
	}

	public Date getEffect_from_dt() {
		return effect_from_dt;
	}

	public void setEffect_from_dt(Date effect_from_dt) {
		this.effect_from_dt = effect_from_dt;
	}

	public Date getEffect_to_dt() {
		return effect_to_dt;
	}

	public void setEffect_to_dt(Date effect_to_dt) {
		this.effect_to_dt = effect_to_dt;
	}

	
//	public String getService_desc() {
//		return service_desc;
//	}
//
//	public void setService_desc(String service_desc) {
//		this.service_desc = service_desc;
//	}

	public String getGl_account() {
		return gl_account;
	}

	public void setGl_account(String gl_account) {
		this.gl_account = gl_account;
	}

	public String getFiscal_year() {
		return fiscal_year;
	}

	public void setFiscal_year(String fiscal_year) {
		this.fiscal_year = fiscal_year;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getCost_center() {
		return cost_center;
	}

	public void setCost_center(String cost_center) {
		this.cost_center = cost_center;
	}

	public String getCompany_code() {
		return company_code;
	}

	public void setCompany_code(String company_code) {
		this.company_code = company_code;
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
	