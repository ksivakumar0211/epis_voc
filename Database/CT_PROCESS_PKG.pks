CREATE OR REPLACE PACKAGE "CT_PROCESS_PKG" AS
/*******************************************************************************
  File name:         CT_PROCESS_PKG.pks
  Description:       this file contains container module related procedure and functions specifications
  Version log
Version  date(mm/dd/yyyy)  developer                cr#/release      description
-------  -----------       --------                 -----------   ---------------------------------
1.0      30-Nov-2012       Supratim Subhabrata       Development    Initial Creation
*******************************************************************************/
-- global declaretion

PROCEDURE CT_DEMAND_NOTE_GEN(F_STR VARCHAR2,F_USERID VARCHAR2);
FUNCTION FUNC_GET_CONTAINER_RATE(F_RENT_ID VARCHAR2,F_DAY_SERIAL NUMBER,F_DMD_START_DATE DATE,F_HAZARDOUS VARCHAR2,F_CHIT_NO VARCHAR2,F_CONTAINER_NO VARCHAR2) RETURN NUMBER;
PROCEDURE CT_DEMAND_NOTE_ID_SET (
F_PVAL NUMBER);
FUNCTION GN_CHIT_CODE_GEN_FN
    (P_POSTFIX           IN VARCHAR2,
     P_TAB_NAME          IN VARCHAR2,
     P_COL_NAME          IN VARCHAR2,
     P_SRL_NO_LENGTH     IN NUMBER,
     P_GEN_DATE          IN DATE DEFAULT SYSDATE
    )
    RETURN VARCHAR2;
    FUNCTION GN_CHIT_CODE_GEN_VW_FN
    (P_POSTFIX           IN VARCHAR2,
     P_TAB_NAME          IN VARCHAR2,
     P_COL_NAME          IN VARCHAR2,
     P_SRL_NO_LENGTH     IN NUMBER,
     P_GEN_DATE          IN DATE DEFAULT SYSDATE
    )
    RETURN VARCHAR2;
FUNCTION GET_EXCHANGE_RATE(F_SICAL_LANDING_DATE_TIME VARCHAR2)
RETURN NUMBER;
PROCEDURE POPULATE_RENT_CHECK_LIST(F_FORTHNIGHT VARCHAR2);
PROCEDURE CT_TUES_HANDLED(F_FROM_DATE VARCHAR2,F_TO_DATE VARCHAR2);
FUNCTION CONVERT_SIZE_TO_TUES(F_SIZE NUMBER) RETURN NUMBER;
END; 
/

