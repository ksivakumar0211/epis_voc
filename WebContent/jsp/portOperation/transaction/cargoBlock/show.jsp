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
		
			    <s:form action="CargoBlockAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.cargoBlock.add" text="Click here to add new Cargo Block" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Cargo Block:"
			detailLinkAccessID="portOperation.transaction.cargoBlock.show.grid.hyperlink"
	        fieldNames="cargo_block_id,cargo_block_date,ia_ea_no,cargo_code,logsheet_id,logsheet_serial,dc_no,receive_id,blocking_from_dt,blocking_to_dt"
			columnNames="Cargo Block Id,Cargo Block Order Date,IA/EA No,Cargo Code,Log Sheet No,Log Sheet Serial,DC No,Receive Id,Blocking From,Blocking To"
			columnLengths="10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="cargo_block_id" primaryKeys="cargo_block_id"
			actionName="CargoBlockAction.action" task="edit" 
			tableHeightInPx="300" 	
			
			rootSearchActionName="CargoBlockAction.action"
			rootSearchActionTask="filteredShow"	 
	/>
	
	
			
			<!-- deleteLinkAccessID="port Operation. transaction.tollChargeEntryScreen.show.delete"
			deleteLink="TollChargeEntryScreenAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Toll Charge Entry"
			deleteLinkConfirmationMsg="Sure To Delete?"
			conditionalFormatting="status_flag:SEE,Draft,,Orange@SEE,Submit,,Blue"
			deleteLinkConditionColumnName="status_flag"
        	deleteLinkConditionColumnValue="Submit" -->
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
