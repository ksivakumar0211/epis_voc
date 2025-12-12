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
		
			    <s:form action="BerthWiseGangAllotmentAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="chlp.transaction.berthWiseGangAllotment.add" 
			    			  	text="Click here to add new Berth Wise Gang Allotment" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>

			<g:Grid tableLabel="Berth Wise Gang Allotment:"
					detailLinkAccessID="chlp.transaction.berthWiseGangAllotment.show.grid.hyperlink"
			        fieldNames="gang_number,indent_code,type_of_indent,mode_of_operation_name,berth_name,date_of_allotment_s"
					columnNames="Gang Number,Indent Code,Indent Type,Mode of Operation,Berth,Date of Allotment"
					columnLengths="10,10,10,10,10,10"
					hyperLinkdField="gang_number" 
					primaryKeys="berth_gang_allot_id"
					actionName="BerthWiseGangAllotmentAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					conditionalFormatting="status_flag_desc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approve,,Green@SEE,Reject,,Red@SEE,Return,,Brown"
					
					rootSearchActionName="BerthWiseGangAllotmentAction.action"
					rootSearchActionTask="filteredShow"
				
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>