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
	<s:form action="LevyAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />		
		
		<table>
		    <!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="bean.levy_class_cd" />		
		    <!-- PK Filed (Hidden) - End -->
			<tr>
				<td><g:Fieldlabel text="Services" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.service_cd" /> 
				<s:textfield name="bean.service_desc"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.service_cd" />
				<g:Lookup 
						  lookupID="lookup_service"
				          fieldNames="service_desc,service_cd"
						  columnNames="Service Name"
					      textFieldNames="bean.service_desc,bean.service_cd"
					      actionName="LevyAction.action" task="lookupService" 
					      lookupTitle="Service"
					      height="300"
					      width="610"
					      />
 						 <!--  
 						 paramLists="bean.emp_id,bean.gender,bean.name" 
						  paramFieldNames="Emp Id,Gender,Emp Name"	
 						  highlightedColumnName="dept_name"
					      highlightedColumnValue="Hardware" -->

			</td>
				
	
				<!-- Priyanka Commented :starts-->
				<!--td><g:Fieldlabel text="Vessel Type" isRequired="true" /></td-->
				<!-- Priyanka Commented :ends-->
				<!-- Priyanka Added :starts-->
				<td><g:Fieldlabel text="Vessel Type" isRequired="false" /></td>
				<!-- Priyanka Added :ends-->
				<td>
				<s:fielderror fieldName="bean.vsl_type_cd" /> 
				<s:textfield name="bean.vsl_type_name"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.vsl_type_cd" />
				<g:Lookup 
						  lookupID="lookup_VesselType"
				          fieldNames="vsl_type_name,vsl_type_cd"
						  columnNames="Vessel Type"
					      textFieldNames="bean.vsl_type_name,bean.vsl_type_cd"
					      actionName="LevyAction.action" task="lookupVesselType" 
					      lookupTitle="VesselType"
					      height="300"
					      width="400"
					      />
 						 <!--  
 						 paramLists="bean.emp_id,bean.gender,bean.name" 
						  paramFieldNames="Emp Id,Gender,Emp Name"	
 						  highlightedColumnName="dept_name"
					      highlightedColumnValue="Hardware" -->

			</td>
				
			</tr>
			
			
			<!-- R1 End -->
			<!-- R2 Start -->
			
			<tr>
				<td><g:Fieldlabel text="Levy ClassDetails" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.levy_class_details" /> 
					<s:textfield name="bean.levy_class_details" size="22" maxlength="22"/> 
				</td>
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
					<g:SubmitButton buttonId="vessel.master.levy.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Levy Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>