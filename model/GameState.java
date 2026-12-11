
public class GameState {

    // 残り時間（秒）
    private int remainingTime;

    // ゲームが終了したかどうか
    private boolean isGameOver;

    // ゲーム中かどうか
    private boolean isPlaying;

    // コンストラクタ
    public GameState() {
        reset();
    }

    // ゲーム開始
    public void startGame() {
        isPlaying = true;
        isGameOver = false;
    }

    // 残り時間を1秒減らす
    public void decreaseTime() {
        if (isPlaying && remainingTime > 0) {
            remainingTime--;
        }

        if (remainingTime == 0) {
            isGameOver = true;
            isPlaying = false;
        }
    }

    // 残り時間を取得
    public int getRemainingTime() {
        return remainingTime;
    }

    // ゲーム終了かどうかを取得
    public boolean isGameOver() {
        return isGameOver;
    }

    // ゲーム中かどうかを取得
    public boolean isPlaying() {
        return isPlaying;
    }

    // ゲーム状態を初期化
    public void reset() {
        remainingTime = 60;
        isGameOver = false;
        isPlaying = false;
    }
}
