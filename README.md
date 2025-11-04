# AI Reviewer - AI 程式碼審查工具

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.20-blue.svg)](https://kotlinlang.org/)
[![LangChain4j](https://img.shields.io/badge/LangChain4j-1.7.1-green.svg)](https://github.com/langchain4j/langchain4j)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 📋 目錄

- [專案簡介](#專案簡介)
- [核心功能](#核心功能)
- [系統架構](#系統架構)
- [技術棧](#技術棧)
- [環境需求](#環境需求)
- [安裝與建置](#安裝與建置)
- [使用方式](#使用方式)
- [命令列參數](#命令列參數)
- [輸出格式](#輸出格式)
- [專案結構](#專案結構)
- [開發指南](#開發指南)
- [常見問題](#常見問題)
- [作者資訊](#作者資訊)

## 專案簡介

**AI Reviewer** 是一個基於大型語言模型（LLM）的智能程式碼審查工具，專為軟體開發團隊打造。透過整合 LangChain4j 和 OpenAI 相容的 API，本工具能夠扮演資深軟體架構師的角色，針對提交的程式碼進行全面且深入的審查，並以**繁體中文條列式格式**提供專業的改善建議。

本工具特別適用於：
- **程式碼審查自動化**：在 CI/CD 流程中整合自動化程式碼審查
- **程式碼品質提升**：協助開發團隊發現潛在的程式碼問題
- **技術債務管理**：識別並追蹤需要重構的程式碼區塊
- **新進開發者培訓**：提供即時的程式碼撰寫建議和最佳實踐指導
- **Gitea 整合**：支援忽略 `.gitea` 目錄，適合與 Gitea 版本控制系統整合

## 核心功能

### 1. 多維度程式碼審查

AI Reviewer 從以下多個面向對程式碼進行全方位審查：

#### 🔍 程式碼品質與風格
- 符合業界最佳實踐檢查
- 程式碼可讀性評估
- 命名規範一致性檢查
- 程式碼風格一致性驗證

#### ⚡ 效能最佳化
- 識別潛在效能瓶頸
- 演算法效率分析
- 資料結構優化建議
- 資源使用效率評估

#### 🔒 安全性考量
- SQL 注入漏洞檢測
- XSS 跨站腳本攻擊防護檢查
- 不安全的 API 使用識別
- 敏感資料處理規範驗證

#### 🛠️ 可維護性與擴展性
- 程式碼結構合理性評估
- 模組化程度分析
- 耦合度檢查
- 擴展性建議

#### 🚨 錯誤處理與魯棒性
- 錯誤處理機制完整性檢查
- 邊界條件處理驗證
- 異常處理最佳實踐建議
- 程式碼健壯性評估

#### 🏗️ 設計模式與架構原則
- 設計模式應用分析
- 高內聚低耦合原則檢查
- SOLID 原則遵循度評估
- 架構模式合理性建議

#### 💾 資源管理
- 記憶體洩漏風險識別
- 檔案資源管理檢查
- 網路連線處理驗證
- 資源釋放機制檢查

#### 📚 框架應用與最佳實踐
- 框架特性正確使用驗證
- 反模式（Anti-pattern）識別
- 框架慣例遵循檢查
- 框架最佳實踐建議

#### ⚠️ 語法與執行時錯誤
- 語法錯誤檢測
- 潛在執行時錯誤識別
- 邏輯錯誤分析
- 邊界條件處理檢查

### 2. 多語言與框架支援

- **支援多種程式語言**：Python、Java、Kotlin、JavaScript、TypeScript、Go、C#、PHP 等
- **支援主流框架**：Django、Spring Boot、Express.js、React、Angular、Vue.js 等
- **可同時指定多種語言**：使用逗號分隔支援混合語言專案審查

### 3. 靈活的輸入方式

- **直接內容輸入**：透過 `-c` 參數直接提供程式碼內容
- **檔案路徑輸入**：透過 `-i` 參數指定程式碼檔案路徑
- **自訂註解**：透過 `-n` 參數提供額外的審查重點或說明

### 4. 結構化條列式輸出

審查結果以**繁體中文條列式格式**輸出，包含：
- 程式語言與框架資訊
- 整體評價摘要
- 詳細問題清單（包含標題、描述、建議、程式碼範例）
- 問題嚴重性標記（是否需要立即修改）
- 綜合性改善建議

### 5. 可自訂的 LLM 模型

- 支援任何 OpenAI 相容的 API 端點
- 可自由選擇不同的語言模型
- 彈性配置 API 金鑰與基礎 URL

## 系統架構

```
┌─────────────────┐
│   使用者介面    │
│  (Command Line) │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│   OptionUtil    │  ← 命令列參數解析
│  (參數處理層)   │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│     Main.kt     │  ← 應用程式入口
│   (控制流程)    │
└────────┬────────┘
         │
         ├──────────────────┐
         │                  │
         ▼                  ▼
┌─────────────────┐  ┌─────────────────┐
│ OpenAiChatModel │  │  AI Assistant   │
│  (LLM 模型層)   │  │   (AI 服務層)   │
└─────────────────┘  └─────────────────┘
         │                  │
         └────────┬─────────┘
                  │
                  ▼
        ┌─────────────────┐
        │  審查結果輸出   │
        │  (JSON 格式)    │
        └─────────────────┘
```

## 技術棧

### 核心技術
- **Kotlin 2.2.20**：主要開發語言
- **JVM 21**：執行環境
- **Gradle 8.x**：建置工具

### 主要依賴庫

#### AI/LLM 相關
- **LangChain4j 1.7.1**：LLM 應用程式開發框架
  - `langchain4j-core`：核心功能
  - `langchain4j-openai`：OpenAI API 整合
  - `langchain4j-kotlin`：Kotlin 擴展支援
  - `langchain4j-ollama`：Ollama 本地模型支援
  - `langchain4j-mcp`：MCP 協議支援

#### 工具庫
- **Commons CLI 1.10.0**：命令列參數處理
- **Kotlinx Serialization 1.9.0**：JSON 序列化/反序列化
- **SLF4J 2.0.17**：日誌框架

#### 建置工具
- **Shadow Plugin 8.1.1**：建立 Fat JAR

## 環境需求

- **JDK 21** 或更高版本
- **Gradle 8.0** 或更高版本（或使用專案內建的 Gradle Wrapper）
- **網路連線**：需要連接到 LLM API 服務

## 安裝與建置

### 1. 下載專案

```bash
git clone <repository-url>
cd ai-reviewer
```

### 2. 建置專案

使用 Gradle Wrapper 建置（推薦）：

```bash
# Windows
gradlew.bat build

# Linux/macOS
./gradlew build
```

### 3. 建立可執行 JAR

```bash
# Windows
gradlew.bat shadowJar

# Linux/macOS
./gradlew shadowJar
```

建置完成後，可執行的 JAR 檔案位於：
```
build/libs/ai-reviewer-{version}-all.jar
```

## 使用方式

### 基本使用

```bash
java -jar build/libs/ai-reviewer-{version}-all.jar \
  -k "your-api-key" \
  -m "gpt-4" \
  -l "Python" \
  -f "Django" \
  -c "def hello(): print('Hello World')"
```

### 從檔案讀取程式碼

```bash
java -jar build/libs/ai-reviewer-{version}-all.jar \
  -k "your-api-key" \
  -m "gpt-4" \
  -l "Java,Kotlin" \
  -f "Spring Boot" \
  -i "/path/to/your/code.java"
```

### 添加自訂註解

```bash
java -jar build/libs/ai-reviewer-{version}-all.jar \
  -k "your-api-key" \
  -m "gpt-4" \
  -l "JavaScript" \
  -f "React" \
  -i "src/components/App.jsx" \
  -n "特別注意效能優化和記憶體洩漏問題"
```

### 顯示說明資訊

```bash
java -jar build/libs/ai-reviewer-{version}-all.jar -h
```

## 命令列參數

| 短參數 | 長參數      | 必填 | 說明                                          | 範例                              |
|--------|-------------|------|-----------------------------------------------|-----------------------------------|
| `-h`   | `--help`    | ❌   | 顯示幫助資訊                                  | `-h`                              |
| `-k`   | `--apikey`  | ✅   | LLM API 金鑰                                  | `-k "sk-xxx..."`                  |
| `-m`   | `--model`   | ✅   | 模型名稱                                      | `-m "gpt-4"`                      |
| `-l`   | `--languages` | ✅ | 程式語言（多個語言用逗號分隔）                | `-l "Python,JavaScript"`          |
| `-c`   | `--content` | ✅*  | 程式碼內容（與 `-i` 二選一）                  | `-c "print('hello')"`             |
| `-i`   | `--input`   | ✅*  | 程式碼檔案路徑（優先於 `-c`）                 | `-i "/path/to/file.py"`           |
| `-f`   | `--framework` | ❌ | 框架名稱                                      | `-f "Django"`                     |
| `-n`   | `--note`    | ❌   | 備註內容，提供額外的審查重點或說明              | `-n "注意安全性問題"`             |

**注意**：`-c` 和 `-i` 參數必須提供其中一個。

## 輸出格式

審查結果以**繁體中文條列式格式**輸出到標準輸出（stdout），結構如下：

### 輸出結構

```
程式碼審查報告

* 程式語言：程式語言名稱
* 框架：所使用的框架名稱
* 整體摘要：對程式碼的整體評價

* 問題與建議：
    * 問題點一
        * 標題：問題點簡要描述
        * 需要修改：true/false
        * 描述：更詳細地解釋問題的原因和潛在影響
        * 建議：具體且可執行的修改建議
        * 程式碼範例：修改後的程式碼片段（如適用）
    * 問題點二
        ...

* 綜合性建議：對專案或開發團隊的綜合性建議
```

### 欄位說明

- **程式語言**：被審查的程式語言
- **框架**：使用的框架
- **整體摘要**：對程式碼的整體評價
- **問題與建議**：問題清單
  - **標題**：問題的簡要描述
  - **需要修改**：是否需要立即修改（true/false）
  - **描述**：詳細說明問題的原因和影響
  - **建議**：具體且可執行的改善建議
  - **程式碼範例**：修改後的程式碼範例（如適用）
- **綜合性建議**：針對專案或團隊的綜合建議

### 輸出範例

```
程式碼審查報告

* 程式語言：Python
* 框架：Django
* 整體摘要：這段 Django 程式碼實現了基本的使用者驗證功能，但存在嚴重的 SQL 注入風險和安全隱患，必須立即修正。

* 問題與建議：
    * 問題點一：SQL 查詢未使用參數化，存在 SQL 注入風險
        * 標題：SQL 查詢未使用參數化，存在 SQL 注入風險
        * 需要修改：true
        * 描述：程式碼直接將使用者輸入拼接到 SQL 字串中，攻擊者可以透過精心構造的輸入來執行任意 SQL 指令，竊取、修改或刪除資料庫中的資料。
        * 建議：應使用 Django ORM 或參數化查詢來防止 SQL 注入攻擊。永遠不要直接將使用者輸入拼接到 SQL 語句中。
        * 程式碼範例：
          ```python
          # 不安全的寫法（現況）
          query = f"SELECT * FROM users WHERE username = '{username}'"
          
          # 安全的寫法（建議）
          user = User.objects.filter(username=username).first()
          # 或使用原生 SQL 時
          cursor.execute("SELECT * FROM users WHERE username = %s", [username])
          ```
    
    * 問題點二：密碼未經過雜湊處理
        * 標題：密碼以明文形式儲存
        * 需要修改：true
        * 描述：將密碼以明文形式儲存在資料庫中，一旦資料庫洩漏，所有使用者的密碼將直接暴露。
        * 建議：使用 Django 內建的密碼雜湊功能，例如 `make_password()` 和 `check_password()`。
        * 程式碼範例：
          ```python
          from django.contrib.auth.hashers import make_password, check_password
          
          # 儲存密碼
          hashed_password = make_password(plain_password)
          user.password = hashed_password
          user.save()
          
          # 驗證密碼
          if check_password(plain_password, user.password):
              # 密碼正確
              pass
          ```

* 綜合性建議：
  1. 建議引入靜態分析工具（如 Bandit、Pylint）來自動檢測常見的安全問題和程式碼品質問題。
  2. 加強單元測試覆蓋率，特別是針對安全相關的功能。
  3. 定期進行程式碼審查，確保團隊成員都遵循安全編碼最佳實踐。
  4. 考慮使用 Django 的內建安全功能，如 CSRF 保護、XSS 防護等。
```

## 專案結構

```
ai-reviewer/
├── build.gradle.kts              # Gradle 建置設定檔
├── settings.gradle.kts           # Gradle 專案設定
├── gradle.properties             # Gradle 屬性設定
├── gradlew                       # Gradle Wrapper (Unix)
├── gradlew.bat                   # Gradle Wrapper (Windows)
├── README.md                     # 專案說明文件
│
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
│
├── src/
│   ├── main/
│   │   ├── kotlin/
│   │   │   └── com/zipe/
│   │   │       ├── Main.kt                    # 應用程式入口
│   │   │       ├── assistant/
│   │   │       │   └── SoftwareEngineerAssistant.kt  # AI 助手介面定義
│   │   │       ├── exception/
│   │   │       │   └── CommandLineException.kt       # 自訂異常類別
│   │   │       ├── util/
│   │   │       │   └── OptionUtil.kt                 # 命令列參數處理工具
│   │   │       └── vo/
│   │   │           ├── CodeReviewReport.kt           # 審查報告資料結構
│   │   │           └── LLMVO.kt                      # LLM 配置值物件
│   │   └── resources/
│   │
│   └── test/
│       ├── kotlin/
│       └── resources/
│
└── build/
    ├── classes/                  # 編譯後的 class 檔案
    ├── libs/                     # 建置產出的 JAR 檔案
    └── tmp/                      # 臨時建置檔案
```

### 核心元件說明

#### Main.kt
- **職責**：應用程式主入口，負責整合所有元件
- **功能**：
  - 解析命令列參數
  - 初始化 OpenAI Chat Model
  - 建立 AI Services 實例
  - 執行程式碼審查（忽略 `.gitea` 目錄）
  - 輸出審查結果

#### SoftwareEngineerAssistant.kt
- **職責**：定義 AI 助手的行為介面
- **功能**：
  - 包含完整的程式碼審查 Prompt 模板
  - 定義審查的多個維度和評估標準
  - 指定條列式文字格式的輸出結構
  - 支援忽略特定目錄（如 `.gitea`）

#### OptionUtil.kt
- **職責**：處理命令列參數
- **功能**：
  - 定義所有支援的命令列選項
  - 解析使用者輸入的參數
  - 驗證必填參數
  - 從檔案讀取程式碼內容
  - 產生 LLMVO 值物件

#### LLMVO.kt
- **職責**：封裝 LLM 相關配置
- **屬性**：
  - model：模型名稱
  - apiKey：API 金鑰
  - content：程式碼內容
  - languages：程式語言
  - framework：框架名稱
  - note：自訂註解

#### CodeReviewReport.kt
- **職責**：定義審查報告的資料結構
- **結構**：
  - CodeReviewReport：主報告結構
  - Issue：個別問題結構
- **特性**：使用 Kotlinx Serialization 支援序列化（備用功能）

#### CommandLineException.kt
- **職責**：處理命令列相關的異常情況
- **用途**：當參數解析失敗或顯示說明時拋出

## 開發指南

### 本地開發環境設定

1. **安裝 JDK 21**
   ```bash
   # 確認 Java 版本
   java -version
   ```

2. **Clone 專案**
   ```bash
   git clone <repository-url>
   cd ai-reviewer
   ```

3. **使用 IDE 開啟專案**
   - 推薦使用 IntelliJ IDEA
   - 開啟專案後，IDE 會自動下載相依套件

### 執行與測試

#### 直接執行（開發模式）

```bash
# Windows
gradlew.bat run --args="-k your-key -m gpt-4 -l Python -c 'print()'"

# Linux/macOS
./gradlew run --args="-k your-key -m gpt-4 -l Python -c 'print()'"
```

#### 執行測試

```bash
# Windows
gradlew.bat test

# Linux/macOS
./gradlew test
```

### 程式碼風格

專案遵循 Kotlin 官方程式碼風格（已在 `gradle.properties` 中設定）：
```properties
kotlin.code.style=official
```

建議使用 IntelliJ IDEA 的程式碼格式化功能：
- Windows/Linux: `Ctrl + Alt + L`
- macOS: `Cmd + Option + L`


## 常見問題

### Q1: 如何配置自己的 LLM API 端點？

**A**: 在 `Main.kt` 中修改 `baseUrl`：
```kotlin
val model = OpenAiChatModel.builder()
    .baseUrl("https://your-api-endpoint.com/v1")
    .apiKey(llmVO.apiKey)
    // ... 其他設定
    .build()
```

### Q2: 支援哪些 LLM 模型？

**A**: 支援所有 OpenAI 相容的 API，包括：
- OpenAI 官方模型（GPT-3.5, GPT-4 系列）
- Azure OpenAI Service
- 自建的 OpenAI 相容服務
- Ollama（透過 OpenAI 相容端點）
- 其他第三方 LLM 服務

### Q3: 如何調整審查的嚴格程度？

**A**: 修改 `SoftwareEngineerAssistant.kt` 中的 Prompt 模板，調整審查標準和重點。也可以透過 `-n` 參數在執行時提供額外指示。

### Q4: 如何調整輸出格式？

**A**: 
- 預設輸出為繁體中文條列式文字格式
- 如需要 JSON 格式，可在 `Main.kt` 中修改 `responseFormat` 設定：
```kotlin
.responseFormat(ResponseFormat.JSON)  // 改為 JSON 格式
```
- 如需要調整條列式格式的結構，可修改 `SoftwareEngineerAssistant.kt` 中的 prompt 模板

### Q5: 如何處理大型程式碼檔案？

**A**: 
- 目前版本會將整個檔案內容發送給 LLM
- 建議將大型檔案拆分為較小的模組進行審查
- 或者可以修改程式碼，實作分段審查功能

### Q6: 執行時發生超時錯誤？

**A**: 在 `Main.kt` 中調整超時時間：
```kotlin
.timeout(Duration.ofMinutes(10))  // 調整為更長的時間
```

### Q7: 如何整合到 CI/CD 流程？

**A**: 範例 GitLab CI 配置：
```yaml
code-review:
  stage: test
  script:
    - java -jar build/libs/ai-reviewer-{version}-all.jar
        -k $API_KEY 
        -m gpt-4 
        -l "Java" 
        -f "Spring Boot" 
        -i src/main/java/MyClass.java 
        > review-result.txt
  artifacts:
    paths:
      - review-result.txt
```

## 授權條款

本專案採用 MIT License 授權。

## 作者資訊

- **作者**：Gary Tsai
- **建立日期**：2024/10/21

## 貢獻

歡迎提交 Issue 和 Pull Request！

在提交 PR 之前，請確保：
1. 程式碼符合 Kotlin 官方風格指南
2. 已撰寫相應的測試
3. 所有測試都通過
4. 更新相關文件

## 更新日誌

### v1.0.0 (2024-10-21)
- ✨ 初始版本發布
- ✅ 支援基本程式碼審查功能
- ✅ 支援多種程式語言和框架
- ✅ 繁體中文條列式格式輸出
- ✅ 命令列介面
- ✅ 檔案輸入支援
- ✅ 整合 LangChain4j 和 OpenAI API
- ✅ 支援忽略 .gitea 目錄

---

**注意**：本專案持續開發中，歡迎提供意見和建議！

