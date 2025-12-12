/* 
	the format of the tree definition file is simple,
	you can find specification in the Tigra Menu documentation at:
	
	http://www.softcomplex.com/products/tigra_tree_menu/docs/index.html#hierarchy
*/


var TREE_ITEMS =
//[['ePIS', 0,['System Admin', 0, ['Master', 0, ['User', '/UserAction.action?menu=t'],['User1', '/UserAction1.action'],['User2', '/UserAction2.action'],['User3', '/UserAction3.action']],['Transaction', 0, ['User Module Allocation', 'X'],['User Page Allocation', 'X'],['Copy User Rights', 'X']],['Query', 0, ['Log In Page Info', 'X']],['Report', 0, ['User Role and Rights', 'X']]],['Tools', 0, ],['Master', 0, ],['Application', 0, ],['Application Approval', 0, ],['Transaction', 0, ],['Dash Board', 0, ],['Utility', 0, ],['Query', 0, ],['Reports', 0, ]]]
/*
[
	['ePIS', 0,['System Admin', 0, 
					['Master', 0, 
						['User', '/UserAction.action?menu=t'],
						['User1', '/UserAction1.action'],
						['User2', '/UserAction2.action'],
						['User3', '/UserAction3.action']],
					['Transaction', 0, 
						['User Module Allocation', 'X'],
						['User Page Allocation', 'X'],
						['Copy User Rights', 'X']],
					['Query', 0, 
						['Log In Page Info', 'X']],
					['Report', 0, 
						['User Role and Rights', 'X']]],
				['Tools', 0, ],
				['Master', 0, ],
				['Application', 0, ],
				['Application Approval', 0, ],
				['Transaction', 0, ],
				['Dash Board', 0, ],
				['Utility', 0, ],
				['Query', 0, ],
				['Reports', 0, ]
	]

];
*/
	[
		['ePIS', 0,
		   ['System Admin', 0, 
						['Master', 0, 
							/*['User', '/UserAction.action?menu=t'] */
						 ['User', 0,['Add','/UserAction.action?task=add'],['Show/Edit/Delete','/UserAction.action?task=show']]
						],
						['Transaction', 0, 
							['User Module Allocation', 'X'],
							['User Page Allocation', 'X'],
							['Copy User Rights', 'X']
						],
						['Query', 0, 
							['Log In Page Info', 'X']
						],
						['Report', 0, 
							['User Role and Rights', 'X']
						]
		    ],
			['Master', 0, 
						['Pilot',0,['Add','/Pilot.action?task=add'],['Show/Edit/Delete','/Pilot.action?task=show']],
						['Reason Type',0,['Add','/ReasonType.action?task=add'],['Show/Edit/Delete','/ReasonType.action?task=show']],
						['Service Type',0,['Add','/ServiceType.action?task=add'],['Show/Edit/Delete','/ServiceType.action?task=show']],
						['Vessel Type',0,['Add','/VesselType.action?task=add'],['Show/Edit/Delete','/VesselType.action?task=show']],
						['Bow Type',0,['Add','/BowType.action?task=add'],['Show/Edit/Delete','/BowType.action?task=show']],
						['Reason',0,['Add','/Reason.action?task=add'],['Show/Edit/Delete','/Reason.action?task=show']],
						['Shipping Certificates',0,['Add','/ShipCert.action?task=add'],['Show/Edit/Delete','/ShipCert.action?task=show']],
						['Vessel',0,['Add','/Vessel.action?task=add'],['Show/Edit/Delete','/Vessel.action?task=show']],
						['Services',0,['Add','/Services.action?task=add'],['Show/Edit/Delete','/Services.action?task=show']],
						['Country',0,['Add','/Country.action?task=add'],['Show/Edit/Delete','/Country.action?task=show']],
						['Cargo Type',0,['Add','/CargoType.action?task=add'],['Show/Edit/Delete','/CargoType.action?task=show']],
						['Propeller Type',0,['Add','/PropellerType.action?task=add'],['Show/Edit/Delete','/PropellerType.action?task=show']],
						['Location',0,['Add','/Location.action?task=add'],['Show/Edit/Delete','/Location.action?task=show']],
						['Location Category',0,['Add','/LocationCategory.action?task=add'],['Show/Edit/Delete','/LocationCategory.action?task=show']],
			],
			['Tools', 0, ],
			['Master', 0, ],
			['Application', 0, ],
			['Application Approval', 0, ],
			['Transaction', 0, ],
			['Dash Board', 0, ],
			['Utility', 0, ],
			['Query', 0, ],
			['Reports', 0, ]
		]

	];

TREE_ITEMSs=
[['EPIS', 0,['APPLICATION', ' '],['SYSTEM ADMINISTRATION', 'sa/index.jsp'],['TOOLS', 'tools/index.jsp'],['AGENT MANAGEMENT', 'agent/index.jsp'],['VESSEL MANAGEMENT', 'vessel/index.jsp'],['PORT OPERATION', 'po/index.jsp'],['CONTAINER TERMINAL', 'ct/index.jsp'],['GATE OPERATION', 'gate/index.jsp'],['FINANCE', 'fa/index.jsp'],['PORT HUMAN RESOURCE MANAGEMENT', 'hr/index.jsp'],['EQUIPMENT MANAGEMENT', 'equipment/index.jsp'],['WAREHOUSE & TENANT', 'warehouse/index.jsp'],['PROJECT MANAGEMENT', 'pm/index.jsp'],['EIS', 'eis/index.jsp']]];


