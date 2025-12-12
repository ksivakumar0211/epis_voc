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
		
			    <s:form action="ServicesAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
	 
		    </td>
	    </tr>
    </table>
    
    <g:Grid tableLabel="Services"
	    fieldNames="container_no,cont_log_srlno,log_sheet_no,vcn,agent_cd,transaction_type_id,rate,from_date_s"
		columnNames="Container No,Cont Log Srl No,Log Sheet No,VCN,Agent Code,ID,Rate,Date"
		columnLengths="13,13,13,10,10,10,10,15"
		hyperLinkdField="container_no" primaryKeys="transaction_no"
		actionName="ServicesAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="ServicesAction.action"
		rootSearchActionTask="filteredShow"
	
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
