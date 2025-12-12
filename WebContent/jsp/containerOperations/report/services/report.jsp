<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report" value="reports\containerOperations\services\service.rptdesign" />

				<table cellpadding="2" cellspacing="2">
				<tr>
			<td width="200"><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.agent_name" /> 
					<s:textfield name="bean.agent_name" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="agent_name_id"/>
					<s:hidden name="bean.agent_cd" id="agent_cd_id"/>
					<g:Lookup lookupID="lookup_Agent"	
									fieldNames="agent_name,agent_cd"
									columnNames="Agent,Agent Code"
									textFieldNames="bean.agent_name,bean.agent_cd"
									actionName="AssessmentAction.action" task="lookupAgent"
									lookupTitle="Agent" height="300" width="400" />
			   </td>
			   
			   <td width="200"><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox" id="vcn_id"/>
					<g:Lookup lookupID="lookup_VCN"
									fieldNames="vcn,vessel_number,vessel_name"
									columnNames="VCN,Vessel Number,Vessel Name"
									textFieldNames="bean.vcn"
									actionName="AssessmentAction.action" task="lookupVCN"
									lookupTitle="VCN" height="300" width="400" 
									paramFieldNames="Agent"
					     			paramLists="bean.agent_cd"
					     			/>
			   </td>
			
			</tr>
			<tr>
			<td><g:Fieldlabel text="Container" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.container_no" /> 
					<s:textfield name="bean.container_no" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="container_id"/>
					<s:hidden name="bean.cont_log_srlno"/>
					<s:hidden name="bean.log_sheet_no"/>
					<s:hidden name="dtlBean.container_length_in_foot"/>
					<s:hidden name="is_assest"/>
					<g:Lookup lookupID="lookup_container"	
									fieldNames="container_no,is_assest,cont_log_srlno,log_sheet_no,container_length_in_foot,in_date_time_s,out_date_time_s,hazardous,hazardous"
									columnNames="Container No.,Assessment Status,Container Log SrlNo.,Log Sheet No.,Container size(foot)"
									textFieldNames="bean.container_no"
									actionName="AssessmentAction.action" task="lookupContainer"
									lookupTitle="Agent" height="300" width="800" 
									paramFieldNames="Agent,VCN"
									paramLists="bean.agent_cd,bean.vcn"
									/>
			   </td>
			   
			   
			   
					<td><g:Fieldlabel text="Endorsement No."  isRequired="true" /></td>
					<s:fielderror fieldName="asst" /> 
					<td>
						<input type="text" name="asst" size="20" /> 								
										
					
					<g:Lookup lookupID="lookup_endorsment"	
									fieldNames="assessment_no,vcn,agent_name,container_no"
									columnNames="Endorsement No.,VCN,Agent Name,Container No."
									textFieldNames="asst"
									actionName="AssessmentAction.action" task="lookupEndorsement"
									lookupTitle="Agent" height="300" width="800" 
									paramFieldNames="VCN,Agent,Container No"
									paramLists="bean.vcn,bean.agent_cd,bean.container_no"
									/>
				</td>
			   </tr>
				
				
				
				
				
					
			
				
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();">
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		var asst = document.forms[0].elements['asst'].value;
		
		
		if(asst == '')
		{
			alert("Endorsement Number is required.");
			return false;
		}
		
		return;
	}
</script>
</html>
