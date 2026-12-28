# AllowMultiMovePackets

Minecraft 26.3 向けの軽量 Fabric Mod（Kotlin）です。以下の機能を提供します。

1. **同一 tick 内の複数移動パケット許可**
   - Minecraft 26.3 のサーバー側で追加された「同一 tick 内に複数の位置パケットを受信すると `Invalid move player packet received` で即切断する」判定を無効化します。
   - NaN / 無限大座標のチェック（`containsInvalidValues`）はそのまま残ります。
2. **経験値の書（XP Tome）**
   - クラフト可能な独自アイテム `allowmultimovepackets:xp_tome` を追加します。
   - **クラフトレシピ**: 中央に本、上下左右にラピスラズリ×4（十字配置）
   - **保存方式**: XP ポイント基準（初期上限 Lv 30 相当 = 1,395 XP / 100% 回収・ロスなし）
   - **容量強化**: ラピスラズリ×4（2×2）で「経験値の書の強化素材」をクラフトし、鍛冶台で書と合成（鍛冶型は不要）
     - 1 回につき 1 段階: 1x → 2x → 4x → 6x → 8x → 10x（最大 13,950 XP）。保存済みの経験値は引き継がれます
   - **バンドル対応**: スタック上限は 1 のまま、バンドル内では `1/64` として計上（1つのバンドルに最大 64 冊収納可能）
   - **操作**:
     - `スニーク + 右クリック`: 自分の経験値を本に吸い出す
     - `右クリック`: 本から経験値を取り出す

## ビルド

```powershell
$env:JAVA_HOME = $env:JAVA25_HOME
./gradlew.bat build
```

生成物は `build/libs/allow-multi-move-packets-26.3.0.0.jar` に出力されます。独自アイテムを含むため、**サーバーとクライアントの両方**の `mods` フォルダに `fabric-language-kotlin` と一緒に入れてください。
