INSERT INTO service_item
(code, name, department, description, required_materials, processing_days, enabled)
VALUES
('EDU-001', '出生入学信息登记', '区教育局', '义务教育阶段入学信息登记示例事项。', '监护人身份证明;户籍材料;居住证明', 5, TRUE),
('SOC-002', '社会保险参保证明申请', '区人力资源和社会保障局', '社会保险参保证明申请示例事项。', '有效身份证明', 3, TRUE),
('BIZ-003', '企业开办信息咨询', '区市场监督管理局', '企业开办流程与材料咨询示例事项。', '申请人基本信息', 2, TRUE)
ON DUPLICATE KEY UPDATE name = VALUES(name);
