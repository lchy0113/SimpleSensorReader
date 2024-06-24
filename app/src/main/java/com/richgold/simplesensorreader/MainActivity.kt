package com.richgold.simplesensorreader

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.richgold.simplesensorreader.ui.theme.SimpleSensorReaderTheme

class MainActivity : ComponentActivity(), SensorEventListener {
    private lateinit var mSensorManager : SensorManager
    private var mProximity : Sensor ?= null
    private var resume = false;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("SimpleSensorReader", "onCreate")

        setContentView(R.layout.activity_main)
        mSensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        mProximity = mSensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)

    }

    override fun onResume() {
        super.onResume()
        Log.d("SimpleSensorReader", "onResume")
        mSensorManager.registerListener(this, mProximity, SensorManager.SENSOR_DELAY_NORMAL)
    }

    override fun onPause() {
        super.onPause()
        Log.d("SimpleSensorReader", "onPause")
        mSensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        Log.d("SimpleSensorReader", "onSensorChanged")
        //TODO("Not yet implemented")
        if(event != null && resume) {
            if (event.sensor.type == Sensor.TYPE_PROXIMITY) {
                findViewById<TextView>(R.id.sensor_value).text = event.values[0].toString()
            }pp

        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        Log.d("SimpleSensorReader", "onAccuracyChanged")
        // TODO("Not yet implemented")
        return
    }

    fun resumeReading(view: View) {
        Log.d("SimpleSensorReader", "resumeReading")
        this.resume = true
    }

    fun pauseReading(view: View) {
        Log.d("SimpleSensorReader", "pauseReading")
        this.resume = false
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