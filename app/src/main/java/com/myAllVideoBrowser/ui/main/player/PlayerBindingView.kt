package com.myAllVideoBrowser.ui.main.player

import android.view.View
import android.widget.ProgressBar
import androidx.databinding.ViewDataBinding
import androidx.media3.ui.PlayerView
import com.google.android.material.appbar.MaterialToolbar

/**
 * Common view holder for the two generated player data bindings:
 * - FragmentPlayerBinding (default controls)
 * - FragmentPlayerButtonsBottomNoShadowBinding (controls without shadow)
 */
interface PlayerBindingView {
    val root: View
    val loadingBar: ProgressBar
    val toolbar: MaterialToolbar
    val videoView: PlayerView

    companion object {
        fun of(binding: ViewDataBinding): PlayerBindingView = when (binding) {
            is com.myAllVideoBrowser.databinding.FragmentPlayerBinding -> wrapper(
                binding.root,
                binding.loadingBar,
                binding.toolbar,
                binding.videoView
            )

            is com.myAllVideoBrowser.databinding.FragmentPlayerButtonsBottomNoShadowBinding ->
                wrapper(binding.root, binding.loadingBar, binding.toolbar, binding.videoView)

            else -> throw IllegalArgumentException("Unsupported player binding: ${binding.javaClass}")
        }

        private fun wrapper(
            root: View,
            loadingBar: ProgressBar,
            toolbar: MaterialToolbar,
            videoView: PlayerView
        ): PlayerBindingView = object : PlayerBindingView {
            override val root: View get() = root
            override val loadingBar: ProgressBar get() = loadingBar
            override val toolbar: MaterialToolbar get() = toolbar
            override val videoView: PlayerView get() = videoView
        }
    }
}