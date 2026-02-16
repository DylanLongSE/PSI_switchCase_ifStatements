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
//public class Test3_PayCheck {
//    private String[] inputStrings = {"", "Linda Smith 25.5 20", "David Moore 18.5 40", "Helen Cruz 60.5 40", "Bob Dillon 100.5 20"};
//    private String[] outputStrings = {"",
//            "Enter first name and last name: " +
//                    "Enter pay rate and hours worked: " +
//                    "The pay check amount for Linda Smith is $510.0\n",
//            "Enter first name and last name: " +
//                    "Enter pay rate and hours worked: " +
//                    "The pay check amount for David Moore is $740.0\n",
//            "Enter first name and last name: " +
//                    "Enter pay rate and hours worked: " +
//                    "The pay check amount for Helen Cruz is $2420.0\n",
//            "Enter first name and last name: " +
//                    "Enter pay rate and hours worked: " +
//                    "The pay check amount for Bob Dillon is $2010.0\n"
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
//        PayCheck.main(null); //students are expected to submit the file
//        String studentOutput = StringUtilities.trimEachLine(bos2.toString());
//
//        assertEquals(teacherOutput, studentOutput);
//
//        System.setOut(stdOut);
//        System.setIn(stdIn);
//    }
//
//    @Test
//    public void testPayCheck1() { outputMatchingTest(inputStrings[1], outputStrings[1]); }
//
//    @Test
//    public void testPayCheck2() { outputMatchingTest(inputStrings[2], outputStrings[2]); }
//
//    @Test
//    public void testPayCheck3() { outputMatchingTest(inputStrings[3], outputStrings[3]); }
//
//    @Test
//    public void testPayCheck4 (){ outputMatchingTest(inputStrings[4], outputStrings[4]); }
//}
