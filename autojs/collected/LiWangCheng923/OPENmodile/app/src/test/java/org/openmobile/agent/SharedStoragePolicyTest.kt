/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent
import org.junit.Test
import org.junit.Assert.*
class SharedStoragePolicyTest {
    @Test fun publicFolderPaths(){assertTrue(SharedStoragePolicy.allowedRelative(""));assertTrue(SharedStoragePolicy.allowedRelative("Download/notes.txt"))}
    @Test fun restrictAndroidAndHiddenPaths(){
        assertFalse(SharedStoragePolicy.allowedRelative("Android/data/com.test/a"))
        assertFalse(SharedStoragePolicy.allowedRelative("DCIM/.private/a"))
    }
    @Test fun rejectTraversalAndAbsolute(){
        assertFalse(SharedStoragePolicy.allowedRelative("../a"))
        assertFalse(SharedStoragePolicy.allowedRelative("/storage/emulated/0/file"))
        assertFalse(SharedStoragePolicy.allowedRelative("Download/../Android/a"))
    }
}
