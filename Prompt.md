設計首頁的button樣式風格

一、整體視覺風格
- 深色背景，主色調偏 midnight / charcoal / deep navy
- 使用低彩度深色背景搭配高辨識度功能色
- 建議使用：
  - 背景色：深藍黑 / 深灰黑
  - 面板色：比背景稍亮一階
  - 邊框色：低對比藍灰色
  - 文字主色：接近白色
  - 文字次色：冷灰色
  - 功能強調色：
    - 藍色：一般控制 / 中性功能
    - 綠色：啟用 / 開啟
    - 橘色：媒體 / 調節 / 注意
    - 紅色：警示 / 關閉 / 特殊狀態
- 整體為卡片式 dashboard，不要是擬物風，也不要過度平面，要有輕微層次感
- Tile 要有一致圓角、描邊、微弱陰影或內發光感
- Icon 使用一致的 rounded / material style
- 字體與 icon 的比例要適合平板遠距離操作


三、最重要的排版規則：統一網格系統
請務必遵守以下尺寸邏輯來設計 mockup：

1. 首頁主控制區必須使用統一 grid 系統
2. 1x1 Tile 為最小基準單位
3. 1x2 Tile = 兩個 1x1 Tile 上下疊起來或並排後所佔的完整面積
   2x1 Tile = 兩個 1x1 Tile 左右疊起來或並排後所佔的完整面積
4. 2x2 Tile = 四個 1x1 Tile 所佔的完整面積
5. 所有 Tile 之間間距一致
6. 外框、內距、內容留白必須依尺寸等比例放大
7. 不能只是視覺上看起來比較大，而是要真正符合格線比例
8. 特別注意：
   - 2x2 內部 icon button 尺寸不能隨意放大到失衡
   - 2x2 的操作元件大小要與 1x1 元件家族一致，只能依容器比例合理放大
   - 2x2 Tile 的主要控制區要有更多資訊密度，但仍需保有呼吸感
9. 請讓畫面看起來像真正可落地的 dashboard，而不是隨機拼貼

四、首頁主控制區要包含以下 Tile 類型，並做合理混排

【1x1 Tile】
1. Basic
- Icon 在上，Label 在下
- Icon 約佔 tile 視覺重心的 2/3
- 正方形圓角卡片
- 作為最基礎的快捷控制樣式或是可以為Toggle模式

2. Media Control
- 左上角有 media icon
- 中央主區有三個 icon button：previous / play / next
- 底部有音量 slider
- 要看起來精緻緊湊，但不擁擠

3. Sound Volume Control
- 左上角有音量 icon
- 中央主區為 slider bar
- 視覺重點放在 slider 本體

4. Light 開關 Control
- 左上角有 light icon
- 中央主區有兩個 icon button：ON / OFF

5. Curtain Control
- 左上角有 curtain icon
- 中央主區有三個 icon button：打開 / 暫停 / 關閉

6. Door Control
- 左上角有 door icon
- 中央主區有兩個 icon button：ON / OFF 或 Lock / Unlock

7. Fan Control
- 左上角有 fan icon
- 中央主區有三個 icon button：1 / 2 / 3
- 表示風量等級

【1x2 Tile】
8. Light Dimmer Control 直式版本
- 左上角有 light icon
- 右上角有 power toggle icon button
- 中央主區有直式 slider
- slider 下方左右各一個 icon button：亮度 / 色溫
- 請讓這個 Tile 在首頁中有明顯的縱向節奏感

9. Light Dimmer Control 橫式版本
- 左上角有 light icon
- 右上角有 power toggle icon button
- 中央主區有橫式 slider
- slider 左上與左下各有一個 icon button：亮度 / 色溫
- 請注意資訊分佈平衡，不要頭重腳輕

【2x2 Tile】
10. 冷氣控制
- 左上角有 air-conditioner icon
- 右上角有 power toggle icon button
- 中央有 + / 目前溫度 / - 的溫度控制區
- 下方有四個 mode icon button：cool / heat / fan / auto

11. PTZ Camera 控制
- 左上角有 camera icon
- 右上角有 power toggle icon button
- 中央有上下左右四方向控制 button
- 中心有 compass / target icon
- 下方有兩個 icon button：zoom in / zoom out
- 要有明確的方向操作感與設備控制感

五、混排規則
將這三頁面的layout template 都改為 4x2
每種尺寸的Button都要排上去


六、元件尺寸與比例建議
請在 mockup 描述中體現以下規則：
- 所有 tile 使用同一個基準格線
- 1x1 為基準單元
- 1x2 與 2x2 依相同 gap 規則放大
- tile 圓角需一致，但可以隨尺寸微調
- icon button 要有一致家族感：
  - 1x1 內部 icon button 較小而集中
  - 1x2 內部 icon button 中等
  - 2x2 內部 icon button 略大，但仍要保留與 1x1 同家族比例
- slider 粗細、thumb 尺寸、控制按鈕大小，都要形成統一系統
- 不要讓 2x2 內部按鈕大到像另一套設計語言

七、狀態表現
請在 mockup 中加入狀態感：
- 啟用中的 tile 要有淡色 glow / 邊框強調 / 功能色背景
- 未啟用 tile 維持深色底
- toggle button 要有明顯 on/off 差異
- selected mode button 要有高亮狀態
- slider 要能看出目前值
- media / fan / AC / light 各自可以透過功能色做輕微區分，但不可破壞整體一致性

排版硬規則：
- 首頁主控制區使用固定欄寬與固定 row height 的 dashboard grid
- 1x1 tile = 1 個基準 cell
- 1x2 tile = 2 個基準 cell
- 2x2 tile = 4 個基準 cell
- gap 固定一致，例如 16dp / 20dp
- 2x2 tile 的外框尺寸必須精準等於 2 列 x 2 行加上中間 gap 的總和
- 1x2 tile 的外框尺寸必須精準等於 1 列 x 2 行或 2 列 x 1 行加上中間 gap 的總和
- 所有 tile 的圓角風格一致
- 所有 tile 的 header 區、主控制區、輔助操作區需遵守一致 spacing 邏輯
- 2x2 不是單純放大版 1x1，而是保留相同元件家族比例後增加資訊層級
- 視覺上必須明確看得出 2x2 與 4 個 1x1 是同一套網格