<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="GrantOfEntryInwardAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
				
		<table>			
		
			<tr>
				<td><g:Fieldlabel text="Custom House Code" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.custom_house_code" /> 
					<s:textfield name="bean.custom_house_code" size="20" maxlength="6"/> 
				</td>	
				<td><g:Fieldlabel text="IGM Number " isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.igm_no" /> 
					<s:textfield name="bean.igm_no" size="20" maxlength="7"/> 
				</td>	
			</tr>
			<tr>
				<td><g:Fieldlabel text="IGM Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.igm_date_s" /> 
					<s:textfield name="bean.igm_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')"> 
				</td>		
				<td><g:Fieldlabel text="Date of Entry Inward" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.date_of_entry_inward_s" /> 
					<s:textfield name="bean.date_of_entry_inward_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.date_of_entry_inward_s',false,'dd-mm-yyyy')"> 
				</td>		
			</tr>
			<tr>
			<td><g:Fieldlabel text="Status" isRequired="true" /></td>
			<td>
					<s:fielderror fieldName="bean.status_flag" /> 
					<s:select name="bean.status_flag" label="Active"
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
					/>								
				</td>
			</tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.application.grantOfEntryInward.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Grant Of Entry Inward Application Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	
	<g:Grid tableLabel="Grant Of Entry Inward added by this user after his/her last login"
	    fieldNames="custom_house_code,igm_no,igm_date_s,date_of_entry_inward_s"
		columnNames="Custom House Code,IGM No,IGM Date,Date of Entry Inward"
		columnLengths="20,20,20,20"
		hyperLinkdField="custom_house_code" 
		primaryKeys="chsai02_document_number,chsai02_amendment_number"
		actionName="GrantOfEntryInwardAction.action"
		tableHeightInPx="300"  
		task="edit" 
		/>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
<script>
function afterDateTimePicker(fld)
{
	if(fld == "bean.igm_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.igm_date_s'].value;
		var diffVal = getDateTimeDiffPast(curDtTimeFormat,delDt);
		if(diffVal < 0)
		{
			alert("IMG Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.igm_date_s'].value = '';
		}	
	}
	if(fld == "bean.date_of_entry_inward_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.date_of_entry_inward_s'].value;
		var diffVal = getDateTimeDiffPast(curDtTimeFormat,delDt);
		if(diffVal > 0)
		{
			alert("Date Of Entry Inward must be Greater Than or Equal To Current Date Time");
			document.forms[0].elements['bean.date_of_entry_inward_s'].value = '';
		}	
	}	
}

function getDateTimeDiff(d1,d2)
{
  var da1 = d1.split("-");
  var db1 = da1[2].split(" ");
  var dc1 = db1[1].split(":");
  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

  var da2 = d2.split("-");
  var db2 = da2[2].split(" ");
  var dc2 = db2[1].split(":");
  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);

  return dt2-dt1;
}
function getDateTimeDiffPast(d1,d2)
{
  var da1 = d1.split("-");
  var db1 = da1[2].split(" ");
  var dc1 = db1[1].split(":");
  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

  var da2 = d2.split("-");
  var db2 = da2[2].split(" ");
  var dc2 = db2[1].split(":");
  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);

  return dt1-dt2;
}


</script>