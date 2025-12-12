<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String flag=(String)request.getSession().getAttribute("SHOW");
%>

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
		
			    <s:form action="CreditNoteAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
		<%
		if(flag.equals("show"))
		{
		%>
			    <g:QuickLink linkAccessId="vessel.transaction.CreditNote.add" text="Click here to add new Credit Note" 
				     task="add" />	
		<%
		}
		%>		     	 
		    </td>
	    </tr>
    </table>
	
	
	<g:Grid tableLabel="Credit Note:"
		detailLinkAccessID="vessel.transaction.CreditNote.show.grid.hyperlink"
	  	fieldNames="refund_order_no,agent,vessel_no,vessel_name,gl_code,gl_description,credit_note_amt,grand_tot_amt" 
		columnNames="Refund Order No.,Agent,Vessel No,Vessel Name,Income Code,Income Desc,Amount,Total Amount"
		columnLengths="10,20,7,10,10,15,10,10"
		hyperLinkdField="refund_order_no" primaryKeys="credit_note_no"
		actionName="CreditNoteAction.action" task="edit" 
		tableHeightInPx="300" 	
		conditionalFormatting="approvalStatus:SEE,Yes,,Green@SEE,No,,Red"
		rootSearchActionName="CreditNoteAction.action"
		rootSearchActionTask="filteredShow"	
		
		extraHyperLinks="CreditNoteAction.action,printReport,Print Report,Do you want to generate print report of Credit Note?,vessel.transaction.CreditNote.show.grid.hyperlink.CreditNote,Click here to generate Credit Note Report"
		extraHyperLinksWidth="16"
		extraHyperLinksColumnConditions="dummy,no"
		
	 />
	 
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
