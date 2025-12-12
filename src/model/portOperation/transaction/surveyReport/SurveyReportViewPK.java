/*********************************************************************
*
* File Name:				SurveyReportViewPK.java
* Date of Creation:		    06-JUN-2012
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


public class SurveyReportViewPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String survey_document_no, survey_amend_no;
	
	public SurveyReportViewPK() {
		super();
	}

	public SurveyReportViewPK(String survey_document_no, String survey_amend_no) {
		super();
		this.survey_document_no = survey_document_no;		
		this.survey_amend_no = survey_amend_no;		
	}

	public String getSurvey_document_no() {
		return survey_document_no;
	}

	public void setSurvey_document_no(String survey_document_no) {
		this.survey_document_no = survey_document_no;
	}

	public String getSurvey_amend_no() {
		return survey_amend_no;
	}

	public void setSurvey_amend_no(String survey_amend_no) {
		this.survey_amend_no = survey_amend_no;
	}
	
	public int hashCode() {
        return (int) survey_document_no.hashCode() + survey_amend_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof SurveyReportViewPK))
        	return false;
        
        SurveyReportViewPK pk = (SurveyReportViewPK) obj;
        return pk.survey_document_no.equals(survey_document_no) && pk.survey_amend_no.equals(survey_amend_no);
    }
}
