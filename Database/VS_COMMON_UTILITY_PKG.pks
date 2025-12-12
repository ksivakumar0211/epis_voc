CREATE OR REPLACE PACKAGE "VS_COMMON_UTILITY_PKG" AS
/*******************************************************************************
 File name: VS_COMMON_UTILITY_PKG.pks
 Description: this file contains Vessel module related procedure and functions specifications
 Version log
Version date(mm/dd/yyyy) developer cr#/release description
------- ----------- -------- ----------- ---------------------------------
1.0 27-Oct-2012 Subhabrata Development Initial Creation
*******************************************************************************/
-- global declaretion
FUNCTION FUNC_GEN_ACTUAL_SERV_ID(p_prefix varchar2)
RETURN VARCHAR2;
PROCEDURE PRC_PILOT_ACT_DETEN_INSERT(P_CALINV_VCN VARCHAR2,P_PILOT_BOARD_DT VARCHAR2,
P_DETEN_FROM_DT VARCHAR2 DEFAULT NULL, P_DETEN_UPTO_DT VARCHAR2 DEFAULT NULL,P_CREATED_BY VARCHAR2);
PROCEDURE PO_ERROR_TRAP(F_MSG VARCHAR2);
END EPISVOC.VS_COMMON_UTILITY_PKG; 
/

