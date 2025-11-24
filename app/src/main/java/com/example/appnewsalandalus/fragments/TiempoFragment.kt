package com.example.appnewsalandalus.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.appnewsalandalus.databinding.FragmentTiempoBinding
import com.example.appnewsalandalus.providers.ApiClient
import com.squareup.picasso.Picasso
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TiempoFragment : Fragment() {

    private lateinit var binding: FragmentTiempoBinding
    private var apiKey = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTiempoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        apiKey = getString(com.example.appnewsalandalus.R.string.weather_api_key)

        cargarTiempo("Almeria")

        binding.btnBuscar.setOnClickListener {
            val ciudad = binding.etCiudad.text.toString().trim()
            if (ciudad.isNotEmpty()) {
                cargarTiempo(ciudad)
            } else {
                binding.tvMensaje.text = "Introduce una ciudad"
                binding.tvMensaje.visibility = View.VISIBLE
            }
        }
    }


    private fun cargarTiempo(ciudad: String) {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvMensaje.visibility = View.GONE
        binding.layoutTiempo.visibility = View.GONE

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = ApiClient.tiempoApiClient.getCurrentWeather(ciudad, apiKey)
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE

                    if (response.isSuccessful && response.body() != null) {
                        val tiempo = response.body()!!

                        binding.tvCiudad.text = tiempo.name
                        binding.tvTemperatura.text = "${tiempo.main.temp} ºC"
                        binding.tvDescripcion.text = tiempo.weather[0].description
                        binding.tvHumedad.text = "Humedad: ${tiempo.main.humidity}%"
                        binding.tvViento.text = "Viento: ${tiempo.wind.speed} m/s"

                        val iconCode = tiempo.weather[0].icon
                        val iconUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"
                        Picasso.get().load(iconUrl).into(binding.imgIcono)

                        binding.layoutTiempo.visibility = View.VISIBLE
                    } else {
                        binding.tvMensaje.text = "Ciudad no encontrada"
                        binding.tvMensaje.visibility = View.VISIBLE
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    binding.tvMensaje.text = "Error: ${e.message}"
                    binding.tvMensaje.visibility = View.VISIBLE
                }
            }
        }
    }
}
