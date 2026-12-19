package projector.utils;

import org.junit.Test;

import java.io.File;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ProcessUtilTest {

    @Test
    public void launcherParentBelongsToThisLaunch() {
        assertTrue(ProcessUtil.isSameLaunch("10", 11L, 10L));
        assertTrue(ProcessUtil.isSameLaunch("11", 11L, 10L));
    }

    @Test
    public void anotherProjectorIsNotThisLaunch() {
        assertFalse(ProcessUtil.isSameLaunch("12", 11L, 10L));
    }

    @Test
    public void unknownParentStillKeepsTheCurrentProcess() {
        assertTrue(ProcessUtil.isSameLaunch("11", 11L, -1L));
        assertFalse(ProcessUtil.isSameLaunch("12", 11L, -1L));
    }

    private static final String APP = File.separator + "app";

    @Test
    public void targetProjectorMatchesInstallFolderExe() {
        assertTrue(ProcessUtil.isTargetProjector(APP + File.separator + ProcessUtil.PROCESS_NAME, APP));
        assertTrue(ProcessUtil.isTargetProjector(APP + File.separator + ProcessUtil.PROCESS_NAME.toLowerCase(), APP));
    }

    @Test
    public void otherFolderOrNameIsNotTarget() {
        String exe = File.separator + ProcessUtil.PROCESS_NAME;
        assertFalse(ProcessUtil.isTargetProjector(File.separator + "other" + exe, APP));
        assertFalse(ProcessUtil.isTargetProjector(APP + File.separator + "java", APP));
        assertFalse(ProcessUtil.isTargetProjector("", APP));
        assertFalse(ProcessUtil.isTargetProjector(null, APP));
        assertFalse(ProcessUtil.isTargetProjector(APP + exe, null));
    }
}
