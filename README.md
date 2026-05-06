# JujutsuCraft-Ex

`JujutsuCraft-Ex` 是一个围绕 `JujutsuCraft` 模组状态做扩展的 Spigot 插件，目标是：

- 在 `Hybrid` 服务端上读取真实的 `JujutsuCraft` 玩家/地图状态
- 通过 `PlaceholderAPI` 向记分板、全息、聊天格式化等插件暴露数值
- 在 `Pure Paper / 常规群组服节点` 上以只读方式消费同步后的快照
- 提供基础的属性查看命令与状态调试命令

当前插件采用：

- **单一权威源 + 双消费路径**
- **Hybrid 节点是唯一 authority**
- **Paper / 群组服节点只读，不回写**

## 1. 适配目标

### Minecraft / Java

| 项目 | 版本 |
| --- | --- |
| Minecraft API | `1.20.1` |
| Java | `17` |
| 构建工具 | Maven |

### 服务端适配矩阵

| 服务端类型 | 目标 | 用途 | 当前说明 |
| --- | --- | --- | --- |
| `Arclight 1.20.1` | 设计目标 | `HYBRID_AUTHORITY` | 用于读取真实 `JujutsuCraft` 状态，建议实服先验证 |
| `Mohist 1.20.1` | 设计目标 | `HYBRID_AUTHORITY` | 用于读取真实 `JujutsuCraft` 状态，建议实服先验证 |
| `Paper 1.20.1` | 已实现模式 | `PAPER_READONLY` | 只读消费快照，不负责模组玩法本体 |
| `Spigot 1.20.1` | 编译兼容 | `PAPER_READONLY` | 只读模式可用，但主要目标仍是 Paper |
| `常规群组服子服` | 已实现模式 | `GROUP_READONLY` | 适合作为大厅/展示/同步消费节点 |
| `Velocity / BungeeCord 代理本体` | **不支持直接运行** | 无 | 本插件是 Bukkit/Spigot 插件，不是代理插件 |

### PlaceholderAPI

| 项目 | 状态 |
| --- | --- |
| PlaceholderAPI `2.11.6` | 可选依赖 |

未安装 `PlaceholderAPI` 时，插件仍可启动，只是不注册占位符扩展。

## 2. 核心模式

### 2.1 Hybrid Authority

适用于：

- `Arclight / Mohist` 这类同时支持 Bukkit 插件与 Forge 模组的混合端
- 该节点安装了 `JujutsuCraft` 模组

职责：

- 读取真实 `PlayerVariables / MapVariables`
- 生成玩家与地图快照
- 作为唯一 authority 发布快照

### 2.2 Paper Readonly

适用于：

- 纯 `Paper / Spigot` 节点
- 不承载 `JujutsuCraft` 真实模组逻辑的节点

职责：

- 只读消费同步来的快照
- 对外提供 `PlaceholderAPI`
- 响应属性查看命令

### 2.3 Group Readonly

适用于：

- 大厅服
- 展示服
- 常规群组服中的只读子服

职责与 `PAPER_READONLY` 一样，只是语义上更偏“群组节点”。

## 3. 不做什么

v1 明确 **不做**：

- 在纯 `Paper` 上复刻 `JujutsuCraft` 战斗 / 技能 / 实体 AI
- 从只读节点向 authority 反向写回玩家模组状态
- 把代理本体（`Velocity / BungeeCord`）当成 Bukkit 插件加载目标
- 广义承诺“所有混合核心都兼容”

## 4. 安装方式

### 4.1 编译

在项目根目录执行：

```powershell
mvn "-Dmaven.repo.local=.m2repo" -q -DskipTests package
```

产物位于：

```text
target/jujutsucraft-ex-1.0-SNAPSHOT.jar
```

如果你本地 Maven 全局仓库不可写，继续使用工作区本地仓库参数即可。

### 4.2 部署

1. 将 `target/jujutsucraft-ex-1.0-SNAPSHOT.jar` 放入目标服务端的 `plugins/` 目录。
2. 首次启动后会生成 `plugins/JujutsuCraft-Ex/config.yml`。
3. 按节点类型修改 `config.yml`。
4. 重启服务端。

## 5. 配置说明

默认配置：

```yaml
node-role: HYBRID_AUTHORITY
authority-node-id: server-1
authority-poll-ticks: 40
placeholder-freshness-ms: 15000
authority-handoff-stale-ms: 30000
cache-flush-ticks: 200

transport:
  type: NONE
  redis:
    host: 127.0.0.1
    port: 6379
    password: ""
    database: 0
    timeout-ms: 3000
    player-channel: "jujutsucraftex:player"
    map-channel: "jujutsucraftex:map"
```

### 5.1 基础项

| 配置项 | 说明 |
| --- | --- |
| `node-role` | 节点模式：`HYBRID_AUTHORITY` / `PAPER_READONLY` / `GROUP_READONLY` |
| `authority-node-id` | 当前 authority 节点标识，建议集群内唯一 |
| `authority-poll-ticks` | authority 轮询读取间隔，单位 tick |
| `placeholder-freshness-ms` | 占位符数据被视为 fresh 的时间窗口 |
| `authority-handoff-stale-ms` | authority 切换时允许旧快照过期的窗口 |
| `cache-flush-ticks` | 本地快照缓存刷盘周期 |

### 5.2 transport

| 配置项 | 说明 |
| --- | --- |
| `transport.type: NONE` | 不做跨服同步，只依赖本地 authority 读取 |
| `transport.type: REDIS` | 通过 Redis 发布/订阅同步玩家与地图快照 |

### 5.3 gameplay

当前插件还带有一个**最小扩展层**，会基于快照做少量增强：

- 等级达到阈值时给速度效果
- 名望达到阈值时给抗性效果
- 咒力过低时提示
- 术式名变化时提示

相关开关都在 `gameplay:` 下。

## 6. 命令

### 6.1 `/jjcexattr`

分页属性面板命令。

用法：

```text
/jjcexattr
/jjcexattr 2
/jjcexattr <玩家名>
/jjcexattr <玩家名> <页码>
```

别名：

```text
/jjattr
```

特点：

- 一个框只展示 **7 项属性**
- **第一页优先展示核心数据**
- 支持翻到第 2 页、第 3 页……
- 支持看自己，也支持管理员查看其他玩家

第一页重点数据包含：

- 当前咒力
- 咒力上限
- 咒力占比
- 等级
- 经验
- 名望
- 职业

后续页会继续展示：

- 术式槽位一 / 二
- 选中术式
- 面板标签
- 同步状态
- 数据来源
- 当前节点模式
- 数据版本
- 数据陈旧时间
- 权威节点
- 领域半径
- 原版生物刷新状态
- 玩家 UUID

### 6.2 `/jjcexstatus`

调试命令，用于快速查看目标玩家当前快照状态。

用法：

```text
/jjcexstatus
/jjcexstatus <玩家名>
```

这个命令更适合调试 authority / transport / freshness，不如属性面板美观，但更直接。

## 7. 权限

| 权限节点 | 默认 | 说明 |
| --- | --- | --- |
| `jujutsucraftex.attributes` | `true` | 使用属性面板命令 |
| `jujutsucraftex.attributes.others` | `op` | 查看其他玩家属性面板 |
| `jujutsucraftex.status` | `op` | 使用调试状态命令 |

## 8. PlaceholderAPI 占位符

标识符：

```text
%jujutsucraftex_<key>%
```

当前提供：

| 占位符 | 说明 |
| --- | --- |
| `%jujutsucraftex_source_mode%` | 当前节点模式 |
| `%jujutsucraftex_sync_status%` | `fresh / stale / unavailable` |
| `%jujutsucraftex_staleness_ms%` | 当前数据陈旧时间（毫秒） |
| `%jujutsucraftex_curse_power%` | 当前咒力 |
| `%jujutsucraftex_curse_power_max%` | 咒力上限 |
| `%jujutsucraftex_curse_power_percent%` | 咒力百分比 |
| `%jujutsucraftex_level%` | 等级 |
| `%jujutsucraftex_profession%` | 职业 |
| `%jujutsucraftex_experience%` | 经验 |
| `%jujutsucraftex_fame%` | 名望 |
| `%jujutsucraftex_technique_1%` | 术式槽位一 |
| `%jujutsucraftex_technique_2%` | 术式槽位二 |
| `%jujutsucraftex_selected_technique_name%` | 当前选中术式名 |
| `%jujutsucraftex_overlay_cost%` | 面板消耗标签 |
| `%jujutsucraftex_overlay_curse_power%` | 面板咒力标签 |
| `%jujutsucraftex_domain_radius%` | 领域半径 |
| `%jujutsucraftex_vanilla_mob_spawning%` | 原版生物刷新开关 |

### 占位符缺值语义

| 类型 | 返回值 |
| --- | --- |
| 数值缺失 | `0` |
| 字符串缺失 | 空字符串 |
| 布尔缺失 | `false` |
| 状态缺失 | `unavailable` |

## 9. 快照与同步说明

### 9.1 玩家快照

玩家快照主要来自 `JujutsuCraft` 的：

- `PlayerVariables`

### 9.2 地图快照

地图快照主要来自：

- `MapVariables`

当前地图快照会使用：

```text
subject_id = map:global:<authority-node-id>
```

这意味着：

- 它是 **authority-scoped** 的全局地图快照
- 不是跨所有 authority 共享的单一“世界总状态”

### 9.3 freshness

`sync_status` 会根据**当前玩家视图实际依赖的数据**做聚合判定。

也就是说：

- 玩家快照新鲜但地图快照缺失，不会继续报 `fresh`
- 地图快照 stale 时，相关视图也会进入 `stale`

## 10. 推荐部署方式

### 方案 A：单服 Hybrid

适合：

- 只有一个混合端
- 不需要跨服同步

建议：

```yaml
node-role: HYBRID_AUTHORITY
transport:
  type: NONE
```

### 方案 B：Hybrid + Paper 子服

适合：

- 一个混合 authority 节点
- 若干纯 Paper / 展示 / 大厅 / 群组子服

建议：

authority 节点：

```yaml
node-role: HYBRID_AUTHORITY
transport:
  type: REDIS
```

只读节点：

```yaml
node-role: PAPER_READONLY
transport:
  type: REDIS
```

或：

```yaml
node-role: GROUP_READONLY
transport:
  type: REDIS
```

## 11. 已知限制

- 当前虽然已经按代码层面为 `Arclight / Mohist` 做了 Hybrid authority 设计，但仍建议你在自己的实服环境做一次运行验证。
- 插件通过反射读取 `JujutsuCraft`，所以不同混合核心、不同补丁版本、不同类加载行为都可能影响运行。
- 目前不支持在纯 `Paper` 上执行完整的 `JujutsuCraft` 模组玩法。
- `Velocity / BungeeCord` 代理本体不能直接加载该插件。
- `transport.type: REDIS` 已实现，但是否与你的生产 Redis 环境完全兼容，仍建议先做联机验证。

## 12. 开发者说明

构建命令：

```powershell
mvn "-Dmaven.repo.local=.m2repo" -q -DskipTests package
mvn "-Dmaven.repo.local=.m2repo" -q test
```

如果工作区里有其他本地 Maven 仓库目录，也可以换成：

```powershell
mvn "-Dmaven.repo.local=.m2repo-attr" -q -DskipTests package
mvn "-Dmaven.repo.local=.m2repo-attr" -q test
```

---

如果你接下来要我继续补 README，我建议下一步补两部分：

- 一份 **Redis 跨服部署示例**
- 一份 **真实 Hybrid 服务器启动排错章节**
