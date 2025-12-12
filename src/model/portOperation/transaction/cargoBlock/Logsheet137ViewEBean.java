package model.portOperation.transaction.cargoBlock;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@IdClass(Logsheet137ViewEBeanPk.class)
@Table(name="LOGSHEET_137")
public class Logsheet137ViewEBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private String imp_exp_trans_flg;
	@Id
	private String log_sheet_no;
	@Id
	private String cargo_log_srlno;
	public String getImp_exp_trans_flg() {
		return imp_exp_trans_flg;
	}
	public void setImp_exp_trans_flg(String imp_exp_trans_flg) {
		this.imp_exp_trans_flg = imp_exp_trans_flg;
	}
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}
	public String getCargo_log_srlno() {
		return cargo_log_srlno;
	}
	public void setCargo_log_srlno(String cargo_log_srlno) {
		this.cargo_log_srlno = cargo_log_srlno;
	}
	
	
	

}
