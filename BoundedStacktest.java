public class BoundedStacktest {
    // ตัวแปรสำหรับเก็บสถิติการทดสอบ
    private static int passed = 0;
    private static int failed = 0;

    /**
     * เมธอดจำลองการทำงานคล้าย ๆ assertTrue() ของ JUnit
     * ใช้ตรวจสอบเงื่อนไข พิมพ์ผลลัพธ์ (PASS/FAIL) และนับจำนวนเคส
     * 
     * @param name      ชื่อเคสการทดสอบ
     * @param condition เงื่อนไขที่ต้องการตรวจสอบ (ถ้าเป็น true คือผ่าน)
     */
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        // --- ส่วนตรวจสอบว่าเปิดใช้งาน Assertion (Flag -ea) หรือยัง ---
        boolean assertsOn = false;
        assert assertsOn = true;
        if (!assertsOn) {
            System.out.println("WARNING: assertions disabled"
                    + " - re-run with: java -ea BoundedStackTest\n");
        }

        // --- เริ่มต้นรัน Test Suites ทั้งหมด ---
        testCreator();
        testMutatorAndObservers();
        testProducer();
        testCapacityBoundaries();
        testExceptions();

        // --- สรุปผลการทดสอบทั้งหมด (Summary) ---
        System.out.println("\n=== Summary ===");
        System.out.println(" Passed: " + passed);
        System.out.println(" Failed: " + failed);
        System.out.println(" Total: " + (passed + failed));
    }

    /**
     * ทดสอบกลุ่ม Creator:
     * ตรวจสอบสถานะเริ่มต้นเมื่อเพิ่งสร้างกระบอกเหรียญเสร็จใหม่ๆ
     */
    private static void testCreator() {
        System.out.println("\n=== Creators ===");
        BoundedStack stack = new BoundedStack(5);

        // กระบอกที่ถูกสร้างต้องมีความจุตรงตามที่กำหนด และต้องอยู่ในสถานะว่างเปล่า
        check("Create stack with capacity 5 -> Capacity is correct", stack.getCapacity() == 5);
        check("Create new stack -> Stack must be empty", stack.isEmpty() == true);
        check("Create new stack -> Size must be 0", stack.size() == 0);
    }

    /**
     * ทดสอบกลุ่ม Mutator & Observer:
     * ตรวจสอบการทำงานทั่วไป (Happy Path) ของการใส่เหรียญ ทอนเหรียญ และเช็คยอด
     */
    private static void testMutatorAndObservers() {
        System.out.println("\n=== Mutators & Observers ===");
        BoundedStack stack = new BoundedStack(3);

        // ทดสอบการใส่เหรียญ 1 เหรียญ
        stack.insertCoin(10);
        check("insert(10) -> Size changes to 1", stack.size() == 1);
        check("insert(10) -> Top coin is 10", stack.checkTopCoin() == 10);

        // ทดสอบใส่เหรียญเพิ่มจนเต็มความจุ
        stack.insertCoin(5);
        stack.insertCoin(2);
        check("Insert 3 times -> Stack must be full", stack.isFull() == true);
        check("Latest insert(2) -> Top coin changes to 2", stack.checkTopCoin() == 2);

        // ทดสอบการทอนเหรียญออก (LIFO - เหรียญที่ใส่ล่าสุดต้องออกมาก่อน)
        int coin1 = stack.dispenseCoin();
        check("First dispense() -> Must return latest inserted coin(2)", coin1 == 2);
        check("After dispense() -> Size decreases to 2", stack.size() == 2);
        check("After dispense() -> Top coin becomes the next one down(5)", stack.checkTopCoin() == 5);
        check("After dispense() -> Stack must not be full", stack.isFull() == false);
    }

    /**
     * ทดสอบกลุ่ม Producer:
     * ตรวจสอบการทำ Deep Copy ว่าข้อมูลต้องไม่ผูกมัดกัน
     */
    private static void testProducer() {
        System.out.println("\n=== Producer ===");
        BoundedStack original = new BoundedStack(4);
        original.insertCoin(10);
        original.insertCoin(5);

        // สร้างกระบอกสำรอง
        BoundedStack copied = original.copy();

        // ข้อมูลตั้งต้นต้องเหมือนกันทุกประการ
        check("copy() -> Capacity data is identical", original.getCapacity() == copied.getCapacity());
        check("copy() -> coin data is identical", original.checkTopCoin() == copied.checkTopCoin());

        // ทดลองดัดแปลงกระบอกสำรอง ตัวต้นฉบับต้องไม่ได้รับผลกระทบ
        copied.insertCoin(1);
        check("Insert coin to copy -> Original must not change (size=2)", original.size() == 2);
        check("Insert coin to copy -> Copy changes (size=3)", copied.size() == 3);
    }

    /**
     * ทดสอบกรณีขอบเขตข้อมูล (Boundary Values):
     * ทดสอบขีดจำกัดความจุต่ำสุดที่เป็นไปได้ เช่น กระบอกที่จุได้แค่ 1 หรือ 2 เหรียญ
     */
    private static void testCapacityBoundaries() {
        System.out.println("\n=== Capacity Boundaries ===");

        // Boundary: กระบอกที่จุได้แค่ 1 เหรียญ (Min Capacity)
        BoundedStack tinyStack = new BoundedStack(1);
        check("Capacity=1 -> Initial isFull must be false", !tinyStack.isFull());

        tinyStack.insertCoin(10);
        check("Capacity=1 -> Insert 1 coin -> Must be full immediately", tinyStack.isFull());

        tinyStack.dispenseCoin();
        check("Capacity=1 -> Dispense 1 coin -> Must be empty immediately", tinyStack.isEmpty());

        // Boundary: กระบอกที่จุได้ 2 เหรียญ
        BoundedStack limitStack = new BoundedStack(2);
        limitStack.insertCoin(5);
        check("Capacity=2, insert 1 coin -> isFull is false", !limitStack.isFull());

        limitStack.insertCoin(5);
        check("Capacity=2, insert 2 coins -> isFull changes to true", limitStack.isFull());

        limitStack.dispenseCoin();
        check("Dispense 1 coin -> isFull changes back to false", !limitStack.isFull());
    }

    /**
     * ทดสอบการจัดการข้อผิดพลาด (Exception Handling):
     * ตรวจสอบว่าระบบสามารถป้องกันการใช้งานผิดประเภทตาม Precondition ได้หรือไม่
     */
    private static void testExceptions() {
        System.out.println("\n=== Exceptions ===");

        // 1. Exception ตอนสร้าง (ความจุเป็นศูนย์)
        boolean threwInvalidCapacity = false;
        try {
            new BoundedStack(0);
        } catch (IllegalArgumentException e) {
            threwInvalidCapacity = true;
        }
        check("Create with capacity 0 -> Must throw IllegalArgumentException", threwInvalidCapacity);

        // 2. Exception ตอนหยอดเหรียญปลอม (รับแค่ 1, 2, 5, 10)
        BoundedStack stack = new BoundedStack(2);
        boolean threwInvalidCoin = false;
        try {
            stack.insertCoin(7); // หยอดเหรียญ 7 บาท (ไม่มีอยู่จริง)
        } catch (IllegalArgumentException e) {
            threwInvalidCoin = true;
        }
        check("Insert invalid coin (7) -> Must throw IllegalArgumentException", threwInvalidCoin);

        // 3. Exception ตอนกระบอกเต็ม (Overflow)
        stack.insertCoin(10);
        stack.insertCoin(10); // กระบอกเต็มพอดี
        boolean threwOverflow = false;
        try {
            stack.insertCoin(5); // พยายามยัดเพิ่ม
        } catch (IllegalStateException e) {
            threwOverflow = true;
        }
        check("Insert coin when stack is full -> Must throw IllegalStateException", threwOverflow);

        // 4. Exception ตอนกระบอกว่าง (Underflow)
        stack.dispenseCoin();
        stack.dispenseCoin(); // ดึงออกจนหมดเกลี้ยง
        boolean threwUnderflow = false;
        try {
            stack.dispenseCoin(); // พยายามดึงจากกระบอกเปล่า
        } catch (IllegalStateException e) {
            threwUnderflow = true;
        }
        check("Dispense coin when stack is empty -> Must throw IllegalStateException", threwUnderflow);
    }
}
