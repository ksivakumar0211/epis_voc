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
			    <s:form action="CFSGenerationAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				
				<g:QuickLink linkAccessId="containerOperation.transaction.cfsGeneration.add" 
			    			 text="Click here to add new CFS Generation" 
				     		 task="add" />
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="CFS Generation:"
					detailLinkAccessID="containerOperation.transaction.cfsGeneration.show.grid.hyperlink"
			        fieldNames="cfs_no,demand_note_id,party_name,demand_note_gen_date_s,payable_date_s"
					columnNames="CFS No,Demand Note ID,Party,From Date,To Date"
					columnLengths="10,10,20,7,7"
					hyperLinkdField="cfs_no" 
					primaryKeys="cfs_no"
					actionName="CFSGenerationAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					rootSearchActionName="CFSGenerationAction.action"
					rootSearchActionTask="filteredShow"
					
							
			/>
			
<!-- 			fieldNames="cfs_no,demand_note_id,demand_note_gen_date_s,payment_date_s,payable_date_s,party_name,sical_line_code_name,penalty_days,penalty_amt,grand_total_amt" -->
<!-- 			columnNames="CFS No,Demand Note Id,Generation Date,Payment Date,Payable Date,Party,Line,Penalty Days,Penalty Amount,Grand Total" -->
<!-- 			columnLengths="10,10,10,10,10,15,15,5,5,5" -->
			
			
			<g:PopupMessage height="120" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>