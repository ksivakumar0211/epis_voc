/**
 * 
 */
package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import model.chlp.master.cargomanscale.CHLPCargoManningScaleHeaderEBean;

/**
 * This View actually maintains the different combinations of CHLP 
 * Laborers appointed with Gangs as Reliever and incorporated with Cargo Manning Scale.
 *
 */

@Entity
@Table(name="CHLP_COMB_DESG_VW")
public class CHLPCombDesigViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9200244619328924777L;
	
	@Id  private String sl_no; //pk
	     private String value;
	     
//	 	@OneToOne(fetch = FetchType.EAGER)
//		@JoinColumn(name = "sl_no", referencedColumnName="reliever",insertable = false, updatable = false)
//		private CHLPCargoManningScaleHeaderEBean manScaleEBean;
	     
	/**
	 * @return the sl_no
	 */
	public String getSl_no() {
		return sl_no;
	}
	/**
	 * @param sl_no the sl_no to set
	 */
	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}
	/**
	 * @return the value
	 */
	public String getValue() {
		return value;
	}
	/**
	 * @param value the value to set
	 */
	public void setValue(String value) {
		this.value = value;
	}
	/**
	 * @return the manScaleEBean
	 */
//	public CHLPCargoManningScaleHeaderEBean getManScaleEBean() {
//		return manScaleEBean;
//	}
//	/**
//	 * @param manScaleEBean the manScaleEBean to set
//	 */
//	public void setManScaleEBean(CHLPCargoManningScaleHeaderEBean manScaleEBean) {
//		this.manScaleEBean = manScaleEBean;
//	}		

}
