/*********************************************************************
*
* File Name:				SelectionOfCargoForBillingLogSheetViewEBean.java
* Date of Creation:		    10-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database..  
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

package model.portOperation.transaction.selectionOfCargoForBilling;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@IdClass(SelectionOfCargoForBillingLogSheetViewPK.class)
@Table(name="LOGSHEET_85")
public class SelectionOfCargoForBillingLogSheetViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String log_sheet_no, cargo_log_srlno; /* Composite PK */
	
	private String imp_exp_trans_flg;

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

	public String getImp_exp_trans_flg() {
		return imp_exp_trans_flg;
	}

	public void setImp_exp_trans_flg(String imp_exp_trans_flg) {
		this.imp_exp_trans_flg = imp_exp_trans_flg;
	}
}
