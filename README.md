# kotlin-study-timer

勉強時間のセッション一覧から合計時間と平均時間を算出する Kotlin CLI です。

## 実行

```bash
kotlinc src/Main.kt -include-runtime -d study-timer.jar
java -jar study-timer.jar 25 30 45
```

## テスト

```bash
kotlinc src/Main.kt src/TestMain.kt -d out
kotlin -cp out TestMainKt
```
