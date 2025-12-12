<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
	model.util.SessionInfo sessInfo = (model.util.SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
	boolean finalize = sessInfo.haveAccess("chlp.transaction.chdDataSheet.show.finalize");
%>

<html>	
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">  		
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />
		<s:form action="CHDDataSheetAction" enctype="multipart/form-data" method="POST">
			<s:hidden name="task" value="process" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>
				<!-- R1 Start -->	
				<tr>
					<td><g:Fieldlabel text="Date" isRequired="true" /></td>
					<td width="55%">
						<s:fielderror fieldName="bean.op_date_s" /> 
						<s:textfield name="bean.op_date_s" id="op_date_s" size="11" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.op_date_s',false,'dd-mm-yyyy')">						
					</td>
					
					<td><g:Fieldlabel text="Shift"/></td>
					<td>
						<s:fielderror fieldName="bean.shift" /> 
						<s:select name="bean.shift" label="Shift" id="shift"
							list="shiftDesc" listKey="key" listValue="value" headerKey="1" onchange="afterLookup('')"
						/>
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->	
				<tr>
					<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:hidden name="bean.vcn" id="vcn"/>
						<s:textfield name="bean.vesselNo" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
						<g:Lookup 
							lookupID="lookup_vcn"
							fieldNames="vessel_no,vessel_name,calinv_vcn"
							columnNames="Vessel No,Vessel Name"
							textFieldNames="bean.vesselNo,bean.vesselName,bean.vcn"
							actionName="CHDDataSheetAction.action" task="lookupVCN" 
							lookupTitle="Vessel"
							height="200"
							width="500"											     
						/>							
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" /></td>
					<td>
						<s:textfield name="bean.vesselName" size="35" readonly="true" cssClass="readOnlyTextBox" />						
					</td>
				</tr>
				<!-- R2 End -->	
				
				<!-- R3 Start -->	
				<tr>
					<td><g:Fieldlabel text="Location" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.berth_code" /> 
						<s:hidden name="bean.berth_code" id="berth_code" />
						<s:textfield name="bean.locationName" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
						<g:Lookup 
							lookupID="lookup_location"
							fieldNames="position_name,position_cd"
							columnNames="Location"
							textFieldNames="bean.locationName,bean.berth_code"
							actionName="CHDDataSheetAction.action" task="lookupLocation" 
							lookupTitle="Location"
							height="200"
							width="300"	
							paramLists="bean.op_date_s,bean.vesselNo"
							paramFieldNames="Date,Vessel No"										     
						/>							
					</td>
					
					<td>  </td>
					
					
				</tr>
				<!-- R3 End -->		
			  </table>
				<table width="100%"> 
					<tr>
						<td align="left">
 							<a href="javascript:openGangReport();">C&F Data Sheet Report</a>
						</td>
					</tr>
				</table> 
			
			<div id="DtlPartTblDiv" style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;height:120px; width:99%;background-color:#CFD7ED;"></div>
		    
		     <g:PopupMessage height="100" width="40" top="70" left="140"/>
		     <div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>		    
		     <div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
		</s:form>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	<script>
	var finalize = <%=finalize%>;
	
	function afterDateTimePicker(dt){
		afterLookup('');
	}
	
	function afterLookupCancel(g_lookupID){
		$('#DtlPartTblDiv').html('');
	}
	
	function afterLookup(lookupID)
	{
		$('#DtlPartTblDiv').html('');
		
		var tblHdr_html ="<table  width='100%' id='show_tbl' class='fancyTable' cellpadding='0' cellspacing='0'><thead><tr><th class='tableheader'>Mode of Opertaion</th><th class='tableheader'>Cargo</th><th class='tableheader'>Agent</th><th class='tableheader'>Gang Number</th><th class='tableheader'>Tonnage Handled Quantity (MT)</th><th class='tableheader'>Datum</th><th class='tableheader'>Finalize</th></tr></thead><tbody>";	
		var tblLwr_html="</table>";
		var tblBody_html = "";
		var btns = "<p align=center><input type=button class='button_example' value='Save' onclick='save()'></p>";
		if(finalize)btns = "<p align=center><input type=button class='button_example' value='Finalize All' onclick='fin_all()'> <input type=button class='button_example' value='Finalize None' onclick='fin_none()'> <input type=button class='button_example' value='Save' onclick='save()'></p>";
		
		if($("#op_date_s").val()=='' || $("#shift").val()=='' || $("#vcn").val()=='' || $("#berth_code").val()=='')return;
		
		//if(lookupID == 'lookup_location')		
		//{
			$.post("CHDDataSheetAction.action", { task: "populateDtlTblGrid", op_date_s: $("#op_date_s").val(),shift:$("#shift").val(),vcn:$("#vcn").val(),berth_code:$("#berth_code").val()},
			function(data) {
				var d = $.parseJSON(data);
				for(var i=0;i<d.length;i++){
					
					var fsel = "<select id='finalize_"+i+"'><option value='Y'"+("Y"==d[i][6]?" selected":"")+">Yes</option><option value='N'"+("N"==d[i][6]?" selected":"")+">No</option></select>";
					if("Y"==d[i][6])fsel = "<select id='finalize_"+i+"'><option value='Y'>Yes</option></select>";
					if("N"==d[i][6] && !finalize)fsel = "<select id='finalize_"+i+"'><option value='N'>No</option></select>";
					
					var msel = "<select id='mode_of_op_"+i+"'><option value='MA'"+("MA"==d[i][1]?" selected":"")+">Manual</option><option value='ME'"+("ME"==d[i][1]?" selected":"")+">Mechanical</option></select></td>";
					if("Y"==d[i][6] && "MA"==d[i][1])msel = "<select id='mode_of_op_"+i+"'><option value='MA'>Manual</option></select></td>";
					if("Y"==d[i][6] && "ME"==d[i][1])msel = "<select id='mode_of_op_"+i+"'><option value='ME'>Mechanical</option></select></td>";
					
					//gang_id, b.mode_of_op,e.cargo_cd_desc,f.agent_nm,a.gang_number,b.cargo_qty,NVL (b.finalize, 'N') finalize, e.cargo_cd, f.agent_cd
					
					tblBody_html += 
						"<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
						"<td class='tabledataTD'>"+
						"<input type='hidden' id='gang_id_"+i+"' value='"+d[i][0]+"'>"+
						"<input type='hidden' id='gang_number_"+i+"' value='"+d[i][4]+"'>"+
						"<input type='hidden' id='cargo_cd_"+i+"' value='"+d[i][7]+"'>"+
						"<input type='hidden' id='agent_cd_"+i+"' value='"+d[i][8]+"'>"+
						msel+"</td>"+
						"<td class='tabledataTD'>"+d[i][2]+"</td>"+
						"<td class='tabledataTD'>"+d[i][3]+"</td>"+
						"<td class='tabledataTD'>"+d[i][4]+"</td>"+
						"<td class='tabledataTD'><input "+("Y"==d[i][6]?" class='readOnlyTextBox' readonly='readonly' ":"")+" style='width:50px' id='cargo_qty_"+i+"' value='"+(d[i][5]==null?"0":d[i][5])+"'></td>"+
						
						/* Achintya Start - 07112013 
						 * Type of Change: Add the field 'datum' as per requirement.
						 * Reason for Change: As per request through generated issue.
						 * Ref. Issue ID: CH01NOV13_0001 */							 
						"<td class='tabledataTD'><input "+("Y"==d[i][6]?" class='readOnlyTextBox' readonly='readonly' ":"")+" style='width:50px' id='datum_"+i+"' value='"+(d[i][9]==null?"0":d[i][9])+"'></td>"+
						/* Achintya End - 07112013 */
						
						"<td class='tabledataTD'>"+fsel+"</td>"+
						"</tr>";
				}
				if(tblBody_html.length==0)btns='';
				$('#DtlPartTblDiv').html(tblHdr_html + tblBody_html + tblLwr_html + btns);
			}); 
			/* for(var ctr = 0; ctr < 5; ctr++)
			{
				tblBody_html += 
					"<tr onMouseOver=\"this.className='highlight'\" onMouseOut=\"this.className=''\" >"+
					"<td class='tabledataTD'><select name = a><option value='MA'>Manual</option><option value='ME'>Mechanical</option></select></td>"+
					"<td class='tabledataTD'><select name = a><option value='MA'>Manual</option><option value='ME'>Mechanical</option></select></td>"+
					
					"<td class='tabledataTD'><select name = a><option value='MA'>Manual</option><option value='ME'>Mechanical</option></select></td>"+								
					"<td class='tabledataTD'><select name = a><option value='MA'>Manual</option><option value='ME'>Mechanical</option></select></td>"+
					
					"<td class='tabledataTD'><select name = a><option value='MA'>Manual</option><option value='ME'>Mechanical</option></select></td>"+
					"<td class='tabledataTD'><select name = a><option value='MA'>Manual</option><option value='ME'>Mechanical</option></select></td>"+ 
					"</tr>";
			}
			 */
			
		//}
		
		
		
	}
	
	function save(){
		//vcn, op_date, shift, berth_code, mode_of_op, cargo_cd, agent_cd, gang_id, gang_number, cargo_qty, finalize
		
		var sdata = "";
		for(var i=0;i<99999;i++){
			if( document.getElementById('gang_id_'+i)==null )break;
			
			if( isNaN($("#cargo_qty_"+i).val()) || $("#cargo_qty_"+i).val().indexOf('-')>=0 ){
				alert('Cargo Quantity Not Valid');
				$("#cargo_qty_"+i).focus();
				return;
			}
			/* Achintya Start - 07112013 
			 * Type of Change: Add the following validation on 'datum' field.
			 * Reason for Change: Add the Datum Value.
			 * Ref. Issue ID: CH01NOV13_0001 */			 
			if( isNaN($("#datum_"+i).val()) || $("#datum_"+i).val().indexOf('-')>=0 ){
				alert('Datum Not Valid');
				$("#datum_"+i).focus();
				return;
			}
			/* Achintya End - 07112013 */ 
			
			/* Achintya Start - 07112013 
			 * Type of Change: Block the following code and re-write it as per requirement.
			 * Reason for Change: Add the Datum Value.
			 * Ref. Issue ID: CH01NOV13_0001 */
			 
			/* sdata += 
				"#"+$("#vcn").val()+
				","+$("#op_date_s").val()+
				","+$("#shift").val()+
				","+$("#berth_code").val()+
				","+$("#mode_of_op_"+i).val()+
				","+$("#cargo_cd_"+i).val()+
				","+$("#agent_cd_"+i).val()+
				","+$("#gang_id_"+i).val()+
				","+$("#gang_number_"+i).val()+
				","+$("#cargo_qty_"+i).val()+
				","+$("#finalize_"+i).val(); */
			
				
			sdata += 
				"#"+$("#vcn").val()+
				","+$("#op_date_s").val()+
				","+$("#shift").val()+
				","+$("#berth_code").val()+
				","+$("#mode_of_op_"+i).val()+
				","+$("#cargo_cd_"+i).val()+
				","+$("#agent_cd_"+i).val()+
				","+$("#gang_id_"+i).val()+
				","+$("#gang_number_"+i).val()+
				","+$("#cargo_qty_"+i).val()+
				","+$("#finalize_"+i).val()+
				","+$("#datum_"+i).val();
				/* Achintya End - 07112013 */
		}
		if(sdata.length==0)return;
		sdata = sdata.substring(1);		
		$.post("CHDDataSheetAction.action", { task: "editSave", data: sdata},
		function(data) {
			alert(data);
			afterLookup('');
		});

	}
	
	function fin_all(){
		for(var i=0;i<99999;i++){
			if( document.getElementById('gang_id_'+i)==null )break;
			$("#finalize_"+i).val('Y');
		}
		
	}
	
	function fin_none(){
		for(var i=0;i<99999;i++){
			if( document.getElementById('gang_id_'+i)==null )break;
			$("#finalize_"+i).val('N');
		}
	}

 	function openGangReport(params,task)
 	{ 
 		var logSheetDate = document.getElementsByName('bean.op_date_s')[0].value;
 		var shift = document.getElementsByName('bean.shift')[0].value;
 		var vcn = document.getElementsByName('bean.vcn')[0].value;
 		var berth_code = document.getElementsByName('bean.berth_code')[0].value;

 		var reportFile ='';
 		
 		var flag=false;
 		
 		if(logSheetDate=='')
		{
			alert("Date is Required.");
		}
 		else if(shift=='')
		{
			alert("Shift is Required.");
		} 		
		else if(vcn=='')
		{
			alert("VCN is Required.");
		}
		else if(berth_code=='')
		{
			alert("Location is Required.");
		} 		
 		 else
		{
 			flag=true;
		} 
		reportFile="reports\\chlp\\CNF_Data_Sheet_CH037\\CNF_Data_Sheet_CH037.rptdesign";
 	
 	    if(flag)
 	    {
 	    	 var vwid=950;	
 	    	 var vhth=500;
 	    	
 	    	
 	    	 var v_width=1000;
 	    	 var v_height=1000;
 	    	 var v_left=20;
 	    	 var v_top=50;
 	    	 g_widht=vwid;
 	    	 g_height=vhth;
 	    	 g_lookupID='popupID';
 	    	 popupMessage('popUpDiv_popupID',v_width,v_height,v_left,v_top);
 	    	  
 	    	 if(document.getElementById('lookupfrm')!=null)
 	    	 {
 	    	   return;
 	    	 }
 	    	
 	    	var newdiv = document.getElementById('popUpDiv_popupID');
 		
 		    var ss="";
 		
 		    ss=ss+"<table>";
 		    ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
 			ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
 			
 			ss=ss+"<span align='right'>";
 			ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
 			ss=ss+"</span>";
 			ss=ss+"</div>";// new add
 			ss=ss+"</td></tr>";
 			ss=ss+"<tr><td>";
 		    
 		    ss=ss+"<div style='overflow:auto'>";
 			ss=ss+"<iframe src=\""+contextPath+"/jsp/chlp/transaction/chdDataSheet/gangDataSheet.jsp?logSheetDate="+logSheetDate+"&shift="+shift+"&vcn="+vcn+"&berth_code="+berth_code+"&reportFile="+reportFile+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
 			ss=ss+"</div>";
 			ss=ss+"</td></tr>";
 		    ss=ss+"</table>";
 		    
 			newdiv.innerHTML = ss;
 		    document.body.appendChild(newdiv);
 	    }
 		
 	} 
	
	
	</script>
	
</html>