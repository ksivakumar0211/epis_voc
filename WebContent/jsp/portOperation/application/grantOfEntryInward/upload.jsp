<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
 <g:PopupMessage height="100" width="40" top="70" left="140"/>
 <jsp:include page="headerForUpload.jsp" />

<s:form action="GrantOfEntryInwardAction" enctype="multipart/form-data" onsubmit="return fn()" method="POST">

	<s:hidden name="task" value="uploadSave" />
	
	

<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:100px">
	<H2>XML upload</H2>
	
	<table>
		<tr>
	<!-- Browse Button -->
			<td><g:Fieldlabel text="Grant Of Entry Inward XML file" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.xmlPath" labelposition="left"
			     requiredposition="right" />
				<s:file name="bean.xmlPath" size="50"  label="File"/>
			</td>
		</tr>
	</table>
	</div>

	
	
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right>
				<g:SubmitButton buttonId="portOperation.application.grantOfEntryInward.upload" 
								buttonLabel="Upload"/>
			</td>
		</tr>
	</table>
   <jsp:include page="showFileUploadErrorMessage.jsp" />
</s:form>




</body>
</html>

<script>
function fn()
{	
	var fileSelect = document.forms[0].elements['bean.xmlPath'].value;		
		if(fileSelect == 0)
		{
			alert("XML File must be Selected.");
			return false;
		}			
}


</script>