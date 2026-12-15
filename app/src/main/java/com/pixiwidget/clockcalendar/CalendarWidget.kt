package com.pixiwidget.clockcalendar

import android.content.Context
import android.widget.RemoteViews

class CalendarWidget : PixelWidget() {
    override fun build(ctx: Context, w: Int, h: Int): RemoteViews {
        val v = RemoteViews(ctx.packageName, R.layout.widget_calendar)
        v.setImageViewBitmap(R.id.cal, CalendarRenderer.draw(ctx, w - 24, h - 24))
        v.setOnClickPendingIntent(R.id.root, calendarTap(ctx))
        return v
    }
}
