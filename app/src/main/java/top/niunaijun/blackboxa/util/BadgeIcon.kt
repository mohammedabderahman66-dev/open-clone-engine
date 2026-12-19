package top.niunaijun.blackboxa.util

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.drawable.Drawable

/**
 * Draws the original app icon with a small green numbered badge in the bottom corner,
 * so a cloned instance can be told apart from the original app and from other instances.
 */
object BadgeIcon {

    private const val BADGE_GREEN = "#00C853"

    fun create(icon: Drawable, number: Int, sizePx: Int = 192): Bitmap {
        val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        val drawable = icon.constantState?.newDrawable()?.mutate() ?: icon
        drawable.setBounds(0, 0, sizePx, sizePx)
        drawable.draw(canvas)

        val radius = sizePx * 0.20f
        val margin = sizePx * 0.03f
        val cx = sizePx - radius - margin
        val cy = sizePx - radius - margin

        val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
        canvas.drawCircle(cx, cy, radius + sizePx * 0.025f, ring)

        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor(BADGE_GREEN) }
        canvas.drawCircle(cx, cy, radius, fill)

        val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.CENTER
            textSize = radius * (if (number >= 10) 1.0f else 1.25f)
        }
        val baseline = cy - (text.fontMetrics.ascent + text.fontMetrics.descent) / 2f
        canvas.drawText(number.toString(), cx, baseline, text)

        return bitmap
    }
}
