<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
    	<tr>
		    <td align="right">
		    
		    <s:form action="SicalOutAction">
				<s:hidden name="task" value="uploadSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
			<g:QuickLink linkAccessId="containerOperations.transaction.sicalOut.add" text="Click here to add new Sical Out" 
				     task="upload" />	
				
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="Sical Out:"
			 detailLinkAccessID="containerOperations.transaction.sicalOut.hyperlink"
	         fieldNames="tran_date_s,container_no,container_size,loading_status,sical_out_date_time_s,sical_landing_date_time_s,sical_voyage_no,sical_vessel_name,sical_line_code,sical_line_name"
	         columnNames="Transaction Date,Container No,Container Size,Loading Status,Sical Out Date,Sical Landing Date,Voyage,Vessel Name,Line Code,Line Name"
	         columnLengths="10,10,5,5,10,10,7,15,5,20"
			 hyperLinkdField="tran_date_s" 
			 primaryKeys="cto_srl_no"
			 actionName="SicalOutAction.action" 
			 task="edit" 
			 tableHeightInPx="300" 						
			 
			 rootSearchActionName="SicalOutAction.action"
			 rootSearchActionTask="filteredShow"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>