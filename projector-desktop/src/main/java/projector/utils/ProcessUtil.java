package projector.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class ProcessUtil {
    private static final Logger LOG = LoggerFactory.getLogger(ProcessUtil.class);
    private static final String PROCESS_NAME = "Projector.exe";

    public static boolean killOtherProcesses(boolean confirmBeforeKill) {
        try {
            String targetFolder = System.getProperty("user.dir");

            // The packaged app is two Projector.exe processes: a launcher and this JVM.
            // The launcher is our parent. Killing it closes the Windows job and exits this launch.
            long currentPid = ProcessHandle.current().pid();
            long parentPid = ProcessHandle.current().parent().map(ProcessHandle::pid).orElse(-1L);

            List<ProcessHandle> others = new ArrayList<>();
            for (ProcessHandle handle : ProcessHandle.allProcesses().toList()) {
                String executablePath = handle.info().command().orElse("");
                if (isTargetProjector(executablePath, targetFolder)
                        && !isSameLaunch(Long.toString(handle.pid()), currentPid, parentPid)) {
                    others.add(handle);
                }
            }

            boolean yesPressed = false;
            for (ProcessHandle handle : others) {
                String executablePath = handle.info().command().orElse("");
                String pid = Long.toString(handle.pid());
                System.out.println("Found process in target folder: " + executablePath + " (PID: " + pid + ")");

                // Ask for confirmation if the flag is true
                if (confirmBeforeKill && !yesPressed) {
                    int response = JOptionPane.showConfirmDialog(
                            null,
                            "<html><body style='font-family: Arial; font-size: 12px;'>" +
                                    "The application <b>Projector.exe</b> is already running in the current folder.<br>" +
                                    "<b>Details:</b><br>" +
                                    "Path: <i>" + executablePath + "</i><br>" +
                                    "Process ID (PID): <i>" + pid + "</i><br><br>" +
                                    "Would you like to terminate this instance?</body></html>",
                            "Confirm Termination",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE
                    );

                    if (response != JOptionPane.YES_OPTION) {
                        return false;
                    } else {
                        yesPressed = true;
                    }
                }

                handle.destroyForcibly();
                System.out.println("Terminated process: " + PROCESS_NAME + " (PID: " + pid + ")");
            }
        } catch (Exception e) {
            LOG.error(e.getMessage(), e);
        }
        return true;
    }

    static boolean isTargetProjector(String executablePath, String targetFolder) {
        if (executablePath == null || targetFolder == null) {
            return false;
        }
        return executablePath.equalsIgnoreCase(targetFolder + "\\" + PROCESS_NAME);
    }

    static boolean isSameLaunch(String pid, long currentPid, long parentPid) {
        try {
            long parsed = Long.parseLong(pid.trim());
            return parsed == currentPid || parsed == parentPid;
        } catch (NumberFormatException e) {
            return true;
        }
    }

}
