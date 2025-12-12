CREATE OR REPLACE TRIGGER EPISVOC."PO_T_DOCK_CHALLAN_TR_VALID" before insert or update ON EPISVOC.PO_T_DOCK_CHALLAN_TR for each row
DECLARE
l_dc_qty        number(12,3):=0;
l_CAD_qty       number(12,3):=0;
l_cargo_block   number(1):=0;
l_ban           number(1):=0;
EX_QTY_ERROR1   EXCEPTION;
EX_QTY_ERROR2   EXCEPTION;
EX_ERROR3       EXCEPTION;

PRAGMA AUTONOMOUS_TRANSACTION;
begin
    begin
     select count(*)
     into l_ban
     from PO_T_BANDING
     where BANDING_TYPE='V'
     and BANNED_VECH_NO=:new.VECHILE_NO
     and :new.ADMISSION_DATE between BANNED_FROM_DT and BANNED_TO_DT;
     exception when no_data_found then
     l_ban:=0;
     end;
     if  l_ban > 0
     then raise EX_ERROR3;
     end if;
     
    begin
     select count(*)
     into l_cargo_block
     from PO_T_CARGO_BLOCK_TR
     where IA_EA_NO=:new.EA_NO
     and :new.ADMISSION_DATE between BLOCKING_FROM_DT and BLOCKING_TO_DT;
     exception when no_data_found then
     l_cargo_block:=0;
     end;
     if  l_cargo_block > 0
     then raise EX_QTY_ERROR2;
     end if;
     
     begin
     select NVL(ADMISSION_QTY,0) 
     into l_CAD_qty
     from PO_T_CARGO_ADMISION_TR a
     where CARGO_ADMISION_DOC_NO=:new.CARGO_ADMISION_DOC_NO;
     exception when no_data_found then
     l_CAD_qty:=0;
     end;
 
     if inserting then
        begin
        select SUM(NVL(DC_QTY,0)) 
        into l_dc_qty
        from PO_T_DOCK_CHALLAN_TR a
        where CARGO_ADMISION_DOC_NO=:new.CARGO_ADMISION_DOC_NO;
        exception when no_data_found then
        l_dc_qty:=0;
        end;
     end if;
 
     if updating then
         begin
         select SUM(NVL(DC_QTY,0)) 
         into l_dc_qty
         from PO_T_DOCK_CHALLAN_TR a
         where CARGO_ADMISION_DOC_NO=:new.CARGO_ADMISION_DOC_NO
         and DC_DOC_NUMBER<>:old.DC_DOC_NUMBER;
         exception when no_data_found then
         l_dc_qty:=0;
         end;
     end if;

     if :new.DC_QTY > nvl(l_CAD_qty,0)-nvl(l_dc_qty,0) then
     raise EX_QTY_ERROR1;
     --raise_application_error(-20000,'Error Qty is greater than store order qty');
     end if;
EXCEPTION 
WHEN EX_QTY_ERROR1 THEN
raise_application_error(-20000,'Dock chit QTY should not be greater than Cargo admission QTY');
WHEN EX_QTY_ERROR2 THEN
raise_application_error(-20000,'Import Application Is blocked By Custom');
WHEN EX_ERROR3 THEN
raise_application_error(-20000,'Vehicle Is Banned By Port');
end;
/




