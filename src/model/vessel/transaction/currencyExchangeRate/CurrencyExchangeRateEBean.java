package model.vessel.transaction.currencyExchangeRate;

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
@Table(name="VS_T_USD_EXCHANGE_RATE")
public class CurrencyExchangeRateEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String exchange_sl_no;
	
	@Temporal(TemporalType.DATE)
	private Date exchange_date;
	private String exchange_rate; 
	private String del_flag; 
	private String transaction_id; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date transaction_dt;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	public String getExchange_sl_no() {
		return exchange_sl_no;
	}
	public void setExchange_sl_no(String exchange_sl_no) {
		this.exchange_sl_no = exchange_sl_no;
	}
	public String getExchange_rate() {
		return exchange_rate;
	}
	public void setExchange_rate(String exchange_rate) {
		this.exchange_rate = exchange_rate;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getTransaction_id() {
		return transaction_id;
	}
	public void setTransaction_id(String transaction_id) {
		this.transaction_id = transaction_id;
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
	
	
	public Date getExchange_date() {
		return exchange_date;
	}
	public void setExchange_date(Date exchange_date) {
		this.exchange_date = exchange_date;
	}
	public Date getTransaction_dt() {
		return transaction_dt;
	}
	public void setTransaction_dt(Date transaction_dt) {
		this.transaction_dt = transaction_dt;
	}
	
	
	@Transient 
	private String transaction_dt_s ,delFlagDesc,exchange_date_s;
	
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
	
	public String getExchange_date_s() {
		exchange_date_s=ModelUtil.dateYYYYToString(this.exchange_date);
		return exchange_date_s;
	}
	public void setExchange_date_s(String exchange_date_s) {
		this.exchange_date_s = exchange_date_s;
		this.exchange_date=ModelUtil.stringToDateYYYY(exchange_date_s);
	}
	
	public String getTransaction_dt_s() {
		transaction_dt_s=ModelUtil.dateTimeYYYYToString(this.transaction_dt);
		return transaction_dt_s;
	}
	public void setTransaction_dt_s(String transaction_dt_s) {
		this.transaction_dt_s = transaction_dt_s;
		this.transaction_dt=ModelUtil.stringToDateTimeYYYY(transaction_dt_s);
	}

}
