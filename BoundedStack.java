/**
 * จำลองการทำงานของกระบอกเก็บเหรียญ (Bounded Stack)
 * จำกัดความจุสูงสุด และรับเฉพาะเหรียญ 1, 2, 5, 10 บาทเท่านั้น
 * 
 * <p><b>ตัวอย่างการใช้งานเบื้องต้น:</b></p>
 * <pre>{@code
 *     // สร้างกระบอกที่จุได้ 20 เหรียญ
 *     CoinDispenser busDispenser = new CoinDispenser(20);
 *     
 *     busDispenser.insertCoin(10); // ใส่เหรียญ 10 บาท
 *     busDispenser.insertCoin(5);  // ใส่เหรียญ 5 บาท
 *     
 *     // ทอนเหรียญล่าสุดออกไป (จะได้เหรียญ 5 บาท)
 *     int coin = busDispenser.dispenseCoin(); 
 * }</pre>
 * 
 * @version 1.0
 */
public class BoundedStack {

    // === Representation ===
    private final int[] coins;
    private final int capacity;
    private int top;

    // === Abstraction Function (AF) & Representation Invariant (RI) ===
    // AF:
    // AF(coins, capacity, top) = กระบอกเก็บเหรียญที่มีความจุสูงสุดเท่ากับ capacity 
    //   มีเหรียญเรียงจากล่างสุดไปบนสุดคือ coins[0], coins[1], ..., coins[top - 1]
    //   โดยเหรียญบนสุด (Top of stack) คือ coins[top - 1] (หาก top > 0)
    //
    // RI:
    //   1. capacity > 0
    //   2. 0 <= top <= capacity
    //   3. coins != null และ coins.length == capacity
    //   4. coins[0] ถึง coins[top - 1] เป็นเหรียญที่ถูกต้อง (1, 2, 5, 10 บาท)

    /**
     * ตรวจสอบว่า RI ยังเป็นจริงอยู่หรือไม่
     * (ควรเรียกใช้ที่บรรทัดสุดท้ายของ Creator, Mutator และ Producer ทุกตัว)
     */
    private void checkRep() {
        assert capacity > 0 : "Capacity must be strictly positive";
        assert coins != null : "Coins array must not be null";
        assert coins.length == capacity : "Coins array length must equal capacity";
        assert top >= 0 && top <= capacity : "Top index must be between 0 and capacity inclusive";

        for (int i = 0; i < top; i++) {
            assert isValidCoin(coins[i]) : "Coin at index " + i + " must be 1, 2, 5, or 10 THB";
        }
    }

    /**
     * ตรวจสอบว่าค่าที่รับเข้ามาเป็นเหรียญที่อนุญาตให้ใส่หรือไม่
     * @param item ค่าเหรียญที่ต้องการตรวจสอบ
     * @return true ถ้าเป็นเหรียญ 1, 2, 5 หรือ 10 บาท
     */
         private static boolean isValidCoin(int item) {
        return item == 1 || item == 2 || item == 5 || item == 10;
    }
    // === Creator ===
    /**
     * @throws IllegalArgumentException หาก capacity <= 0
     * @param capacity
     */
    public BoundedStack(int capacity) {
        // TODO: กำหนดความจุ
        this.capacity = capacity;
        this.coins = new int[capacity];

        this.top = 0;

        checkRep();
    }

    // === Mutator ===
    /**d
     * 
     * @param item
     */
    public void insertCoin(int item) {
        // TODO: เพิ่มข้อมูลและอัปเดต state
        checkRep();
    }

    public int dispenseCoin() {
        // TODO: ดึงข้อมูลออกและอัปเดต state
        checkRep();
        return 0;
    }

    // === Observer ===
    /**
     * 
     * @return
     */
    public int checkTopCoin() {
        // TODO: ดูข้อมูลบนสุด
        return 0;
    }
    /**
     * 
     * @return
     */
    public int size() {
        // TODO: คืนค่าจำนวนข้อมูลปัจจุบัน
        return 0;
    }
    /**
     * 
     * @return
     */
    public int getCapacity() {
        // TODO: คืนค่าความจุสูงสุด
        return 0;
    }
    /**
     * 
     * @return
     */
    public boolean isEmpty() {
        // TODO: คืนค่า true ถ้าว่าง
        return true;
    }
    /**
     * 
     * @return
     */
    public boolean isFull() {
        // TODO: คืนค่า true ถ้าเต็ม
        return false;
    }

    // === Producer ===
    /**
     * 
     * @return
     */
    public BoundedStack copy() {
        // TODO: เขียนโค้ดสร้างและก็อปปี้ข้อมูลไปยังสแต็กก้อนใหม่
        checkRep();
        return null;
    }
}

// java BoundedStack.java