package com.liquidglass.clockwidget

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (24 * resources.displayMetrics.density).toInt()
        val root = android.widget.LinearLayout(this).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            setPadding(pad,pad,pad,pad)
            setBackgroundColor(android.graphics.Color.rgb(5,8,17))
        }
        root.addView(TextView(this).apply {
            text = "LIQUID GLASS CLOCK\n\nA minimal AMOLED clock for your home screen."
            textSize = 23f
            setTextColor(-1)
        })
        root.addView(TextView(this).apply {
            text = "\nAdd a widget: long-press an empty area on your home screen, open Widgets, then choose Liquid Glass Clock. Resize it to Small, Medium or Large."
            textSize = 16f
            setTextColor(0xffb8c6d9)
        })
        root.addView(Button(this).apply {
            text = "Refresh clock widgets"
            setOnClickListener {
                val manager = AppWidgetManager.getInstance(this@MainActivity)
                val ids = manager.getAppWidgetIds(ComponentName(this@MainActivity, LiquidGlassClockWidget::class.java))
                ids.forEach { LiquidGlassClockWidget.update(this@MainActivity, manager, it) }
            }
        })
        setContentView(root)
    }
}
