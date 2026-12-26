package dev.hgc02.myapplication.back_end

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.nehuatl.llamacpp.LlamaHelper

@Composable
fun RunAiOnce(
    modelUri: String, // e.g. content:// URI or Uri.fromFile(file).toString()
    prompt: String,
    onResult: (String) -> Unit,
    onError: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(modelUri, prompt) {
        val events = MutableSharedFlow<LlamaHelper.LLMEvent>(
            extraBufferCapacity = 64,
            onBufferOverflow = BufferOverflow.DROP_OLDEST
        )
        val ai = LlamaHelper(context.contentResolver, scope, events)

        // 1. Load AI by URI
        var loadError: String? = null
        val loaded = withContext(Dispatchers.IO) {
            var done = false
            ai.load(
                path = modelUri,
                contextLength = 2048,
                loaded = { done = true },
                failed = { reason ->
                    loadError = reason
                    done = true
                }
            )
            // Wait until load finishes
            events.first {
                it is LlamaHelper.LLMEvent.Loaded || it is LlamaHelper.LLMEvent.Error || done
            }
            loadError == null
        }

        if (!loaded) {
            onError(loadError ?: "Failed to load model")
            return@LaunchedEffect
        }

        // 2. Send prompt & collect response
        val reply = StringBuilder()
        var error: String? = null

        ai.predict(prompt)

        events.collect { event ->
            when (event) {
                is LlamaHelper.LLMEvent.Ongoing -> reply.append(event.word)
                is LlamaHelper.LLMEvent.Done -> {
                    if (reply.isNotBlank()) onResult(reply.toString())
                    else onError("No response returned")
                    return@collect
                }
                is LlamaHelper.LLMEvent.Error -> {
                    error = event.message
                    onError(error ?: "Unknown error")
                    return@collect
                }
                else -> {}
            }
        }
    }
}