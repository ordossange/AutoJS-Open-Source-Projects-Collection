/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import kotlinx.coroutines.*

internal object TaskScheduler {
    suspend fun <T> independent(tasks: List<suspend () -> T>): List<T> = coroutineScope {
        require(tasks.size in 1..4)
        tasks.map { task -> async { task() } }.awaitAll()
    }
}
