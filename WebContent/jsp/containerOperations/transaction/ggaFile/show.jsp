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
		    
		    <s:form action="GgaFileAction">
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
				<s:hidden name="task" value="add" />
			</s:form>
			
			<g:QuickLink linkAccessId="containerOperations.transaction.ggaFile.show" 
						 text="Click here to generate GGA File" 
				         task="add" 
			/>	
				
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="GGA Data:"
			detailLinkAccessID="containerOperations.transaction.ggaFile.hyperlink"
	        fieldNames="tran_date_s,container_no,container_size,loading_status,gate_in_date_time_s,sical_in_date_time_s,sical_line_code,sical_line_name"
			columnNames="Transaction Date,Container&nbsp;No,Container Size,Loading&nbsp;Status,Gate In ,Sical&nbsp;In&nbsp;Date,Line&nbsp;Code,Line&nbsp;Name"
			columnLengths="10,10,5,5,10,10,5,20"
			hyperLinkdField="tran_date_s" 
			primaryKeys="gga_srl_no"
			actionName="GgaFileAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="GgaFileAction.action"
			rootSearchActionTask="filteredShow"	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>