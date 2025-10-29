package com.example.myapplication

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Shader
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView

class GradientTextView(context: Context, attrs: AttributeSet?) : AppCompatTextView(context, attrs) {
    override fun onDraw(canvas: Canvas) {
        val text = text.toString()
        val paint = paint
        val width = paint.measureText(text)

        val shader = LinearGradient(
            0f, 0f, width, textSize,
            intArrayOf(
                Color.parseColor("#5EEEC9"),
                Color.parseColor("#60B9F3")
            ),
            null,
            Shader.TileMode.CLAMP
        )

        paint.shader = shader
        super.onDraw(canvas)
    }
}