package com.satrio.pidquiz

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "PidQuiz"
    }

    private val vm: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.attributes = window.attributes.apply {
            layoutInDisplayCutoutMode =
                WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
        }


        window.setBackgroundDrawable(ColorDrawable(Color.parseColor("#0F2460")))


        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        hideSystemBars()
        logDeviceInfo()

        setContent {
            PidQuizApp(vm = vm, onExit = { finish() })
        }
    }

    override fun onResume() {
        super.onResume()

        hideSystemBars()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) hideSystemBars()
    }


    private fun hideSystemBars() {
        val controller = WindowCompat.getInsetsController(window, window.decorView)
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        controller.hide(WindowInsetsCompat.Type.systemBars())
    }


    private fun logDeviceInfo() {
        runCatching {
            val bounds = windowManager.maximumWindowMetrics.bounds
            val density = resources.displayMetrics.densityDpi
            val refresh = display?.refreshRate ?: 0f
            val animScale = Settings.Global.getFloat(
                contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f
            )
            Log.i(TAG, "Perangkat : ${Build.MANUFACTURER} ${Build.MODEL}")
            Log.i(TAG, "Android   : ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})")
            Log.i(TAG, "Layar     : ${bounds.width()} x ${bounds.height()} px, $density dpi, " +
                    "${"%.0f".format(refresh)} Hz")
            Log.i(TAG, "Animator duration scale: $animScale" +
                    if (animScale == 0f) "  (animasi sistem DIMATIKAN)" else "")
        }
    }
}