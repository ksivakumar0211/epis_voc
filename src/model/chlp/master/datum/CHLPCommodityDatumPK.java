/*********************************************************************
*
* File Name:				CHLPCommodityDatumPK.java
* Date of Creation:		    28-JUN-2012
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
package model.chlp.master.datum;

import java.io.Serializable;


public class CHLPCommodityDatumPK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4553601160064590488L;
	
	private String manning_scale_id, commodity_id;
	
	/**
	 * 
	 */
	public CHLPCommodityDatumPK() {
		// TODO Auto-generated constructor stub
		super();
	}

	/**
	 * 
	 */
	public CHLPCommodityDatumPK(String manning_scale_id,String commodity_id) {
		// TODO Auto-generated constructor stub
		super();
		this.manning_scale_id = manning_scale_id;
		this.commodity_id = commodity_id;
	}	

	/**
	 * @return the manning_scale_id
	 */
	public String getManning_scale_id() {
		return manning_scale_id;
	}

	/**
	 * @param manning_scale_id the manning_scale_id to set
	 */
	public void setManning_scale_id(String manning_scale_id) {
		this.manning_scale_id = manning_scale_id;
	}

	/**
	 * @return the commodity_id
	 */
	public String getCommodity_id() {
		return commodity_id;
	}

	/**
	 * @param commodity_id the commodity_id to set
	 */
	public void setCommodity_id(String commodity_id) {
		this.commodity_id = commodity_id;
	}

	public int hashCode() {
        return (int) manning_scale_id.hashCode() + commodity_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof CHLPCommodityDatumPK))
        	return false;
        
        CHLPCommodityDatumPK pk = (CHLPCommodityDatumPK) obj;
        return pk.manning_scale_id.equals(manning_scale_id) && pk.commodity_id.equals(commodity_id);
    }

}
