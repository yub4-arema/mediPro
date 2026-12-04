# View 設計

## 責務

画面の表示（アイスのボタン、お客さん、残り時間、スコアなど）を担当する。SPA 構成で画面を切り替える。

## パッケージ（案）

`com.example.icecreamshop.view`

## クラス一覧

- `MainFrame`
- `GamePanel`
- `CustomerPanel`
- `SelectionPanel`
- `ResultPanel`

## 画面・UI に関するメモ

- アイスのエリアの右側にトッピングエリアを配置する
- 表示要素としてアイスのボタン、お客さん、残り時間、スコアを持つ
- 60 秒カウント終了後はリザルト表示に切り替える
- 画像素材は `src/main/resources/images/` に配置予定

※ 各パネルの具体的な役割分担、画面遷移（タイトル画面の有無など）、必要な画像素材の一覧は未確定（`docs/open-questions.md` 参照）。
