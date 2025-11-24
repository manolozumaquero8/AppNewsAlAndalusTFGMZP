package com.example.appnewsalandalus

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.appnewsalandalus.databinding.ActivityAppBinding
import com.example.appnewsalandalus.fragments.EventosFragment
import com.example.appnewsalandalus.fragments.NoticiasFragment
import com.example.appnewsalandalus.fragments.SensoresFragment
import com.example.appnewsalandalus.fragments.TiempoFragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatDelegate
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import java.util.Calendar

class AppActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAppBinding
    private lateinit var auth: FirebaseAuth

    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null

    private var lastAppliedDark: Boolean? = null
    private var lastSwitchTime: Long = 0L
    private val LUX_DARK = 20f
    private val LUX_LIGHT = 60f
    private val COOLDOWN_MS = 800L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAppBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = Firebase.auth
        setListeners()

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        if (savedInstanceState == null) {
            replaceFragment(NoticiasFragment())
        }
    }

    private fun setListeners() {
        binding.navigationView.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.nav_agenda -> {
                    abrirAgenda(); true
                }
                R.id.nav_noticias -> {
                    replaceFragment(NoticiasFragment()); true
                }
                R.id.nav_sensor -> {
                    replaceFragment(SensoresFragment()); true
                }
                R.id.nav_eventos -> {
                    replaceFragment(EventosFragment()); true
                }
                R.id.nav_chat -> {
                    abrirChat(); true
                }
                R.id.nav_multimedia -> {
                    abrirMultimedia(); true
                }
                R.id.nav_tiempo -> {
                    replaceFragment(TiempoFragment()); true
                }
                R.id.item_salir -> {
                    finishAffinity(); true
                }
                R.id.item_cerrar -> {
                    auth.signOut(); finish(); true
                }
                else -> false
            }.also {
                binding.drawerLayout.closeDrawer(GravityCompat.START)
            }
        }
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                != android.content.pm.PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1001)
            }
        }
        programarNotificacionEn10Segundos()
    }


    private fun abrirChat() {
        val intent = Intent(this, ChatActivity::class.java)
        startActivity(intent)
    }

    private fun abrirMultimedia() {
        val intent = Intent(this, MultimediaActivity::class.java)
        startActivity(intent)
    }

    private fun abrirAgenda() {
        val intent = Intent(this, AgendaActivity::class.java)
        startActivity(intent)
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fgPrincipal, fragment)
            .commit()
    }

    private val lightListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent) {
            val lux = event.values.firstOrNull() ?: return
            val now = System.currentTimeMillis()
            if (now - lastSwitchTime < COOLDOWN_MS) return

            val shouldBeDark = when {
                lux <= LUX_DARK -> true
                lux >= LUX_LIGHT -> false
                else -> lastAppliedDark ?: false
            }

            if (lastAppliedDark == null || shouldBeDark != lastAppliedDark) {
                lastAppliedDark = shouldBeDark
                lastSwitchTime = now
                AppCompatDelegate.setDefaultNightMode(
                    if (shouldBeDark) AppCompatDelegate.MODE_NIGHT_YES
                    else AppCompatDelegate.MODE_NIGHT_NO
                )
            }
        }
        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }

    override fun onResume() {
        super.onResume()
        lightSensor?.let {
            sensorManager.registerListener(lightListener, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(lightListener)
    }

    private fun programarNotificacionEn10Segundos() {
        val intent = Intent(this, NewsNotificaciones::class.java)
        val pending = PendingIntent.getBroadcast(
            this, 999, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val triggerAt = System.currentTimeMillis() + 10_000L
        val windowLength = 5_000L

        alarmManager.setWindow(
            AlarmManager.RTC_WAKEUP,
            triggerAt,
            windowLength,
            pending
        )
    }

}
