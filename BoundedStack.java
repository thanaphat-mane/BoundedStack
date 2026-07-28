/**
 * 
 * BoundedStack
 */

public class BoundedStack {

    // === Representation ===
    //
    // TODO: ประกาศตัวแปรสำหรับเก็บข้อมูล 
    // TODO: ประกาศตัวแปรเก็บความจุ 
    // TODO: ประกาศตัวแปรเก็บจำนวนข้อมูลปัจจุบัน 

    // === Abstraction Function (AF) & Representation Invariant (RI) ===
    // AF:
    // TODO: อธิบายว่าตัวแปรด้านบนทำงานร่วมกันเพื่อจำลองเป็น Stack ได้อย่างไร
    //
    // RI:
    // TODO: กฎเหล็กของตัวแปรด้านบน (เช่น capacity >= 0, size ต้องไม่เกิน capacity)

    /**
     * ตรวจสอบว่า RI ยังเป็นจริงอยู่หรือไม่
     * (ควรเรียกใช้ที่บรรทัดสุดท้ายของ Creator, Mutator และ Producer ทุกตัว)
     */
    private void checkRep() {
        // TODO : เงือนไขตรวจสอบ RI ถ้าพบว่าผิดให้ throw Exception หรือใช้ assert
    }

    // === Creator ===
    /**
     * 
     * @param capacity
     */
    public BoundedStack(int capacity) {
        // TODO: กำหนดความจุ
        checkRep();
    }

    // === Mutator ===
    /**
     * 
     * @param item
     */
    public void push(int item) {
        // TODO: เพิ่มข้อมูลและอัปเดต state
        checkRep();
    }

    public int pop() {
        // TODO: ดึงข้อมูลออกและอัปเดต state
        checkRep();
        return 0;
    }

    // === Observer ===
    /**
     * 
     * @return
     */
    public int peek() {
        // TODO: ดูข้อมูลบนสุด
        return 0;
    }

    public int size() {
        // TODO: คืนค่าจำนวนข้อมูลปัจจุบัน
        return 0;
    }

    public int getCapacity() {
        // TODO: คืนค่าความจุสูงสุด
        return 0;
    }

    public boolean isEmpty() {
        // TODO: คืนค่า true ถ้าว่าง
        return true;
    }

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