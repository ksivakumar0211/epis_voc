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
		
			    <s:form action="HandlingChargesAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.master.handlingCharges.add" text="Click here to add new Handling Charges With Equipment" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="Handling Charges With Equipment"
	    fieldNames="handling_id,ct_length_in_foot,loadingStatusList,vesselTypeList,handlingOpeartionTypeList,rate,currency,delFlagDesc"
		columnNames="Handling ID,Container size,Loading Status,Origin,Operations,Rate,Currency,Active"
		columnLengths="10,10,10,10,10,10,10,10,5"
		hyperLinkdField="handling_id" primaryKeys="handling_id"
		actionName="HandlingChargesAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		searchPageResultName="show"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
