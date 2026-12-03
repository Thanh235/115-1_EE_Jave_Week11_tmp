class FlightVehicle { // 飛行器類別
    public static int num; // 目前飛行器的數目
    protected String shape; // 飛行器外觀

    public FlightVehicle() { // 建構子
        num++;
    }
}

class Airplane extends FlightVehicle { // 飛機類別
    public static int num; // 目前飛機的數目
    public String manufactur; // 製造商（原圖第12行拼寫為 manufactur，標準英文拼法通常為 manufacturer）
    public String type; // 飛機型號
    public String id; // 飛機編號
    private String engineId; // 飛機引擎號碼
    public int pilotNum; // 飛行員人數
    protected int fuelTank; // 飛機油箱容量(L)

    public Airplane() { // 建構子
        num++;
    }

    // 設定引擎號碼
    public void setEngineId(String engineId) {
        this.engineId = engineId;
    }

    public void showData() {
        System.out.println("製造商:" + manufactur + " 飛機型號:" + type);
        System.out.println("飛機編號:" + id + " 引擎號碼:" + engineId);
        System.out.print("飛行員人數:" + pilotNum + " 油箱容量(L):" + fuelTank);
    }
}
```[cite: 1]

---

### 程式碼觀察與小提醒
* **建構子隱式呼叫父類別建構子**：建立 `Airplane` 物件時，Java 會自動先呼叫 `FlightVehicle()`，因此 `FlightVehicle.num` 與 `Airplane.num` 都會各自加 `1`[cite: 1]。
* **靜態變數遮蔽（Shadowing）**：`FlightVehicle` 與 `Airplane` 各自宣告了 `public static int num`，兩者是分開的類別變數，不會互相覆蓋[cite: 1]。
* **拼字與換行細節**：第 12 行原圖寫的是 `manufactur`（若後續其他檔案要呼叫，需留意拼字一致）；第 30 行使用的是 `System.out.print`（沒有自動換行）[cite: 1]。

如果你還有下一段程式碼，或是想針對這份類別加上其他方法、建構子或測試主程式（例如 `Ex2.java`），隨時傳給我！