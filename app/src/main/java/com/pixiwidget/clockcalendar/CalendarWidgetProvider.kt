package com.pixiwidget.clockcalendar

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class CalendarWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { update(context, manager, it) }
    }
    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action in listOf(Intent.ACTION_DATE_CHANGED, Intent.ACTION_TIME_CHANGED, Intent.ACTION_TIMEZONE_CHANGED)) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, CalendarWidgetProvider::class.java))
            onUpdate(context, manager, ids)
        }
    }
    private fun update(context: Context, manager: AppWidgetManager, id: Int) {
        val views = RemoteViews(context.packageName, R.layout.widget_calendar)
        val cal = Calendar.getInstance()
        views.setTextViewText(R.id.calendar_month, SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(cal.time))
        val first = cal.clone() as Calendar
        first.set(Calendar.DAY_OF_MONTH, 1)
        val offset = first.get(Calendar.DAY_OF_WEEK) - Calendar.SUNDAY
        val maxDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        val today = cal.get(Calendar.DAY_OF_MONTH)
        for (cell in 0 until 42) {
            val day = cell - offset + 1
            val viewId = context.resources.getIdentifier("day_$cell", "id", context.packageName)
            if (day in 1..maxDay) {
                views.setTextViewText(viewId, day.toString())
                if (day == today) {
                    views.setInt(viewId, "setBackgroundResource", R.drawable.current_day_background)
                    views.setTextColor(viewId, context.getColor(R.color.widget_accent_text))
                } else {
                    views.setInt(viewId, "setBackgroundResource", android.R.color.transparent)
                    views.setTextColor(viewId, context.getColor(R.color.widget_primary))
                }
            } else {
                views.setTextViewText(viewId, "")
                views.setInt(viewId, "setBackgroundResource", android.R.color.transparent)
            }
        }
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_CALENDAR)
        val pending = PendingIntent.getActivity(context, 2000 + id, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        views.setOnClickPendingIntent(R.id.calendar_root, pending)
        manager.updateAppWidget(id, views)
    }
}
