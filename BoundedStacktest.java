public class BoundedStacktest {

    private static int passed = 0;
    private static int failed = 0;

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
        boolean assertsOn = false;
        assert assertsOn = true;
        if (!assertsOn) {
            System.out.println("WARNING: assertions disabled"
                    + " - re-run with: java -ea BoundedStackTest\n");
        }
        System.out.println("----- Creator -----");
        testCreator();
        System.out.println("----- Mutator & Observers -----");
        testMutatorAndObservers();
        System.out.println("----- Producer -----");
        testProducer();
        System.out.println("----- CapacityBoundaries -----");
        testCapacityBoundaries();
        System.out.println("----- Exceptions -----");
        testExceptions();
        
        System.out.println("\n=== สรุปผลการทดสอบ (Summary) ===");
        System.out.println("ผ่าน (Passed): " + passed);
        System.out.println("ไม่ผ่าน (Failed): " + failed);
        System.out.println("รวม (Total): " + (passed + failed));
    }

    private static void testCreator(){

    }

    private static void testMutatorAndObservers(){

    }

    private static void testProducer(){

    }

    private static void testCapacityBoundaries(){

    }

    private static void testExceptions(){

    }
}
