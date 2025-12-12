package model.portOperation.transaction.storageOrder;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="LOGSHEET_124")
public class Logsheet124EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String log_sheet_no;
	
	private String imp_exp_trans_flg;
	private String cargo_log_srlno;
	private String cargo_cd;
	private String description_of_goods;
	private String cargo_type_desc;
	private String cargo_type_cd;
	
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "log_sheet_no")
//	@Transient private StorageOrderEBean storeEBean;
	
	
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}
	public String getImp_exp_trans_flg() {
		return imp_exp_trans_flg;
	}
	public void setImp_exp_trans_flg(String imp_exp_trans_flg) {
		this.imp_exp_trans_flg = imp_exp_trans_flg;
	}
	public String getCargo_log_srlno() {
		return cargo_log_srlno;
	}
	public void setCargo_log_srlno(String cargo_log_srlno) {
		this.cargo_log_srlno = cargo_log_srlno;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getDescription_of_goods() {
		return description_of_goods;
	}
	public void setDescription_of_goods(String description_of_goods) {
		this.description_of_goods = description_of_goods;
	}
	public String getCargo_type_desc() {
		return cargo_type_desc;
	}
	public void setCargo_type_desc(String cargo_type_desc) {
		this.cargo_type_desc = cargo_type_desc;
	}
	public String getCargo_type_cd() {
		return cargo_type_cd;
	}
	public void setCargo_type_cd(String cargo_type_cd) {
		this.cargo_type_cd = cargo_type_cd;
	}
//	public StorageOrderEBean getStoreEBean() {
//		return storeEBean;
//	}
//	public void setStoreEBean(StorageOrderEBean storeEBean) {
//		this.storeEBean = storeEBean;
//	}
	
}
