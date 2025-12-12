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
		
			    <s:form action="TrafficDAAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
				</s:form>
		
			    <!-- g:QuickLink linkAccessId="chlp.master.trafficDA.upload" text="Click here to upload new Traffic DA"
				     task="upload" />	 -->	 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Traffic DA:"
			fieldNames="da_effective_date_s,da_percentage,delFlagDesc"
			columnNames="DA Effective Date,DA Percentage,Active"
			columnLengths="10,10,10"
			hyperLinkdField="NA" primaryKeys="da_effective_date_s"
			actionName="TrafficDAAction.action" task="edit"
			tableHeightInPx="300" 						
			rootSearchActionName="TrafficDAAction.action"
			rootSearchActionTask="filteredShow" 
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
