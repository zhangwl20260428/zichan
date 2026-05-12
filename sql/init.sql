CREATE DATABASE IF NOT EXISTS zichan DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE zichan;

CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL DEFAULT '123456' COMMENT '密码',
    nickname VARCHAR(50) COMMENT '昵称',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    status INT DEFAULT 1 COMMENT '状态 1启用 0禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '角色ID',
    role_name VARCHAR(50) NOT NULL COMMENT '角色名称',
    role_key VARCHAR(50) NOT NULL COMMENT '角色标识',
    remark VARCHAR(200) COMMENT '备注',
    status INT DEFAULT 1 COMMENT '状态 1启用 0禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

CREATE TABLE IF NOT EXISTS sys_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '菜单ID',
    parent_id BIGINT DEFAULT 0 COMMENT '父菜单ID',
    menu_name VARCHAR(50) NOT NULL COMMENT '菜单名称',
    path VARCHAR(200) COMMENT '路由路径',
    component VARCHAR(200) COMMENT '组件路径',
    menu_type INT COMMENT '菜单类型 1目录 2菜单 3按钮',
    icon VARCHAR(50) COMMENT '图标',
    sort_order INT DEFAULT 0 COMMENT '排序',
    visible INT DEFAULT 1 COMMENT '是否显示 1显示 0隐藏',
    status INT DEFAULT 1 COMMENT '状态 1启用 0禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单表';

CREATE TABLE IF NOT EXISTS sys_user_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    UNIQUE KEY uk_user_role (user_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

CREATE TABLE IF NOT EXISTS sys_role_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    menu_id BIGINT NOT NULL COMMENT '菜单ID',
    UNIQUE KEY uk_role_menu (role_id, menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';

CREATE TABLE IF NOT EXISTS income (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '收入ID',
    name VARCHAR(100) NOT NULL COMMENT '收入名称',
    type VARCHAR(50) NOT NULL COMMENT '收入类型',
    amount DECIMAL(12,2) NOT NULL COMMENT '金额',
    date_record DATE NOT NULL COMMENT '日期',
    remark VARCHAR(500) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收入表';

CREATE TABLE IF NOT EXISTS expense (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '支出ID',
    name VARCHAR(100) NOT NULL COMMENT '支出名称',
    type VARCHAR(50) NOT NULL COMMENT '支出类型',
    amount DECIMAL(12,2) NOT NULL COMMENT '金额',
    date_record DATE NOT NULL COMMENT '日期',
    remark VARCHAR(500) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='支出表';

INSERT INTO sys_user (username, password, nickname) VALUES ('admin', '123456', '管理员');

INSERT INTO sys_role (role_name, role_key, remark) VALUES ('超级管理员', 'admin', '拥有所有权限');

INSERT INTO sys_user_role (user_id, role_id) VALUES (1, 1);

INSERT INTO sys_menu (parent_id, menu_name, path, component, menu_type, icon, sort_order, visible, status) VALUES 
(0, '系统管理', '/system', 'Layout', 1, 'Setting', 1, 1, 1),
(0, '资产管理', '/asset', 'Layout', 1, 'Wallet', 2, 1, 1),
(1, '用户管理', 'user', 'system/user/index', 2, 'User', 1, 1, 1),
(1, '角色管理', 'role', 'system/role/index', 2, 'Avatar', 2, 1, 1),
(1, '菜单管理', 'menu', 'system/menu/index', 2, 'Menu', 3, 1, 1),
(2, '收入管理', 'income', 'asset/income/index', 2, 'Plus', 1, 1, 1),
(2, '支出管理', 'expense', 'asset/expense/index', 2, 'Minus', 2, 1, 1),
(2, '资产管理', 'report', 'asset/report/index', 2, 'DataBoard', 3, 1, 1);

INSERT INTO sys_role_menu (role_id, menu_id) VALUES 
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (1, 8);
