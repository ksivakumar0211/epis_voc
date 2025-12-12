/*********************************************************************
*
* File Name:				CancellationOfRotationNoPK.java
* Date of Creation:		    10-MAY-2012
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

package model.portOperation.application.letExportOrderApplication;

import java.io.Serializable;

public class LetExportOrderApplicationPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String chpoe07_document_number;//PK
	private String chpoe07_amendment_number;//PK
	
	

	public LetExportOrderApplicationPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public LetExportOrderApplicationPK(String chpoe07_document_number, String chpoe07_amendment_number) //Two argument constructor
	{
		super();
		this.chpoe07_document_number = chpoe07_document_number;
		this.chpoe07_amendment_number = chpoe07_amendment_number;
	}
	
	public int hashCode()
	{
		return (int) chpoe07_document_number.hashCode() +  chpoe07_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof LetExportOrderApplicationPK)) return false;
		
		LetExportOrderApplicationPK pk = (LetExportOrderApplicationPK) obj;
        return pk.chpoe07_document_number.equals(chpoe07_document_number) && pk.chpoe07_amendment_number.equals(chpoe07_amendment_number);
	}

	
	/*Getters And Setters*/
	
	public String getChpoe07_document_number() {
		return chpoe07_document_number;
	}

	public void setChpoe07_document_number(String chpoe07_document_number) {
		this.chpoe07_document_number = chpoe07_document_number;
	}

	public String getChpoe07_amendment_number() {
		return chpoe07_amendment_number;
	}

	public void setChpoe07_amendment_number(String chpoe07_amendment_number) {
		this.chpoe07_amendment_number = chpoe07_amendment_number;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
