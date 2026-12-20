package io.github.supermonster003.autojs6.toolsample.javasample;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** The parts of the tools that need no Android: digests, line splitting and thumbnail sizes. */
public class ToolLogicTest {

    private static final Runnable NOTHING = () -> {
    };

    @Test
    public void digestsMatchTheKnownVectors() throws Exception {
        HashTool.Digests digests = HashTool.digest(
                new ByteArrayInputStream("abc".getBytes(StandardCharsets.UTF_8)), Arrays.asList("md5", "sha1", "sha256"), NOTHING);
        assertEquals(3L, digests.bytes);
        assertEquals("900150983cd24fb0d6963f7d28e17f72", digests.hex.get("md5"));
        assertEquals("a9993e364706816aba3e25717850c26c9cd0d89d", digests.hex.get("sha1"));
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", digests.hex.get("sha256"));
    }

    @Test
    public void digestsCanBeLimitedToSomeAlgorithms() throws Exception {
        HashTool.Digests digests = HashTool.digest(new ByteArrayInputStream(new byte[0]), Collections.singletonList("sha1"), NOTHING);
        assertEquals(Collections.singleton("sha1"), digests.hex.keySet());
    }

    @Test
    public void linesAreSplitIntoPartsAndExistingPartsAreSkipped() throws Exception {
        Map<String, ByteArrayOutputStream> written = new LinkedHashMap<>();
        SplitTool.Stats stats = SplitTool.split(
                new BufferedReader(new StringReader("a\r\nb\nc\nd\ne")),
                2,
                index -> "part-" + index + ".txt",
                name -> {
                    if (name.equals("part-2.txt")) return null;
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    written.put(name, out);
                    return out;
                },
                NOTHING);
        assertEquals(5L, stats.lines);
        assertEquals(3, stats.parts);
        assertEquals(2, stats.written);
        assertEquals(Arrays.asList("part-1.txt", "part-3.txt"), Arrays.asList(written.keySet().toArray(new String[0])));
        assertEquals("a\nb\n", written.get("part-1.txt").toString("UTF-8"));
        assertEquals("e\n", written.get("part-3.txt").toString("UTF-8"));
    }

    @Test
    public void thumbnailsFitTheLongestSideAndNeverGrow() {
        assertArrayEquals(new int[]{256, 144}, ThumbnailTool.fit(1920, 1080, 256));
        assertArrayEquals(new int[]{144, 256}, ThumbnailTool.fit(1080, 1920, 256));
        assertArrayEquals(new int[]{100, 50}, ThumbnailTool.fit(100, 50, 256));
        assertArrayEquals(new int[]{1, 256}, ThumbnailTool.fit(10, 4000, 256));
        assertEquals(4, ThumbnailTool.sampleSize(1920, 1080, 256));
        assertEquals(1, ThumbnailTool.sampleSize(300, 200, 256));
    }
}
