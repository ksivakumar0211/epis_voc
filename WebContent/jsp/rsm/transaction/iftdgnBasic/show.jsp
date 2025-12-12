<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
	<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="IFTDGNBasicAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="rsm.transaction.iftdgnBasic.add" text="Click here to add new PCS IFTDGN Header" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="PCS IFTDGN Header"
	    
	    fieldNames="vcn,igm_number,igm_date,imo_number,voyage_number,vessel_country_code"
		columnNames="VCN,IGM Number,IGM Date,IMO Number,Voyage Number,Vessel Country Code"
		columnLengths="15,15,15,15,15,15"
		hyperLinkdField="vcn" primaryKeys="vcn"
		actionName="IFTDGNBasicAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="IFTDGNBasicAction.action"
		rootSearchActionTask="filteredShow"
	
		deleteLinkAccessID="rsm.transaction.iftdgnBasic.delete"
		deleteLink="IFTDGNBasicAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this IFTDGN item"
		deleteLinkConfirmationMsg="Are you sure to delete?"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
