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
		
			    <s:form action="ShippingBillAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
					
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.shippingBill.add" text="Click here to add new Shipping Bill" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Shipping Bill:"
			detailLinkAccessID="portOperation.application.shippingBill.show.grid.hyperlink"
	        fieldNames="sb_no,sb_date_s,gross_quantity,unitOfQuantityDesc,total_fob_value,exporter_name,statusFlagDesc"
			columnNames="SB No,SB Date,Gross Quantity,Unit Of Quantity,Total FOB Value,Exporter Name,Status"
			columnLengths="10,10,10,10,10,10,10"
			hyperLinkdField="sb_no" primaryKeys="chpoe05_document_number,chpoe05_ammend_number"
			actionName="ShippingBillAction.action" task="edit" 
			tableHeightInPx="290" 		
			
			deleteLinkAccessID="portOperation.application.shippingBill.show.delete"
			deleteLink="ShippingBillAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Shipping Bill"
			deleteLinkConfirmationMsg="Sure To Delete?"
			deleteLinkConditionColumnName="statusFlagDesc"
			deleteLinkConditionColumnValue="Submit"
			
			rootSearchActionName="ShippingBillAction.action"
			rootSearchActionTask="filteredShow"				
			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
			
			extraHyperLinks="ShippingBillAction.action,generateReport,Generate Report,Do you want to Generate Report?,portOperation.application.shippingBill.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag,D"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
