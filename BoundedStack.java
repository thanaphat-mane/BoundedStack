/**
 * <p>
 * <b>กฎการใช้งานที่สำคัญ:</b>
 * </p>
 * <ul>
 * <li><b>จำกัดความจุ :</b> ต้องระบุจำนวนเหรียญสูงสุดตั้งแต่ตอนสร้างกระบอก
 * หากใส่เหรียญจนเต็มแล้วจะไม่สามารถยัดเพิ่มได้</li>
 * <li><b>คัดกรองเหรียญ :</b> รองรับเฉพาะเหรียญมูลค่า 1, 2, 5 และ 10 บาท
 * เท่านั้น</li>
 * </ul>
 * 
 * <p>
 * <b>ตัวอย่างการใช้งานเบื้องต้น:</b>
 * </p>
 * 
 * <pre>{@code
 * // 1. สร้างกระบอกเหรียญที่จุได้สูงสุด 20 เหรียญ
 * BoundedStack coinTube = new BoundedStack(20);
 * 
 * // 2. หยอดเหรียญลงในกระบอก
 * coinTube.insertCoin(10); // หยอดเหรียญ 10 บาท
 * coinTube.insertCoin(5); // หยอดเหรียญ 5 บาททับลงไป
 * 
 * // 3. ทอนเหรียญ (จะได้เหรียญ 5 บาท ที่เพิ่งหยอดล่าสุดออกมา)
 * int dispensed = coinTube.dispenseCoin();
 * }</pre>
 * 
 * @version 1.2
 */
public class BoundedStack {

    // === Representation ===
    private final int[] coins;
    private final int capacity;
    private int top;

    // === Abstraction Function (AF) & Representation Invariant (RI) ===
    // AF:
    // AF(coins, capacity, top) = กระบอกเก็บเหรียญที่มีความจุสูงสุดเท่ากับ capacity
    // มีเหรียญเรียงจากล่างสุดไปบนสุดคือ coins[0], coins[1], ..., coins[top - 1]
    // โดยเหรียญบนสุด (Top of stack) คือ coins[top - 1] (หาก top > 0)
    //
    // RI:
    // 1. capacity > 0
    // 2. 0 <= top <= capacity
    // 3. coins != null และ coins.length == capacity
    // 4. coins[0] ถึง coins[top - 1] เป็นเหรียญที่ถูกต้อง (1, 2, 5, 10 บาท)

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
     * 
     * @param item ค่าเหรียญที่ต้องการตรวจสอบ
     * @return true ถ้าเป็นเหรียญ 1, 2, 5 หรือ 10 บาท
     */
    private static boolean isValidCoin(int item) {
        return item == 1 || item == 2 || item == 5 || item == 10;
    }

    // === Creator ===
    /**
     * สร้างกระบอกเก็บเหรียญว่างเปล่า โดยกำหนดความจุสูงสุดที่สามารถเก็บได้
     * 
     * @param capacity จำนวนเหรียญสูงสุดที่กระบอกสามารถเก็บได้
     * @throws IllegalArgumentException หาก capacity <= 0
     */
    public BoundedStack(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("Capacity ต้องมากกว่า 0");
        this.capacity = capacity;
        this.coins = new int[capacity];
        this.top = 0;
        checkRep();
    }

    // === Mutator ===
    /**
     * ใส่เหรียญลงในกระบอก
     * 
     * @param item มูลค่าเหรียญ (ต้องเป็น 1, 2, 5 หรือ 10 บาท)
     * @throws IllegalStateException    หากกระบอกเต็ม
     * @throws IllegalArgumentException หากชนิดเหรียญไม่ถูกต้อง
     */
    public void insertCoin(int item) {
        if (isFull())
            throw new IllegalStateException("กระบอกเหรียญเต็มแล้ว ไม่สามารถใส่เพิ่มได้");
        if (!isValidCoin(item))
            throw new IllegalArgumentException("รับเฉพาะเหรียญ 1, 2, 5 และ 10 บาทเท่านั้น");

        coins[top] = item;
        top++;
        checkRep();
    }

    /**
     * ดึง/ทอนเหรียญล่าสุดออกไป
     * 
     * @return มูลค่าเหรียญที่ดึงออก
     * @throws IllegalStateException หากกระบอกว่างเปล่า
     */

    public int dispenseCoin() {
        if (isEmpty())
            throw new IllegalStateException("กระบอกเหรียญว่างเปล่า ไม่มีเหรียญให้หยิบ");
        top--;
        int coin = coins[top];
        checkRep();
        return coin;
    }

    // === Observer ===
    /**
     * ดูเหรียญที่อยู่บนสุดโดยไม่ดึงออก
     * 
     * @return มูลค่าเหรียญบนสุด
     * @throws IllegalStateException หากกระบอกว่างเปล่า
     */
    public int checkTopCoin() {
        if (isEmpty())
            throw new IllegalStateException("กระบอกเหรียญว่างเปล่า");
        return coins[top - 1];
    }

    /**
     * ดูจำนวนเหรียญในกระบอก ณ ประจุบัน
     * 
     * @return จำนวนเหรียญที่มีอยู่ในกระบอกปัจจุบัน
     */
    public int size() {
        return top;
    }

    /**
     * ตรวจสอบขีดจำกัดความจุสูงสุดของกระบอกเหรียญนี้
     * 
     * @return จำนวนเหรียญสูงสุดที่สามารถเก็บได้
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * ตรวจสอบว่ากระบอกเหรียญนี้ว่างเปล่าหรือไม่
     * 
     * 
     * @return {@code true} หากไม่มีเหรียญในกระบอกเลย, {@code false}
     *         หากมีเหรียญอยู่อย่างน้อย 1 เหรียญ
     */
    public boolean isEmpty() {
        return top == 0;
    }

    /**
     * ตรวจสอบว่ากระบอกเก็บเหรียญเต็มความจุแล้วหรือไม่
     * 
     * @return {@code true} หากกระบอกเต็มและไม่สามารถใส่เหรียญเพิ่มได้แล้ว,
     *         {@code false} หากยังเหลือพื้นที่ว่าง
     */
    public boolean isFull() {
        return top == capacity;
    }

    // === Producer ===
    /**
     * 
     * สร้างกระบอกเก็บเหรียญใบใหม่ที่มีข้อมูลเหรียญและลำดับเหมือนกับใบปัจจุบันทุกประการ
     * (Deep Copy)
     * โดยการเปลี่ยนแปลงข้อมูลในกระบอกใหม่จะไม่ส่งผลกระทบต่อกระบอกเดิม
     * 
     * @return BoundedStack ก้อนใหม่ที่มีข้อมูลตรงกันทุกประการ
     */
    public BoundedStack copy() {
        BoundedStack newStack = new BoundedStack(this.capacity);
        for (int i = 0; i < this.top; i++) {
            newStack.coins[i] = this.coins[i];
        }
        newStack.top = this.top;
        this.checkRep();
        newStack.checkRep();
        return newStack;
    }
}