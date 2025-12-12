<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
	<div id='dialog' title="Employee Status" style='display:none;'> </div>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  		<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />
		<s:form action="OffBatchListAction" enctype="multipart/form-data" method="POST">
			<s:hidden name="task" value="process" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			<table width="99%" align="center">
				<tr>
				<td  align="center">
				<div id=pgsuccess class="pageSuccMsg" style='display:none'>Data Updated Successfully</div>
				<div id=pageerr class="pageErrMsg" style='display:none'>Data Updation Failed</div></td>
				</tr>
			</table>
			<table>			
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Designation" isRequired="true" /></td>
					<td>
						<ul class="errorMessage" id="err_msg_designation_id" style="display:none;"><li><span>Designation is required.</span></li></ul>
						<s:textfield name="bean.designationDesc" size="35" readonly="true" cssClass="readOnlyTextBox" /> 
						
						<s:hidden id="designation_id" name="bean.id.designation_id" />
						<s:hidden id="shortDesg" name="shortDesg" />
						
						<g:Lookup 
							lookupID="lookup_designation"
							fieldNames="short_desg,designation_name,designation_id"
							columnNames="Short Designation,Designation Name"
							textFieldNames="shortDesg,bean.designationDesc,bean.id.designation_id"
							actionName="OffBatchListAction.action" task="lookupDesignation" 
							lookupTitle="Designation"
							height="200"
							width="400"											     
						/>	
					</td>
					<td width="100px">
					</td>
					<td>
						<a href="javascript:chkEmployeeStatus();" name="chk_employee_status_hlink" id="chk_employee_status_hlink">Check Employee Status</a>
					</td>
					
				</tr>
			</table>
			<br><br>
			<div id="batchListTblDiv" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:120px; width:99%;background-color:#CFD7ED;"></div>
			
			<table align=center>
				<tr >
					<td>
						<input type=button class="button_example" name='Update' value="Update" onclick="update()">
					</td>					
					<!--  td>
						<input type=button class="button_example" name='Update' value="Process" onclick="process()">
					</td> -->
				</tr>		
		</table>
		
		</s:form>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	
	<script>
	var html ="<table  width='100%' id='show_tbl' class='fancyTable' cellpadding='0' cellspacing='0'><thead><tr><th class='tableheader'>Saturday</th><th class='tableheader'>Sunday</th><th class='tableheader'>Monday</th><th class='tableheader'>Tuesday</th><th class='tableheader'>Wednesday</th><th class='tableheader'>Thursday</th><th class='tableheader'>Friday</th></tr></thead><tbody>";	
	var lowerTbl_html="</table>";
	function afterLookup(lookupID)
	{	
		var tblDtl_html = "";$('#pgsuccess').hide();$('#pageerr').hide();
		if($("#designation_id").val()!="")$("#err_msg_designation_id").hide();
		$.post("OffBatchListAction.action", { task: "populateBatchListGrid", designation_id: $("#designation_id").val()},
				function(data) {			
			if(data != null){
			var blData = jQuery.parseJSON(data);
			if(blData.length != 0)
				for(var ctr=0;ctr<3;ctr++){
					tblDtl_html +=
						"<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
						"<td >"+
						"<input type=hidden name='designation_id_"+ctr+"' id='designation_id_"+ctr+"' value='"+(blData[ctr]["id"]["designation_id"]==null?"":blData[ctr]["id"]["designation_id"])+"'>"+
						"<input type=hidden name='shift_id_"+ctr+"' id='shift_id_"+ctr+"' value='"+(blData[ctr]["id"]["shift_id"]==null?"":blData[ctr]["id"]["shift_id"])+"'>"+
						"<input type=text name='saturday_batch_"+ctr+"' id='saturday_batch_"+ctr+"' onkeydown='return validateInput(event,this);' value='"+(blData[ctr]["saturday_batch"]==null?"":blData[ctr]["saturday_batch"])+"'></td>"+
						"<td ><input type=text name='sunday_batch_"+ctr+"' id='sunday_batch_"+ctr+"' onkeydown='return validateInput(event,this);' value='"+(blData[ctr]["sunday_batch"]==null?"":blData[ctr]["sunday_batch"])+"'></td>"+
						"<td ><input type=text name='monday_batch_"+ctr+"' id='monday_batch_"+ctr+"' onkeydown='return validateInput(event,this);' value='"+(blData[ctr]["monday_batch"]==null?"":blData[ctr]["monday_batch"])+"'></td>"+
						"<td ><input type=text name='tuesday_batch_"+ctr+"' id='tuesday_batch_"+ctr+"' onkeydown='return validateInput(event,this);' value='"+(blData[ctr]["tuesday_batch"]==null?"":blData[ctr]["tuesday_batch"])+"'></td>"+
						"<td ><input type=text name='wednesday_batch_"+ctr+"' id='wednesday_batch_"+ctr+"' onkeydown='return validateInput(event,this);' value='"+(blData[ctr]["wednesday_batch"]==null?"":blData[ctr]["wednesday_batch"])+"'></td>"+
						"<td ><input type=text name='thursday_batch_"+ctr+"' id='thursday_batch_"+ctr+"' onkeydown='return validateInput(event,this);' value='"+(blData[ctr]["thursday_batch"]==null?"":blData[ctr]["thursday_batch"])+"'></td>"+
						"<td ><input type=text name='friday_batch_"+ctr+"' id='friday_batch_"+ctr+"' onkeydown='return validateInput(event,this);' value='"+(blData[ctr]["friday_batch"]==null?"":blData[ctr]["friday_batch"])+"'></td>";
				}
			else
				tblDtl_html+=
					"<tr><td colspan = 7 style='background-color:transparent;border-style:none;'><font color=red>No record to display</td></tr>";
			}
			$('#batchListTblDiv').html(html+tblDtl_html+lowerTbl_html);
		});
	}
	function afterLookupCancel(lookupID){$('#pgsuccess').hide();$('#pageerr').hide();$('#batchListTblDiv').html(html+lowerTbl_html);}
	$('#batchListTblDiv').html(html);
	
	function update()
	{
		if($("#designation_id").val()==""){$("#err_msg_designation_id").show();return true;}
		var sd = {task: "editSave"};
		for(var ctr = 0; ctr <3; ctr++)
		{	
			sd['designation_id_'+ctr] = $("#designation_id_"+ctr).val();
			sd['shift_id_'+ctr] = $("#shift_id_"+ctr).val();
			sd['saturday_batch_'+ctr] = $("#saturday_batch_"+ctr).val();
			sd['sunday_batch_'+ctr] = $("#sunday_batch_"+ctr).val();
			sd['monday_batch_'+ctr] = $("#monday_batch_"+ctr).val();
			sd['tuesday_batch_'+ctr] = $("#tuesday_batch_"+ctr).val();
			sd['wednesday_batch_'+ctr] = $("#wednesday_batch_"+ctr).val();
			sd['thursday_batch_'+ctr] = $("#thursday_batch_"+ctr).val();
			sd['friday_batch_'+ctr] = $("#friday_batch_"+ctr).val();
			
		}
		$.post("OffBatchListAction.action", sd,	function(data) {if(data != null){if(data == 'success'){$('#pgsuccess').show();$('#pageerr').hide();}	else {$('#pageerr').show();$('#pgsuccess').hide();}}});
	}
	
	
/*	function process()
	{
		alert("Oops!!!\nProcess is not yet ready to execute...");
	}
*/
	function validateInput(evt,c)
	{	
		var val = $(c).val();var keyCode = evt.keyCode;
		
		if(keyCode == 36 || keyCode == 46  || keyCode == 8 || (keyCode >= 48 && keyCode <= 57) || (keyCode >= 96 && keyCode <= 105) || (!(val.length == 0 || val.endsWith('-') || val.endsWith(',')) && (keyCode == 173 || keyCode == 109 || keyCode == 188)))return true;		
		else return false;
	}
	
	function chkEmployeeStatus()
	{	
		if($("#designation_id").val()==""){$("#err_msg_designation_id").show(); return;}
		$.post("OffBatchListAction.action", { task: "lookupEmployeeStatus", designation_id: $("#designation_id").val()},
				function(data) {			
			if(data != null){
				var dataArry = jQuery.parseJSON(data);
				
				var tbl_html_start ="<table  width='100%' id='show_tbl' class='fancyTable' cellpadding='0' cellspacing='0'><thead><tr><th class='tableheader'>Roll No</th><th class='tableheader'>Employee Name</th><th class='tableheader'>Status</th></tr></thead><tbody>";
				
				var tbl_data = "";
				
				for(var ctr = 0;ctr < dataArry.length; ctr++)
				{
					tbl_data +=
					"<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
						"<td class='tabledataTD'>"+dataArry[ctr][0]+"</td><td class='tabledataTD'>"+dataArry[ctr][1]+"</td><td class='tabledataTD'>"+dataArry[ctr][2]+"</td>"+
					"</tr>";
				}
				if(tbl_data == "")
					tbl_data +=	"<tr><td colspan = 3style='background-color:transparent;border-style:none;'><font color=red>No record to display</td></tr>";
					
				var tbl_html_end = "</table>";
				$( "#dialog" ).html("<html><form id=frm>"+tbl_html_start+tbl_data+tbl_html_end+"</form></html>");
				
				$( "#dialog" ).dialog({
					width: 850, height: 250, resizable: false,
					modal: true
				});
			}
	
			}); 
	}
	</script>
</html>