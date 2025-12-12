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
	<s:form action="PilotAction"  method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		
		<table>
		    <!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="bean.pilot_cd" />		
		    <!-- PK Filed (Hidden) - End -->
		    <!-- priyanka added :starts -->		
			<!-- R0 Start -->
			<tr>
<%-- 				<td><g:Fieldlabel text="Pilot Code" isRequired="true" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 					<s:fielderror fieldName="bean.man_code" />  --%>
<%-- 					<s:textfield name="bean.man_code" size="10" maxlength="10"/>  --%>
<!-- 				</td> -->
	
				<td><g:Fieldlabel text="Pilot Type" /></td>
				<td>
					<s:select name="bean.man_code" label="Pilot Type"
						list="pilotTypeDesc" listKey="key" listValue="value" headerKey="C"
					/>
				</td>
			</tr>
			<!-- R0 End -->
		<!-- priyanka added :ends -->				
			<!-- R1 Start -->
			<tr>
				
				<td><g:Fieldlabel text="Pilot Name" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.pilot_nm" /> 
				    <s:textfield name="bean.pilot_nm" size="40" maxlength="30" />
				</td>	
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R2 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton  buttonId="vessel.master.pilot.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Pilot Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>