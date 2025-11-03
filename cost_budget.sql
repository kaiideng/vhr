-- 创建成本预算表
CREATE TABLE `cost_budget` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '预算ID',
  `type` enum('department','position') NOT NULL COMMENT '预算类型：部门/岗位',
  `target_id` int(11) NOT NULL COMMENT '目标ID：部门ID或岗位ID',
  `year` int(4) NOT NULL COMMENT '预算年份',
  `month` int(2) NOT NULL COMMENT '预算月份',
  `salary_budget` decimal(10,2) DEFAULT NULL COMMENT '薪资预算',
  `social_security_budget` decimal(10,2) DEFAULT NULL COMMENT '社保预算',
  `training_budget` decimal(10,2) DEFAULT NULL COMMENT '培训预算',
  `total_budget` decimal(10,2) DEFAULT NULL COMMENT '总预算',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_type_target_year_month` (`type`,`target_id`,`year`,`month`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='成本预算表';

-- 创建成本记录表
CREATE TABLE `cost_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `employee_id` int(11) NOT NULL COMMENT '员工ID',
  `year` int(4) NOT NULL COMMENT '年份',
  `month` int(2) NOT NULL COMMENT '月份',
  `salary_amount` decimal(10,2) NOT NULL COMMENT '薪资金额',
  `social_security_amount` decimal(10,2) NOT NULL COMMENT '社保金额',
  `training_amount` decimal(10,2) NOT NULL COMMENT '培训金额',
  `total_amount` decimal(10,2) NOT NULL COMMENT '总金额',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_employee_year_month` (`employee_id`,`year`,`month`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='成本记录表';

-- 创建成本预警表
CREATE TABLE `cost_alert` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '预警ID',
  `type` enum('department','position') NOT NULL COMMENT '预警类型：部门/岗位',
  `target_id` int(11) NOT NULL COMMENT '目标ID：部门ID或岗位ID',
  `year` int(4) NOT NULL COMMENT '年份',
  `month` int(2) NOT NULL COMMENT '月份',
  `alert_level` enum('info','warning','error') NOT NULL COMMENT '预警级别：信息/警告/错误',
  `alert_message` varchar(255) NOT NULL COMMENT '预警消息',
  `alert_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '预警时间',
  `processed` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已处理',
  `processed_time` timestamp NULL DEFAULT NULL COMMENT '处理时间',
  PRIMARY KEY (`id`),
  KEY `idx_type_target_year_month` (`type`,`target_id`,`year`,`month`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='成本预警表';

-- 创建成本汇总视图
CREATE VIEW `cost_summary` AS
SELECT 
  e.departmentId as department_id,
  e.posId as position_id,
  cr.year,
  cr.month,
  SUM(cr.salary_amount) as total_salary,
  SUM(cr.social_security_amount) as total_social_security,
  SUM(cr.training_amount) as total_training,
  SUM(cr.total_amount) as total_cost
FROM cost_record cr
JOIN employee e ON cr.employee_id = e.id
GROUP BY e.departmentId, e.posId, cr.year, cr.month;
