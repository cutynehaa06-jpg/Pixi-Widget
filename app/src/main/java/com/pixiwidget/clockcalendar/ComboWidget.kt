package com.pixiwidget.clockcalendar

import android.content.Context
import android.util.TypedValue
import android.view.View
import android.widget.RemoteViews

class ComboWidget : PixelWidget() {
    override fun build(ctx: Context, w: Int, h: Int): RemoteViews {
        val v = RemoteViews(ctx.packageName, R.layout.widget_combo)
        val clockH = h * 0.36f
        val size = minOf(clockH * 0.58f, w * 0.30f).coerceIn(24f, 96f)
        v.setTextViewTextSize(R.id.time, TypedValue.COMPLEX_UNIT_SP, size)
        v.setTextViewTextSize(R.id.date, TypedValue.COMPLEX_UNIT_SP, (size * 0.26f).coerceIn(12f, 20f))
        v.setOnClickPendingIntent(R.id.clockBlock, clockTap(ctx))
        val showCal = h >= 200
        v.setViewVisibility(R.id.cal, if (showCal) View.VISIBLE else View.GONE)
        if (showCal) {
            v.setImageViewBitmap(R.id.cal, CalendarRenderer.draw(ctx, w - 24, (h * 0.64f).toInt() - 24))
            v.setOnClickPendingIntent(R.id.cal, calendarTap(ctx))
        }
        return v
    }
}
