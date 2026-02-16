//package weiJinClassMaterial;
//
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.InputStream;
//import java.io.PrintStream;
//import java.nio.charset.StandardCharsets;
//
//
//// Import anything else you need to run the tests, such as the students' classes
//
//public class Test2_AgeTwoYearsAgo {
//    private String[] inputStrings = {"", "18", "25", "36", "75"};
//    private String[] outputStrings = {"",
//            "Enter your age 2 years ago: " +
//            "You are 20 years old.\n",
//            "Enter your age 2 years ago: " +
//            "You are 27 years old.\n",
//            "Enter your age 2 years ago: " +
//            "You are 38 years old.\n",
//            "Enter your age 2 years ago: " +
//            "You are 77 years old.\n"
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
//        AgeTwoYearsAgo.main(null); //students are expected to submit the file
//        String studentOutput = StringUtilities.trimEachLine(bos2.toString());
//
//        assertEquals(teacherOutput, studentOutput);
//
//        System.setOut(stdOut);
//        System.setIn(stdIn);
//    }
//
//    @Test
//    public void testAgeTwoYearsAgo1() { outputMatchingTest(inputStrings[1], outputStrings[1]); }
//
//    @Test
//    public void testAgeTwoYearsAgo2() { outputMatchingTest(inputStrings[2], outputStrings[2]); }
//
//    @Test
//    public void testAgeTwoYearsAgo3() { outputMatchingTest(inputStrings[3], outputStrings[3]); }
//
//    @Test
//    public void testAgeTwoYearsAgo4 (){ outputMatchingTest(inputStrings[4], outputStrings[4]); }
//}
