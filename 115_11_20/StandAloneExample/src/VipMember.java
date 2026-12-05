// 類別：VipMember（第 7 週範例：VIP 會員）
// 意義：VIP 會員是一種一般會員，並額外增加領取加贈點數的功能。
public class VipMember extends Member {
    // bonusCount：已領取加贈點數的次數。
    private int bonusCount;

    // 建構子：先呼叫 Member 建構子設定名字和點數，再設定 VIP 專屬欄位。
    public VipMember(String name) {
        super(name);
        bonusCount = 0;
        System.out.println("VipMember 建構子: " + name);
    }

    // getBonusCount：回傳已領取加贈的次數。
    public int getBonusCount() {
        return bonusCount;
    }

    // claimBonus：領取加贈 20 點，並讓領取次數加 1。
    public void claimBonus() {
        addPoints(20);
        bonusCount++;
    }
}
