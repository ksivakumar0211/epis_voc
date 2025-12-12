CREATE OR REPLACE PACKAGE           "PO_REPORT_PKG" IS
PROCEDURE PROC_REPORT (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_cargo_cd varchar2 default null);
END; 
/

