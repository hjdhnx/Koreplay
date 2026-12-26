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
