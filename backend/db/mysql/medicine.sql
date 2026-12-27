create table stock_inventory_log
(
    inventory_log_id          varchar(25)                          not null comment '入库ID'
        primary key,
    purchase_id               varchar(25)                          null comment '采购单据ID',
    medicines_id              bigint                               null comment '药品ID',
    inventory_log_num         int(10)                              null comment '入库数量',
    trade_price               decimal(10, 2)                       null comment '批发价',
    prescription_price        decimal(10, 2)                       null comment '处方价',
    trade_total_amount        decimal(10, 2)                       null comment '批发额',
    prescription_total_amount decimal(10, 2)                       null comment '处方额',
    batch_number              varchar(20)                          null comment '药品生产批次号',
    medicines_name            varchar(120) charset utf8 default '' null comment '药品名称',
    medicines_type            char charset utf8         default '' null comment '药品分类 sys_dict_data表his_medicines_type',
    prescription_type         char charset utf8         default '' null comment '处方类型 sys_dict_data表his_prescription_type',
    producer_id               bigint                               null comment '生产厂家ID',
    conversion                int(10)                   default 1  null comment '换算量',
    unit                      varchar(50) charset utf8  default '' null comment '单位（g/条）',
    provider_id               bigint                               null comment '供应商ID',
    create_time               datetime                             null comment '创建时间',
    create_by                 varchar(64)               default '' null comment '创建者'
)
    collate = utf8mb4_unicode_ci
    row_format = DYNAMIC;

create index medicines_fk
    on stock_inventory_log (medicines_id);

create index producer_fk
    on stock_inventory_log (producer_id);

create index provider_fk
    on stock_inventory_log (provider_id);

create index purchase_fk
    on stock_inventory_log (purchase_id);

create table stock_medicines
(
    medicines_id               bigint auto_increment comment '药品ID'
        primary key,
    medicines_number           varchar(60) charset utf8  default '' null comment '药品编号',
    medicines_name             varchar(120) charset utf8 default '' null comment '药品名称',
    medicines_type             char charset utf8         default '' null comment '药品分类 sys_dict_data表his_medicines_type',
    prescription_type          char charset utf8         default '' null comment '处方类型 sys_dict_data表his_prescription_type',
    prescription_price         decimal(10, 2)                       null comment '处方价格',
    unit                       varchar(50) charset utf8  default '' null comment '单位（g/条）',
    conversion                 int(10)                   default 1  null comment '换算量',
    keywords                   varchar(20) charset utf8  default '' null comment '关键字',
    producer_id                varchar(50) charset utf8  default '' null comment '生产厂家ID',
    status                     char charset utf8                    null comment '药品状态0正常0停用 sys_dict_data表 sys_normal_disable',
    medicines_stock_num        decimal                              null comment '库存量',
    medicines_stock_danger_num decimal                              null comment '预警值',
    create_time                datetime                             null comment '创建时间',
    update_time                datetime                             null comment '更新时间',
    create_by                  varchar(64)               default '' null comment '创建者',
    update_by                  varchar(64)               default '' null comment '更新者',
    del_flag                   char charset utf8                    null comment '删除状态0正常0删除 要有重新导入功能',
    shelf_life                 bigint(255)                          null comment '保质期',
    production_date            date                                 null comment '生产日期',
    question_desc              varchar(255)                         not null comment '问题信息'
)
    comment '药品信息表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create index index_keywords
    on stock_medicines (keywords);

create index medicines_name
    on stock_medicines (medicines_name);

create index medicines_number
    on stock_medicines (medicines_number);

create index producer_fk
    on stock_medicines (producer_id);

create table stock_producer
(
    producer_id      bigint auto_increment comment '厂家ID'
        primary key,
    producer_name    varchar(80)            null comment '厂家名称',
    producer_code    varchar(80)            null comment '厂家简码 搜索用',
    producer_address varchar(80)            null comment '厂家地址 ',
    producer_tel     varchar(80)            null comment '厂家电话',
    producer_person  varchar(80)            null comment '联系人',
    keywords         varchar(100)           null comment '关键字',
    status           char                   null comment '状态标志（0正常 1停用）sys_normal_disable',
    create_time      datetime               null comment '创建时间',
    update_time      datetime               null comment '更新时间',
    create_by        varchar(64) default '' null comment '创建者',
    update_by        varchar(64) default '' null comment '更新者'
)
    comment '生产厂家表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create table stock_provider
(
    provider_id      bigint auto_increment comment '供应商id'
        primary key,
    provider_name    varchar(30) default ''  null comment '供应商名称',
    contact_name     varchar(50)             null comment '联系人名称',
    contact_mobile   varchar(20)             null comment '联系人手机',
    contact_tel      varchar(11)             null comment '联系人电话',
    bank_account     varchar(30)             null comment '银行账号',
    provider_address varchar(100)            null comment '供应商地址',
    status           char        default '0' null comment '状态（0正常 1停用）sys_normal_disable',
    del_flag         char        default '0' null comment '删除标志（0正常 1删除）',
    create_time      datetime                null comment '创建时间',
    update_time      datetime                null comment '更新时间',
    create_by        varchar(64) default ''  null comment '创建者',
    update_by        varchar(64) default ''  null comment '更新者'
)
    comment '供应商信息表' collate = utf8mb4_unicode_ci
                           row_format = DYNAMIC;

create table stock_purchase
(
    purchase_id                 varchar(25)            not null comment '制单号ID 全局ID雪花算法'
        primary key,
    provider_id                 varchar(20)            null comment '供应商ID',
    purchase_trade_total_amount decimal(10, 2)         null comment '采购批发总额',
    status                      char                   null comment '单据状态； 1未提交2待审核 3审核通过 4审核失败 5作废 6入库成功 字典表 his_order_status',
    apply_user_id               bigint                 null comment '申请人ID',
    apply_user_name             varchar(20)            null comment '申请人名称',
    storage_opt_user            varchar(20)            null comment '入库操作人',
    storage_opt_time            datetime               null comment '入库操作时间',
    create_time                 datetime               null comment '创建时间',
    update_time                 datetime               null comment '更新时间',
    create_by                   varchar(64) default '' null comment '创建者',
    update_by                   varchar(64) default '' null comment '更新者',
    examine                     varchar(255)           null comment '审核信息'
)
    collate = utf8mb4_unicode_ci
    row_format = DYNAMIC;

create table stock_purchase_item
(
    item_id            varchar(25)                          not null comment '详情ID'
        primary key,
    purchase_id        varchar(25)                          null comment '采购单据ID',
    medicines_id       bigint                               null comment '药品ID',
    purchase_number    int(10)                              null comment '采购数量',
    trade_price        decimal(10, 2)                       null comment '批发价',
    trade_total_amount decimal(10, 2)                       null comment '批发额',
    batch_number       varchar(20)                          null comment '药品生产批次号',
    remark             varchar(30)                          null comment '备注',
    medicines_name     varchar(120) charset utf8 default '' null comment '药品名称',
    medicines_type     char charset utf8         default '' null comment '药品分类 sys_dict_data表his_medicines_type',
    prescription_type  char charset utf8         default '' null comment '处方类型 sys_dict_data表his_prescription_type',
    producer_id        bigint(50)                           null comment '生产厂家ID',
    conversion         int(10)                   default 1  null comment '换算量',
    unit               varchar(50) charset utf8  default '' null comment '单位（g/条）',
    keywords           varchar(20)                          null comment '关键字'
)
    collate = utf8mb4_unicode_ci
    row_format = DYNAMIC;

create index item_medicines_fk
    on stock_purchase_item (medicines_id);

create index item_producer_fk
    on stock_purchase_item (producer_id);

create index item_purchase_fk
    on stock_purchase_item (purchase_id);

create table sys_dept
(
    dept_id      bigint auto_increment comment '部门科室id'
        primary key,
    dept_name    varchar(30) default ''  null comment '部门名称',
    reg_number   int         default 0   null comment '挂号编号',
    dept_number  varchar(50)             null comment '科室编号',
    order_num    int(4)      default 0   null comment '显示顺序',
    dept_leader  varchar(20)             null comment '负责人',
    leader_phone varchar(11)             null comment '联系电话',
    status       char        default '0' null comment '部门状态（0正常 1停用）',
    del_flag     char        default '0' null comment '删除标志（0正常 1删除）',
    create_time  datetime                null comment '创建时间',
    update_time  datetime                null comment '更新时间',
    create_by    varchar(64) default ''  null comment '创建者',
    update_by    varchar(64) default ''  null comment '更新者'
)
    comment '部门/科室表' collate = utf8mb4_unicode_ci
                          row_format = DYNAMIC;

create table sys_dict_data
(
    dict_code   bigint auto_increment comment '字典编码'
        primary key,
    dict_sort   int(4)       default 0   null comment '字典排序',
    dict_label  varchar(100) default ''  null comment '字典标签',
    dict_value  varchar(100) default ''  null comment '字典键值',
    dict_type   varchar(100) default ''  null comment '字典类型',
    status      char         default '0' null comment '状态（0正常 1停用）',
    remark      varchar(500)             null comment '备注',
    create_by   varchar(64)  default ''  null comment '创建者',
    create_time datetime                 null comment '创建时间',
    update_by   varchar(64)  default ''  null comment '更新者',
    update_time datetime                 null comment '更新时间'
)
    comment '字典数据表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create table sys_dict_type
(
    dict_id     bigint auto_increment comment '字典主键'
        primary key,
    dict_name   varchar(100) default ''  null comment '字典名称',
    dict_type   varchar(100) default ''  null comment '字典类型',
    status      char         default '0' null comment '状态（0正常 1停用）',
    create_by   varchar(64)  default ''  null comment '创建者',
    create_time datetime                 null comment '创建时间',
    update_by   varchar(64)  default ''  null comment '更新者',
    update_time datetime                 null comment '更新时间',
    remark      varchar(500)             null comment '备注',
    constraint dict_type
        unique (dict_type)
)
    comment '字典类型表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create table sys_login_info
(
    info_id        bigint auto_increment comment '访问ID'
        primary key,
    user_name      varchar(50)  default ''  null comment '用户名称',
    login_account  varchar(50)              null comment '登陆账号',
    ip_addr        varchar(50)  default ''  null comment '登录IP地址',
    login_location varchar(255) default ''  null comment '登录地点',
    browser        varchar(50)  default ''  null comment '浏览器类型',
    os             varchar(50)  default ''  null comment '操作系统',
    login_status   char         default '0' null comment '登录状态（0成功 1失败）字典表',
    login_type     char                     null comment '登陆类型0系统用户1患者用户 字典表',
    msg            varchar(255) default ''  null comment '提示消息',
    login_time     datetime                 null comment '访问时间'
)
    comment '系统访问记录' collate = utf8mb4_unicode_ci
                           row_format = DYNAMIC;

create table sys_menu
(
    menu_id     bigint auto_increment comment '菜单ID'
        primary key,
    parent_id   bigint       default 0   null comment '父菜单ID',
    parent_ids  varchar(255)             null comment '父节点ID集合',
    menu_name   varchar(50)              not null comment '菜单名称',
    menu_type   char         default ''  null comment '菜单类型（M目录 C菜单 F按钮）',
    percode     varchar(100)             null comment '权限标识',
    path        varchar(200) default ''  null comment '路由地址',
    remark      varchar(500) default ''  null comment '备注',
    status      char         default '0' not null comment '菜单状态（0正常 1停用）',
    create_time datetime                 null comment '创建时间',
    update_time datetime                 null comment '更新时间',
    create_by   varchar(64)  default ''  null comment '创建者',
    update_by   varchar(64)  default ''  null comment '更新者'
)
    comment '菜单权限表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create table sys_notice
(
    notice_id      int(4) auto_increment comment '公告ID'
        primary key,
    notice_title   varchar(50)             not null comment '公告标题',
    notice_type    char                    not null comment '公告类型（1通知 2公告）',
    notice_content varchar(2000)           null comment '公告内容',
    status         char        default '0' null comment '公告状态（0正常 1关闭）',
    create_by      varchar(64) default ''  null comment '创建者',
    create_time    datetime                null comment '创建时间',
    update_by      varchar(64) default ''  null comment '更新者',
    update_time    datetime                null comment '更新时间',
    remark         varchar(255)            null comment '备注'
)
    comment '通知公告表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create table sys_oper_log
(
    oper_id        bigint auto_increment comment '日志主键'
        primary key,
    title          varchar(50)   default ''  null comment '模块标题',
    business_type  char          default '0' null comment '业务类型（0其它 1新增 2修改 3删除）',
    method         varchar(100)  default ''  null comment '方法名称',
    request_method varchar(10)   default ''  null comment '请求方式',
    operator_type  int(1)        default 0   null comment '操作类别（0其它 1后台用户 2手机端用户）',
    oper_name      varchar(50)   default ''  null comment '操作人员',
    oper_url       varchar(255)  default ''  null comment '请求URL',
    oper_ip        varchar(50)   default ''  null comment '主机地址',
    oper_location  varchar(255)  default ''  null comment '操作地点',
    oper_param     varchar(2000) default ''  null comment '请求参数',
    json_result    varchar(2000) default ''  null comment '返回参数',
    status         char          default '0' null comment '操作状态（0正常 1异常）',
    error_msg      varchar(2000) default ''  null comment '错误消息',
    oper_time      datetime                  null comment '操作时间'
)
    comment '操作日志记录' collate = utf8mb4_unicode_ci
                           row_format = DYNAMIC;

create table sys_role
(
    role_id     bigint auto_increment comment '角色ID'
        primary key,
    role_name   varchar(30)             not null comment '角色名称',
    role_code   varchar(30)             null comment '角色权限编码',
    role_sort   int(4)                  not null comment '显示顺序',
    remark      varchar(500)            null comment '备注',
    status      char                    not null comment '角色状态（0正常 1停用）',
    create_time datetime                null comment '创建时间',
    update_time datetime                null comment '更新时间',
    create_by   varchar(64) default ''  null comment '创建者',
    update_by   varchar(64) default ''  null comment '更新者',
    del_flag    char        default '0' null comment '删除标志（0代表存在 2代表删除）'
)
    comment '角色信息表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create table sys_role_menu
(
    role_id bigint not null comment '角色ID',
    menu_id bigint not null comment '菜单ID',
    primary key (role_id, menu_id),
    constraint menu_fk
        foreign key (menu_id) references sys_menu (menu_id),
    constraint role_fk2
        foreign key (role_id) references sys_role (role_id)
)
    comment '角色和菜单关联表' collate = utf8mb4_unicode_ci
                               row_format = DYNAMIC;

create index menu_id
    on sys_role_menu (menu_id);

create table sys_user
(
    user_id         bigint auto_increment comment '用户ID'
        primary key,
    dept_id         bigint                   null comment '部门ID',
    user_name       varchar(30)              not null comment '用户账号',
    user_type       char         default '1' null comment '用户类型（0超级用户为 1为系统用户）',
    sex             char         default '0' null comment '用户性别（0男 1女 2未知）',
    age             int                      null comment '年龄',
    picture         varchar(255)             null comment '头像',
    background      char(255)                null comment '学历 sys_dict_type:sys_user_background',
    phone           varchar(11)              not null comment '电话',
    email           varchar(50)  default ''  null comment '用户邮箱',
    strong          varchar(255) default ''  null comment '擅长',
    honor           varchar(255) default ''  null comment '荣誉',
    introduction    text                     null comment '简介',
    user_rank       char(2)                  null comment '
医生级别sys_dict_type:sys_user_level',
    password        varchar(100) default ''  null comment '密码',
    last_login_time datetime                 null comment '最后一次登录时间',
    last_login_ip   varchar(50)  default ''  null comment '最后登陆IP',
    status          char         default '0' null comment '帐号状态（0正常 1停用）',
    union_id        varchar(50)              null,
    open_id         varchar(50)              null comment '用户授权登录openid 扩展第三方登陆使用',
    create_time     datetime                 null comment '创建时间',
    update_time     datetime                 null comment '更新时间',
    create_by       varchar(64)  default ''  null comment '创建者',
    update_by       varchar(64)  default ''  null comment '更新者',
    salt            varchar(35)              null comment '盐',
    del_flag        char         default '0' null comment '删除标志（0正常 1删除）',
    scheduling_flag char         default '1' null comment '是否需要参与排班0需要,1 不需要'
)
    comment '用户信息表' collate = utf8mb4_unicode_ci
                         row_format = DYNAMIC;

create table sys_role_user
(
    user_id bigint not null comment '用户ID',
    role_id bigint not null comment '角色ID',
    primary key (user_id, role_id),
    constraint role_fk1
        foreign key (role_id) references sys_role (role_id),
    constraint user_fk
        foreign key (user_id) references sys_user (user_id)
)
    comment '用户和角色关联表' collate = utf8mb4_unicode_ci
                               row_format = DYNAMIC;


