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
		
			    <s:form action="EquipmentUsageRateAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="equipment.master.equipmentUsageRate.add" text="Click here to add new Equipment Usage Rate" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Equipment Usage Rate List:"
		detailLinkAccessID="equipment.master.equipmentUsageRate.show.grid.hyperlink"
	    fieldNames="rate_details,valid_from_s,valid_upto_s,rate_value,delFlagDesc"
	    columnNames="Rate Detail,Valid From,Valid Upto,Rate Value,Active"
	    columnLengths="40,15,15,10,10,10"
		hyperLinkdField="rate_details" primaryKeys="rate_cd"
		actionName="EquipmentUsageRateAction.action" task="edit"
		tableHeightInPx="300" 						
			searchPageResultName="show"
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	
	
	
	
	
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
