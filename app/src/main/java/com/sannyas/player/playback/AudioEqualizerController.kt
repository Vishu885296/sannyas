package com.sannyas.player.playback

import android.media.audiofx.Equalizer
import android.media.audiofx.BassBoost

class AudioEqualizerController(
    private val audioSessionId: Int
) {
    private var equalizer: Equalizer? = null
    private var bassBoost: BassBoost? = null

    fun initialize() {
        if (audioSessionId == 0) return

        runCatching {
            equalizer = Equalizer(0, audioSessionId).apply {
                enabled = false
            }
            bassBoost = BassBoost(0, audioSessionId).apply {
                enabled = false
            }
        }
    }

    fun setEnabled(enabled: Boolean) {
        runCatching {
            equalizer?.enabled = enabled
            bassBoost?.enabled = enabled
        }
    }

    fun setBandLevel(band: Short, level: Short) {
        runCatching {
            equalizer?.setBandLevel(band, level)
        }
    }

    fun setBassStrength(strength: Short) {
        runCatching {
            bassBoost?.setStrength(strength.coerceIn(0, 1000))
        }
    }

    fun release() {
        runCatching { equalizer?.release() }
        runCatching { bassBoost?.release() }
        equalizer = null
        bassBoost = null
    }
}
