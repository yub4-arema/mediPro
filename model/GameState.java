package model;

public class GameState {

    // ゲームの制限時間（秒）
    private static final int TIME_LIMIT_SECONDS = 60;

    // ゲームのフェーズ（開始前 / プレイ中 / 結果表示）
    public enum Phase {
        READY,
        PLAYING,
        RESULT
    }

    // 残り時間（秒）
    private int remainingTime;

    // 現在のフェーズ
    private Phase phase;

    // 現在のお客さん
    private Customer currentCustomer;

    // コンストラクタ
    public GameState() {
        reset();
    }

    // ゲーム開始
    public void startGame() {
        // すでにプレイ中なら無視する
        if (phase == Phase.PLAYING) {
            return;
        }
        // 終了後に再度スタートする場合は、残り時間などを初期化してから開始する
        if (phase == Phase.RESULT) {
            reset();
        }
        phase = Phase.PLAYING;
    }

    // 残り時間を1秒減らす
    public void decreaseTime() {
        if (phase != Phase.PLAYING) {
            return;
        }
        if (remainingTime > 0) {
            remainingTime--;
        }
        if (remainingTime == 0) {
            phase = Phase.RESULT;
        }
    }

    // 次のお客さんに交代する
    public void nextCustomer(Customer nextCustomer) {
        this.currentCustomer = nextCustomer;
    }

    // 現在のお客さんを取得
    public Customer getCurrentCustomer() {
        return currentCustomer;
    }

    // 残り時間を取得
    public int getRemainingTime() {
        return remainingTime;
    }

    // 現在のフェーズを取得
    public Phase getPhase() {
        return phase;
    }

    // ゲーム中かどうかを取得
    public boolean isPlaying() {
        return phase == Phase.PLAYING;
    }

    // 終了（リザルト状態）かどうかを取得
    public boolean isResult() {
        return phase == Phase.RESULT;
    }

    // ゲーム状態を初期化
    public void reset() {
        remainingTime = TIME_LIMIT_SECONDS;
        phase = Phase.READY;
        currentCustomer = null;
    }
}
