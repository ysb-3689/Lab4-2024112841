# Lab4 2024112841

本项目将 Lab2 中修正后的 `Solution4` 导入 Maven，并使用 JUnit 4.13.1 编写单元测试。

## 项目结构

```text
Lab4-2024112841/
├── .github/
│   └── workflows/
│       └── tests.yml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── Solution4.java
│   └── test/
│       └── java/
│           └── Solution4Test.java
├── .gitignore
├── pom.xml
└── README.md
```

## 本地测试

在本目录打开 PowerShell，执行：

```powershell
mvn test
```

测试成功时应显示 `BUILD SUCCESS`。

## 实验截图

1. 在 IDE 中展开 `.github/workflows`、`src/main/java`、`src/test/java` 和 `pom.xml`，截取项目目录结构。
2. 推送到 GitHub 后，在 Actions 中截取测试成功界面和 `BUILD SUCCESS` 日志。
3. 按实验手册要求临时修改一个断言，推送并截取失败界面；截图后恢复正确断言并再次推送。

## Jenkins 持续集成

`dev` 分支由 Jenkins 通过 Poll SCM 定时检查。发现新提交后，Jenkins 会自动执行 Maven 校验和单元测试，并在构建成功后创建合并到 `main` 分支的 Pull Request。
