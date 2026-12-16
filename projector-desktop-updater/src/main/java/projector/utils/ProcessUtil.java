package projector.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProcessUtil {
    private static final Logger LOG = LoggerFactory.getLogger(ProcessUtil.class);
    private static final String PROCESS_NAME = "Projector.exe";

    public static void killOtherProcesses() {
        try {
            String targetFolder = System.getProperty("user.dir");
            boolean processFound = false;

            for (ProcessHandle handle : ProcessHandle.allProcesses().toList()) {
                String executablePath = handle.info().command().orElse("");
                if (!isTargetProjector(executablePath, targetFolder)) {
                    continue;
                }
                processFound = true;
                String pid = Long.toString(handle.pid());
                System.out.println("Found process in target folder: " + executablePath + " (PID: " + pid + ")");

                handle.destroyForcibly();
                System.out.println("Terminated process: " + PROCESS_NAME + " (PID: " + pid + ")");
            }
            if (!processFound) {
                System.out.println("No process found with name '" + PROCESS_NAME + "' running in folder: " + targetFolder);
            }
        } catch (Exception e) {
            LOG.error(e.getMessage(), e);
        }
    }

    static boolean isTargetProjector(String executablePath, String targetFolder) {
        if (executablePath == null || targetFolder == null) {
            return false;
        }
        return executablePath.equalsIgnoreCase(targetFolder + "\\" + PROCESS_NAME);
    }
}
