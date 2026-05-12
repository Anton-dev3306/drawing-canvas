package com.example.primitivas

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.graphics.*
import android.view.MotionEvent

class DrawingView (context: Context, attrs: AttributeSet) : View(context, attrs){
    private var drawPath = Path()
    private var drawPaint = Paint()
    private var canvasPaint = Paint(Paint.DITHER_FLAG)
    private lateinit var drawCanvas: Canvas
    private lateinit var canvasBitmap: Bitmap
    private var paintColor = Color.BLACK
    private var brushSize = 10f

    init {
        setupPaint()
    }

    private fun setupPaint(){
        drawPaint.color = paintColor
        drawPaint.isAntiAlias = true
        drawPaint.strokeWidth= brushSize
        drawPaint.style = Paint.Style.STROKE
        drawPaint.strokeJoin = Paint.Join.ROUND
        drawPaint.strokeCap= Paint.Cap.ROUND
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        canvasBitmap = Bitmap.createBitmap(w,h, Bitmap.Config.ARGB_8888)
        drawCanvas = Canvas(canvasBitmap)
    }

    override fun onDraw(canvas: Canvas) {
        canvas.drawBitmap(canvasBitmap,0f,0f,canvasPaint)
        canvas.drawPath(drawPath,drawPaint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val touchX = event.x
        val touchY = event.y

        when (event.action){
            MotionEvent.ACTION_DOWN -> drawPath.moveTo(touchX,touchY)
            MotionEvent.ACTION_MOVE -> drawPath.lineTo(touchX,touchY)
            MotionEvent.ACTION_UP -> {
                drawCanvas.drawPath(drawPath,drawPaint)
                drawPath.reset()
            }
        }
        invalidate()
        return true;
    }

    fun setColor(newColor : Int ){
        paintColor = newColor
        drawPaint.color = paintColor
    }

    fun setEraser(){
        drawPaint.color = Color.WHITE
    }

    fun clearCanvas(){
        drawCanvas.drawColor(Color.TRANSPARENT,PorterDuff.Mode.CLEAR)
        invalidate()
    }
}