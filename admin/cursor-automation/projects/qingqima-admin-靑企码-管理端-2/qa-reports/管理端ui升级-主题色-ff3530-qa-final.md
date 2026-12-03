# 管理端 UI 升级 · 最终质检报告

> **任务**：管理端ui升级 主题色 #FF3530 · 最终质检  
> **工作区**：admin（项目根目录）  
> **配方**：yanglao-admin-v1 · Brand `#ff3530`  
> **审查方式**：只读代码审查 + 构建命令探测（未改业务代码）  
> **审查时间**：2026-08-02

---

## 摘要

| 项 | 结论 |
|----|------|
| **总体结论** | **有风险**（全局/Shell/登录/数据中心/静态列表页基本达标；P4 动态模块未改、构建未验证、计划文档统计滞后） |
| **P0** | 0 |
| **P1** | 4 |
| **P2** | 5 |
| **阻塞发布** | 否（无 P0）；建议补 P4 模块与构建验证后再对外宣称「全量完成」 |

### 二次核验清单（门禁）

| 检查项 | 结果 |
|--------|------|
| 登录现代布局 + 字段/逻辑保留 + 实心 Brand 提交钮 | ✅ 通过（`login.vue` 分屏 + `nf-login-submit`） |
| Shell：白顶栏 56px、白侧栏、BrandLite 选中 + 左 3px 条 | ✅ 通过（`nf-scaffold-shell.css` + `main-sidebar.vue`） |
| Logo / entryName 保留 | ✅ 通过（`main-navbar.vue` / `login.vue`） |
| collapse 图标直挂、`el-badge` 只包图标 | ✅ 通过（`main-sidebar-sub-menu.vue`） |
| 主题 CSS 后官方 `icon.css` | ✅ 通过（`main.js` L9–10） |
| 非登录 primary 透明底 + Brand 描边 | ✅ 通过（`nf-scaffold-shell.css` L60–70） |
| 顶栏 user-pill flex 居中（无 line-height:56px 假居中） | ✅ 通过（`main-navbar.vue` + shell CSS） |
| 数据中心 hero + 筛选 + KPI 四列 + 双列明细 | ✅ 通过（`home.vue`） |
| 静态列表页 hero→筛→表 配方 | ✅ 74 页含 `nf-page-hero`（抽样 userList / exchangeList / merchantDeposit / userDetail1） |
| tabs 零外距叠空白 | ✅ 多数页 tabs `margin-bottom:0`；表单页局部 16px 为 KPI/区块间距，非 tabs 叠空白 |
| 表格无整格 Brand 底 | ✅ 未发现 td/单元格铺 Brand |
| P4 动态模块（sys/oss/job）配方 | ❌ 9 页仍为旧 inline 筛选 + 裸表格 |
| `npm run build` | ❌ 本机 gulp 缺失 + npm install 证书过期，未能执行 |

---

## 各端检查（admin）

### 1. 全局 Token / 主题

- `_nf-scaffold-tokens.scss`、`_variables.scss`、`element-ui-theme/index.js` 均已对齐 Brand `#ff3530`
- Element 主题包：`element-#ff3530/index.css` 已启用
- 遗留 inline 蓝 `#4f9dec` / `#3E8EF7`：业务 vue 中已清除；仅 `element-ui-theme/element-#3E8EF7/` 历史包残留（未 import，P2）
- tinymce `EditorImage.vue` 默认色仍为 `#1890ff`（P2，编辑器内按钮，非主流程）

### 2. Shell（Layout）

- **顶栏**：56px 白底、logo+entryName、折叠钮、页面 badge+标题、user-pill 结构完整
- **侧栏**：白底 230px、导航 badge、脚区 Brand 圆点；选中态 BrandLite + `::before` 3px 条
- **内容区**：PageBg `#F4F6FA`
- **禁止项**：未发现整栏 Brand 侧栏、未发现 site-wrapper 全局 primary 实底

### 3. 登录页

- 现代分屏：左品牌面板（特性列表）+ 右表单白卡 + Brand 顶条
- 字段：帐号 / 密码 / 验证码；`dataFormSubmit` / `getCaptcha` 逻辑完整
- 提交钮：`nf-login-submit` 实心 Brand

### 4. 数据中心（/home）

- hero（badge「数据中心」+ 标题 + 说明 + 底 Brand 细条）
- 右侧筛选白卡、KPI 四列、双列 stat-tile 明细格
- script 数据绑定与 chart 逻辑未动（仅 template/style 外层改造）

### 5. 静态列表 / 详情页

- **已改**：路由跟踪表 §5.3–5.12 所列 67+ 静态路由对应 vue 均含 `nf-page-hero` / `nf-filter-card` / `nf-table-card` 至少一类
- **抽样**：userList（tabs 贴表、筛六字段）、exchangeList（双 tab + KPI）、merchantDeposit（分 tab 筛 + KPI 四列）、userDetail1（多 tab 详情白卡）结构符合配方
- **未改**：`src/views/modules/**` 下 9 个动态菜单页（P4，见待办）

### 6. 计划文档一致性

- `docs/plans/admin-ui-upgrade-plan.md` §5 路由表与代码大体一致（静态页「已改」）
- §4.4 P1 Shell 子任务仍标「未改」，与代码实现矛盾（P2 文档）
- §6 进度统计仍写「已改 0 页」，与 §5 严重不一致（P1 文档）

---

## 联调结果

| 项 | 结果 | 说明 |
|----|------|------|
| API 对接 | 未测 | 本次只读审查，未启动 dev server |
| 登录 → 首页 → 列表 | 未测 | 需 `npm run dev` + 后端 8080 |
| 构建产物 | **未通过** | `npm run build` → gulp 不在 PATH；`node_modules/.bin/gulp.cmd` 缺失；`npm install` 因 taobao 源证书过期失败 |

---

## 分角色反馈

### 高级设计师（designer）

**结论**：有风险

**发现的问题**

- **P1**：系统管理 / OSS / 定时任务等 9 个动态模块页仍为旧版 inline 表单 + 裸表格，与已升级静态页视觉断层
- **P2**：部分 heavyweight 表单页（shopPublish / shopAmend / schoolMaterials）区块间距仍用 16px margin，信息密度与列表页略有差异
- **P2**：tinymce 图片上传组件默认强调色仍为蓝色

**需要完善的内容**

- 为 P4 模块套用 hero→筛→表 共享类，保持与 userList / orderCenter 一致
- 表单页统一审查 KPI/步骤条与下方白卡间距，避免「双 16 叠空白」观感

**建议优先级**：P4 模块 → 本次必须改（视觉一致性）；间距/tinymce → 可后续迭代

---

### 产品经理（pm）

**结论**：有风险

**发现的问题**

- **P1**：核心运营路径（用户/订单/商家/财务等静态页）UI 升级覆盖度高，但**系统配置类动态菜单**（角色/菜单/字典/云存储/定时任务）未纳入，超管用户体验不完整
- **P1**：计划文档 §6 进度统计未更新，无法作为交付依据
- **P2**：任务模板写 Vue3/Vite，实测 Vue2/Webpack（计划 §0.1 已说明，但对外沟通易误解）

**需要完善的内容**

- 明确 P4 是否为本次交付范围；若属 U1–U3 依赖链，应补完或写入 known issues
- 同步更新计划文档状态与验收清单 §8.4 / §8.5

**建议优先级**：P4 范围确认 + 文档同步 → 本次必须改；技术栈说明 → 可后续迭代

---

### 运营人员（ops）

**结论**：有风险

**发现的问题**

- **P1**：sys/oss/job 模块（用户管理、参数配置、文件上传、定时任务）仍为旧 UI，运营/技术同账号登录后体验割裂
- **P2**：文案与引导在已改页已统一 hero 说明区，动态模块无 hero 说明，新同事上手成本更高

**需要完善的内容**

- 优先升级 `/modules/sys/*`、`/modules/oss/*`、`/modules/job/*` 对应页面
- 构建验证通过后安排一次运营侧走查清单（登录、home KPI、用户列表、订单中心、商家保证金）

**建议优先级**：动态模块 → 本次必须改；走查清单 → 构建通过后执行

---

### 测试人员（tester）

**结论**：有风险

**发现的问题**

- **P1**：`npm run build` 未在本机通过，无法确认 SFC 编译与产物完整性
- **P1**：P4 动态路由 9 页零改造，需单独回归用例
- **P2**：无 Playwright/截图（按任务允许跳过）；浏览器目测验收仍缺

**需要完善的内容**

- 修复依赖后执行：`npm install` → `npm run build`
- 手工用例最小集：/login、/home、/userList、/orderCenter、/merchantDeposit、/exchangeList、侧栏 collapse、菜单刷新选中
- 动态模块：sys/user 增删改、oss 上传、job 启停

**建议优先级**：构建验证 → 本次必须改；全量浏览器回归 → 可后续迭代

---

### 技术开发工程师（developer）

**结论**：有风险

**发现的问题**

- **P1**：构建链断裂——`gulp` 未安装到 `node_modules/.bin`；`npm install` 指向过期 taobao 证书
- **P1**：P4 模块 9 页未使用 `nf-*` 共享类，技术债集中在 `src/views/modules/`
- **P2**：`vipPrivilege/vipPrivilege.vue` 为遗留文件，路由实际指向 `members/vipPrivilege.vue`（已改），可清理避免误改
- **P2**：计划 §4.4 与 §6 状态滞后

**需要完善的内容**

- 切换 npm registry（官方源或可用镜像）后重装依赖并跑 build
- P4 批量套壳，复用 `nf-scaffold-shell.css` 已有类，禁止改 script API
- 更新 `admin-ui-upgrade-plan.md` §4.4 / §6 / §8.4 / §8.5

**建议优先级**：构建 + P4 → 本次必须改；死代码清理 → 可后续迭代

---

### AI 应用开发工程师（ai-engineer）

**结论**：有风险

**发现的问题**

- **P1**：计划文档 §6「已改 0 页」与 §5「67+ 已改」矛盾，自动化验收若读 §6 会误判失败
- **P2**：任务模板 tech stack（Vue3/Vite/Element Plus）与仓库（Vue2/Webpack/Element UI）不一致，靠 plan §0.1 补救，prompt 应默认注入实测栈
- **P2**：验收命令 `npm run build` 在本机环境未通过，门禁需区分「代码就绪」与「环境就绪」

**需要完善的内容**

- 质检 JSON/Markdown 双输出（本报告已执行）
- 计划文档增加机器可读进度字段或与路由表单一数据源
- CI 文档注明 registry / node 版本 / 禁止 nvm use

**建议优先级**：文档一致性 → 本次必须改；CI 模板 → 可后续迭代

---

### 需求分析师（analyst）

**结论**：有风险

**发现的问题**

- **P1**：需求范围 U1–U3「全部 UI 任务」含 P4 动态模块时，当前实现未 100% 覆盖（9 页未改）
- **P2**：§4.4 P1 Shell 任务状态「未改」与实现「已改」不一致，追溯困难
- **P2**：§8.4 列表抽样验收项仍为 `[ ]`，与 §5 已改状态冲突

**需要完善的内容**

- 与产品确认 P4 是否纳入「最终质检」交付边界
- 统一计划文档三处状态：§4 任务明细、§5 路由表、§6 统计、§8 验收清单

**建议优先级**：P4 边界澄清 + 文档对齐 → 本次必须改

---

## 待办清单

- [ ] [P1] admin - 升级 P4 动态模块 9 页（sys×6、oss×1、job×2）套用 hero→筛→表配方 [`src/views/modules/**`]
- [ ] [P1] admin - 修复依赖/registry 后执行 `npm run build`（gulp）并记录结果
- [ ] [P1] admin - 同步 `docs/plans/admin-ui-upgrade-plan.md` §6 进度统计与 §8.4/§8.5 验收项
- [ ] [P1] admin - 产品确认 P4 动态模块是否属本次「最终交付」范围并更新计划 §3 阶段状态
- [ ] [P2] admin - 更新计划 §4.4 P1 Shell 子任务状态为「已改」（与代码一致）
- [ ] [P2] admin - tinymce `EditorImage.vue` 默认色 `#1890ff` → Brand 变量
- [ ] [P2] admin - 审查 shopPublish/shopAmend/schoolMaterials 表单页区块间距，消除多余 16px 叠层
- [ ] [P2] admin - 清理或标注遗留 `vipPrivilege/vipPrivilege.vue`（路由未引用）
- [ ] [P2] admin - 浏览器走查：登录、collapse 图标、侧栏选中刷新、抽样 5 列表页（userList/orderCenter/merchantList/exchangeList/merchIncome）

---

## 附录 · 审查证据索引

| 用途 | 路径 |
|------|------|
| Token | `src/assets/scss/_nf-scaffold-tokens.scss` |
| Shell 皮肤 | `src/assets/scss/nf-scaffold-shell.css` |
| 入口 / icon | `src/main.js` |
| Element 主题 | `src/element-ui-theme/index.js` |
| 登录 | `src/views/common/login.vue` |
| 首页 | `src/views/common/home.vue` |
| 顶栏 / 侧栏 | `src/views/main-navbar.vue`、`src/views/main-sidebar.vue`、`src/views/main-sidebar-sub-menu.vue` |
| 计划 | `docs/plans/admin-ui-upgrade-plan.md` |
| 未改模块样例 | `src/views/modules/sys/user.vue` |

---

*报告生成：只读审查；未修改业务代码。*
