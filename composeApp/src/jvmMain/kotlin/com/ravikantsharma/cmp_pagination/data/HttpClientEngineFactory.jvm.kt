package com.ravikantsharma.cmp_pagination.data

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp

actual class HttpClientEngineFactory {
    actual fun create(): HttpClientEngine = OkHttp.create()
}