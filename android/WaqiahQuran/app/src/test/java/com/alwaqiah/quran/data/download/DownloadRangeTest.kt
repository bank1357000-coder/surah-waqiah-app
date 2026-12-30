package com.alwaqiah.quran.data.download

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DownloadRangeTest {
    @Test fun acceptsExactResume() = assertEquals(1000L, DownloadRange.completeResponseSize("bytes 100-999/1000", 100, 900))
    @Test fun acceptsKnownTotalWithoutContentLength() = assertEquals(1000L, DownloadRange.completeResponseSize("bytes 100-999/1000", 100, -1))
    @Test fun rejectsWrongOffset() = assertNull(DownloadRange.completeResponseSize("bytes 0-999/1000", 100, 1000))
    @Test fun rejectsIncompleteRange() = assertNull(DownloadRange.completeResponseSize("bytes 100-899/1000", 100, 800))
    @Test fun rejectsWrongContentLength() = assertNull(DownloadRange.completeResponseSize("bytes 100-999/1000", 100, 899))
    @Test fun rejectsUnknownTotal() = assertNull(DownloadRange.completeResponseSize("bytes 100-999/*", 100, 900))
    @Test fun readsUnsatisfiedTotal() = assertEquals(1000L, DownloadRange.unsatisfiedSize("bytes */1000"))
    @Test fun rejectsMissingUnsatisfiedTotal() = assertNull(DownloadRange.unsatisfiedSize("bytes */*"))
}
