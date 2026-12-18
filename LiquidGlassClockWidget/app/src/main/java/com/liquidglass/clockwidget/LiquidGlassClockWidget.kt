package com.liquidglass.clockwidget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews

class LiquidGlassClockWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { update(context, manager, it) }
    }
    companion object {
        fun update(context: Context, manager: AppWidgetManager, id: Int) {
            val prefs = context.getSharedPreferences("clock", Context.MODE_PRIVATE)
            val layout = when {
                manager.getAppWidgetOptions(id).getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, 0) >= 220 -> R.layout.widget_large
                manager.getAppWidgetOptions(id).getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, 0) >= 140 -> R.layout.widget_medium
                else -> R.layout.widget_small
            }
            val views = RemoteViews(context.packageName, layout)
            val use24 = prefs.getBoolean("24h", true)
            val seconds = prefs.getBoolean("seconds", false)
            val ampm = prefs.getBoolean("ampm", false)
            val format = if (use24) "HH:mm" else if (ampm) "h:mm a" else "h:mm"
            views.setCharSequence(R.id.clock, "setFormat24Hour", if (seconds) "$format:ss" else format)
            views.setCharSequence(R.id.clock, "setFormat12Hour", if (seconds) (if (ampm) "h:mm:ss a" else "h:mm:ss") else format)
            manager.updateAppWidget(id, views)
        }
    }
}
