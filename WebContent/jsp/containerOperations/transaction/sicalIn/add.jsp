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

<s:form action="SicalInAction" enctype="multipart/form-data" method="POST">

	<s:hidden name="task" value="uploadSave" />
	
<!-- The following code is blocked by Achintya on 15012013
Reason: Page Orientation altered as per Susim Da... -->
<!-- 
<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:100px">
	<H2>File upload</H2>
	 -->
	 <!-- Achintya End - 15012013 -->
	<table>
		<!-- Achintya Start - 15012013 
		Reason: New Filed added and alter page orientation as per Susim Da. -->		
		<!-- R1 Start -->
		<tr>
			<td width="100px"><g:Fieldlabel text="Operator" /></td>
			<td>
				<s:fielderror fieldName="bean.terminal_operator" />
			    <s:select name="bean.terminal_operator" label="Operator"
					list="terminalOperatorDesc" listKey="key" listValue="value" headerKey="SICAL"
					onblur="terminalOperatorChng()"
				/>
				<s:hidden name="sicalOutEBean.terminal_operator" />
			</td>
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Date" /></td>
			<td>
				<s:fielderror fieldName="bean.sical_in_date_s" />
			    <s:textfield name="bean.sical_in_date_s" size="11" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.sical_in_date_s',true,'dd-mm-yyyy')">
	
			
			<!-- Priyanka Starts: -->
				<%
				String dtPicker=request.getSession().getAttribute("dtPicker").toString();
				if(dtPicker.equalsIgnoreCase("show"))
				{
				%>
		<!--  		<input type=button class=calB onclick="g_Calendar.show(event,'bean.sical_in_date_s',false,'dd-mm-yyyy')">
				-->
				<%
				}
				%>
			<!-- Priyanka Ends: -->	
			</td>
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<!-- Achintya End - 15012013 -->
		<tr>
	<!-- Browse Button -->
			<td><g:Fieldlabel text="CTI File" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.path" labelposition="left"
			     requiredposition="right" />
				<s:file name="bean.path" size="50"  label="File" accept="text/cti" />
			</td>
		</tr>
		<!-- R3 End -->
		<!-- R4 Start -->
		<tr>
			<!-- Browse Button -->
			<td><g:Fieldlabel text="CTO File" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="sicalOutEBean.path" labelposition="left"
			     requiredposition="right" />
				<s:file name="sicalOutEBean.path" size="50"  label="File" accept="text/cto" />
			</td>
		</tr>
		<!-- R4 End -->
	</table>
	<!-- The following code is blocked by Achintya on 15012013
	Reason: Page Orientation altered as per Susim Da... -->
	<!--
	</div>	 
	</div></div>
	 -->
	 <!-- Achintya End - 15012013 -->
	 
	<table width=100% >
		<tr>
			<td align=center>
				<g:SubmitButton buttonId="containerOperations.transaction.sicalIn.add.save" 
								classStyle="button_example" buttonLabel="Process"/>
			</td>
		</tr>
	</table>
   <jsp:include page="showErrorMessage.jsp" />
</s:form>




</body>
<script>
terminalOperatorChng();
function terminalOperatorChng()
{	 document.forms[0].elements['sicalOutEBean.terminal_operator'].value=document.forms[0].elements['bean.terminal_operator'].value;
     
}
</script>
</html>
