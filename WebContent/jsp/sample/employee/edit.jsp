

<%@page import="java.net.URLEncoder"%>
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

<a name="top"></a><a href="#dependent">dependent</a>&nbsp&nbsp<a href="#skil">skil</a>
<s:form action="EmployeeAction" enctype="multipart/form-data" method="POST">
    <s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />

	<table>

		<tr>
			<td><g:Fieldlabel text="Emp ID" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.emp_id" /> 
				<s:textfield name="bean.emp_id" size="50" cssClass="rightToLeftReadOnlyTextBox" readonly="true"/> 
			</td>

			<td><g:Fieldlabel text="Emp Name" isRequired="true" /></td>
			<td>
			    <s:fielderror><s:param>bean.name</s:param></s:fielderror> 
			    <s:textfield name="bean.name" size="50" cssClass="readOnlyTextBox" readonly="true"/>
			</td>

		</tr>

		<tr>
			<td><g:Fieldlabel text="Department" isRequired="false" /></td>
			<td>
				
				<s:textfield name="bean.dept_name" 
							 readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.dept_no"></s:hidden>
				<g:Lookup 
						  lookupID="lookup_dept"
				          fieldNames="dept_name,dept_no"
						  columnNames="Dept Name"
					      textFieldNames="bean.dept_name,bean.dept_no"
					      actionName="EmployeeAction.action" task="lookupDept" 
						  paramLists="bean.emp_id,bean.gender,bean.name" 
						  paramFieldNames="Emp Id,Gender,Emp Name"					      
					      lookupTitle="Detartment"
					      height="200"
					      width="200" />			
					      </td>

			<td><g:Fieldlabel text="Gender" isRequired="false" /></td>
			<td><s:select name="bean.gender" label="Gender"
				list="genderList" listKey="key" listValue="value" headerKey="N"
				headerValue="Select" /></td>
		</tr>
	    <tr>
			<td><g:Fieldlabel text="Bio Data" isRequired="false" /></td>
			 <td colspan="2" >
			 <s:file name="bean.biodata" label="File"/>
			 
			 <a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.emp_id"/>$<s:property value="bean.biodata_server_path"/>']])"  >
			 	<s:property value="bean.biodata_server_path"/>
			 </a>
 			 <s:hidden name="bean.biodata_server_path"/>

			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Birth Cert" isRequired="false" /></td>
			 <td colspan="3" >
			 <s:file name="bean.brit_cert" label="File"/>
			 
			 <a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.emp_id"/>$<s:property value="bean.brit_cert_file"/>']])"  >
			 	<s:property value="bean.brit_cert_file"/>
			 </a>
			 <s:hidden name="bean.brit_cert_file"/>
			</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="DOB" isRequired="false" /></td>
		<td>
			<s:textfield name="bean.dob_s"/>
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.dob_s',true,'dd-mm-yyyy')">
		</td>
		</tr>		
		
		<tr>
			<td colspan="4" align="right"><s:submit value="Save" /></td>
		</tr>
	</table>
</s:form>

 
<table width="100%">
<!--
         NOTE :TO USE  g:QuickLink tag you must have a FORM in that page 
               and this form must have 2 hidden field  name="task" and name="pk"
               g:QuickLink can be places inside or outside this form.
               you can have any number of g:QuickLink tag in that page against that single FORM
 
-->
<tr>
	<td align="right">	          
		<g:QuickLink text="Add new Dependent" 
	                 task="addDependent" params="bean.emp_id,bean.name" />	          
	</td>
</tr>
</table>
<a  name="dependent" href="#top">Top</a>
	<g:Grid 
		tableLabel="Dependent:"
		fieldNames="name,gender_desc,relation_desc"
		columnNames="Name,Gender,Relation"
		columnLengths="30,10,10"
		hyperLinkdField="name" primaryKeys="emp_id,emp_dep_id"
		actionName="EmployeeAction.action" task="editDependent" alternetText="No Dependent Found"
        tableHeightInPx="200"
		
		deleteLink="EmployeeAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this employee"
		/>
		
<table width="100%">
<tr>
	<td align="right">	          
		<g:QuickLink 
		             text="Add new Skil" 
	                 task="addSkil" params="bean.emp_id,bean.name" />	          
	</td>
</tr>
</table>
<a name="skil" href="#top">Top</a>		
		<g:Grid 
		tableLabel="Skil:"
		gridID="empSkilList"
		fieldNames="skil,exp_in_months"
		columnNames="Skill,Exp in month"
		columnLengths="30,10"
		hyperLinkdField="skil" primaryKeys="emp_id,emp_skil_id"
		actionName="EmployeeAction.action" task="editSkil" alternetText="No skil Found"
        tableHeightInPx="200"
		
		deleteLink="EmployeeAction.action"
		deleteLinkTask="deleteSkil"
		deleteLinkToolTip="Click to delete this skil"
		/>

 <jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
