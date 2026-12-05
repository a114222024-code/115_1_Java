# 第八週AI使用與驗證紀錄

學生姓名／學號：陳俊憲／A114222024。一次主要活動填一列即可；沒有真實AI也能用課堂模擬完成。不要上傳帳密、個資或未授權內容。

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 真實AI工具：Copilot SDK in VS Code；協助完成繼承與鑽探作業 | 檔案顯示 Rover.spendEnergy 尚未實作、explore／scan 未使用輔助方法、HeavyRover 缺鑽探欄位與方法；建議依規格補成逐一拒絕、扣能源、加樣本、計次 | 採納；補丁與課堂規格一致，未直接改寫任務無關內容 | 以本機 JDK 編譯 AI_Check_Inheritance/src/*.java 並執行 HeavyRoverTry；正常、低電量、剛好足夠、耗盡、達標及任務完成後鑽探案例，實際值均與預期相符 | Rover 補 spendEnergy 驗證並扣除能源，explore／scan 改用輔助方法；HeavyRover 新增 drillCount、建構子初始化、鑽探 getter 與 drill 狀態更新 |

## 虛構填寫示範（非學生本人紀錄，非真實AI對話）

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 課堂Code Review，教師設計的模擬AI | 讓重型車探索得3份；建議在子類別新增同名private explore | 拒絕此做法；父類別private方法不被覆寫，execute仍走父類別流程 | 先預測可編譯但不改產量；HeavyRoverTry的「探索後」與「完成後狀態維持」顯示「不符」；加@Override編譯失敗；修正後同入口十五行都顯示「相符」 | 移除無效private方法，改覆寫protected int exploreYield()，保留drill與execute |

本人E1預測：完成 spendEnergy、explore、scan 與 HeavyRover.drill 後，正常鑽探應扣 8 點、加 3份樣本、行動數與鑽探數各加1；低於8點或任務已停止時不改變狀態。
修正前commit／證據：AI_Check_Inheritance/src/HeavyRoverTry.java 的案例定義，以及修正前 spendEnergy 回傳 false、HeavyRover.drill 回傳「尚未完成」。
修正後commit／相同案例重測：未建立 commit；已於本機重新編譯並執行 HeavyRoverTry，15組案例全部「相符」。
三至五句補強Prompt：請先讀取 Rover 與 HeavyRover 中的 TODO，不要猜測未提供的規格。鑽探前先檢查 isStopped，再檢查 spendEnergy 是否成功。成功後依序加樣本、計行動次數與鑽探次數。最後用 HeavyRoverTry 做人工預期與實際值比對。

若另用真實AI，新增一列，記工具及日期，分開說明哪些建議採納、哪些由本人修改。AI宣稱通過不算人工驗證。
