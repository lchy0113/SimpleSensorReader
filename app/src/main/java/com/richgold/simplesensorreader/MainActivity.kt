package com.richgold.simplesensorreader

import android.annotation.SuppressLint
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.richgold.simplesensorreader.ui.theme.SimpleSensorReaderTheme

class MainActivity : ComponentActivity(), SensorEventListener {
    private lateinit var mSensorManager: SensorManager
    private var mProximity: Sensor? = null
    private lateinit var sensorStatus: TextView
    private var TAG = "SimpleSensorReader MainActivity"

    @SuppressLint("InvalidWakeLockTag")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")

        setContentView(R.layout.activity_main)
        sensorStatus = findViewById(R.id.sensor_value)
        mSensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        mProximity = mSensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)
        if (mProximity == null) {
            sensorStatus.text = "Proximity sensor not available"
        }
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
        mProximity?.also { sensor ->
            mSensorManager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_FASTEST)
        }
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
        mSensorManager.unregisterListener(this)
        Log.d(TAG, "unregisterListener")
    }

    override fun onDestroy() {
        super.onDestroy()
        // unregister sensor listener
        Log.d(TAG, "onDestroy")
        Log.d(TAG, "unregisterListener")
        mSensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_PROXIMITY) {
            val distance = event.values[0]          // Float (예: 96.0)
            val raw = distance.toInt()              // Int   (예: 96)
            val hex = String.format("0x%02X", raw)  // Hex   (예: 0x60)

            sensorStatus.text = "Proximity : $hex"
            Log.d(TAG, "Proximity distance=$distance raw=$raw hex=$hex")
        }
    }


    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        Log.d(TAG, "onAccuracyChanged")
        // TODO("Not yet implemented")
        // Called when sensor accuracy changed.
        return
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SimpleSensorReaderTheme {
        Greeting("Android")
    }
}
