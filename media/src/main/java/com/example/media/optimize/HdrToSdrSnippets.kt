/*
 * Copyright 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.media.optimize

import android.content.Context
import androidx.annotation.OptIn
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.transformer.Composition
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.EditedMediaItemSequence
import androidx.media3.transformer.ExportException
import androidx.media3.transformer.ExportResult
import androidx.media3.transformer.Transformer

@OptIn(UnstableApi::class)
private fun transcodeHdrToSdr(
    context: Context,
    mediaItem: MediaItem,
    outputPath: String,
) {
    val transformerListener = object : Transformer.Listener {
        override fun onCompleted(composition: Composition, exportResult: ExportResult) = Unit

        override fun onError(
            composition: Composition,
            exportResult: ExportResult,
            exportException: ExportException,
        ) = Unit
    }

    // [START android_media_optimize_sharing_hdr_to_sdr]
    val editedMediaItem = EditedMediaItem.Builder(mediaItem).build()
    val sequence = EditedMediaItemSequence.withAudioAndVideoFrom(listOf(editedMediaItem))

    val composition = Composition.Builder(sequence)
        .setHdrMode(Composition.HDR_MODE_TONE_MAP_HDR_TO_SDR_USING_OPEN_GL)
        .build()

    val transformer = Transformer.Builder(context)
        .addListener(transformerListener)
        .build()

    transformer.start(composition, outputPath)
    // [END android_media_optimize_sharing_hdr_to_sdr]
}
