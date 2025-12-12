/*********************************************************************
*
* File Name:				SurveyReportIAEAViewPK.java
* Date of Creation:		    17-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To define composite primary keys.  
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

package model.portOperation.transaction.surveyReport;

import java.io.Serializable;

public class SurveyReportIAEAViewPK implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String vcn, ia_ea_no;

	public SurveyReportIAEAViewPK() {
		super();
	}

	public SurveyReportIAEAViewPK(String vcn, String ia_ea_no) {
		super();
		this.vcn = vcn;		
		this.ia_ea_no = ia_ea_no;		
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	} 

	public int hashCode() {
        return (int) vcn.hashCode() + ia_ea_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof SurveyReportIAEAViewPK))
        	return false;
        
        SurveyReportIAEAViewPK pk = (SurveyReportIAEAViewPK) obj;
        return pk.vcn.equals(vcn) && pk.ia_ea_no.equals(ia_ea_no);
    }
}
