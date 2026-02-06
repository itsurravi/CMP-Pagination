package com.ravikantsharma.cmp_pagination.data

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin

actual class HttpClientEngineFactory {
    actual fun create(): HttpClientEngine = Darwin.create()
}