package com.pixiwidget.clockcalendar

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import java.text.DateFormatSymbols
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object CalendarRenderer {
    fun draw(ctx: Context, wDp: Int, hDp: Int): Bitmap {
        val d = ctx.resources.displayMetrics.density
        var pw = (wDp * d).toInt().coerceAtLeast(120)
        var ph = (hDp * d).toInt().coerceAtLeast(120)
        val k = Math.sqrt(1_000_000.0 / (pw.toDouble() * ph)).toFloat()
        if (k < 1f) { pw = (pw * k).toInt(); ph = (ph * k).toInt() }

        val bmp = Bitmap.createBitmap(pw, ph, Bitmap.Config.ARGB_8888)
        val c = Canvas(bmp)
        val now = Calendar.getInstance()
        val first = now.firstDayOfWeek
        val cal = now.clone() as Calendar
        cal.set(Calendar.DAY_OF_MONTH, 1)
        val lead = (cal.get(Calendar.DAY_OF_WEEK) - first + 7) % 7
        val days = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        val rows = (lead + days + 6) / 7
        val titleH = ph * 0.13f
        val wdH = ph * 0.08f
        val cellW = pw / 7f
        val cellH = (ph - titleH - wdH) / rows
        val p = Paint(Paint.ANTI_ALIAS_FLAG)
        val primary = ctx.getColor(R.color.widget_primary)
        val secondary = ctx.getColor(R.color.widget_weekday)
        val accent = ctx.getColor(R.color.widget_accent)
        val accentText = ctx.getColor(R.color.widget_accent_text)

        p.typeface = Typeface.create("sans-serif-light", Typeface.NORMAL)
        p.color = primary
        p.textSize = titleH * 0.62f
        p.textAlign = Paint.Align.LEFT
        c.drawText(SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(now.time), cellW * 0.15f, titleH * 0.75f, p)

        val names = DateFormatSymbols.getInstance().shortWeekdays
        p.color = secondary
        p.textSize = wdH * 0.55f
        p.textAlign = Paint.Align.CENTER
        for (i in 0..6) {
            val dow = (first - 1 + i) % 7 + 1
            val letter = names[dow].substring(0, 1).uppercase(Locale.getDefault())
            c.drawText(letter, cellW * (i + 0.5f), titleH + wdH * 0.75f, p)
        }

        val today = now.get(Calendar.DAY_OF_MONTH)
        val cellMin = minOf(cellW, cellH)
        p.textSize = cellMin * 0.40f
        for (day in 1..days) {
            val idx = lead + day - 1
            val cx = cellW * (idx % 7 + 0.5f)
            val cy = titleH + wdH + cellH * (idx / 7 + 0.5f)
            if (day == today) {
                p.color = accent
                c.drawCircle(cx, cy, cellMin * 0.42f, p)
                p.color = accentText
                p.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            } else {
                p.color = primary
                p.typeface = Typeface.create("sans-serif-light", Typeface.NORMAL)
            }
            c.drawText(day.toString(), cx, cy - (p.ascent() + p.descent()) / 2f, p)
        }
        return bmp
    }
}
