package model.finance.transaction.billGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="GN_TH_BILL")
public class BillGenEBean implements IAuditEBean,Serializable{

		private static final long serialVersionUID = 1L;
	
		@Id private String transaction_no ;      
		private String bill_no ;              
	
		@Temporal(TemporalType.TIMESTAMP)
		private Date bill_dt ;
		@Transient
		private String bill_dt_s;
	
		private String end_no ;              
		private String vessel_no ;            
		private String agent_code ;            
		private String service_amt ;         
		private String dl_amt ;              
		private String crane_amt ;             
		private String st_amt ;               
		private String edu_cess ;              
		private String h_edu_cess ;           
		private String tot_st_amt ;          
		private String tds ;                  
		private String tot_service_amt ;      
		private String foreign_coastal_flag ; 
		private String cancel_flag ;
		
		@Temporal(TemporalType.TIMESTAMP)
		private Date cancel_date ;
		@Transient
		private String cancel_date_s;
		
		private String canceled_by ;          
		private String cancel_remarks ;        
		private String crane_flag ;           
		private String berth_code ; 
		
		@Temporal(TemporalType.TIMESTAMP)
		private Date d_from ;
		@Transient
		private String d_from_s; 
		
		@Temporal(TemporalType.TIMESTAMP)
		private Date d_to ;
		@Transient
		private String d_to_s;              
	                    
		private String no_of_shift ;          
		private String addition_flg ;         
		private String dr_levy  ;             
		private String mvt_no ;               
		private String tot_units ;            
		private String craft_code ;           
		private String sl_no ;                
		private String icd_yn ;               
		private String created_by ;
		private String refund_no;
		
		@Temporal(TemporalType.TIMESTAMP)
		private Date created_on ;
	              
		private String modified_by ; 
	  
		@Temporal(TemporalType.TIMESTAMP)
		private Date modified_on ;
	            
		@Transient private String selected_endorsement_no ;
		@Transient private String agent_customer_name ;
		@Transient private String vessel_name ;
		@Transient private String service_type ;
		@Transient private String service_description ;
		@Transient private String charges_type ;
		@Transient private String charges_type_desc ;
		@Transient private String agent_category;
		@Transient private String allotment_order_no;
		@Transient private String zone_id;//Added By Ayan
		
		public String getSelected_endorsement_no() {
			return selected_endorsement_no;
		}
		public void setSelected_endorsement_no(String selected_endorsement_no) {
			this.selected_endorsement_no = selected_endorsement_no;
		}

		public String getAgent_customer_name() {
				return agent_customer_name;
			}
		public void setAgent_customer_name(String agent_customer_name) {
				this.agent_customer_name = agent_customer_name;
			}
			
			
			
		public String getVessel_name() {
				return vessel_name;
			}
		public void setVessel_name(String vessel_name) {
				this.vessel_name = vessel_name;
			}
		public String getTransaction_no() {
				return transaction_no;
			}

		public void setTransaction_no(String transaction_no) {
			this.transaction_no = transaction_no;
		}

		public String getBill_no() {
			return bill_no;
		}

		public void setBill_no(String bill_no) {
			this.bill_no = bill_no;
		}

		public Date getBill_dt() {
			return bill_dt;
		}

		public void setBill_dt(Date bill_dt) {
			this.bill_dt = bill_dt;
		}

		public String getBill_dt_s() {
			bill_dt_s=ModelUtil.dateYYYYToString(this.bill_dt);
			return bill_dt_s;
		}

		public void setBill_dt_s(String bill_dt_s) {
			this.bill_dt_s = bill_dt_s;
			this.bill_dt=ModelUtil.stringToDateYYYY(this.bill_dt_s);
		}

		public String getEnd_no() {
			return end_no;
		}

		public void setEnd_no(String end_no) {
			this.end_no = end_no;
		}

		public String getVessel_no() {
			return vessel_no;
		}

		public void setVessel_no(String vessel_no) {
			this.vessel_no = vessel_no;
		}

		public String getAgent_code() {
			return agent_code;
		}

		public void setAgent_code(String agent_code) {
			this.agent_code = agent_code;
		}

		public String getService_amt() {
			return service_amt;
		}

		public void setService_amt(String service_amt) {
			this.service_amt = service_amt;
		}

		public String getDl_amt() {
			return dl_amt;
		}

		public void setDl_amt(String dl_amt) {
			this.dl_amt = dl_amt;
		}

		public String getCrane_amt() {
			return crane_amt;
		}

		public void setCrane_amt(String crane_amt) {
			this.crane_amt = crane_amt;
		}

		public String getSt_amt() {
			return st_amt;
		}

		public void setSt_amt(String st_amt) {
			this.st_amt = st_amt;
		}

		public String getEdu_cess() {
			return edu_cess;
		}

		public void setEdu_cess(String edu_cess) {
			this.edu_cess = edu_cess;
		}

		public String getH_edu_cess() {
			return h_edu_cess;
		}

		public void setH_edu_cess(String h_edu_cess) {
			this.h_edu_cess = h_edu_cess;
		}

		public String getTot_st_amt() {
			return tot_st_amt;
		}

		public void setTot_st_amt(String tot_st_amt) {
			this.tot_st_amt = tot_st_amt;
		}

		public String getTds() {
			return tds;
		}

		public void setTds(String tds) {
			this.tds = tds;
		}

		public String getTot_service_amt() {
			return tot_service_amt;
		}

		public void setTot_service_amt(String tot_service_amt) {
			this.tot_service_amt = tot_service_amt;
		}

		public String getForeign_coastal_flag() {
			return foreign_coastal_flag;
		}

		public void setForeign_coastal_flag(String foreign_coastal_flag) {
			this.foreign_coastal_flag = foreign_coastal_flag;
		}

		public String getCancel_flag() {
			return cancel_flag;
		}

		public void setCancel_flag(String cancel_flag) {
			this.cancel_flag = cancel_flag;
		}

		public Date getCancel_date() {
			return cancel_date;
		}

		public void setCancel_date(Date cancel_date) {
			this.cancel_date = cancel_date;
		}

		public String getCancel_date_s() {
			cancel_date_s=ModelUtil.dateYYYYToString(this.cancel_date);
			return cancel_date_s;
		}

		public void setCancel_date_s(String cancel_date_s) {
			this.cancel_date_s = cancel_date_s;
			this.cancel_date=ModelUtil.stringToDateYYYY(this.cancel_date_s);
		}

		public String getCanceled_by() {
			return canceled_by;
		}

		public void setCanceled_by(String canceled_by) {
			this.canceled_by = canceled_by;
		}

		public String getCancel_remarks() {
			return cancel_remarks;
		}

		public void setCancel_remarks(String cancel_remarks) {
			this.cancel_remarks = cancel_remarks;
		}

		public String getCrane_flag() {
			return crane_flag;
		}

		public void setCrane_flag(String crane_flag) {
			this.crane_flag = crane_flag;
		}

		public String getBerth_code() {
			return berth_code;
		}

		public void setBerth_code(String berth_code) {
			this.berth_code = berth_code;
		}

		public Date getD_from() {
			return d_from;
		}

		public void setD_from(Date d_from) {
			this.d_from = d_from;
		}

		public String getD_from_s() {
			d_from_s=ModelUtil.dateYYYYToString(this.d_from);
			return d_from_s;
		}

		public void setD_from_s(String d_from_s) {
			this.d_from_s = d_from_s;
			this.d_from=ModelUtil.stringToDateYYYY(this.d_from_s);
		}

		public Date getD_to() {
			return d_to;
		}

		public void setD_to(Date d_to) {
			this.d_to = d_to;
		}

		public String getD_to_s() {
			d_to_s=ModelUtil.dateYYYYToString(this.d_to);
			return d_to_s;
		}

		public void setD_to_s(String d_to_s) {
			this.d_to_s = d_to_s;
			this.d_to=ModelUtil.stringToDateYYYY(this.d_to_s);
		}

		public String getNo_of_shift() {
			return no_of_shift;
		}

		public void setNo_of_shift(String no_of_shift) {
			this.no_of_shift = no_of_shift;
		}

		public String getAddition_flg() {
			return addition_flg;
		}

		public void setAddition_flg(String addition_flg) {
			this.addition_flg = addition_flg;
		}

		public String getDr_levy() {
			return dr_levy;
		}

		public void setDr_levy(String dr_levy) {
			this.dr_levy = dr_levy;
		}

		public String getMvt_no() {
			return mvt_no;
		}

		public void setMvt_no(String mvt_no) {
			this.mvt_no = mvt_no;
		}

		public String getTot_units() {
			return tot_units;
		}

		public void setTot_units(String tot_units) {
			this.tot_units = tot_units;
		}

		public String getCraft_code() {
			return craft_code;
		}

		public void setCraft_code(String craft_code) {
			this.craft_code = craft_code;
		}

		public String getSl_no() {
			return sl_no;
		}

		public void setSl_no(String sl_no) {
			this.sl_no = sl_no;
		}

		public String getIcd_yn() {
			return icd_yn;
		}

		public void setIcd_yn(String icd_yn) {
			this.icd_yn = icd_yn;
		}

		public String getRefund_no() {
			return refund_no;
		}
		public void setRefund_no(String refund_no) {
			this.refund_no = refund_no;
		}
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return this.created_by;
	}

	@Override
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
		
	}

	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return this.modified_by;
	}

	@Override
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
		
	}

	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return this.created_on;
	}

	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
		
	}

	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return this.modified_on;
	}

	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on ;
		
	}
	
	public String getService_type() {
		return service_type;
	}
	public void setService_type(String service_type) {
		this.service_type = service_type;
	}
	public String getService_description() {
		return service_description;
	}
	public void setService_description(String service_description) {
		this.service_description = service_description;
	}
	public String getCharges_type() {
		return charges_type;
	}
	public void setCharges_type(String charges_type) {
		this.charges_type = charges_type;
	}
	public String getCharges_type_desc() {
		return charges_type_desc;
	}
	public void setCharges_type_desc(String charges_type_desc) {
		this.charges_type_desc = charges_type_desc;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
    
}
