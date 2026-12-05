insert into employee (employee_number, full_name, work_email, department)
values ('EMP-P3-001', 'Jan Testowy', 'jan.p3@example.com', 'Administracja');

insert into equipment_assignment (equipment_id, employee_id, assigned_on, returned_on)
select eq.id, emp.id, date '2026-08-03', date '2026-08-10'
from equipment eq cross join employee emp
where eq.inventory_number = 'EQ-002' and emp.employee_number = 'EMP-P3-001';
