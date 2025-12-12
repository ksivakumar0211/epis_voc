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
		
			    <s:form action="CHDEndorsementAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
					<g:QuickLink linkAccessId="chlp.transaction.endorsement.add" text="Click here to add new Endorsement" 
				     task="add" />		
				</s:form>
				
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Endorsement:"
			detailLinkAccessID="chlp.transaction.endorsement.show.grid.hyperlink"
	        fieldNames="tran_no,tran_dt_s,levy_cd,act_qty,amt"
			columnNames="Transaction Number,Date of Transaction,Levy Code,Actual Quantity,Levy Amount (INR)"
			columnLengths="20,20,18,20,20"
			hyperLinkdField="tran_no" 
			primaryKeys="tran_no"
			actionName="CHDEndorsementAction.action" 
			task="edit" 
			tableHeightInPx="280"
			
			rootSearchActionName="CHDEndorsementAction.action"
			rootSearchActionTask="filteredShow"
	/>

	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>