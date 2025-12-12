var g_widht;
var g_height;
var g_lookupID;

// For Search Start
var v_columnNames_for_search;
var v_fieldNames_for_search;
var v_textFieldNames_for_search;
var v_actionName_for_search;
var v_task_for_search;
var v_paramLists_for_search;
var v_paramFieldnames_for_search;
var v_lookup_title_for_search;
var v_width_for_search;
var v_height_for_search;
var v_lookupID_for_search;
var v_isParamFieldsNullable_for_search;
var v_highlightedColumnName_for_search;
var v_highlightedColumnValue_for_search;
var v_search_task_for_search="";
var v_paginated_for_search;


var v_searchFld=null;
var v_searchCond=null;
var v_searchVal=null;
var v_search_clicked = 0;
//For Search end
function lookupClose()
 { 
	var newdiv = document.getElementById('popUpDiv_'+g_lookupID);
    newdiv.innerHTML="";
    popup('popUpDiv_'+g_lookupID,null,null);
    if(v_search_clicked==1){v_search_clicked=0;return;}
    try{
    	document.body.removeChild(document.getElementById('sfrmdiv'));
    	afterLookup(g_lookupID);
    }catch(e){}
 }	

function lookupCancel()
{
   var newdiv = document.getElementById('popUpDiv_'+g_lookupID);
   newdiv.innerHTML="";
   popup('popUpDiv_'+g_lookupID,null,null);
   try{afterLookupCancel(g_lookupID);}catch(e){}
}	

function showLookupForSearch(searchFld,searchCond,searchVal)
{
	//alert(searchFld+"|:"+searchCond+"|:"+searchVal);
	v_searchFld=searchFld;
	v_searchCond=searchCond;
	v_searchVal=searchVal;
	v_search_clicked=1;

	lookupClose();
	showLookup(v_columnNames_for_search,v_fieldNames_for_search,v_textFieldNames_for_search,v_actionName_for_search,v_task_for_search,v_paramLists_for_search,v_paramFieldnames_for_search,v_lookup_title_for_search,v_width_for_search,v_height_for_search,v_lookupID_for_search,v_isParamFieldsNullable_for_search,v_highlightedColumnName_for_search,v_highlightedColumnValue_for_search,v_paginated_for_search);
}

function showLookupForClearSearch()
{
	
	v_searchFld=null;
	v_searchCond=null;
	v_searchVal=null;
	
	v_search_task_for_search="clear_search";
	lookupClose();
	showLookup(v_columnNames_for_search,v_fieldNames_for_search,v_textFieldNames_for_search,v_actionName_for_search,v_task_for_search,v_paramLists_for_search,v_paramFieldnames_for_search,v_lookup_title_for_search,v_width_for_search,v_height_for_search,v_lookupID_for_search,v_isParamFieldsNullable_for_search,v_highlightedColumnName_for_search,v_highlightedColumnValue_for_search,v_paginated_for_search);
}
function showLookup(v_columnNames,v_fieldNames,v_textFieldNames,v_actionName,v_task,v_paramLists,v_paramFieldnames,v_lookup_title,v_width,v_height,v_lookupID,v_isParamFieldsNullable,v_highlightedColumnName,v_highlightedColumnValue,v_paginated)
{
       
	// For Search Start
	v_columnNames_for_search=v_columnNames;
	v_fieldNames_for_search=v_fieldNames;
	v_textFieldNames_for_search=v_textFieldNames;
	v_actionName_for_search=v_actionName;
	v_task_for_search=v_task;
	v_paramLists_for_search=v_paramLists;
	v_paramFieldnames_for_search=v_paramFieldnames;
	v_lookup_title_for_search=v_lookup_title;
	v_width_for_search=v_width;
	v_height_for_search=v_height;
	v_lookupID_for_search=v_lookupID;
	v_isParamFieldsNullable_for_search=v_isParamFieldsNullable;
	v_highlightedColumnName_for_search=v_highlightedColumnName;
	v_highlightedColumnValue_for_search=v_highlightedColumnValue;
	v_paginated_for_search=v_paginated;
	//For Search end
	
	

	var textFieldNameTokens = v_textFieldNames.split( "," );
	var currentTagTokens = v_paramLists.split( "," );
	var paramFieldNamesTokens = v_paramFieldnames.split( "," );
	
	var v_isParamFieldsNullableARR = new Array();
	if(v_isParamFieldsNullable == "default" ){
		v_isParamFieldsNullableARR = new Array(currentTagTokens.length);
		  for ( var i = 0; i < currentTagTokens.length; i++ ){
			  v_isParamFieldsNullableARR[i]="false";
		  }
	}else{
	   v_isParamFieldsNullableARR = v_isParamFieldsNullable.split( "," );
	}
	
	
	if(currentTagTokens.length != paramFieldNamesTokens.length){
		  throw new Error("Number of entrys in paramLists and paramFieldNames is mismatching in jsp page ");
	}
	if(currentTagTokens.length!=v_isParamFieldsNullableARR.length){
		  throw new Error("Number of entrys in paramLists and isParamListsNullable is mismatching in jsp page ");
	}
	
	
	
	// to clear the value in the text field: Start
	  if(textFieldNameTokens.length>0 && textFieldNameTokens != "null"){
		  for ( var i = 0; i < textFieldNameTokens.length; i++ )
		  {
			  var testFieldname = textFieldNameTokens[ i ];
			  var v = document.getElementsByName(testFieldname);
			  v[0].value="";
		  }
	 }

  // to clear the value in the text field: End	
  var vwid=200;	
  var vhth=200;
  if(v_width == "")  vwid=200; else vwid=parseInt(v_width);
  if(v_height == "") vhth=200; else vhth=parseInt(v_height);
	  
  g_widht=vwid;
  g_height=vhth;
  g_lookupID=v_lookupID;
	
  popup('popUpDiv_'+g_lookupID,v_width,v_height);


  
//  var currentTagTokens = v_paramLists.split( "," );
//  var paramFieldNamesTokens = v_paramFieldnames.split( "," );
  var paramValues = "";
  if(v_paramLists.length>0 && v_paramLists != "null"){
	  for ( var i = 0; i < currentTagTokens.length; i++ )
	  {
		  tokn = currentTagTokens[ i ];
		  var v = document.getElementsByName(tokn);
		  
		  if(v != "null" && v[0] == undefined){
			  lookupClose();
			  throw new Error("No Field found with field name "+tokn);
		  }
		  var paramFieldValueFromPage="null";
          //alert(v_isParamFieldsNullableARR[i]+"|"+v+"|"+v[0].value);
		  if(v != "null" && v[0].value=="" &&  v_isParamFieldsNullableARR[i]=="false"){
			  
			  var fldname= paramFieldNamesTokens[i];
			  if(fldname == 'null' || fldname == undefined)
				  fldname="some field(s)";
			  alert(fldname +" is required for Lookup...");
			  try{
			     v[0].focus();
			  }catch(e)
			  {}
			  lookupClose();
			  return false;
			  
		  }
		  // AB
		  else if(v != "null" && v[0] != undefined && v[0].value!=""){
			  paramFieldValueFromPage=v[0].value;
			  
		  }
		  // AB
		  //paramValues=paramValues+","+v[0].value; // AB
		  paramValues=paramValues+","+paramFieldValueFromPage;
	  }
 }
  paramValues=paramValues.substring(1);
  // AB
//  if(paramValues==","){
//	  alert("is required");
//	  lookupClose();
//	  return false;
//  }
 // AB 
  if(document.getElementById('lookupfrm')!=null)
  {
    return;
  }
    var newdiv = document.getElementById('popUpDiv_'+g_lookupID);

	var ss="<div border='0' width='100%' height='5px' style='overflow:none'>";
	ss=ss+"<table width='100%' border='0' >";
	ss=ss+"<tr class=\"lokkupTopColor\" bgcolor='black'><td align='left' class='lookupTitle'>"+v_lookup_title+"</td><td align='right' width='5px'>";
	ss=ss+"<span align='right'>";
	//ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"lookupClose()\" /></span>";
	ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"lookupCancel()\" /></span>";
	ss=ss+"</td></tr>";
	ss=ss+"</table>";
	ss=ss+"</div>";
	ss=ss+"<div style='overflow:auto'>";
   
   ss = ss + "<iframe style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+4)+" height="+(vhth+45)+"/>";
   ss=ss+"</div><hr><input type=button class=button value=Submit>";
   
   newdiv.innerHTML = ss;
  
   document.body.appendChild(newdiv);
   var vurl = v_actionName;
   
   var vvar;
   if(v_searchFld==null) {  // AB SEARCH
	  // alert("NORMAL");
	   vvar = [["columnNames",v_columnNames],
	               ["fieldNames",v_fieldNames],
	               ["textFieldNames",v_textFieldNames],
	               ["task",v_task],
	               ["actionName",v_actionName],
	               ["highlightedColumnName",v_highlightedColumnName],
	               ["highlightedColumnValue",v_highlightedColumnValue],
	               ["paramLists",paramValues],
	               ["paginated",v_paginated]];
	   
   // AB SEARCH START
   }else{ 
	 //  alert("SEARCH");
	   vvar = [["columnNames",v_columnNames],
               ["fieldNames",v_fieldNames],
               ["textFieldNames",v_textFieldNames],
               ["task",v_task],
               ["actionName",v_actionName],
               ["highlightedColumnName",v_highlightedColumnName],
               ["highlightedColumnValue",v_highlightedColumnValue],
               ["paramLists",paramValues],
               ["paginated",v_paginated],
               ["searchFld",v_searchFld],
               ["searchCond",v_searchCond],
               ["searchVal",v_searchVal]];
   }

   v_searchFld=null;
   v_searchCond=null;
   v_searchVal=null;
  // AB SEARCH END
   
   postData(vurl,vvar,'lookupfrm');
}

var contextpath='';

function postData(param,vals)
{
  if(document.getElementById('sfrmdiv')!=null)document.body.removeChild(document.getElementById('sfrmdiv'));

  var dv = document.createElement('div');
  dv.setAttribute('id','sfrmdiv');
  
  var ext = '';
  if(param.indexOf('.do')>0 || param.indexOf('.jsp')>0)ext='';
  
  var cpath = contextpath; if(param.indexOf(contextpath)==0)cpath='';
  
  var h ="<form target=lookupfrm method=post action='"+cpath+param+ext+"' name=sfrm>";
  for(var i=0;i<vals.length;i++)
  {
    h=h+"<input type=hidden name='"+vals[i][0]+"' value='"+vals[i][1]+"'>";
  }
  h=h+"</form>";
  dv.innerHTML=h;
  
  document.body.appendChild(dv);
  
  document.forms['sfrm'].submit();
}

function postForm(param,vals)
{
  if(document.getElementById('sfrmdiv')!=null)document.body.removeChild(document.getElementById('sfrmdiv'));

  var dv = document.createElement('div');
  dv.setAttribute('id','sfrmdiv');
  
  var ext = '';
  if(param.indexOf('.do')>0 || param.indexOf('.jsp')>0)ext='';
  
  var cpath = contextpath; if(param.indexOf(contextpath)==0)cpath='';
  
  var h ="<form method=post action='"+cpath+param+ext+"' name=sfrm>";
  for(var i=0;i<vals.length;i++)
  {
    h=h+"<input type=hidden name='"+vals[i][0]+"' value='"+vals[i][1]+"'>";
  }
  h=h+"</form>";
  dv.innerHTML=h;
  
  document.body.appendChild(dv);
  
  document.forms['sfrm'].submit();
}


//popup div
function toggle(div_id) {
	var el = document.getElementById(div_id);
	if ( el.style.display == 'none' ) {	el.style.display = 'block';}
	else {el.style.display = 'none';}
}
function blanket_size(popUpDivVar) {
	if (typeof window.innerWidth != 'undefined') {
		viewportheight = window.innerHeight;
	} else {
		viewportheight = document.documentElement.clientHeight;
	}
	if ((viewportheight > document.body.parentNode.scrollHeight) && (viewportheight > document.body.parentNode.clientHeight)) {
		blanket_height = viewportheight;
	} else {
		if (document.body.parentNode.clientHeight > document.body.parentNode.scrollHeight) {
			blanket_height = document.body.parentNode.clientHeight;
		} else {
			blanket_height = document.body.parentNode.scrollHeight;
		}
	}
	var blanket = document.getElementById('blanket_'+g_lookupID);
	blanket.style.height = blanket_height + 'px';
	var popUpDiv = document.getElementById(popUpDivVar);
	popUpDiv_height=blanket_height/2-150;//150 is half popup's height
	popUpDiv.style.top = popUpDiv_height + 'px';
}


function window_pos(popUpDivVar,lookupWindowWidth,lookupWindowHeight) {
    var popupButton=popUpDivVar.replace("popUpDiv_", "b_");
    var e = document.getElementById(popupButton);

    var left=findPosX(e);
    var top = findPosY(e);
    
    if (typeof window.innerWidth != 'undefined') {
		viewportwidth = window.innerHeight;
	} else {
		viewportwidth = document.documentElement.clientHeight;
	}
	if ((viewportwidth > document.body.parentNode.scrollWidth) && (viewportwidth > document.body.parentNode.clientWidth)) {
		window_width = viewportwidth;
	} else {
		if (document.body.parentNode.clientWidth > document.body.parentNode.scrollWidth) {
			window_width = document.body.parentNode.clientWidth;
		} else {
			window_width = document.body.parentNode.scrollWidth;
		}
	}
	var popUpDiv = document.getElementById(popUpDivVar);

    popUpDiv.style.left = left + 'px';
    popUpDiv.style.top = top + 'px';
  
    // *********************************************
    // To adjust X coordinate
    // *********************************************
    /*
    var sum= (parseInt(lookupWindowWidth)*10)+parseInt(left);
   // if(lookupWindowWidth != null && (sum+20)> parseInt(window_width)){
      if(lookupWindowWidth != null && sum > parseInt(window_width)){
    	//var newPos=parseInt(left)- parseInt(lookupWindowWidth);
	    //newPos=newPos-250;
	    var newPos=parseInt(left)- (parseInt(lookupWindowWidth));
	   popUpDiv.style.left = newPos + 'px';
	  }
    */
    
// *********************************************
// NEW X Coordinate adjustment
// To adjust X coordinate
// *********************************************
      var adjustedLookupWindowWidth=lookupWindowWidth;
    //  alert("Window width="+window_width+" lookup width="+adjustedLookupWindowWidth+" Lookup left="+left);
      var calc=parseInt(left)- parseInt(adjustedLookupWindowWidth);
    //  alert("Lookup starting coordinate="+calc);
      if(adjustedLookupWindowWidth != null && calc<0)
    	  popUpDiv.style.left = "0" + 'px';//AB
      else if (adjustedLookupWindowWidth != null && calc>0)
    	  popUpDiv.style.left = calc + 'px';//AB
      
// *********************************************     
//   // To adjust Y coordinate
// *********************************************      
//
//        sum= parseInt(lookupWindowHeight)+parseInt(top)+30;
//       // alert("lookupWindowHeight+top+30="+sum+" || document.body.offsetHeight"+document.body.offsetHeight+" || document.documentElement.clientHeight"+document.documentElement.clientHeight);
//       // if(lookupWindowHeight != null && sum > parseInt(document.body.offsetHeight)){
//        if(lookupWindowHeight != null && sum > parseInt(document.documentElement.clientHeight)){
//        	var newPos=parseInt(top)- (parseInt(lookupWindowHeight)- 30);
//        	popUpDiv.style.top = newPos + 'px';
//  	  }
      
// *********************************************        
// NEW Y coordinate Adjustment
// To adjust Y coordinate 
// *********************************************
    
      sum= (parseInt(lookupWindowHeight))+parseInt(top) + 116;
      if(lookupWindowHeight != null && sum > parseInt(document.documentElement.clientHeight)){
      	popUpDiv.style.top = "0" + 'px';
	  }       
	
}
function popup(windowname,lookupWindowWidth,lookupWindowHeight) {
	blanket_size(windowname);
	window_pos(windowname,lookupWindowWidth,lookupWindowHeight);
	toggle('blanket_'+g_lookupID);
	toggle(windowname);		
}	
function findPosX(obj)
{
  var curleft = 0;
  if(obj.offsetParent)
      while(1) 
      {
        curleft += obj.offsetLeft;
        if(!obj.offsetParent)
          break;
        obj = obj.offsetParent;
      }
  else if(obj.x)
      curleft += obj.x;
  return curleft;
}

function findPosY(obj)
{
  var curtop = 0;
  if(obj.offsetParent)
      while(1)
      {
        curtop += obj.offsetTop;
        if(!obj.offsetParent)
          break;
        obj = obj.offsetParent;
      }
  else if(obj.y)
      curtop += obj.y;
  return curtop;
}

// popup div






var lookup_map = {};

var dataKey;var dataCols;var filtDataAry;var fields;var lookupDiv=null;var gab;
var rec_tot;var rec_cur;var rec_cols;

function populate2K(){
	
	if(rec_cur==rec_tot)return;

	try{
		var table = document.getElementById('lookupTable');
		if(table==null)return;
		var count = 0;
		var cols = dataCols.length;
		var rowCount = table.rows.length;
		for (var i = rec_cur; i<rec_tot;i++) {
			var row = table.insertRow(rowCount++);
			row.id=i;
			if(i%2==0)row.className='lEven';
			else row.className='lOdd';
			row.onclick = function(){ls(this.id);};
			for(var j=0;j<rec_cols;j++){
				var cell = row.insertCell(j);
				cell.innerHTML = filtDataAry[i*cols+j];
			}
			if((++count)==1000){
				//rec_cur=i+1;setTimeout('populate2K()',200);
				rec_cur=i+1;
				if(rec_cur<rec_tot)return; 
			}
		}
		rec_cur = rec_tot;
		setTimeout("document.getElementById('srhLbl').innerHTML = ' Records Found: "+rec_tot+" Done'",200);
	}
	catch(e){
	}

}


function ls(i){
	
	for(var j=0;j<dataCols.length;j++){
		var fld = document.forms[0].elements[fields[j]];
		if(fld!=null)fld.value= filtDataAry[i*dataCols.length+j];
	}
	closeLookup();
}

function closeLookup(){
	document.getElementById('myDiv').innerHTML="";
	document.getElementById('srhLbl').innerHTML="";
	document.body.removeChild(lookupDiv);lookupDiv=null;
}
function checkLovScroll(myDiv){
	 if (myDiv.offsetHeight + myDiv.scrollTop >= myDiv.scrollHeight-200) {
		 populate2K();
	  }
}

function loadLookup(key,flds){
	
	if(lookupDiv!=null)return;
   
    /*
	gab = document.createElement('div');
    gab.setAttribute('id', 'OVER');
    gab.className = "overlay";
    document.body.appendChild(gab);	
	*/
	
	var lval = lookup_map[key];
	if(lval==null){loadXMLDoc(key,flds);return;}
	dataKey = key;
	fields = flds.split(',');
	for(var j=0;j<fields.length;j++){
		var fld = document.forms[0].elements[fields[j]];
		if(fld!=null)fld.value= '';
	}
	lookupDiv = document.createElement("div");
	lookupDiv.setAttribute('id', 'lookupDivID');
	lookupDiv.className = "lookupDiv";
	//var styl =  "position:absolute;top:50; left:50;width:500px; height:365px;margin:-250px 0 0 -175px;z-index:99;border:2px solid;background-color: white;"; 
	//lookupDiv.setAttribute('style', styl);
	
	lookupDiv.innerHTML = 
	"Search: <input id=lov_search style='width:180px' onkeyup='if(event.keyCode==13){event.keyCode=0;filterLookup();}'> <button onclick='filterLookup()'>Search</button> <button onclick='closeLookup()'>X</button>"+
	"<hr><div onscroll='checkLovScroll(this)' id=myDiv style='width:400px;height:300px;overflow:scroll;'></div>"+
	"<hr><div id=srhLbl style='display:inline'></div>";
	//lookupDiv.style.display='none';
	document.body.appendChild(lookupDiv);
	document.getElementById('lov_search').focus();
	jQuery(
			  function($)
			  {
			    $('#lookupDivID').bind('scroll', function()
			                              {
			                                if($(this).scrollTop() + 
			                                   $(this).innerHeight()
			                                   >= $(this)[0].scrollHeight)
			                                {
			                                  alert('end reached');
			                                }
			                              });
			  }
	);
	
	filterLookup();
}

function filterLookup(){

	document.getElementById('myDiv').innerHTML="";
	document.getElementById('srhLbl').innerHTML="";
	
	var ary = lookup_map[dataKey].split('####');
	dataCols = ary[0].split(',,');
	var dataAry = ary[1].split(',,');
	
	var cols = dataCols.length;

	
	var stxt=document.getElementById('lov_search').value.toLowerCase();
	filtDataAry = new Array();
	for(var i=0;i<dataAry.length;i+=cols){
		var s = '';
		for(var j=i;j<i+cols;j++){
			s+=dataAry[j];
		}
		if(s.toLowerCase().indexOf(stxt)>=0){
			for(var j=i;j<i+cols;j++){
				filtDataAry.push(dataAry[j]);
			}
		}
	}
	var tot=filtDataAry.length/cols;
	var sb = new Array(tot+2);
	sb[0]="<table id=lookupTable class=gridtable><tr class=tableheader>";
	var scols = 0;var dwidth = 0;
	for(var i=0;i<dataCols.length;i++){
		var ary = dataCols[i].split(':');
		if(ary[1]=='0'){sb[0]+="</tr>";break;}
		else{
			scols++;
			dwidth += parseInt(ary[1]);
			sb[0]+="<th width="+ary[1]+">"+ary[0]+"</th>";
		}
	}
	lookupDiv.style.width=(dwidth+30)+'px';
	lookupDiv.style.margin= (-1*dwidth/2)+'px';
	document.getElementById('myDiv').style.width=(dwidth+20)+'px';

	
	sb[tot+1] = "</table>";
	document.getElementById('myDiv').innerHTML = sb.join("");
	document.getElementById('srhLbl').innerHTML = ' Records Found: ' + tot + ' Loading';
	rec_cur = 0;rec_tot = tot;rec_cols=scols;
	populate2K();

	
}


function loadXMLDoc(key,flds)
{
	
	var xmlhttp;
	if (window.XMLHttpRequest)
	  {// code for IE7+, Firefox, Chrome, Opera, Safari
	  xmlhttp=new XMLHttpRequest();
	  }
	else
	  {// code for IE6, IE5
	  xmlhttp=new ActiveXObject("Microsoft.XMLHTTP");
	  }
	xmlhttp.onreadystatechange=function()
	  {
	  if (xmlhttp.readyState==4 && xmlhttp.status==200)
		{
			lookup_map[key] = xmlhttp.responseText;
			loadLookup(key,flds);
		}
	  };
	xmlhttp.open("GET",contextpath+key,true);
	xmlhttp.send();
}




// Scroll Loading Lookup

var sl_url = null; var sl_fld = null; var sl_pos = 0; var sl_prm = null;var sl_finish = null;var sl_tot = null;var sl_data = null;
var sl_btn = null;

function scrollLoadLookup(url,flds,params,btn){
	if(lookupDiv!=null)return;
	
	sl_finish = false;
	sl_tot = 90000;
	sl_url = url; sl_fld = flds; sl_prm = params;sl_pos=0;sl_btn = btn;
	
	// Clear Fields
	fields = sl_fld.split(',');
	for(var j=0;j<fields.length;j++){
		var fld = document.forms[0].elements[fields[j]];
		if(fld!=null)fld.value= '';
	}
	
	lookupDiv = document.createElement("div");
	lookupDiv.setAttribute('id', 'lookupDivID');
	lookupDiv.className = "lookupDiv";
	lookupDiv.style.display='none';
	lookupDiv.innerHTML = 
	"Search: <input id=lov_search style='width:180px' onkeyDown='if(event.keyCode==9){setRadioFocus();return false;}' onkeyup='if(event.keyCode==13){event.keyCode=0;sl_finish=false;sl_pos = 0;scrollLoad();}'> <button onclick='sl_finish=false;sl_pos = 0;scrollLoad();'>Search</button> <button onclick='slCloseLookup()'>X</button>"+
	"<hr><div onscroll='scrollLoadCheckLovScroll(this)' id=myDiv style='width:400px;height:300px;overflow:auto;'></div>"+
	"<hr><div id=srhLbl style='display:inline'></div>";
	document.body.appendChild(lookupDiv);
	scrollLoad();
}

function scrollLoadCheckLovScroll(myDiv){
	 if (myDiv.offsetHeight + myDiv.scrollTop >= myDiv.scrollHeight-50) {
		 sl_pos+=100;
		 scrollLoad();
	 }
}

function scrollLoad(){
	if(sl_finish)return;
	var sendData = {};
	sendData['sl_pos']=sl_pos;
	sendData['sl_txt']=document.getElementById('lov_search').value+'%';
	sendData['sl_all']='%'+document.getElementById('lov_search').value+'%';
	if(sl_prm!=null){
		var ary = sl_prm.split(',');
		for(var i=0;i<ary.length;i++){
			sendData[ary[i]]= document.forms[0].elements[ary[i]].value;	
		}
	}
	$.post(sl_url, sendData ,
	function(data) {
		scrollLoadPopulate(data);
	});
}

function slSelectRow(i){
	for(var j=0;j<dataCols.length;j++){
		var fld = document.forms[0].elements[fields[j]];
		if(fld!=null)fld.value= sl_data[i*dataCols.length+j];
	}
	slCloseLookup();
}


function slCloseLookup(){
	document.getElementById('myDiv').innerHTML="";
	document.getElementById('srhLbl').innerHTML="";
	document.body.removeChild(lookupDiv);lookupDiv=null;
	var lid = sl_url.substring(sl_url.indexOf('task=')+5) + '_' + fields[0];
	try{
		if( document.forms[0].elements[fields[0]].value=='' )afterLookupCancel(lid);
		else afterLookup(lid);
	}
	catch(e){}
	if(sl_btn!=null)setTimeout('sl_btn.focus()',200);
}

function scrollLoadPopulate(data){

	if(sl_pos==0){
		sl_data = new Array();
	}
	var mary = data.split('####');
	dataCols = mary[1].split(',,');
	
	
	var sb = "";
	sb="<table id=lookupTable class=gridtable><tr class=tableheader><th width='30px'>&nbsp;</th>";
	var scols = 0;var dwidth = 0;
	for(var i=0;i<dataCols.length;i++){
		var ary = dataCols[i].split(':');
		if(ary[1]=='0'){sb[0]+="</tr>";break;}
		else{
			scols++;
			dwidth += parseInt(ary[1]);
			sb +="<th width="+ary[1]+">"+ary[0]+"</th>";
		}
	}
	lookupDiv.style.width=(dwidth+30)+'px';
	lookupDiv.style.margin= (-1*dwidth/2)+'px';
	document.getElementById('myDiv').style.width=(dwidth+20)+'px';
	sb += "</table>";
	lookupDiv.style.display='block';
	

	if(sl_pos==0){
		document.getElementById('myDiv').innerHTML="";
		document.getElementById('srhLbl').innerHTML="";
	
		document.getElementById('myDiv').innerHTML = sb;
		document.getElementById('srhLbl').innerHTML = ' Records Found: ' + +mary[0];
		sl_tot = parseInt(''+mary[0]);
		document.getElementById('lov_search').focus();
	}

	if(mary[2]==''){sl_finish = true;return;}

	
	var dataAry = mary[2].split(',,');
	var cols = dataCols.length;
	for(var i=0;i<dataAry.length;i+=cols){
		for(var j=i;j<i+cols;j++){
			dataAry[j] = dataAry[j].replace(/null/g,'');
			sl_data.push(dataAry[j]);
		}
	}
	var tot=dataAry.length/cols;
	
	
	var table = document.getElementById('lookupTable');
	if(table==null)return;
	var cols = dataCols.length;
	var rowCount = table.rows.length;
	for (var i = 0; i<tot;i++) {
		var row = table.insertRow(rowCount);
		row.id=rowCount-1;
		if(rowCount%2==0)row.className='lEven';
		else row.className='lOdd';
		row.onclick = function(){ if(!key_flg)slSelectRow(this.id);else key_flg=false; };
		var cellr = row.insertCell(0);
		cellr.innerHTML = "<input type=radio id=aa_"+i+" name=aa onkeyDown=radioSel(this,event)>";
		for(var j=0;j<scols;j++){
			var cell = row.insertCell(j+1);
			cell.innerHTML = dataAry[i*cols+j];
		}
		rowCount++;
	}
}

var key_flg=false;

function setRadioFocus(){
	try{
		document.getElementsByName('aa')[0].focus();
		document.getElementsByName('aa')[0].checked=true;
	}catch(e){alert(e);}
}

function radioSel(rd,e){

	if(e.keyCode==13){
		slSelectRow(rd.id.substring(3));
	}
	key_flg = true;
	
	var key = e.keyCode-48;
	
	if(key<0 || key>9)return;

	selRec += key;
	
	if(parseInt(selRec)>=rec_tot)selRec=key;
	
	try{
		document.getElementsByName('aa')[parseInt(selRec)-1].focus();
		document.getElementsByName('aa')[parseInt(selRec)-1].checked=true;
	}catch(e){}
	
	
	
}

