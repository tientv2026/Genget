package com.deniscerri.ytdl.ui.views

import android.content.Context
import android.util.AttributeSet
import androidx.core.widget.NestedScrollView

/**
 * GenGet: the download sheet keeps a ViewPager2 (audio / video / command pages)
 * inside a NestedScrollView. In keyboard navigation mode (hardware keyboard,
 * pressing Enter in the search bar) the focused view can sit in a page that is
 * being re-laid out, and NestedScrollView.onSizeChanged then throws
 * "parameter must be a descendant of this view", killing the app. Same crash
 * in upstream YTDLnis 1.9.2. That code only scrolls the focused view back into
 * sight, so skipping it in this one case is harmless.
 */
class GenGetSafeNestedScrollView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = androidx.core.R.attr.nestedScrollViewStyle,
) : NestedScrollView(context, attrs, defStyleAttr) {
    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        try {
            super.onSizeChanged(w, h, oldw, oldh)
        } catch (e: IllegalArgumentException) {
            // stale focus inside a re-laid-out page; nothing to scroll to
        }
    }
}
