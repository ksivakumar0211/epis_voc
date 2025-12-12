/*********************************************************************
*
* File Name:				CHLPCargoManningScaleDetailPK.java
* Date of Creation:		    16-MAY-2012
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
package model.chlp.master.cargomanscale;

import java.io.Serializable;


public class CHLPCargoManningScaleDetailPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1434661492171070225L;

	private String manning_scale_id, designation_id, board_shore_tag;

	/**
	 * 
	 */
	public CHLPCargoManningScaleDetailPK() {
		// TODO Auto-generated constructor stub
		super();
	}

	public CHLPCargoManningScaleDetailPK(String manning_scale_id, String designation_id, String board_shore_tag) {
		super();
		this.manning_scale_id = manning_scale_id;
		this.designation_id = designation_id;
		this.board_shore_tag = board_shore_tag;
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
	 * @return the designation_id
	 */
	public String getDesignation_id() {
		return designation_id;
	}

	/**
	 * @param designation_id the designation_id to set
	 */
	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	}

	/**
	 * @return the board_shore_tag
	 */
	public String getBoard_shore_tag() {
		return board_shore_tag;
	}

	/**
	 * @param board_shore_tag the board_shore_tag to set
	 */
	public void setBoard_shore_tag(String board_shore_tag) {
		this.board_shore_tag = board_shore_tag;
	}

	public int hashCode() {
        return (int) manning_scale_id.hashCode() + designation_id.hashCode() + board_shore_tag.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof CHLPCargoManningScaleDetailPK))
        	return false;
        
        CHLPCargoManningScaleDetailPK pk = (CHLPCargoManningScaleDetailPK) obj;
        return pk.manning_scale_id.equals(manning_scale_id) && pk.designation_id.equals(designation_id) && pk.board_shore_tag.equals(board_shore_tag);
    }

	
}
