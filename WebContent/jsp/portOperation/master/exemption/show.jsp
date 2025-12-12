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
		
			    <s:form action="ExemptionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.exemption.add" text="Click here to Add new Exemption" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Exemption:"
			detailLinkAccessID="portOperation.master.exemption.show.grid.hyperlink"
	        fieldNames="man_code,exemp_desc,exemp_from_date_s,exemp_pct,exemp_service_code_desc"
			columnNames="Exemption Code,Description,Effective Date,Exemption Percentage,Service Type"
			columnLengths="20,20,20,20,20"
			hyperLinkdField="man_code" primaryKeys="exemption_code"
			actionName="ExemptionAction.action" task="edit" 
			tableHeightInPx="300" 									
			
			searchPageResultName="show"
				
			/>
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"	 -->
				
			<!-- searchPageResultName="show"			 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
