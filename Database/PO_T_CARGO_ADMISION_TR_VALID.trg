CREATE OR REPLACE TRIGGER EPISVOC."PO_T_CARGO_ADMISION_TR_VALID" before insert or update ON EPISVOC.PO_T_CARGO_ADMISION_TR for each row
DECLARE
l_CAD_qty       number(12,3):=0;
l_IAEA_qty      number(12,3):=0;
l_cargo_block   number(1):=0;
EX_QTY_ERROR1   EXCEPTION;
EX_QTY_ERROR2        EXCEPTION;

PRAGMA AUTONOMOUS_TRANSACTION;
begin
     begin
     select count(*)
     into l_cargo_block
     from PO_T_CARGO_BLOCK_TR
     where IA_EA_NO=:new.EA_APPL_NO
     and :new.ADMISSION_DATE between BLOCKING_FROM_DT and BLOCKING_TO_DT;
     exception when no_data_found then
     l_cargo_block:=0;
     end;
     if  l_cargo_block > 0
     then raise EX_QTY_ERROR2;
     end if;
     
     begin
     select NVL(QUANTITY_WEIGHT,0) 
     into l_IAEA_qty
     from PO_TD_IA_EA_CONV_CARGO a
     where IA_EA_NO=:new.EA_APPL_NO
     and ITEM_NO=:new.ITEM_NO;
     exception when no_data_found then
     l_IAEA_qty:=0;
     end;

     if inserting then
        begin
        select SUM(NVL(ADMISSION_QTY,0)) 
        into l_CAD_qty
        from PO_T_CARGO_ADMISION_TR a
        where EA_APPL_NO=:new.EA_APPL_NO
        and ITEM_NO=:new.ITEM_NO;
        exception when no_data_found then
        l_CAD_qty:=0;
        end;
     end if;
 
     if updating then
         begin
         select SUM(NVL(ADMISSION_QTY,0)) 
         into l_CAD_qty
         from PO_T_CARGO_ADMISION_TR a
         where EA_APPL_NO=:new.EA_APPL_NO
         and ITEM_NO=:new.ITEM_NO
         and CARGO_ADMISION_DOC_NO<>:old.CARGO_ADMISION_DOC_NO;
         exception when no_data_found then
         l_CAD_qty:=0;
         end;
     end if;

     if :new.ADMISSION_QTY > nvl(l_IAEA_qty,0)-nvl(l_CAD_qty,0) then
     raise EX_QTY_ERROR1;
     --raise_application_error(-20000,'Error Qty is greater than store order qty');
     end if;
EXCEPTION 
WHEN EX_QTY_ERROR1 THEN
raise_application_error(-20000,'Admission QTY should not be greater than Export Application QTY ');
WHEN EX_QTY_ERROR2 THEN
raise_application_error(-20000,'Import Application Is blocked By Custom');
end;
/




