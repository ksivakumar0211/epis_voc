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
		
			    <s:form action="SicalLineAction">
					<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.master.sicalLine.add" text="Click here to add new Sical Line" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Sical Line:"
			detailLinkAccessID="vessel.master.bowType.show.grid.hyperlink"
	        fieldNames="sical_line_code,sical_line_name,agentNm"
			columnNames="Sical Line No,Sical Line Name,Agent"
			columnLengths="10,20,10"
			hyperLinkdField="sical_line_code" 
			primaryKeys="sical_line_code"
			actionName="SicalLineAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"

	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
