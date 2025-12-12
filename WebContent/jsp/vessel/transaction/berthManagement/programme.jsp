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

<script src="<%=request.getContextPath()%>/js/jquery.easyui.min.js"></script>
<script src="<%=request.getContextPath()%>/js/easyui-extra.js"></script>
<link href="<%=request.getContextPath()%>/css/easyui/themes/default/easyui.css" rel="stylesheet" />
<link href="<%=request.getContextPath()%>/css/easyui/themes/icon.css" rel="stylesheet" />

<script>var lovActionTask = ["VesselBerthManagementAction.action","getLOV"];</script>
<div id="lov_win" data-options="closed:true" style='display:none;'></div> 


<s:form action="VesselBerthManagementAction" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
   <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
	<table>
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Berthing Program Date" isRequired="true" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.schedule_date_from_s" />
				<s:textfield name="bean.schedule_date_from_s" size="17" readonly="true" cssClass="readOnlyTextBox"  />
				<input type=button class=calB onclick="g_Calendar.show(event,'bean.schedule_date_from_s',false,'dd-mm-yyyy')" >
			</td>
			<td><g:Fieldlabel text="Amendment No"  /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.amd_no" />
				<s:textfield name="bean.amd_no" size="17" readonly="true" cssClass="readOnlyTextBox"  />
				<input type=hidden id=amdno value=""/>
			</td>
		</tr>
		<!-- R2 End -->
		</table>	
	</div>
	<!-- *** Header Ends Here *** -->

	<!-- *** Berth Meeting Voyage List Starts Here *** -->
	
	<div align="center" >
	<div align="left" style="width:99%" id="tabberidx" class="tabber">
	
	<div class="tabbertab" style="height:350px;overflow:auto">

		<H2>Berthing Program</H2>
		

  <table id="dg" class="easyui-datagrid"  style="width:1000px;height:340px"  
            data-options="  
               singleSelect: true,  
                toolbar: '#tb',  
				onDblClickCell: function(index,field,value){
        			alert(1);
        		},                
                onClickRow: onClickRow ">      
        <thead  data-options="frozen:true">  
            <tr>  
                <th data-options="field:'movement_type',width:80,formatter:function(value,row){return row.movement_type_desc;},
                				  editor:{type:'combobox',options:{valueField:'movement_type',textField:'movement_type_desc',  
                                  data: [{movement_type: 'I',movement_type_desc: 'Inward'},{movement_type: 'S',movement_type_desc: 'Shifting'},{movement_type: 'O',movement_type_desc: 'Outward'}],
                                  editable:false,
	                              onSelect: function(record){
	                                	var et = $('#dg').datagrid('getEditor', {index:editIndex,field:'plan_time_desc'});
	                                	
	                                	clearGridFields('vessel_no,vessel_name,loa_meter,loc_cd_from,loc_cd_from_desc,movement_purpose_flag,loc_cd_to,loc_cd_to_desc,berth_type_flag,movement_type_flag,ref_vessel_no,bollard_from,bollard_to,star_board_portside_flag,plan_time_desc,plan_time,remarks');
	                                	
	                                	if(record.movement_type=='I')et.target.val('Berthing');
	                                	if(record.movement_type=='O')et.target.val('Vacation');
	                                	if(record.movement_type=='S')et.target.val('Secure');
	                                	
	                                	//clearGridFields('vessel_no,vessel_name,loa_meter,loc_cd_from_desc,movement_purpose_flag');
	                                	
	                                	
	                                	lov_enable_list['loc_cd_from']=true;lov_enable_list['loc_cd_to']=true;
        								if(record.movement_type=='I'){lov_enable_list['loc_cd_from']=false; $($('#dg').datagrid('getEditor', {index:editIndex,field:'loc_cd_from_desc'}).target).val('OR');  $('#dg').datagrid('getData').rows[editIndex]['loc_cd_from']='LOC/65';}
        								if(record.movement_type=='O'){lov_enable_list['loc_cd_to']=false; $($('#dg').datagrid('getEditor', {index:editIndex,field:'loc_cd_to_desc'}).target).val('OR');  $('#dg').datagrid('getData').rows[editIndex]['loc_cd_to']='LOC/65';}
	                                	
	                                	var edata = getEData(editIndex);
	                                	var vn = $('#dg').datagrid('getEditor', {index:editIndex,field:'vessel_no'});
	                                	var rvn = $('#dg').datagrid('getEditor', {index:editIndex,field:'ref_vessel_no'});
	                                	if(edata['movement_purpose_flag']=='P' && edata['movement_type']=='S'){
	                                		rvn.target.val(vn.target.val());
	                                		lov_enable_list['ref_vessel_no']=false;
	                                	}
	                                	else lov_enable_list['ref_vessel_no']=true;

	                              }                                  
                                  }}                               
                                ">Movement<br>Type</th>  
                
                <th data-options="field:'vessel_no',width:80,
                editor:{type:'lov',options:{method:'BERTH_PROGRAM_LIST', params:'m_type,movement_type,m_date,bean.schedule_date_from_s', columns:'vessel_no,Vessel No,80,left#vessel_name,Vessel Name,160,left#loc_cd_from_desc,Location Name,80,left#assessed,Assessed,80,left#realised,Realised,80,left'}}
                ">Vessel No</th>  
                                  
                <th data-options="field:'vessel_name',width:180,editor:{type:'text',editable:false}">Vessel Name</th>
                  
                <th data-options="field:'loa_meter',width:30,editor:{type:'text',editable:false}">LOA</th>  
                
                <th data-options="field:'loc_cd_from_desc',width:80,
                editor:{type:'lov',options:{id:'loc_cd_from', method:'LOCATIONS', params:'', columns:'loc_cd_to_desc,Location Code,80,left#location_name,Location Name,160', map_cols:'loc_cd_from,loc_cd_from_desc'}}
                ">From Berth</th>  
                
               	<th data-options="field:'movement_purpose_flag',width:70,formatter:function(value,row){return row.movement_purpose_flag_desc;},editor:{type:'combobox',options:{valueField:'movement_purpose_flag',textField:'movement_purpose_flag_desc',  
                                data: [	{movement_purpose_flag: 'A', movement_purpose_flag_desc: 'Agent'},{movement_purpose_flag: 'P', movement_purpose_flag_desc: 'Port'}],
       	                        onSelect: function(record){
	                                	var edata = getEData(editIndex);
	                                	var vn = $('#dg').datagrid('getEditor', {index:editIndex,field:'vessel_no'});
	                                	var rvn = $('#dg').datagrid('getEditor', {index:editIndex,field:'ref_vessel_no'});
	                                	if(edata['movement_purpose_flag']=='P' && edata['movement_type']=='S'){
	                                		rvn.target.val(vn.target.val());
	                                		lov_enable_list['ref_vessel_no']=false;
	                                	}
	                                	else lov_enable_list['ref_vessel_no']=true;
	                            }                                  
                                
                                
                                }}">Agent/Port<br>Account</th>  
                
                  
                <th data-options="field:'loc_cd_to_desc',width:80,
                editor:{type:'lov',options:{id:'loc_cd_to', method:'LOCATIONS', params:'', columns:'loc_cd_to_desc,Location Code,80,left#location_name,Location Name,160', map_cols:'loc_cd_to,loc_cd_to_desc'}}
                ">To Berth</th>  

               	<th data-options="field:'berth_type_flag',width:100,formatter:function(value,row){return row.berth_type_flag_desc;},editor:{type:'combobox',options:{valueField:'berth_type_flag',textField:'berth_type_flag_desc',  
                                data: [	{berth_type_flag: 'N', berth_type_flag_desc: 'Normal'},{berth_type_flag: 'P', berth_type_flag_desc: 'Priority'},{berth_type_flag: 'O', berth_type_flag_desc: 'Ousting Priority'},{berth_type_flag: 'C', berth_type_flag_desc: 'Cancellation'}]
                                }}">Berthing Type</th>  
                

               	<th data-options="field:'movement_type_flag',width:80,formatter:function(value,row){return row.movement_type_flag_desc;},editor:{type:'combobox',options:{valueField:'movement_type_flag',textField:'movement_type_flag_desc',  
                                data: [	{movement_type_flag: 'N', movement_type_flag_desc: 'Normal'},{movement_type_flag: 'C', movement_type_flag_desc: 'Cold'}]
                                }}">Normal/Cold<br>Move</th>


 			</tr>
 			</thead>                   
            <thead>  
                <tr>                     
                    
                <th data-options="field:'ref_vessel_no',width:80,
                editor:{type:'lov',options:{id:'ref_vessel_no', method:'VESSEL_NO', params:'m_type,movement_type,m_date,bean.schedule_date_from_s', columns:'vessel_no,Vessel No,80,left#vessel_name,Vessel Name,160,left', map_cols:'ref_vessel_no'}}
	                ">Ref. Vessel<br>Number</th>  
                    <th data-options="field:'bollard_from',width:60,align:'center',editor:'text'">From<br>Bollard No.</th>  
                    <th data-options="field:'bollard_to',width:60,align:'center',editor:'text'">To<br>Bollard No.</th>  
                    
                	<!-- 
                	<th data-options="field:'air_fwd_draft_flag',width:50,formatter:function(value,row){return row.air_fwd_draft_flag;},editor:{type:'combobox',options:{valueField:'air_fwd_draft_flag',textField:'air_fwd_draft_flag',  
                                data: [	{air_fwd_draft_flag : 'AFT'},{air_fwd_draft_flag: 'FWD'}]}}">AFT<br>FWD</th>  
                	 -->
                	<th data-options="field:'star_board_portside_flag',width:100,align:'center',formatter:function(value,row){return row.star_board_portside_flag_desc;},editor:{type:'combobox',options:{valueField:'star_board_portside_flag',textField:'star_board_portside_flag_desc',  
                                data: [{star_board_portside_flag: 'P',star_board_portside_flag_desc: 'Port side'},{star_board_portside_flag: 'S',star_board_portside_flag_desc: 'Star board'}]}}">Starboard<br>Portside</th> 
                                 
					<th data-options="field:'plan_time_desc',width:80,align:'center',editor:'text'">Expected<br>Time Type</th>
                    <th data-options="field:'plan_time',width:170,align:'center',editor:'datetimebox'">Date Time</th>  
                    <th data-options="field:'remarks',width:150,align:'center',editor:'text'">Remarks</th>  
                </tr>  
            </thead>  
        </table>  



 	  <div id="tb" style="height:auto">  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-add',plain:true" onclick="append()">Append</a>  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-remove',plain:true" onclick="remrow()">Remove</a>  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-redo',plain:true" onclick="accept()">Accept</a>  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-undo',plain:true" onclick="reject()">Reset</a>
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-save',plain:true" onclick="save()">Save</a>  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-print',plain:true" onclick="submitDynamicForm('/birtweb/frameset',null,'__format,pdf,__asattachment,true,__report,epis_voc/reports/vessel/vesselWaiting/VS_003_VesselWaiting.rptdesign')">Vessel Waiting At Anchorage</a>  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-print',plain:true" onclick="submitDynamicForm('/birtweb/frameset',null,'__format,pdf,__asattachment,true,__report,epis_voc/reports/vessel/vesselExpected/VS033.rptdesign')">Vessel Expected</a>  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-print',plain:true" onclick="openBerthPlanReport()">Berthing Plan</a>  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-search',plain:true" onclick="openGridLOV()">Inward Shift Lookup</a>  
      </div>  
      
      
      	
  

   <script type="text/javascript">  
        var editIndex = undefined; 
        
        function afterDataGridLookup(){
        }
        
        function initEditor(){
        	setReadOnlyFlds('vessel_name,loa_meter,plan_time_desc');
        	lov_enable_list = {};
        	var edata = getEData(editIndex);
        	lov_enable_list['loc_cd_from']=true;lov_enable_list['loc_cd_to']=true;
        	if(edata['movement_type']=='I'){lov_enable_list['loc_cd_from']=false;}
        	if(edata['movement_type']=='O'){lov_enable_list['loc_cd_to']=false;}
        	
        	var edata = getEData(editIndex);
        	var vn = $('#dg').datagrid('getEditor', {index:editIndex,field:'vessel_no'});
        	var rvn = $('#dg').datagrid('getEditor', {index:editIndex,field:'ref_vessel_no'});
        	if(edata['movement_purpose_flag']=='P' && edata['movement_type']=='S'){
        		rvn.target.val(vn.target.val());
        		lov_enable_list['ref_vessel_no']=false;
        	}
        	else lov_enable_list['ref_vessel_no']=true;
        	
        	
        }
        
        function setReadOnlyFlds(fld){
        	var flds = fld.split(',');
        	for(var i=0;i<flds.length;i++){
        		$('#dg').datagrid('getEditor', {index:editIndex,field:flds[i]}).target.attr( 'readOnly' , 'true' );	
        		$('#dg').datagrid('getEditor', {index:editIndex,field:flds[i]}).target.css( 'background-color' , '#ECECF7' );
        	}
        }
        
        function setCombos(ids){
        	var ary = ids.split(',');
        	for(var i=0;i<ary.length;i+=2){
              	var ed = $('#dg').datagrid('getEditor', {index:editIndex,field:ary[i]}); 
            	$('#dg').datagrid('getRows')[editIndex][ary[i+1]] = $(ed.target).combobox('getText');
        	}
        }
        
        
        function validateEd(edata){
        	if(edata['movement_type']=='S' && edata['ref_vessel_no']==''){
        		alert('Please enter Ref. Vessel No.');
        		return false;
        	}
        	return true;
        }
        
        function getEData(idx){
       		var edata = {};
        	var opts = $('#dg').datagrid('getColumnFields',true);
      		for(var i=0;i<opts.length;i++){
        		var ed = $('#dg').datagrid('getEditor', {index:idx,field:opts[i]});
        		try{
        			edata[opts[i]] = $(ed.target).combobox('getValue');
        		}catch(e){
        			edata[opts[i]] = $(ed.target).val();
        		}
        		
        	}
        	opts = $('#dg').datagrid('getColumnFields',false);
      		for(var i=0;i<opts.length;i++){
        		var ed = $('#dg').datagrid('getEditor', {index:idx,field:opts[i]});
        		try{
        			edata[opts[i]] = $(ed.target).combobox('getValue');
        		}catch(e){
        			edata[opts[i]] = $(ed.target).val();
        		}
        		
        	}
      		return edata;
        }
        
        function endEditing(){  

        	if (editIndex == undefined){return true;}  
            if ($('#dg').datagrid('validateRow', editIndex)){
            	
            	if(!validateEd(getEData(editIndex)))return false;
            	
            	
            	setCombos("movement_type,movement_type_desc,movement_purpose_flag,movement_purpose_flag_desc,berth_type_flag,berth_type_flag_desc,movement_type_flag,movement_type_flag_desc,star_board_portside_flag,star_board_portside_flag_desc");
            	
                $('#dg').datagrid('endEdit', editIndex);  
                editIndex = undefined;  
                return true;  
                
            } else {  
                return false;  
            }  
        }  
        function onClickRow(index){  
            if (editIndex != index){  
            	if (endEditing()){
            		
                	var edata = $('#dg').datagrid('getData').rows[index];
                	if(edata['act_shift']!=null && edata['act_shift']=='Y'){
        				//alert('Actual shifting of vessel '+edata['vessel_name']+' has already been done. Cannot edit or remove.');       		
        				alert('This plan of vessel '+edata['vessel_name']+' has already taken place, it can not be modified or removed.');       		
                		return;
                	}

                    $('#dg').datagrid('selectRow', index).datagrid('beginEdit', index);
                    editIndex = index;
                    initEditor();

                } else {  
                    $('#dg').datagrid('selectRow', editIndex);  
                }  
            }  
            
        }  
        function append(){  
            if (endEditing()){  
                $('#dg').datagrid('appendRow',{status:'P'});  
                editIndex = $('#dg').datagrid('getRows').length-1;  
                $('#dg').datagrid('selectRow', editIndex)  
                        .datagrid('beginEdit', editIndex);
                initEditor();
            }  
        }  
        function remrow(){  
        	if (editIndex == undefined){return;}
        	
            $('#dg').datagrid('cancelEdit', editIndex)  
                    .datagrid('deleteRow', editIndex);  
            editIndex = undefined;  
        }  
        function accept(){  
            if (endEditing()){  
                $('#dg').datagrid('acceptChanges');  
            }  
        }  
        function reject(){  
            $('#dg').datagrid('rejectChanges');  
            editIndex = undefined;  
        }  
        function save(){
        	accept();
        	
        	var sendData = { task: "saveBerthProgram", PARAM:  "{meeting_date:\""+document.forms[0].elements['bean.schedule_date_from_s'].value+"\",amd_no:\""+document.forms[0].elements['bean.amd_no'].value+"\",records:"+JSON.stringify($('#dg').datagrid('getData').rows)+"}"};			
  			$.post("VesselBerthManagementAction.action", sendData,
	  			function(data) {
  					alert(data);
  					if(data=='Berthing Program Generated Sucessfully')document.forms[0].elements['bean.amd_no'].value= parseInt(document.forms[0].elements['bean.amd_no'].value)+1;
	  			}
  			); 
        } 
        
        function openGridLOV(){
        	if (editIndex == undefined){return;} 
        	var data = $('#dg').datagrid('getData').rows;
        	if(editIndex!=data.length-1)return;
        	var ldata = [];
        	jQuery.parseJSON(JSON.stringify($('#dg').datagrid('getData').rows));
        	for(var i=0;i<data.length-1;i++){
				var found = 0;	
        		for(var j=i+1;j<data.length-1;j++){
        			if(data[i]['vessel_no']==data[j]['vessel_no'])found=1;
        		}
        		if(found==0){
					ldata[ldata.length]=jQuery.parseJSON(JSON.stringify(data[i]));
					ldata[ldata.length-1]['movement_type']='S';
					ldata[ldata.length-1]['movement_type_desc']='Shifting';
					ldata[ldata.length-1]['loc_cd_from']=ldata[ldata.length-1]['loc_cd_to'];
					ldata[ldata.length-1]['loc_cd_from_desc']=ldata[ldata.length-1]['loc_cd_to_desc'];
					ldata[ldata.length-1]['loc_cd_to']='';
					ldata[ldata.length-1]['loc_cd_to_desc']='';
					ldata[ldata.length-1]['bollard_from']='';
					ldata[ldata.length-1]['bollard_to']='';
					ldata[ldata.length-1]['ref_vessel_no']=ldata[ldata.length-1]['vessel_no'];
					ldata[ldata.length-1]['plan_time']='';
					ldata[ldata.length-1]['plan_time_desc']='Secure';
        		}
        	}
        	lovWithData(null,'vessel_no,Vessel No,80,left#vessel_name,Vessel Name,160,left#loc_cd_from_desc,Location Name,80,left#assessed,Assessed,80,left#realised,Realised,80,left',ldata,'undefined');
        }
        
        function openBerthPlanReport(){
        	var mdate = document.forms[0].elements['bean.schedule_date_from_s'].value;
        	var amdno = $('#amdno').val();
        	submitDynamicForm('/birtweb/frameset',null,'__format,pdf,__asattachment,true,__report,epis_voc/reports/vessel/Berth_Plan/Berthing_Plan.rptdesign,P_DATE,'+mdate+',P_AMD_NO,'+amdno);
        }
        
    </script>  		
		
		
	</div>	
	
	</div>
	
	</div>
	



	<table width=100% >
		<tr>
		</tr>		
		<tr>
		<td align="right">			     
			<g:QuickLink text="Back to Berth Meeting Show" 
		                 task="show" />	          
		</td>
	</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
<script>
var vslData;var vslLookupData;

function afterDateTimePicker(dt){
	  
	var dtv = document.forms[0].elements[dt].value;
	if(dtv.length==0){
		vslData = new Array();
		accept();
		$('#dg').datagrid('loadData',vslData);
		return;
	}
	
	
	
	var sendData = { task: "getLOV", NAME: "BERTH_PROGRAM_DTL,BERTH_PROGRAM_HDR", PARAM: "m_type,I,m_date,"+document.forms[0].elements[dt].value};			
		$.post("VesselBerthManagementAction.action", sendData,
			function(data) {
				var dataAry = data.split('####');
				
				var hdrData = jQuery.parseJSON(dataAry[1]);
				if(hdrData.length==0){
					document.forms[0].elements['bean.amd_no'].value='0';
					$('#amdno').val('');
				}
				else{
					document.forms[0].elements['bean.amd_no'].value= parseInt(hdrData[0]['bean.amd_no'])+1;
					$('#amdno').val(hdrData[0]['bean.amd_no']);
				}
				
				vslLookupData = jQuery.parseJSON(dataAry[0]);
				data = '{"total":'+vslLookupData.length+',"rows":'+dataAry[0]+'}';
				vslData = jQuery.parseJSON(dataAry[0]);
				accept();
				if(document.forms[0].elements['bean.amd_no'].value=='0')vslData = new Array();
 				$('#dg').datagrid('loadData',vslData);
		     	return;						     
			}
		);
}


	
</script>
</body>
		
	

</html>
