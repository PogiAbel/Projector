package projector.utils;

import org.junit.Test;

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

    @Test
    public void targetProjectorMatchesInstallFolderExe() {
        assertTrue(ProcessUtil.isTargetProjector("C:\\app\\Projector.exe", "C:\\app"));
        assertTrue(ProcessUtil.isTargetProjector("c:\\app\\projector.exe", "C:\\app"));
    }

    @Test
    public void otherFolderOrNameIsNotTarget() {
        assertFalse(ProcessUtil.isTargetProjector("C:\\other\\Projector.exe", "C:\\app"));
        assertFalse(ProcessUtil.isTargetProjector("C:\\app\\java.exe", "C:\\app"));
        assertFalse(ProcessUtil.isTargetProjector("", "C:\\app"));
        assertFalse(ProcessUtil.isTargetProjector(null, "C:\\app"));
        assertFalse(ProcessUtil.isTargetProjector("C:\\app\\Projector.exe", null));
    }
}
