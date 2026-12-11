# 第 10 週 AI 使用與驗證紀錄

記錄本人實際操作。來源可填「教師模擬 AI」、「本人使用 AI」或「未使用真實 AI」。人工完成版先保存。

| 來源與目的 | 需求或 Prompt 摘要 | 採納／拒絕及理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 真實 AI：GitHub Copilot；協助檢查並完成 `115_12_11/OverloadDemo` | 請檢查 `MemberOverloadDemo.java` 是否完整無錯、能否依原意執行；確認覆寫 `describe()` 與過載 `describe(int)`、`describe(String)` 的差異，並實際編譯及執行。 | 採納檔案結構與實作；原始碼已包含 `Member`、`VipMember`、三個 `describe` 版本及主程式入口，且邏輯符合題意，因此不修改原始碼，只補強人工編譯與執行驗證。 | 人工以 `javac -encoding UTF-8 -d out\production\OverloadDemo src\MemberOverloadDemo.java` 編譯成功，再執行 `MemberOverloadDemo`。確認主程式以 `Member` 型態呼叫 `describe()` 時會執行 `VipMember` 的覆寫版本；以 `VipMember` 呼叫整數及字串參數時分別使用對應過載版本。 |
