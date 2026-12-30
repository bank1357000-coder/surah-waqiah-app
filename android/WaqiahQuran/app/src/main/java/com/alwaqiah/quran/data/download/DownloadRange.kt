package com.alwaqiah.quran.data.download

/** Only accept a partial response that covers the requested offset through known EOF. */
internal object DownloadRange {
    private val satisfied = Regex("bytes ([0-9]+)-([0-9]+)/([0-9]+)", RegexOption.IGNORE_CASE)
    private val unsatisfied = Regex("bytes \\*/([0-9]+)", RegexOption.IGNORE_CASE)

    fun unsatisfiedSize(header: String?): Long? =
        header?.trim()?.let { unsatisfied.matchEntire(it) }?.groupValues?.get(1)?.toLongOrNull()?.takeIf { it > 0 }

    fun completeResponseSize(header: String?, existing: Long, contentLength: Long): Long? {
        val match = header?.trim()?.let { satisfied.matchEntire(it) } ?: return null
        val (firstText, lastText, sizeText) = match.destructured
        val first = firstText.toLongOrNull() ?: return null
        val last = lastText.toLongOrNull() ?: return null
        val size = sizeText.toLongOrNull() ?: return null
        if (first != existing || last < first || size <= 0 || last != size - 1) return null
        if (contentLength >= 0 && contentLength != size - first) return null
        return size
    }
}
