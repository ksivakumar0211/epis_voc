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
	<s:form action="AdvancedContainersAction">
        <s:hidden name="task" value="addSave" />
        <s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
   </s:form>
    <br>
   <br>
    
    
    <g:Grid tableLabel="Advanced Containers"
	    fieldNames="container_no,container_length_in_foot,vcn,agent_name,cont_log_srlno,log_sheet_no,in_date_time_s,out_date_time_s"
		columnNames="Container No,Length,VCN,Agent,Cont. Srl No,Log Sheet No,Date In,Date Out"
		columnLengths="13,6,10,20,10,15,15"
		hyperLinkdField="container_no" primaryKeys="cont_log_srlno,log_sheet_no,container_no"
		actionName="AdvancedContainersAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="AdvancedContainersAction.action"
		rootSearchActionTask="filteredShow"
					
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
