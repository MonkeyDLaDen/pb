-- 多租户值班排班模块

create table if not exists duty_role (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  role_name varchar(64) not null,
  role_code varchar(64) not null,
  role_sort int default 0,
  status char(1) default '0',
  remark varchar(500),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_group (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  group_name varchar(100) not null,
  dept_id bigint,
  default_rule_id bigint,
  status char(1) default '0',
  remark varchar(500),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_member (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  user_id bigint not null,
  dept_id bigint,
  group_id bigint,
  rotate_order int default 0,
  status char(1) default '0',
  remark varchar(500),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_member_role (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  member_id bigint not null,
  role_id bigint not null,
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_rule_template (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  rule_name varchar(100) not null,
  weekday_role_required int default 1,
  holiday_role_required int default 1,
  weekend_required_count int default 1,
  separate_weekend_stat int default 1,
  avoid_same_week_repeat int default 1,
  conflict_policy varchar(32) default 'mark',
  status char(1) default '0',
  remark varchar(500),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_calendar (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  duty_date date not null,
  year_value int not null,
  date_type varchar(20) not null,
  source_type varchar(20) default 'sync',
  manual_override int default 0,
  remark varchar(200),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0,
  unique key uk_duty_calendar_date (tenant_id, duty_date, del_flag)
);

create table if not exists duty_holiday_sync_log (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  year_value int not null,
  source_url varchar(300),
  sync_status varchar(20),
  fetched_count int,
  fail_reason varchar(1000),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime
);

create table if not exists duty_schedule_task (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  group_id bigint not null,
  rule_id bigint not null,
  start_date date not null,
  end_date date not null,
  task_status varchar(20) default 'draft',
  audit_by bigint,
  publish_time datetime,
  remark varchar(500),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_schedule_item (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  task_id bigint not null,
  group_id bigint not null,
  duty_date date not null,
  date_type varchar(20) not null,
  duty_type varchar(20) not null,
  role_id bigint,
  member_id bigint,
  user_id bigint,
  item_source varchar(20) default 'auto',
  conflict_flag int default 0,
  conflict_reason varchar(500),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_leave_request (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  member_id bigint not null,
  schedule_item_id bigint,
  leave_date date,
  reason varchar(500),
  request_source varchar(20) default 'admin',
  request_status varchar(20) default 'pending',
  approve_by bigint,
  approve_remark varchar(500),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_swap_request (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  schedule_item_id bigint,
  from_member_id bigint not null,
  to_member_id bigint not null,
  reason varchar(500),
  request_source varchar(20) default 'admin',
  request_status varchar(20) default 'pending',
  approve_by bigint,
  approve_remark varchar(500),
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0
);

create table if not exists duty_portal_account (
  id bigint not null primary key,
  tenant_id varchar(20) default '000000',
  member_id bigint not null,
  username varchar(64) not null,
  password varchar(120) not null,
  status char(1) default '0',
  last_login_time datetime,
  create_dept bigint,
  create_by bigint,
  create_time datetime,
  update_by bigint,
  update_time datetime,
  del_flag bigint default 0,
  unique key uk_duty_portal_account (tenant_id, username, del_flag)
);

-- 后台菜单。若已有同 ID 菜单，请按项目实际 ID 调整后执行。
insert into sys_menu values('3000', '值班管理', '0', '6', 'duty', null, '', 1, 0, 'M', '0', '0', '', 'date', 103, 1, sysdate(), null, null, '值班管理目录');
insert into sys_menu values('3001', '值班看板', '3000', '1', 'dashboard', 'duty/dashboard/index', '', 1, 0, 'C', '0', '0', 'duty:dashboard:list', 'dashboard', 103, 1, sysdate(), null, null, '值班看板');
insert into sys_menu values('3002', '排班日历', '3000', '2', 'calendar', 'duty/calendar/index', '', 1, 0, 'C', '0', '0', 'duty:schedule:list', 'calendar', 103, 1, sysdate(), null, null, '排班日历');
insert into sys_menu values('3003', '排班任务', '3000', '3', 'task', 'duty/task/index', '', 1, 0, 'C', '0', '0', 'duty:schedule:list', 'list', 103, 1, sysdate(), null, null, '排班任务');
insert into sys_menu values('3004', '排班审核', '3000', '4', 'audit', 'duty/audit/index', '', 1, 0, 'C', '0', '0', 'duty:audit:list', 'validCode', 103, 1, sysdate(), null, null, '排班审核');
insert into sys_menu values('3005', '请假调班', '3000', '5', 'leave', 'duty/leave/index', '', 1, 0, 'C', '0', '0', 'duty:leave:list', 'form', 103, 1, sysdate(), null, null, '请假调班');
insert into sys_menu values('3006', '值班人员', '3000', '6', 'member', 'duty/member/index', '', 1, 0, 'C', '0', '0', 'duty:member:list', 'peoples', 103, 1, sysdate(), null, null, '值班人员');
insert into sys_menu values('3007', '值班角色', '3000', '7', 'role', 'duty/role/index', '', 1, 0, 'C', '0', '0', 'duty:role:list', 'user', 103, 1, sysdate(), null, null, '值班角色');
insert into sys_menu values('3008', '排班规则', '3000', '8', 'rule', 'duty/rule/index', '', 1, 0, 'C', '0', '0', 'duty:rule:list', 'edit', 103, 1, sysdate(), null, null, '排班规则');
insert into sys_menu values('3009', '节假日设置', '3000', '9', 'holiday', 'duty/holiday/index', '', 1, 0, 'C', '0', '0', 'duty:calendar:list', 'time-range', 103, 1, sysdate(), null, null, '节假日设置');
insert into sys_menu values('3010', '统计报表', '3000', '10', 'report', 'duty/report/index', '', 1, 0, 'C', '0', '0', 'duty:report:list', 'chart', 103, 1, sysdate(), null, null, '统计报表');
insert into sys_menu values('3011', '用户端账号', '3000', '11', 'portalAccount', 'duty/portalAccount/index', '', 1, 0, 'C', '0', '0', 'duty:portalAccount:list', 'user', 103, 1, sysdate(), null, null, '用户端账号');
