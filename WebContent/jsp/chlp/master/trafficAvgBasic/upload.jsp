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
 <g:PopupMessage height="100" width="40" top="70" left="140"/>
 <jsp:include page="/jsp/common/headerForUpload.jsp"  />

<s:form action="TrafficAvgBasicAction" enctype="multipart/form-data" method="POST">

	<s:hidden name="task" value="uploadSave" />
	<table>
		<tr>
	<!-- Browse Button -->
			<td><g:Fieldlabel text="Traffic Average Basic XML file" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.xmlPath" labelposition="left"
			     requiredposition="right" />
				<s:file name="bean.xmlPath" size="50"  label="File"/>
			</td>
		</tr>
	</table>
	<table width=100% >
		<tr>
			<td align=right>
				<g:SubmitButton buttonId="chlp.master.trafficAvgBasic.upload" 
								buttonLabel="Upload"/>
			</td>
		</tr>
	</table>
  	<jsp:include page="/jsp/common/showFileUploadErrorMessage.jsp"  />
</s:form>
<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Traffic Average Basic Show" 
			                 task="show" />	          
			</td>
		</tr>
</table>
</body>
</html>
