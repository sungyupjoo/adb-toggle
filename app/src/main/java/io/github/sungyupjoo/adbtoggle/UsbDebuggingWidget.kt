package io.github.sungyupjoo.adbtoggle

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.VibrationAttributes
import android.os.VibrationEffect
import android.os.VibratorManager
import android.widget.RemoteViews
import io.github.sungyupjoo.adbtoggle.UsbDebuggingController.State

class UsbDebuggingWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        update(context, UsbDebuggingController(context).read())
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_TOGGLE) return super.onReceive(context, intent)
        val controller = UsbDebuggingController(context)
        val before = controller.read()
        val after = controller.toggle(before)
        update(context, after)

        val effect = when {
            before == State.OFF && after == State.ON -> VibrationEffect.EFFECT_HEAVY_CLICK
            before == State.ON && after == State.OFF -> VibrationEffect.EFFECT_CLICK
            else -> return
        }
        context.getSystemService(VibratorManager::class.java)?.defaultVibrator?.vibrate(
            VibrationEffect.createPredefined(effect),
            VibrationAttributes.createForUsage(VibrationAttributes.USAGE_TOUCH)
        )
    }

    companion object {
        private const val ACTION_TOGGLE = "io.github.sungyupjoo.adbtoggle.TOGGLE"

        fun update(context: Context, state: State) {
            val component = ComponentName(context, UsbDebuggingWidget::class.java)
            val click = if (state == State.NO_PERMISSION) {
                PendingIntent.getActivity(context, 0, Intent(context, MainActivity::class.java),
                    PendingIntent.FLAG_IMMUTABLE)
            } else {
                val intent = Intent(ACTION_TOGGLE).setComponent(component)
                    .addFlags(Intent.FLAG_RECEIVER_FOREGROUND)
                PendingIntent.getBroadcast(context, 0, intent, PendingIntent.FLAG_IMMUTABLE)
            }
            val label = when (state) {
                State.ON -> "ON"
                State.OFF -> "OFF"
                State.NO_PERMISSION -> "🔒"
                State.UNKNOWN -> "?"
            }
            val views = RemoteViews(context.packageName, R.layout.usb_widget).apply {
                val plug = when (state) {
                    State.ON -> R.drawable.usb_connected
                    State.OFF -> R.drawable.usb_disconnected
                    else -> 0
                }
                setImageViewResource(R.id.plug, plug)
                setTextViewText(R.id.status, if (plug == 0) label else "")
                setContentDescription(R.id.widget, context.getString(R.string.widget_name) + " " + label)
                setOnClickPendingIntent(R.id.widget, click)
            }
            AppWidgetManager.getInstance(context).updateAppWidget(component, views)
        }
    }
}
