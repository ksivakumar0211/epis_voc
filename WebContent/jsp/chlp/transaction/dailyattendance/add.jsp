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
	<s:form action="CHLPDailyAttendanceAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
			
		<table>
			<tr>
				<td width="200"><g:Fieldlabel text="Attendance Type" isRequired="false" /></td>
				<td width="300">
				    <s:fielderror fieldName="procChoice" /> 
				    <s:select name="procChoice" label="procChoice"
								list="procChoiceDesc" listKey="key" listValue="value" headerKey="S" onchange="changeFields()"
					/>
				</td>
			</tr>
			<tr>
				<td width="200"><g:Fieldlabel text="File" isRequired="false" /></td>
				<td width="300">
				    <s:fielderror fieldName="uploadFile" /> 
				    <s:file name="uploadFile" size="50" />
				</td>
			</tr>
			
		</table>
		
		<div id=manual>
		<table>	
			<tr>
				<td><g:Fieldlabel text="Shift Start" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="dateTime" />
					<s:textfield name="dateTime" readonly="true" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'dateTime',true,'dd-mm-yyyy')">
				</td>			
			 </tr>
			 		
			<tr>
				<td><g:Fieldlabel text="Roll Number" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="emp_roll" /> 
					<s:textarea name="emp_roll" rows="20" cols="20"/>
				</td>
				
			 </tr>
		</table>		
		</div>

		<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;' id=manualNote>
		<table width="100%">
		<tr>
		<td align="left" style='color: #C85A17; font-family: sans-serif;font-size: 10px;'>
		N.B :  1)  Enter only Roll Number
		<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		2) Each Entry of Roll Number Press Key Enter
		<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		3)   Avoid to use Special Character 
		</td>
		</tr>  
		</table>
	   </div>

		
		
		<table>	
			 		
		<!-- R1 Start -->					
			<tr>
			    <td><g:Fieldlabel text="Process Daily Attendance" isRequired="false" /></td>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.transaction.dailyattendance.add.save" buttonLabel="Process" />
				</td>
			</tr>
			
	  <!-- R1 End -->		
			<!-- R2 Start -->

			<!-- R2 End -->
			
			
		</table>
		<br>
	</s:form>
		
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
function changeFields(){
	var pc = document.forms[0].elements['procChoice'].value;
	if(pc=='M'){
		document.getElementById('manual').style.display='block';
		document.getElementById('manualNote').style.display='block';
		}		
	else {
		document.getElementById('manual').style.display='none';
		document.getElementById('manualNote').style.display='none';
	}
}
changeFields();
</script>
</html>