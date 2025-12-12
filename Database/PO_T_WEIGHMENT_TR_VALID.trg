CREATE OR REPLACE TRIGGER EPISVOC."PO_T_WEIGHMENT_TR_VALID" before insert or update ON EPISVOC.PO_T_WEIGHMENT_TR for each row
DECLARE
l_weighment_qty      number(12,3):=0;
l_assess_qty         number(12,3):=0;
l_cargo_block        number(10):=0;
l_unclaimed_cnt      number(10):=0;
EX_QTY_ERROR1        EXCEPTION;
EX_QTY_ERROR2        EXCEPTION;

PRAGMA AUTONOMOUS_TRANSACTION;
begin
     begin
     select count(*)
     into l_cargo_block
     from PO_T_CARGO_BLOCK_TR
     where IA_EA_NO=:new.IA_EA_NO
     and :new.WEIGHMENT_DATE between BLOCKING_FROM_DT and BLOCKING_TO_DT;
     exception when no_data_found then
     l_cargo_block:=0;
     end;
     if  l_cargo_block > 0
     then raise EX_QTY_ERROR2;
     end if;

     begin
     select SUM(NVL(ASSESS_QTY_IN_TON,0))
     into l_assess_qty
     from PO_TH_WEIGHMENT_ASSESS a
     where APPL_NO=:new.IA_EA_NO;
     exception when no_data_found then
     l_assess_qty:=0;
     end;

     if inserting then
        begin
        select SUM(NVL(QTY_TONNAGE,0))
        into l_weighment_qty
        from PO_T_WEIGHMENT_TR a
        where IA_EA_NO=:new.IA_EA_NO;
        exception when no_data_found then
        l_weighment_qty:=0;
        end;
     end if;

     if updating then
         begin
         select SUM(NVL(QTY_TONNAGE,0))
         into l_weighment_qty
         from PO_T_WEIGHMENT_TR a
         where IA_EA_NO=:new.IA_EA_NO
         and WEIGHMENT_NO<>:old.WEIGHMENT_NO;
         exception when no_data_found then
         l_weighment_qty:=0;
         end;
     end if;
     select count(*) 
     into l_unclaimed_cnt
     from PO_T_UNCLAIMED_CARGO
     where IA_EA_NO=:new.IA_EA_NO;

   /*  if l_unclaimed_cnt = 0 then

     if :new.QTY_TONNAGE > nvl(l_assess_qty,0)-nvl(l_weighment_qty,0) then
     raise EX_QTY_ERROR1;
     end if;
     
     end if;*/
EXCEPTION
WHEN EX_QTY_ERROR1 THEN
raise_application_error(-20000,'Weighment QTY should not be greater than Assessment QTY');
WHEN EX_QTY_ERROR2 THEN
raise_application_error(-20000,'Import Application Is blocked By Custom');
end;
/




