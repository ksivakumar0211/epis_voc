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
 <jsp:include page="headerForUpload.jsp" />

<s:form action="PermitIssueAction" enctype="multipart/form-data" method="POST">

	<s:hidden name="task" value="uploadSave" />
	
	

<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:100px">
	<H2>Image upload</H2>
	
	<table>
		<tr>
	<!-- Browse Button -->
			<td><g:Fieldlabel text="Image Upload file" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="photoBean.picPath" labelposition="left"
			     requiredposition="right" />
				<s:file name="photoBean.picPath" size="50"  label="File"/>
			</td>
		</tr>
	</table>
	</div>

	
	
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right>
				<%-- <g:SubmitButton buttonId="portOperation.transaction.permitIssue.upload" 
								buttonLabel="Upload" />  --%>
				<g:SubmitButton buttonId="portOperation.application.cancellationOfRotationNo.upload" 
								buttonLabel="Upload" />
			</td>
		</tr>
	</table>
   <jsp:include page="showFileUploadErrorMessage.jsp" />
</s:form>


</body>
</html>
