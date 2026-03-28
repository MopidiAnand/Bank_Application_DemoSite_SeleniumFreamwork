package utils;

public class LoggerUtil {
	 public static void log(String step, String message, boolean status) {
	        if (status) {
	            System.out.println(step + " PASSED: " + message);
	            ExtentReportUtil.logPass(step + " " + message);
	        } else {
	            System.out.println(step + " FAILED: " + message);
	            ExtentReportUtil.logFail(step + " " + message);
	            throw new RuntimeException(step + " FAILED");
	        }
	    }
	}


