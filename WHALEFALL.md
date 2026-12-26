# 鲸落影视（WhaleFall）

鲸落影视是基于 [Koreplay](https://github.com/ingriddaleusag-dotcom/Koreplay)
的修改版，按 GNU Affero General Public License v3.0 分发，许可证全文见
[LICENSE](LICENSE)，上游与第三方来源声明见 [NOTICE](NOTICE)。
本项目不是 Koreplay 官方发行版，与上游作者无隶属关系。

## 与上游的改动

- 更名为鲸落影视，替换应用图标，applicationId 改为 `com.hjdhnx.whalefall`，
  深链 scheme 改为 `whalefall`，可与官方版共存。
- Android 仅打包 arm64-v8a。
- ui、media3、java、quickjs、python 插件作为 seed 包内置于 APK，
  首启经原有校验流程预装；其余插件由本仓库 Release 提供。
- 构建走本仓库 GitHub CI（`.github/workflows/fork-arm64.yml`），
  使用独立签名；官方插件市场与官方签名插件不兼容。
- Trakt 不内置官方 Client ID，请在设置中填自己的 Trakt 应用。

对应源码即本仓库 `feat/arm64-seed-core` 分支。

## VodPlus VPM 模块系统（第一批：核心运行时）

鲸落影视并行接入 VodPlus VPM 扩展运行环境（SDK 12，兼容 SDK 3–12），
与自有 koreplugin 插件系统互不影响：

- 宿主打包 `app-mobile/libs/module-sdk.jar`（VodPlus module SDK，
  GNU GPL v3.0 授权），混淆保留规则并入 `app-mobile/proguard-rules.pro`。
- 运行时代码位于 `plugins/vpm` 包：安装验签（RSA 清单签名 + 逐文件
  SHA-256）、首次信任确认、同 ID 同发布者或发布者迁移凭证、拒绝降级、
  staging 原子切换、启用/停用/卸载（保留数据）、每模块数据/缓存/偏好隔离、
  生命周期派发（attach/onInstall/onUpdate/onEnable/onHostReady/前后台/
  trim memory/onDisable/onUninstall/close）、托管任务与网络事件。
- `supports()` 本批只声明已实现能力：`lifecycle`、`lifecycle.visibility`、
  `tasks`、`network.events`。内容源分发、详情插槽、皮肤、代理/VPN、
  完整 PageHost 在后续批次接入，未实现能力不声明。
- sample/porting 参考实现移植时改包名为
  `com.github.tvbox.osc.mobile.plugins.vpm`，类加载共享名单中的原宿主包
  前缀改为鲸落影视 VPM 宿主包；模块子进程槽位（ModuleProcessSlot）
  本批未接入，相关意图改写已移除。

## VodPlus VPM 模块系统（第二批 2a：内容源与配置）

- 内容源引擎分发：core `ApiConfig` 新增 `ModuleEngineBridge` 反向桥接
  （沿用 NodeSpiderFactory 模式），`getCSP` 顺序为 Node 源 → VPM 模块
  （supports→create，返回 null 继续）→ 内置 js/py/jar；配置加载
  `parseJson` 前经模块 `normalizeConfig` 归一化；换配置清引擎、
  停用/卸载释放引擎与站源。模块异常只记日志环，不弹窗、不拖垮主流程。
  `proxy()` 引擎先登记，代理接管在第三批。
- 账号站源：`registerSource` 真实落到现有站源体系（key 为
  `vpm_<模块ID>_<实例ID>`，与配置站源合并展示/搜索，配置切换不清掉，
  停用/卸载移除）；独占配置地址 `vpm://模块ID/vod` 由 core 加载时
  经桥接读回落盘内容。
- CatalogHost：sites/home/category/search/detail/recommend 映射现有
  Spider（type 3/Node/VPM）与 type 0 XML / type 1 JSON 站源请求，
  字段按 SDK 10 文档适配；liveGroups/programs/liveLines 映射直播
  分组、EPG 与直播配置列表；history/favorites 映射 Room 历史与收藏。
- ConfigHost：snapshot 与 saveConfig/selectConfig/deleteConfig/
  selectSite/selectVodLine/selectLiveLine/selectParse/selectWallpaper/
  refreshWallpaper/saveLocal/selectLocal/resetLocal 共 12 个动作映射
  接口列表、直播配置、壁纸与本地配置目录；activateAsset/activateJson
  512 KB 上限、记录原选择，停用/卸载/restorePrevious 仅在仍使用
  模块配置时恢复。
- SettingsHost：白名单设置注册表（快速搜索、首页推荐、默认播放器、
  搜索展示、弹幕、历史合并、自动换线）映射现有 Hawk 设置；
  theme/applyTheme/resetTheme 走现有 ThemeState 主题编解码。
- FontHost：用户导入字体存宿主、字体包与模块声明字体从签名清单
  fonts 读取，apply 经 `ui/theme/ModuleFontState` 应用到全局
  Compose 排版，模块停用/卸载时若当前字体来自该模块自动恢复默认。
- `supports()` 新增声明：`catalog`、`catalog.live`、`history`、
  `favorites`、`settings`、`config`、`config.module`、`theme`、`fonts`
  （连同第一批四项）。详情插槽、皮肤、代理/VPN、内容处理器仍未声明。
