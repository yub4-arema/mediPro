# アーキテクチャ

## 基本方針

- Java Swing を用いて画面を構築する
- SPA（Single Page Application）構成とする
- MVC（Model / View / Controller）パターンを採用する

## MVC の責務

- **Model（モデル）**
  - ゲームのデータ・ルール・処理
  - アイス、商品、お客さん、スコア、制限時間など
- **View（ビュー）**
  - 画面の表示
  - アイスのボタン、お客さん、残り時間、スコアなど
- **Controller（コントローラー）**
  - プレイヤーの操作を受け取り、Model を操作する
  - クリック判定、アイス選択、注文確認など

## ディレクトリ構成（案）

```mermaid
flowchart TD
    Root["ice-cream-shop"] --> Src["src/main"]
    Src --> Java["java/com/example/icecreamshop"]
    Src --> Res["resources/images"]

    Java --> Main["Main.java"]
    Java --> Model["model/"]
    Java --> View["view/"]
    Java --> Ctrl["controller/"]

    Model --> M1["IceCream"]
    Model --> M2["Product"]
    Model --> M3["Customer"]
    Model --> M4["Player"]
    Model --> M5["GameState"]

    View --> V1["MainFrame"]
    View --> V2["GamePanel"]
    View --> V3["CustomerPanel"]
    View --> V4["SelectionPanel"]
    View --> V5["ResultPanel"]

    Ctrl --> C1["IceCreamShopGame<br/>60秒タイマー・操作制御"]
```
