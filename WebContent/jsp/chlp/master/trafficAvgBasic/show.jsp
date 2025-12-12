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
		
			    <s:form action="TrafficAvgBasicAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
				</s:form>
		
			    <!-- g:QuickLink linkAccessId="chlp.master.trafficAvgBasic.upload" text="Click here to upload new Traffic Average Basic"
				     task="upload" />	 -->	 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Traffic Average Basic:"
			fieldNames="changedate_s,basic1,basic2,basic3,basic4,basic5,basic6,basic7,basic8,basic9,basic10,delFlagDesc"
			columnNames="Change Date,Basic1,Basic2,Basic3,Basic4,Basic5,Basic6,Basic7,Basic8,Basic9,Basic10,Active"
			columnLengths="10,5,5,5,5,5,5,5,5,5,5,10"
			hyperLinkdField="NA" primaryKeys="changedate_s"
			actionName="TrafficAvgBasicAction.action" task="edit"
			tableHeightInPx="300" 						
			rootSearchActionName="TrafficAvgBasicAction.action"
			rootSearchActionTask="filteredShow" 
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
