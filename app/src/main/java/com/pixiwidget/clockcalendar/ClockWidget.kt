package com.pixiwidget.clockcalendar

import android.content.Context
import android.util.TypedValue
import android.widget.RemoteViews

class ClockWidget : PixelWidget() {
    override fun build(ctx: Context, w: Int, h: Int): RemoteViews {
        val v = RemoteViews(ctx.packageName, R.layout.widget_clock)
        val size = minOf(h * 0.30f, w * 0.60f).coerceIn(28f, 150f)
        v.setTextViewTextSize(R.id.hour, TypedValue.COMPLEX_UNIT_SP, size)
        v.setTextViewTextSize(R.id.minute, TypedValue.COMPLEX_UNIT_SP, size)
        v.setTextViewTextSize(R.id.date, TypedValue.COMPLEX_UNIT_SP, (size * 0.16f).coerceIn(12f, 20f))
        v.setOnClickPendingIntent(R.id.root, clockTap(ctx))
        return v
    }
}
