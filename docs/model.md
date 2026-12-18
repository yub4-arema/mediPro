# Model 設計

## 責務

ゲームのデータ・ルール・処理（アイス、商品、お客さん、スコア、制限時間など）を管理する。

## パッケージ

`model`

## クラス一覧

| クラス名 | 役割 |
| --- | --- |
| `Container` (enum) | 容器の種類（`CUP` / `CONE`） |
| `Topping` (enum) | トッピングの種類（`NONE` / `CHOCOSOURCE`）。`NONE` はトッピングなし |
| `Taste` (enum) | アイスの味（`CHOCO` / `VANILLA`）。アイス 1 玉は `Taste` 1 つで表す |
| `Product` | 商品 1 つ分（容器 + アイス（`Taste`）0〜3 玉 + トッピング）。作成後は変更できない（不変）。一致判定用の `equals` / `hashCode` を持つ |
| `Customer` | お客さん。注文（`Product`）を持ち、`createRandom()` でランダムな注文を生成し、`matches` で提供された商品と照合する |
| `Player` | プレイヤー。作成中の商品（`Product`）とスコア（捌いた人数）を管理 |
| `GameState` | 60 秒タイマー用の残り時間・フェーズ・現在のお客さんを管理 |

## 実装上の前提メモ

- 注文の一致判定ではアイスの順番を問わない（例: チョコバニラ = バニラチョコ）。`Product.equals` が味の順序を無視して比較し、`Customer.matches` がそれを使う
- `Product` は変更できないため、`Player` は商品に容器・アイス・トッピングを足すたびに新しい `Product` に置き換える
- `Product.canServe()` は、アイスが 1 玉以上のときに `true` を返す。トッピングは必須ではない
