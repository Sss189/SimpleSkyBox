# Simple Skybox

## 中文

这是一个 Minecraft 1.12.2 客户端模组，可以按照维度 ID 为不同维度设置自定义六面天空盒。将 `down.png`、`front.png`、`back.png`、`up.png`、`left.png` 和 `right.png` 放入 `config/simpleskybox/<维度ID>`，进入对应维度时便会自动替换天空。

将项目导入 IntelliJ IDEA，并使用 Java 8 运行 `gradlew build`；构建完成的模组文件位于 `build/libs`。

### 依赖

- 无额外必需依赖

## English

This Minecraft 1.12.2 client mod provides custom six-sided skyboxes for individual dimensions based on their dimension IDs. Place `down.png`, `front.png`, `back.png`, `up.png`, `left.png`, and `right.png` in `config/simpleskybox/<dimension-id>`, and the custom skybox will load automatically when entering that dimension.

Import the project into IntelliJ IDEA and run `gradlew build` with Java 8; the built mod file will be located in `build/libs`.

### Dependencies

- No additional required dependencies
