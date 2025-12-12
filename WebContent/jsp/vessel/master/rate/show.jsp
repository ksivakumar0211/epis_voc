<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
request.getSession().setAttribute("COPYROW", "null");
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
		
			    <s:form action="RateAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink  text="Click here to add new Rate" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Rate:"
			fieldNames="rate_cd,service_type_desc,service_desc,rate_details,valid_from_s,valid_upto_s,delFlagDesc"
			columnNames="Rate Code,Service Type,Service,Rate Description,Valid From,Valid Upto,Active"
			columnLengths="10,10,10,10,10,10,10,20"
			hyperLinkdField="rate_cd" primaryKeys="rate_cd"
			actionName="RateAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			extraHyperLinks="RateAction.action,copyRow,Click to review,Do you want to Copy Row from existing one?,vessel.master.rate.show.grid.hyperlink,Click to Copy Row from existing one"
			extraHyperLinksWidth="8"
			extraHyperLinksColumnConditions="delFlagDesc,No"
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			
		
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
