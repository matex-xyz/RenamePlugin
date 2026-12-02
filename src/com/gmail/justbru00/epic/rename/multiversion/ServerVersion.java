/**
 * @author Justin "JustBru00" Brubaker
 *
 * This is licensed under the MPL Version 2.0. See license info in LICENSE.txt
 */
package com.gmail.justbru00.epic.rename.multiversion;

import com.gmail.justbru00.epic.rename.utils.v3.Messager;

public class ServerVersion {

    private final int major;
    private final int minor;
    private final int patch;

    public ServerVersion(int major, int minor, int patch) {
        this.major = major;
        this.minor = minor;
        this.patch = patch;
    }

    public boolean isAtLeast(int major, int minor, int patch) {
        if (this.major > major) return true;
        if (this.major < major) return false;
        if (this.minor > minor) return true;
        if (this.minor < minor) return false;
        return this.patch >= patch;
    }

    public boolean isLessThan(int major, int minor, int patch) {
        if (this.major < major) return true;
        if (this.major > major) return false;
        if (this.minor < minor) return true;
        if (this.minor > minor) return false;
        return this.patch < patch;
    }

    public boolean isLessThanOrEqualTo(int major, int minor, int patch) {
        if (this.major < major) return true;
        if (this.major > major) return false;
        if (this.minor < minor) return true;
        if (this.minor > minor) return false;
        return this.patch <= patch;
    }

    public static ServerVersion parseVersion(String version) {
        try {
            String[] parts = version.split("\\.");
            // Handles "1.21.4" as well as 26.x strings such as "26.3.build.18": only the leading
            // numeric components are used, anything from the first non-numeric part on is ignored.
            int[] nums = new int[3];
            int count = 0;
            for (String part : parts) {
                if (count == 3 || !part.matches("\\d+")) break;
                nums[count++] = Integer.parseInt(part);
            }
            if (count == 0) throw new NumberFormatException(version);
            return new ServerVersion(nums[0], nums[1], nums[2]);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            Messager.msgConsole("&c[CheckServerVersion] Failed to parse the MC version from '" + version + "'.  Assuming 1.20.5 or newer.");
            return new ServerVersion(1, 20, 5);
        }
    }
}
