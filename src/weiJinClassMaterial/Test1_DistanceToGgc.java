//package weiJinClassMaterial;
//
//import org.junit.Test;
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.InputStream;
//import java.io.PrintStream;
//import java.nio.charset.StandardCharsets;
//
//import static org.junit.Assert.assertEquals;
//
//// Import anything else you need to run the tests, such as the students' classes
//
//public class Test1_DistanceToGgc {
//    private String[] inputStrings = {"", "12.5", "8.8", "2", "0"};
//    private String[] outputStrings = {"",
//            "Enter how far you live from GGC: " +
//                    "The distance between your place and GGC: 12.5\n",
//            "Enter how far you live from GGC: " +
//                    "The distance between your place and GGC: 8.8\n",
//            "Enter how far you live from GGC: " +
//                    "The distance between your place and GGC: 2.0",
//            "Enter how far you live from GGC: " +
//                    "The distance between your place and GGC: 0.0"
//    };
//
//
//    private void outputMatchingTest(String inputString, String outputString) {
//        String teacherOutput = StringUtilities.trimEachLine(outputString);
//
//        PrintStream stdOut = System.out;
//        InputStream stdIn = System.in;
//
//        ByteArrayOutputStream bos2 = new ByteArrayOutputStream();
//        System.setOut(new PrintStream(bos2));
//        System.setIn(new ByteArrayInputStream(inputString.getBytes(StandardCharsets.UTF_8)));
//        DistanceToGgc.main(null); //students are expected to submit the file
//        String studentOutput = StringUtilities.trimEachLine(bos2.toString());
//
//        assertEquals(teacherOutput, studentOutput);
//
//        System.setOut(stdOut);
//        System.setIn(stdIn);
//    }
//
//    @Test
//    public void testDistanceToGgc1() { outputMatchingTest(inputStrings[1], outputStrings[1]); }
//
//    @Test
//    public void testDistanceToGgc2() { outputMatchingTest(inputStrings[2], outputStrings[2]); }
//
//    @Test
//    public void testDistanceToGgc3() { outputMatchingTest(inputStrings[3], outputStrings[3]); }
//
//    @Test
//    public void testDistanceToGgc4 (){ outputMatchingTest(inputStrings[4], outputStrings[4]); }
//}
