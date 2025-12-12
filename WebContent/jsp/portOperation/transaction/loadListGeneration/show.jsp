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
		
			    <s:form action="LoadListGenerationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.loadListGeneration.add" text="Click here to add new Load List Generation" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Load List Generation:"
			detailLinkAccessID="portOperation.transaction.loadListGeneration.show.grid.hyperlink"
	        fieldNames="load_list_id,vcn,cargo_source,ia_ea_no,item_no,store_order_id,loc_name,sb_no,sb_dt_s,cargo_desc,qty,uom,status"
			columnNames="Load List ID,VCN,Cargo Source,IA/EA No,Item No,Store Order ID,Location,SB No,SB Date,Cargo,Qty,UOM,Status"
			columnLengths="7,10,6,7,6,7,9,7,7,7,6,7,6"
			hyperLinkdField="load_list_id" primaryKeys="load_list_id"
			actionName="LoadListGenerationAction.action" task="edit" 
			tableHeightInPx="260" 		
			
			deleteLinkAccessID="portOperation.transaction.loadListGeneration.show.delete"
			deleteLink="LoadListGenerationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Gate In"
			deleteLinkConfirmationMsg="Sure To Delete?"
			deleteLinkConditionColumnName="status"
			deleteLinkConditionColumnValue="Submit"
			
			rootSearchActionName="LoadListGenerationAction.action"
			rootSearchActionTask="filteredShow"				
			
			conditionalFormatting="status:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
