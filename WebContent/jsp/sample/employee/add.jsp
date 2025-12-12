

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

<s:form action="EmployeeAction" enctype="multipart/form-data" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />

	<table>
		<tr>
			<td><g:Fieldlabel text="Emp ID" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.emp_id" /> 
				<s:textfield name="bean.emp_id" size="50" cssClass="rightToLeft"/> 
			</td>

			<td><g:Fieldlabel text="Emp Name" isRequired="true" /></td>
			<td>
			    <s:fielderror><s:param>bean.name</s:param></s:fielderror> 
			    <s:textfield name="bean.name" size="50" onblur="callAjax()"/>
			</td>

		</tr>

		<tr>
			<td><g:Fieldlabel text="Department" isRequired="false" /></td>
			<td>
				
				<s:textfield name="bean.dept_name" 
							 readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.dept_no" />
 
				<g:Lookup 
						  lookupID="lookup_dept"
				          fieldNames="dept_name,dept_no"
						  columnNames="Dept Name"
					      textFieldNames="bean.dept_name,bean.dept_no,bean.dob_s"
					      actionName="EmployeeAction.action" task="lookupDept" 
						  paramLists="bean.emp_id,bean.gender,bean.name" 
						  paramFieldNames="Emp Id,Gender,Emp Name"					      
					      lookupTitle="Detartment"
					      height="200"
					      width="200"
					      highlightedColumnName="dept_name"
					      highlightedColumnValue="Hardware"
					      />


			</td>

			<td><g:Fieldlabel text="Gender" isRequired="false" /></td>
			<td><s:select name="bean.gender" label="Gender"
				list="genderList" listKey="key" listValue="value" headerKey="X"
				headerValue="Select"  onchange="magicDiv('bean.gender',null,'M','gender')"/></td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Bio Data" isRequired="false" /></td>
			 <td colspan="3" >
			 <s:file name="bean.biodata" label="File"/>

			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Birth Cert" isRequired="false" /></td>
			 <td colspan="3" >
			 <s:file name="bean.brit_cert" label="File"/>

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
		<!-- Example For MagicDiv For Lookup: Start  -->
		<tr>
			<td>
			  <div id='magicDiv_dept_name_DEP01a' style='display:block'>
				  <g:Fieldlabel text="Lukup Lbl 1" />
			  </div>
			</td>

				
			<td>
			  <div id='magicDiv_dept_name_DEP01b' style='display:block'>
			    <g:Fieldlabel text="Lukup Text 1" />
			  </div>	
			</td>
			  
		</tr>
				<tr>
			<td>
			  <div id='magicDiv_dept_name_DEP02a' style='display:block'>
				  <g:Fieldlabel text="Lukup Lbl 2" />
			  </div>
			</td>

				
			<td>
			  <div id='magicDiv_dept_name_DEP02b' style='display:block'>
			    <g:Fieldlabel text="Lukup Text 2" />
			  </div>	
			</td>
			  
		</tr>	

		<!-- Example For MagicDiv For ComboBox: Start  -->
		<tr>
			<td>
			  <div id='magicDiv_gender_M1' style='display:block'>
				  <g:Fieldlabel text="Male Label 1" />
			  </div>
			</td>

				
			<td>
			  <div id='magicDiv_gender_M2' style='display:block'>
			    <g:Fieldlabel text="Male Text 1" />
			  </div>	
			</td>
			  
		</tr>	
		<tr>
			<td>
			  <div id='magicDiv_gender_F1' style='display:block'>
				  <g:Fieldlabel text="Fmale Label 2" />
			  </div>
			</td>

				
			<td>
			  <div id='magicDiv_gender_F2' style='display:block'>
			    <g:Fieldlabel text="Fmale Text 2" />
			  </div>	
			</td>
			  
		</tr>			
		<!-- Example For MagicDiv For ComboBox: Start  -->		
		<tr>
			<td colspan="4" align="right">
			 <g:SubmitButton buttonId="sample.employee.add.save" buttonLabel="Save"/>
			</td>
		</tr>
	</table>
   <br>
</s:form>
<table width="100%">
 <tr>
	<td align="right">	          
		<g:QuickLink text="Back to Employee Show" 
	                 task="show" />	          
	</td>
</tr>
</table>
	<g:Grid tableLabel="Employee(s) added by this user after his/her last login"
	    fieldNames="name,gender_desc,dept_name,created_on"
		columnNames="Name,Gender,Department,Created On"
		columnLengths="10,20,10,10,20"
		hyperLinkdField="name" primaryKeys="emp_id,name"
		actionName="EmployeeAction.action" task="edit" />
 <g:PopupMessage height="100" width="40" top="70" left="140"/>
 
 <jsp:include page="/jsp/common/footer.jsp"  />		
</body>

<script type="text/javascript">
magicDiv("bean.gender",null,"x","gender");
magicDiv("bean.dept_no",null,"DEP02","dept_name");
function callAjax(){

	var paramNames = ["name","address"];
	var paramValues = ["Ram","Ayodhya"];
	var returnMethodName="ajaxCallReturn";
	
	commonAjaxCall("EmployeeAction.action","ajaxCall",paramNames,paramValues,returnMethodName);
}

function ajaxCallReturn(data)
{
	alert(data);
}

function afterLookup(lookupID){
	if(lookupID=="lookup_dept")
	  magicDiv("bean.dept_no",null,"DEP02","dept_name");
}
</script>
</html>
