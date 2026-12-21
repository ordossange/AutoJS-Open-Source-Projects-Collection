package com.autotreajs.cxx.api

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Handler
import android.os.Looper
import java.util.concurrent.ConcurrentHashMap

/**
 * TreaJsSensorsModule - 传感器API
 * 对应AutoX的 sensors 模块
 *
 * 兼容性: Android 7 (API 24) - Android 15
 * 注: 部分传感器（温度/压力/湿度）在低端设备上不可用，返回空数据
 */
class TreaJsSensorsModule(
    private val context: Context
) {
    private val sensorManager: SensorManager =
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val mainHandler = Handler(Looper.getMainLooper())
    private val registeredSensors = ConcurrentHashMap<Int, SensorBinding>()

    private inner class SensorBinding(
        val sensor: Sensor,
        val callbackId: String,
        val intervalUs: Int
    ) {
        val listener = object : SensorEventListener {
            var lastValue = floatArrayOf()
            var lastTimestamp = 0L

            override fun onSensorChanged(event: SensorEvent) {
                lastValue = event.values
                lastTimestamp = event.timestamp
            }

            override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {}
        }
    }

    // ---- 基础传感器信息 ----

    fun getSensorList(): List<Map<String, Any>> {
        return sensorManager.getSensorList(Sensor.TYPE_ALL).map { s ->
            mapOf(
                "type" to s.type,
                "name" to s.name,
                "vendor" to s.vendor,
                "version" to s.version,
                "maxRange" to s.maximumRange,
                "resolution" to s.resolution,
                "power" to s.power,
                "minDelay" to s.minDelay
            )
        }
    }

    /** 获取默认传感器 */
    fun getDefaultSensor(type: Int): Map<String, Any>? {
        val s = sensorManager.getDefaultSensor(type) ?: return null
        return mapOf(
            "type" to s.type,
            "name" to s.name,
            "vendor" to s.vendor,
            "version" to s.version,
            "maxRange" to s.maximumRange,
            "resolution" to s.resolution,
            "power" to s.power,
            "minDelay" to s.minDelay
        )
    }

    // ---- 实时读取 ----

    /** 获取加速度计数据 [x, y, z] m/s² */
    fun getAccelerometer(): FloatArray? {
        return readSensorNow(Sensor.TYPE_ACCELEROMETER)
    }

    /** 获取陀螺仪数据 [x, y, z] rad/s */
    fun getGyroscope(): FloatArray? {
        return readSensorNow(Sensor.TYPE_GYROSCOPE)
    }

    /** 获取磁场数据 [x, y, z] μT */
    fun getMagneticField(): FloatArray? {
        return readSensorNow(Sensor.TYPE_MAGNETIC_FIELD)
    }

    /** 获取方向角 [azimuth, pitch, roll] 弧度 */
    fun getOrientation(): FloatArray? {
        val accel = readSensorNow(Sensor.TYPE_ACCELEROMETER) ?: return null
        val mag = readSensorNow(Sensor.TYPE_MAGNETIC_FIELD) ?: return null
        val R = FloatArray(9)
        val I = FloatArray(9)
        if (!android.hardware.SensorManager.getRotationMatrix(R, I, accel, mag)) return null
        val orientation = FloatArray(3)
        android.hardware.SensorManager.getOrientation(R, orientation)
        return orientation
    }

    /** 获取光线传感器值 (lux) */
    fun getLight(): Float? {
        val values = readSensorNow(Sensor.TYPE_LIGHT) ?: return null
        return values[0]
    }

    /** 获取距离传感器值 (cm)，通常返回 0(近) 或 maxRange(远) */
    fun getProximity(): Float? {
        val values = readSensorNow(Sensor.TYPE_PROXIMITY) ?: return null
        return values[0]
    }

    /** 获取压力传感器值 (hPa) */
    fun getPressure(): Float? {
        val values = readSensorNow(Sensor.TYPE_PRESSURE) ?: return null
        return values[0]
    }

    /** 获取温度传感器值 (°C) - 通常是CPU温度 */
    fun getTemperature(): Float? {
        return readSensorNow(Sensor.TYPE_AMBIENT_TEMPERATURE)?.let { it[0] }
            ?: readSensorNow(Sensor.TYPE_TEMPERATURE)?.get(0)
    }

    /** 获取重力传感器 [x, y, z] */
    fun getGravity(): FloatArray? {
        return readSensorNow(Sensor.TYPE_GRAVITY)
            ?: readSensorNow(Sensor.TYPE_ACCELEROMETER) // 回退
    }

    /** 获取相对湿度 (%) */
    fun getHumidity(): Float? {
        return readSensorNow(Sensor.TYPE_RELATIVE_HUMIDITY)?.get(0)
    }

    /** 获取游戏旋转矢量 */
    fun getGameRotationVector(): FloatArray? {
        return readSensorNow(Sensor.TYPE_GAME_ROTATION_VECTOR)
    }

    /** 是否支持计步器 */
    fun hasStepCounter(): Boolean {
        return sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER) != null
    }

    /** 读取步数 */
    fun getStepCount(): Long {
        val values = readSensorNow(Sensor.TYPE_STEP_COUNTER) ?: return 0L
        return values[0].toLong()
    }

    // ---- 内部 ----

    /**
     * 同步读取传感器当前值
     * 注册临时 listener → 读取一次 → 注销
     */
    @Synchronized
    private fun readSensorNow(type: Int): FloatArray? {
        val sensor = sensorManager.getDefaultSensor(type) ?: return null
        val latch = java.util.concurrent.CountDownLatch(1)
        var result: FloatArray? = null

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                if (result == null && event.values.isNotEmpty()) {
                    result = event.values.clone()
                    latch.countDown()
                }
            }
            override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {}
        }

        mainHandler.post {
            sensorManager.registerListener(
                listener, sensor,
                SensorManager.SENSOR_DELAY_FASTEST
            )
        }

        try {
            latch.await(500, java.util.concurrent.TimeUnit.MILLISECONDS)
        } catch (_: InterruptedException) {}

        mainHandler.post { sensorManager.unregisterListener(listener) }
        return result
    }

    /** 销毁时注销所有活跃监听 */
    fun destroy() {
        mainHandler.post {
            registeredSensors.values.forEach { sensorManager.unregisterListener(it.listener) }
        }
        registeredSensors.clear()
    }

    // --- JS绑定用 ---

    fun createJsObject(): Any {
        val module = this
        return object {
            fun list() = module.getSensorList()
            fun getDefault(type: Int) = module.getDefaultSensor(type)
            fun accelerometer(): FloatArray? = module.getAccelerometer()
            fun gyroscope(): FloatArray? = module.getGyroscope()
            fun orientation(): FloatArray? = module.getOrientation()
            fun light(): Float? = module.getLight()
            fun proximity(): Float? = module.getProximity()
            fun pressure(): Float? = module.getPressure()
            fun temperature(): Float? = module.getTemperature()
            fun humidity(): Float? = module.getHumidity()
            fun gravity(): FloatArray? = module.getGravity()
            fun stepCount(): Long = module.getStepCount()
        }
    }
}
