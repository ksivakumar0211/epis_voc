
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
		
			    <s:form action="RentDemandNtGenMarshalingYardAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
				 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Rental Demand Note Generation (Marshaling Yard):"
	        fieldNames="demand_note_id,run_date,assessment_date,allotment_order_no,party_name,rent_amount,grand_total_amt"
			columnNames="Demand Note Id(RDN),Generation Date,Demand Date,Allotment Order No,Party Name,Rent Amount,Total Amount"
			columnLengths="10,10,10,15,15,10,10"	
			hyperLinkdField=""		
			primaryKeys="process_id,party_code,allotment_order_no,status_flag,demand_note_id"			
			actionName="RentDemandNtGenMarshalingYardAction.action" 
			gridID="licenseDemandNoteGenDtl_grid_id"
			task="" 
			tableHeightInPx="280"			
		/>
		
		
	<table width="100%">
		<tr>
		</tr>
		<tr>
		</tr>
			<tr>
					<td align="center">
			 		<div id='confirmStatus'>
			 		 <g:MultiEntryButton task="confirmBatch" buttonId="confirmButton"
	 		 			buttonId="cargoOperation.transaction.rentDemandNtGenMY.confirm" buttonLabel="Save" gridID="licenseDemandNoteGenDtl_grid_id" classStyle = "button_example"/>
				
					<g:MultiEntryButton task="deleteBatch" buttonId="confirmButton"
	 		 			buttonId="cargoOperation.transaction.rentDemandNtGenMY.reject" buttonLabel="Cancel" gridID="xxxx" classStyle = "button_example"/>
					</div>
					<td>
			</tr>
		</table>
		
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
