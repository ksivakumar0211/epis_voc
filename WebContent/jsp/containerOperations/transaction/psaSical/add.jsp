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
	
	<s:form action="PsaSicalAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
		
		<table>			
			
			
			<tr>
				
			  	<td><g:Fieldlabel text="Container No." isRequired="false" /></td>
			
				<td> 
				<s:fielderror fieldName="bean.container_no" /> 
				<s:textfield name="bean.container_no"  size="20"/>
				</td>
			</tr>
			
			<tr>
				<%-- <td><g:Fieldlabel text="Container Length" isRequired="false" /></td>
				<td> 
				<s:fielderror fieldName="bean.container_length_in_foot" /> 
				<s:textfield name="bean.container_length_in_foot"  size="20"/>
				</td> --%>
				
				<td><g:Fieldlabel text="Container&nbsp;size&nbsp;in&nbsp;foot" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.container_length_in_foot" /> 
						<s:select name="bean.container_length_in_foot" label="Container size (in foot)"
								list="containerLengthList" listKey="key" listValue="value" 
								headerKey="20" headerValue="20" 
						/>
				</td>
				
			</tr>
			
			
			<tr>
			<td><g:Fieldlabel text="VCN" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="wharfage_id"/>
					<g:Lookup lookupID="lookup_vcn"	
									fieldNames="calinv_vcn,vessel_no,vessel_name"
									columnNames="VCN,Vessel No,Vessel Name"
									textFieldNames="bean.vcn"
									actionName="PsaSicalAction.action" task="lookupVCN"
									lookupTitle="VCN" height="300" width="600"
					 /> 
	
			   </td>
			   </tr>
			   <tr>

				<td><g:Fieldlabel text="Actual Date In" isRequired="true" /></td>
				
				<td width="300">
				<s:fielderror fieldName="bean.in_date_time_s" /> 
				<s:textfield name="bean.in_date_time_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" id="start_date_id" />
			    <input 	type=button class=calB 	onclick="g_Calendar.show(event,'bean.in_date_time_s',true,'dd-mm-yyyy')">
				</td>
							
				<td><g:Fieldlabel text="Actual Date Out" isRequired="false" /></td>
				<td width="300">
				<s:fielderror fieldName="bean.out_date_time_s" />
				<s:textfield name="bean.out_date_time_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" id="end_date_id" onblur="countDays()" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.out_date_time_s',true,'dd-mm-yyyy')" >
				</td>
						
				</tr>
				
				<tr>
				
			  	<td><g:Fieldlabel text="Active" isRequired="false" /></td>
				
				<td>
				<s:fielderror fieldName="bean.active" /> 
						<s:select name="bean.active" label="active"
								list="activeYesNoList" listKey="key" listValue="value" 
							
						/>
				</td>
			</tr>
			
			</table>
			<!-- R1 End -->
			<table width="100%">
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.report.incident.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			</table>
		<br>
	</s:form>
	<%-- <table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Levy Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	 --%>
	<g:Grid tableLabel="Container added by this user after his/her last login"
	    fieldNames="container_no,container_length_in_foot,vcn,in_date_time_s,out_date_time_s"
		columnNames="Container No.,Container Length,VCN,Actual Date In,Actual Date Out"
		columnLengths="15,15,15,15,15"
		hyperLinkdField="container_no" primaryKeys="container_no"
		actionName="PsaSicalAction.action" task="edit" />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	
	
	

		
	<table width="100%">
		<tr>
			<td width="350" align="right"/>
			<td align="right">	          
				<g:QuickLink text="Back to Assessment Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
