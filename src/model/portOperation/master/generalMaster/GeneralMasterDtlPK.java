/*********************************************************************
*
* File Name:				GeneralMasterDtlPK.java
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

package model.portOperation.master.generalMaster;

import java.io.Serializable;

public class GeneralMasterDtlPK implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String tabtype;
	private String field_code;
	
	public GeneralMasterDtlPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public GeneralMasterDtlPK(String tabtype, String field_code) //Two argument constructor
	{
		super();
		this.tabtype = tabtype;
		this.field_code = field_code;
	}
	
	public int hashCode()
	{
		return (int) tabtype.hashCode() +  field_code.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof GeneralMasterDtlPK)) return false;
		
		GeneralMasterDtlPK pk = (GeneralMasterDtlPK) obj;
        return pk.tabtype.equals(tabtype) && pk.field_code.equals(field_code);
	}

	public String getTabtype() {
		return tabtype;
	}

	public void setTabtype(String tabtype) {
		this.tabtype = tabtype;
	}

	public String getField_code() {
		return field_code;
	}

	public void setField_code(String field_code) {
		this.field_code = field_code;
	}


}
