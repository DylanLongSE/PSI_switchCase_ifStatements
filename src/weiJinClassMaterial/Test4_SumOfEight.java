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
//public class Test4_SumOfEight {
//    private String[] inputStrings = {"", "1 2 3 4 5 6 7 8",
//            "11 22 33 44 55 66 77 88", "1 -5 9 0 15 3 6 8", "-5 -9 -10 -1 -7 -8 -23 -30"};
//    private String[] outputStrings = {"",
//            "Enter eight integer: \n" +
//                    "sum = 36\n",
//            "Enter eight integer: \n" +
//                    "sum = 396\n",
//            "Enter eight integer: \n" +
//                    "sum = 37\n",
//            "Enter eight integer: \n" +
//                    "sum = -93\n"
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
//        SumOfEight.main(null); //students are expected to submit the file
//        String studentOutput = StringUtilities.trimEachLine(bos2.toString());
//
//        assertEquals(teacherOutput, studentOutput);
//
//        System.setOut(stdOut);
//        System.setIn(stdIn);
//    }
//
//    @Test
//    public void testSumOfEight1() { outputMatchingTest(inputStrings[1], outputStrings[1]); }
//
//    @Test
//    public void testSumOfEight2() { outputMatchingTest(inputStrings[2], outputStrings[2]); }
//
//    @Test
//    public void testSumOfEight3() { outputMatchingTest(inputStrings[3], outputStrings[3]); }
//
//    @Test
//    public void testSumOfEight4 (){ outputMatchingTest(inputStrings[4], outputStrings[4]); }
//}
