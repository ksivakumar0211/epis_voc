<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
    	<tr>
		    <td align="right">
		    
		    <s:form action="EdiGenAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="EDI Generation:"
			detailLinkAccessID=""
	        fieldNames="ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,edi_amt"
			columnNames="CFS No,Vessel No,Vessel Name,Agent Category,Agent Code,Agent,EDI Amount"
			columnLengths="12,7,10,5,8,20,7"
			hyperLinkdField="ref_tran_no" 
			primaryKeys="ref_tran_no"
			actionName="EdiGenAction.action" task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="EdiGenAction.action"
			rootSearchActionTask="filteredShow" 
			
			extraHyperLinks="EdiGenAction.action,editSave,EDI Generation,Do you want to Generate EDI?,finance.transaction.edigen.show.grid.hyperlink,Click to Generate EDI"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="dummy,no"
	/> 
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>