<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html lang="en-US">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" >
    <meta http-equiv="Content-Language" content="en">
	<link rel="stylesheet" href="css/ui-lightness/jquery-ui-1.8.21.custom.css">
    <script type="text/JavaScript" src="js/jsDraw2DX.js"></script>
	<style>
	.berth { padding: 0px; margin:0px;position: absolute; font-size: .8em;background-color: blue;color:white;height:25px; left:0px;}
	.draggable { padding: 0px; margin:0px;position: absolute; font-size: .6em;background-color: red;}
	.draggableF { padding: 0px; margin:0px;position: absolute; font-size: .6em;background-color: yellow;}
	.draggableA { padding: 0px; margin:0px;position: absolute; font-size: .6em;background-color: orange;}
	.draggableE { padding: 0px; margin:0px;position: absolute; font-size: .6em;background-color: black;}
	.draggableLbl{ overflow:hidden;padding: 0px; margin:0px;position: absolute; font-size: .8em;background-color: gray;color:white;border:0px solid gray}
	.ui-widget-header p, .ui-widget-content p { margin: 0; }
	.selected {	background-color: red; border-color: #B98;}
	div.centered{display:none;font-size: .9em;position:absolute;top:80px;left:760px;width:250px;height:200px;background-color:#D4FFAA;border:1px solid black;padding:5px;}
	</style>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<script src="js/jquery-ui-1.8.21.custom.js"></script>
	<div id="graphics2" style="margin:0px;padding:0px;position:absolute;overflow:auto;top:80px;left:10px;width:750px;height:500px;">
	<div id="graphics" style="width:1000px;height:1000px"></div>
	</div>
	<input type=button value="-" onclick="zoom(-0.1)"><input type=button value="+" onclick="zoom(0.1)">
	<input type=button value="Move" onclick="move()">
	<label style='background-color: orange'>&nbsp;&nbsp;</label>Actual&nbsp;&nbsp;
	<label style='background-color: yellow'>&nbsp;&nbsp;</label>Planned&nbsp;&nbsp;
	<label style='background-color: red'>&nbsp;&nbsp;</label>Planning&nbsp;&nbsp;
	<%=request.getAttribute("DateRange")%>
	<div id=shipinfo class="centered"></div>
	<div id="port_area" title="Berth Allocation" style='left:0px;top:0px;display:none'></div>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/JavaScript">
	
var berthLengths = <%=request.getAttribute("BerthLengths")%>;
var berthInfos = <%=request.getAttribute("BerthInfos")%>;
var berthLocCodes = <%=request.getAttribute("BerthCodes")%>;
var shipPositions = <%=request.getAttribute("ShipPositions")%>;
var bollards = <%=request.getAttribute("BollardLengths")%>;


var gridData = [1,50,500];
var berthData;var shipData;var prevPosition;

var ie=false;if(document.all)ie=true;var gr;
var canvasDiv=document.getElementById("graphics");
canvasDiv.onmousemove = getMouseXY;

var berthPlotData = [
[7,479, 31,453, 37,458, 12,484],[88,480,120,438,128,444,96,485],[538,461,578,410,589,421,551,470],[581,406,623,356,635,366,593,415],
[630,347,678,287,690,297,642,358],[681,284,728,223,739,233,693,293],[420,468,459,418,470,427,430,476],[464,413,503,363,514,372,475,421],
[526,340,412,251,421,241,533,329],[278,239,411,238,411,250,278,252],[147,239,276,239,276,252,147,252],[373,44,461,32,464,44,376,56],
[497,22,586,10,588,21,500,34],[645,11,734,13,734,26,645,24]
];
var shipLines = [
[5,476,29,450],[85,478,118,437],[537,459,575,410],[580,404,621,354],[628,345,676,285],[679,282,725,221],[432,477,471,428],[478,422,516,373],
[535,326,423,238],[410,235,278,235],[274,236,146,236],[376,58,464,46],[500,36,588,24],[644,26,733,28]];

var berthCodes = berthCodesInHeader;


var berthDivs;var selections;

var scale = 1;
var width = $('#graphics2').width()-10;
var height = $('#graphics2').height()-10;

zoom(0);   
   

function move(){

	selections = new Array();
	for(var i=0;i<berthDivs.length;i++){
		var colr = berthDivs[i].brush.color.getValue();
		if(colr=='lime')selections[selections.length]=i;
	}
	if(selections.length==0){
		alert('Please select berth(s)');
		return;
	}
		
	berthData = new Array();
	shipData = new Array();
	for(var i=0;i<selections.length;i++){
		berthData[i] = [berthCodes[selections[i]],berthLengths[selections[i]]];
		for(var j=0;j<shipPositions[selections[i]].length;j++){
			shipData[shipData.length] = [ 
			shipPositions[selections[i]][j][3], 
			shipPositions[selections[i]][j][1]-shipPositions[selections[i]][j][0], 
			shipPositions[selections[i]][j][0],
			berthData.length-1, shipPositions[selections[i]][j][2], selections[i], j ];
		}
	}
   
	document.getElementById('port_area').innerHTML='';

	drawBerths('port_area', berthData, gridData[1]);
	drawShip(document.getElementById('port_area'),shipData);
	
	var pa = document.getElementById('port_area');
	pa.innerHTML+="<div style='position:absolute;top:340px;left:200px'><input type=button value='Submit' onclick='saveData()'> <input type=button value='Cancel' onclick='$(\"#port_area\").dialog(\"close\");'></div>";

	$( "#port_area" ).dialog({
			height: 400, width: gridData[2],resizable: false,
			modal: true
	});
	

	$( ".draggable" ).draggable({
		helper: function(){
			prevPosition = [$(this).offset().top, $(this).offset().left, $('#'+'lbl_'+this.id).offset().top,$('#'+'lbl_'+this.id).offset().left];
			return $(this);
		},
		grid:[ gridData[0], gridData[1] ],
		containment: 'parent',
		drag: function(event, ui) { 
			if(ui.position.top>berthData.length*gridData[1])ui.position.top=berthData.length*gridData[1]-10;
			if(ui.position.left<50)ui.position.left=50;
			var	vals = shipData[this.id.substr(5)];
			var lbl = document.getElementById('lbl_'+this.id);
			
			var ft = getBollardFromTo(((Math.round(ui.position.left)/gridData[0])-50/gridData[0]), ((Math.round(ui.position.left)/gridData[0])-50/gridData[0] + ($( "#"+this.id ).width())/gridData[0]), bollards[selections[(Math.round(ui.position.top)+10-50)/50]] );
			if(bollards[selections[(Math.round(ui.position.top)+10-50)/50]].length==1)lbl.innerHTML =  vals[0];
			else lbl.innerHTML =  vals[0] + '<br>' + ft[0] +  ' To ' + ft[1]; 
			lbl.style.left =  ui.position.left+'px';
			lbl.style.top =  ui.position.top+10+'px';
			
		},
		stop: function(event, ui) { 
			
			var	vals = shipData[this.id.substr(5)];
			
			for(var i=0;i<shipData.length;i++){
				
				for(var j=0;j<shipData.length;j++){
					if(i==j)continue;
					if(this.id!='ship_'+i && this.id!='ship_'+j)continue;
					if( Math.round($('#ship_'+i).position().top) == Math.round($('#ship_'+j).position().top) ){
						if( $('#ship_'+i).position().left >= $('#ship_'+j).position().left && 
						$('#ship_'+i).position().left <= $('#ship_'+j).position().left + $('#ship_'+j).width()){
							$(this).offset({top: prevPosition[0], left: prevPosition[1]});
							$('#'+'lbl_'+this.id).offset({top: prevPosition[2], left: prevPosition[3]});
							var lbl = document.getElementById('lbl_'+this.id);
							lbl.innerHTML =  ((Math.round(ui.position.left)/gridData[0])-50/gridData[0]) +  ' To ' + ((Math.round(ui.position.left)/gridData[0])-50/gridData[0] + ($( "#"+this.id ).width())/gridData[0]) + '<br>' + vals[0];
							
							var ft = getBollardFromTo(((Math.round($(this).position().left)/gridData[0])-50/gridData[0]), ((Math.round($(this).position().left)/gridData[0])-50/gridData[0] + ($( "#"+this.id ).width())/gridData[0]), bollards[selections[(Math.round($(this).position().top)+10-50)/50]] );
							lbl.innerHTML =  vals[0] + '<br>' + ft[0] +  ' To ' + ft[1];
							if(bollards[selections[(Math.round($(this).position().top)+10-50)/50]].length==1)lbl.innerHTML =  vals[0];
							return true;
						}
					}
				}
				if(this.id!='ship_'+i)continue;
				for(var j=0;j<berthData.length;j++){
					
					if( Math.round($('#ship_'+i).position().top)+10 == Math.round($('#berth_'+j).position().top) 
					&& $('#ship_'+i).position().left + $('#ship_'+i).width() > $('#berth_'+ j).position().left + $('#berth_'+j).width()
					){
						$(this).offset({top: prevPosition[0], left: prevPosition[1]});
						$('#'+'lbl_'+this.id).offset({top: prevPosition[2], left: prevPosition[3]});
						var lbl = document.getElementById('lbl_'+this.id);
						lbl.innerHTML =  ((Math.round(ui.position.left)/gridData[0])-50/gridData[0]) +  ' To ' + ((Math.round(ui.position.left)/gridData[0])-50/gridData[0] + ($( "#"+this.id ).width())/gridData[0]) + '<br>' + vals[0];
						
						var ft = getBollardFromTo(((Math.round($(this).position().left)/gridData[0])-50/gridData[0]), ((Math.round($(this).position().left)/gridData[0])-50/gridData[0] + ($( "#"+this.id ).width())/gridData[0]), bollards[selections[(Math.round($(this).position().top)+10-50)/50]] );
						lbl.innerHTML =  vals[0] + '<br>' + ft[0] +  ' To ' + ft[1];
						if(bollards[selections[(Math.round($(this).position().top)+10-50)/50]].length==1)lbl.innerHTML =  vals[0];
						return true;
					}
				}
			}
			
			var shipIdx = [vals[5],vals[6]];

			var berthIdx=0;
			for(var i=0;i<berthCodes.length;i++){
				if(berthCodes[i]==berthData[(Math.round(ui.position.top)+10-50)/50][0])berthIdx = i;
			}
			
			var newPositions = new Array();var pos =[];
			for(var i=0;i<shipPositions.length;i++){
				newPositions[i] = new Array();
				for(var j=0;j<shipPositions[i].length;j++){
					if(!(i==shipIdx[0] && j==shipIdx[1]))
					{
						newPositions[i][newPositions[i].length]=shipPositions[i][j];
					}
					else pos = shipPositions[i][j];
				}
			}
			
			var pX = (Math.round(ui.position.left)-50)/gridData[0];
			var pY = (Math.round(ui.position.left)-50)/gridData[0]+($(this).width()/gridData[0]);
			
			newPositions[berthIdx][newPositions[berthIdx].length] = [pX, pY, 0, this.getAttribute('title'), pos[4], pos[5]];
			shipPositions = newPositions;
			zoom(0);
			
			for(var i=0;i<selections.length;i++){
				var obj = berthDivs[selections[i]];
				obj.brush=new jxBrush(new jxColor('lime'));
				obj.draw(gr);
			}
			
			
			move();
			

		}
	}); 

}

function saveData(){
	
	for(var i=0;i<shipPositions.length;i++){
		for(var j=0;j<shipPositions[i].length;j++){
			if(shipPositions[i][j][2]==0){
				var ft = getBollardFromTo(shipPositions[i][j][0],shipPositions[i][j][1],bollards[i]);
				if(berthInfos[i].split("#")[4].split(",").length==1)ft = [0,0];
				var sendData = { task: "update", vessel_no: shipPositions[i][j][5], berth_code: berthLocCodes[i], mark_from: ft[0], mark_to: ft[1]};			
				$.post("VesselBerthManagementAction.action", sendData,
						   function(data) {
						     alert(data);
						     $("#port_area").dialog("close");
						     return;						     
				});
			}
		}
	}
	
	
}

function getBollardFromTo(from, to, bl){
	var pt_from = 0;
	var pt_to = 0;
	var tot = 0;
	for(var j=0;j<bl.length;j++){
		tot += bl[j];
		if(pt_from==0 && from<tot)pt_from = j+1;
		if(pt_to==0 && to<=tot)pt_to = j+2;
	}
	return [pt_from,pt_to];
}

function drawBerths(divName, berthData, gridHeight){
	var dv = document.getElementById(divName);
	var h = "";
	for(var i=0;i<berthData.length;i++){
		var bl  = bollards[selections[i]];
		h += "<div class='berth' id='berth_"+i+"' style='left:50px;width:"+(berthData[i][1]*gridData[0])+"px;top:"+ ((i+1)*gridHeight) +"px;'></div>";
		h += "<div class='berth' id='berth_lbl_"+i+"' style='width:48px;top:"+ ((i+1)*gridHeight) +"px;'>"+berthData[i][0].replace(/<br>/g,' ')+"</div>";
		var leftv = 50;
		for(var j=0;j<bl.length;j++){
			var mrk = j+1;
			if(bl.length==1)mrk='';
			h += "<div class='berth' style='font-size: .5em;border:1px solid green;width:"+(bl[j]-2)+"px;height:10px;left:"+leftv+"px;top:"+ ((i+1)*gridHeight+25) +"px;'>"+mrk+"</div>";
			leftv += bl[j];
		}
	}
	dv.innerHTML=dv.innerHTML+h;
}


function drawShip(dv,areas){

	var h = '';
	for(var i=0; i<areas.length; i++){
		var ft = getBollardFromTo(areas[i][2], (areas[i][2]+areas[i][1]), bollards[selections[areas[i][3]]] );
		var cls = 'draggable';
		if(areas[i][4]==1)cls = 'draggableF';
		if(areas[i][4]==2)cls = 'draggableA';
		if(areas[i][4]==9)cls = 'draggableE';
		var shipDtl = areas[i][0].replace(/ /g,'&nbsp;')+"<br>"+ft[0]+" To "+ft[1];
		if(bollards[selections[areas[i][3]]].length==1)shipDtl=areas[i][0].replace(/ /g,'&nbsp;');
		h += "<div id='ship_"+i+"' title='"+areas[i][0]+"' class='"+cls+"' style='width:"+areas[i][1]*gridData[0]+"px; height:10px; left:"+(areas[i][2]*gridData[0]+50)+"px; top:"+((areas[i][3]+1)*50-10)+"px;'></div>";
		h += "<div id='lbl_ship_"+i+"' title='"+shipDtl.replace(/<br>/g,' ')+"' class='draggableLbl' style='width:"+(areas[i][1]*gridData[0])+"px; height:25px; left:"+(areas[i][2]*gridData[0]+50)+"px; top:"+((areas[i][3]+1)*50)+"px;'>"+shipDtl+"</div>";
	}
	dv.innerHTML=dv.innerHTML+h;
}

   
function selectBerth(evt, obj) {
	var colr = obj.brush.color.getValue();
	if(colr=='blue')colr='lime';else colr='blue';
	obj.brush=new jxBrush(new jxColor(colr));
	obj.draw(gr);
}   
   
   
function getBerthInfo(evt, obj) {
	//var html = '';
	var data = berthInfos[obj.i].split("#"); 
	var bdtl = data[4].split(',').length+1;
	if(bdtl==2)bdtl = 'NIL';
	var html = "<div  style='border:1px solid;;background-color:#8DDFF8'>Berth Details<hr><table>"+
	"<tr><td>Name :</td><td>"+data[0]+"</td></tr>"+ 
	"<tr><td>Length :</td><td>"+data[1]+"</td></tr>"+ 
	"<tr><td>Draft :</td><td>"+(data[2]=='null'?'Not Defined':data[2])+"</td></tr>"+
	"<tr><td>Equipments :</td><td>"+(data[3]=='Y'?'Avaiable':'Not Available')+"</td></tr>"+
	"<tr><td>Total Bollards:</td><td>"+bdtl+"</td></tr>"+
	"</table></div>";
	
	for(var i=0;i<shipPositions[obj.i].length;i++){
		var data = shipPositions[obj.i][i][4].split("#");
		var ft = getBollardFromTo(shipPositions[obj.i][i][0],shipPositions[obj.i][i][1],bollards[obj.i]);
		if(berthInfos[obj.i].split("#")[4].split(",").length==1)ft = ['Not Defined','Not Defined'];
		var bcolor='';
		if(data[8]=='Planning')bcolor='#FFA4A4';
		if(data[8]=='Planned')bcolor='#FFFFC7';
		if(data[8]=='Actual')bcolor='#FFDE9E';
		html += "<div style='border:1px solid;background-color:"+bcolor+"'><table>"+
		"<tr><td>Vessel No:</td><td>"+data[0]+"</td></tr>"+ 
		"<tr><td>Name:</td><td>"+data[1]+"</td></tr>"+ 
		"<tr><td>VCN:</td><td>"+data[2]+"</td></tr>"+ 
		"<tr><td>GRT:</td><td>"+data[3]+"</td></tr>"+ 
		"<tr><td>Bollard From:</td><td>"+ft[0]+"</td></tr>"+ 
		"<tr><td>Bollard To:</td><td>"+ft[1]+"</td></tr>"+ 
		"<tr><td>Time In:</td><td>"+data[6]+"</td></tr>"+ 
		"<tr><td>Time Out:</td><td>"+(data[7]=='null'?'Not Departed':data[7])+"</td></tr>"+ 
		"<tr><td>Status:</td><td>"+data[8]+"</td></tr>"+ 
		"</table></div>";
	}
	
	document.getElementById('shipinfo').style.height = (120+shipPositions[obj.i].length*180)+'px';
	document.getElementById('shipinfo').innerHTML =  html;
	document.getElementById('shipinfo').style.display='block';
	document.getElementById('shipinfo').style.overflow='hidden';
}   
   
function getShipInfo(evt, obj) {
	var data = shipPositions[obj.i][obj.j][4].split("#");
	var ft = getBollardFromTo(shipPositions[obj.i][obj.j][0],shipPositions[obj.i][obj.j][1],bollards[obj.i]);
	if(berthInfos[obj.i].split("#")[4].split(",").length==1)ft = ['Not Defined','Not Defined'];
	var html = "<table>"+
	"<tr><td>Vessel No:</td><td>"+data[0]+"</td></tr>"+ 
	"<tr><td>Name:</td><td>"+data[1]+"</td></tr>"+ 
	"<tr><td>VCN:</td><td>"+data[2]+"</td></tr>"+ 
	"<tr><td>GRT:</td><td>"+data[3]+"</td></tr>"+ 
	"<tr><td>Bollard From:</td><td>"+ft[0]+"</td></tr>"+ 
	"<tr><td>Bollard To:</td><td>"+ft[1]+"</td></tr>"+ 
	"<tr><td>Time In:</td><td>"+data[6]+"</td></tr>"+ 
	"<tr><td>Time Out:</td><td>"+(data[7]=='null'?'Not Departed':data[7])+"</td></tr>"+ 
	"<tr><td>Status:</td><td>"+data[8]+"</td></tr>"+ 
	"</table>";
	document.getElementById('shipinfo').style.height = '180px';
	document.getElementById('shipinfo').innerHTML =  html;
	document.getElementById('shipinfo').style.display='block';
	document.getElementById('shipinfo').style.overflow='hidden';
}   
function getShipInfoOut(evt, obj) {
	document.getElementById('shipinfo').style.display='none';
}   

function createShipPositions(shipPositions, shipLines, graph){
   
	for(var i=0;i<shipLines.length;i++){
		var bpoints = getPointsInLine(shipLines[i][0],shipLines[i][1],shipLines[i][2],shipLines[i][3]);
		for(var j=0;j<shipPositions[i].length;j++){
			var scolor = 'red';
			if(shipPositions[i][j][2]==1)scolor='yellow';
			if(shipPositions[i][j][2]==2)scolor='orange';
			//alert('bpoints len:' + bpoints.length + ' : ' + shipPositions[i][j][0] + ',' + shipPositions[i][j][1] + ',' + berthLengths[i]);
			var si = Math.round( shipPositions[i][j][0]*40/berthLengths[i]);
			var ei = Math.round( shipPositions[i][j][1]*40/berthLengths[i])-1;
			
			if(si>=bpoints.length || si<0){si = bpoints.length-1;scolor = 'black';shipPositions[i][j][2]=9;}
			if(ei>=bpoints.length || ei<0){ei = bpoints.length-1;scolor = 'black';shipPositions[i][j][2]=9;}

			//if(si>=bpoints.length){si = bpoints.length-1;scolor = 'black';shipPositions[i][j][2]=9;}
			//if(ei>=bpoints.length){ei = bpoints.length-1;scolor = 'black';shipPositions[i][j][2]=9;}
			
			var pen = new jxPen(new jxColor(scolor),'6px');
			var line = new jxLine(new jxPoint(bpoints[si][0],bpoints[si][1]),new jxPoint(bpoints[ei][0],bpoints[ei][1]),pen);
			line.i = i;
			line.j = j;
			line.addEventListener('mouseover', getShipInfo);
			line.addEventListener('mouseout', getShipInfoOut);
			line.draw(graph);
		}
	}
   
   
   
}
   
   
function getPointsInLine(x1,y1,x2,y2){
	var dx = x2-x1;
	var dy = y2-y1;
	var bpoints = new Array(40);
	for(var i=0;i<bpoints.length;i++){
		var px = x1 + (i/(bpoints.length-1)) * dx;
		var py = y1 + (i/(bpoints.length-1)) * dy;
		bpoints[i] = [Math.round(px),Math.round(py)];
	}
	return bpoints;
}
   
function createBerths(berthPlotData, graph){
	berthDivs = new Array();
	var brush = new jxBrush(new jxColor('blue'));
	for(var i=0;i<berthPlotData.length;i++){
		var pg = new jxPolygon(getPointArray(berthPlotData[i]),null,brush);
		pg.i = i;
		pg.addEventListener('mousedown', selectBerth);
		pg.addEventListener('mouseover', getBerthInfo);
		pg.addEventListener('mouseout', getShipInfoOut);
		pg.draw(graph);
		berthDivs[i]=pg;
	}
}   
   

function getPointArray(points){
	var pa = new Array();
	for(var i=0;i<points.length;i+=2){
		pa[pa.length]=new jxPoint(points[i],points[i+1]);
	}
	return pa;
}

function getMouseXY(e)
{
  if (ie)
	{
	mouseX = event.clientX + document.body.parentElement.scrollLeft;
	mouseY = event.clientY + document.body.parentElement.scrollTop;
  } else {
	mouseX = e.pageX;
	mouseY = e.pageY;
  } 

  if (mouseX < 0){mouseX = 0}
  if (mouseY < 0){mouseY = 0} 
 
  mouseX =mouseX - canvasDiv.offsetLeft;
  mouseY =mouseY - canvasDiv.offsetTop;

  return true;
}

   
function zoom(s){
	scale+=s;
	canvasDiv.style.width=parseInt(scale*width)+'px';;
	canvasDiv.style.height=parseInt(scale*height)+'px';
	if(gr!=null)gr.getDiv().innerHTML='';
	gr = new jxGraphics(canvasDiv);
	gr.scale=scale;
	img = new jxImage(new jxPoint(0,0), 'image/berth.png', width, height);
	img.draw(gr);
	createBerths(berthPlotData,gr);
	createShipPositions(shipPositions, shipLines, gr);
}
</script>
</html>