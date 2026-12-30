# AllowMultiMovePackets

Minecraft 26.3 のサーバー側で追加された「同一 tick 内に複数の位置パケットを受信すると `Invalid move player packet received` で即切断する」判定を無効化する、サーバー専用の軽量 Fabric Mod です。

NaN / 無限大座標のチェック（`containsInvalidValues`）はそのまま残ります。

## ビルド

```powershell
$env:JAVA_HOME = $env:JAVA25_HOME
./gradlew.bat build
```

生成物は `build/libs/allow-multi-move-packets-26.3.0.0.jar` に出力されます。サーバーの `mods` フォルダに `fabric-language-kotlin` と一緒に入れてください（クライアント側には不要です）。

## ライセンス

[BSD 2-Clause](LICENSE)
