<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<script language="javascript">
	
    /*   Calling for impose Max Length. */
    function imposeMaxLength(Object, MaxLen)
    {
      if(((Object.value.length+1) > MaxLen)){
       alert('Please Do Not Enter More than ' + MaxLen + 'characters');
       Object.focus();
       return false;
      }
    }
	 
	</script>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CHLPShowcauseNPunishAction" enctype="multipart/form-data" method="POST">
	
	            <s:hidden name="task" value="editSave" />
	            <s:hidden name="pk" value="" />
		
		<table>	
		    <!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="longAbsentBean.long_absent_id" />
		    <s:hidden name="bean.showcause_id" />
		    <!-- PK Filed (Hidden) - End -->
						
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Employee Number" isRequired="false" /></td>
				<td width = "350">
					<s:textfield name="longAbsentBean.employee_roll" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Show Cause Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.show_cause_date_s" />
					<s:textfield name="bean.show_cause_date_s" readonly="true"/>
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.show_cause_date_s',false,'dd-mm-yyyy')">
				</td>					
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Reason For Absent" isRequired="false" /></td>
				<td width = "350">
					<s:fielderror fieldName="bean.reason_for_absent" /> 
					<s:textarea name="bean.reason_for_absent" rows="20" cols="40" onkeypress="imposeMaxLength(this,250)" />
				</td>
				
				<td><g:Fieldlabel text="Action Taken" isRequired="false" /></td>
				<td width = "350">
					<s:fielderror fieldName="bean.action" />
					<s:textarea name="bean.action" rows="20" cols="40" onkeypress="imposeMaxLength(this,250)"/>
				</td>
			 </tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.act_deact_flag" label="Active"
						list="actDeactFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R3 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.transaction.showcausenpunish.edit.save" buttonLabel="Show Cause" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Employee Long Leave Details Show"
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>