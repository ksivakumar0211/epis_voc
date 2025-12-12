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
		
			    <s:form action="WharfageChargesAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.master.wharfageCharges.add" text="Click here to add new Wharfage Charges" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="Wharfage Charges"
	    fieldNames="wharfage_id,ct_length_in_foot,origin,loadingStatusList,zone,rate,currency,delFlagDesc"
		columnNames="Wharfage ID,Container size,Origin,Loaded,Zone,Rate,Currency,Active"
		columnLengths="15,15,15,15,15,15,10"
		hyperLinkdField="wharfage_id" primaryKeys="wharfage_id"
		actionName="WharfageChargesAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		searchPageResultName="show"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
